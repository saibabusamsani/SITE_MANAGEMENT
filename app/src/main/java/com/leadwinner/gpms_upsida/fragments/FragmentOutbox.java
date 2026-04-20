package com.leadwinner.gpms_upsida.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SentRecordsListAdapter;
import com.leadwinner.gpms_upsida.dao.data.Outbox;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by office999 on 24/05/2016.
 */
public class FragmentOutbox extends ListFragment implements Toolbar.OnMenuItemClickListener {
    private View rootView;
    private Context context;
    private TextView msg_tv;
    private List<Outbox> outboxList;
    private String employeeId;
    private ListView outbox_lv;
    String type;
    private LinearLayout layout;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        ProgressBar progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        outbox_lv = (ListView) rootView.findViewById(android.R.id.list);
        layout=rootView.findViewById(R.id.linear);
        context = getActivity();
        ((MainActivity)context).setToolbarTitle(getActivity().getResources().getString(R.string.outbox));

        employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
        setOutboxList();
        progressBar.setVisibility(View.GONE);
        setHasOptionsMenu(true);
        return rootView;
    }

    private void setOutboxList() {
        outboxList = new DBUtils(context).loadOutbox(employeeId);
        MenuItem sync = ((MainActivity) requireActivity()).toolbar.getMenu().findItem(R.id.menu_sync);
        if (outboxList != null && !outboxList.isEmpty()) {
            outbox_lv.setVisibility(View.VISIBLE);
            layout.setVisibility(View.GONE);
            if (sync != null) {
                sync.setVisible(true);
            }
            setListAdapter(new SentRecordsListAdapter(context, outboxList));
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
        } else {
            outbox_lv.setVisibility(View.GONE);
            if (sync != null) {
                sync.setVisible(false);
            }
            msg_tv.setVisibility(View.VISIBLE);
            layout.setVisibility(View.GONE);
        }
    }

    /*@Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        Outbox outbox = (Outbox)l.getItemAtPosition(position);
        Fragment fragment = null;
        switch (outbox.getType()){
            case DBUtils.MBOOK:
                fragment = new MBookOutboxFragment();
                break;

            case DBUtils.MILESTONE_INSPECTION:
                fragment = new InspectionOutboxFragment();
                break;
        }

        if(fragment != null){
            Bundle bundle = new Bundle();
            bundle.putString("generic_id", outbox.getId());
            fragment.setArguments(bundle);

            String backStateName = FragmentSentItems.class.getName();
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            manager.popBackStack(backStateName,
                    FragmentManager.POP_BACK_STACK_INCLUSIVE);
            fragmentTransaction.replace(R.id.container, fragment, backStateName);
            fragmentTransaction.addToBackStack(backStateName);
            fragmentTransaction.commit();
        }
    }*/

   /* @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.sync_menu, menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        ((GPMSApplication)getActivity().getApplication()).requestForcedSync();
        return super.onOptionsItemSelected(item);
    }*/

    @Override
    public void onStart() {
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.sync_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        if (outboxList == null || outboxList.isEmpty()) {
            MenuItem sync = ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.menu_sync);
            sync.setVisible(false);
        }
        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            if(type != null && !type.isEmpty()){
                Log.w("Http", "Menu click: "+type);
                if (type.equals("end")) {
                    ((GPMSApplication) getActivity().getApplication()).requestForcedSync();
                }
            }else {
                type="end";
            }

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        getActivity().unregisterReceiver(updateListReceiver);
    }

    @Override
    public void onResume() {
        super.onResume();
        getActivity().registerReceiver(updateListReceiver, new IntentFilter("OUTBOX_REFRESH"));
    }

    private final BroadcastReceiver updateListReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            type = intent.getExtras().getString("type");
            MenuItem sync = ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.menu_sync);

            assert type != null;
            if (type.equals("start")) {
                sync.setEnabled(false);

            } else {
                sync.setEnabled(true);
                setOutboxList();

            }
        }
    };
}
