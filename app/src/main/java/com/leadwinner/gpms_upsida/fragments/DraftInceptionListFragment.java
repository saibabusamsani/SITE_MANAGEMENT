package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorkInceptionListAdapter;
import com.leadwinner.gpms_upsida.dao.InceptionDraftRoom;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Collections;
import java.util.List;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class DraftInceptionListFragment extends ListFragment implements
        Toolbar.OnMenuItemClickListener, AbsListView.OnScrollListener
        , TextWatcher, TextView.OnEditorActionListener {
    PowerManager.WakeLock wakeLock;
    private View rootView;
    private Context context;
    private TextView msg_tv, winCode_tv;
    private List<WorkInceptionEntity> list;
    private ProgressDialog dialog;
    private WorkInceptionListAdapter adapter;
    private final BroadcastReceiver updateListReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String type = intent.getExtras().getString("type");
            Log.i("SyncINCP", "123123" + type);

            assert type != null;
            if (type.equals("start")) {
                Log.i("SyncINCP", "124124");
            } else {
                Log.i("SyncINCP", "125125");
                msg_tv.setVisibility(View.GONE);
//                list = InceptionDraftsDAO.loadDraftInceptionRecords(context.getContentResolver(), 0, DBUtils.BOOLEAN_TRUE);
                list = InceptionDraftRoom.getInceptionDraftRecords(context);
                Collections.reverse(list);
                adapter = new WorkInceptionListAdapter(getActivity(), list, msg_tv, 2);
                setListAdapter(adapter);
                Log.i("SyncINCP", "126126");
            }
        }
    };
    private Bundle bundle;
    private EditText search_et;
    private String qcInspectionid;
    private boolean isActiveWork;
    private int itemShown = 0;
    private final int temp = -1;
    private ImageView searchClear;
    private LinearLayout layout;

    @SuppressLint("InvalidWakeLockTag")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.inception_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        searchClear = rootView.findViewById(R.id.imageClear);
        layout = rootView.findViewById(R.id.linear);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
        winCode_tv.setVisibility(View.GONE);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        bundle = getArguments();

        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.inception));
        list = InceptionDraftRoom.getInceptionDraftRecords(context);
        Collections.reverse(list);
        adapter = new WorkInceptionListAdapter(getActivity(), list, msg_tv, 2);
        setListAdapter(adapter);
        if (list != null && list.isEmpty()) {
            layout.setVisibility(View.GONE);
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
        } else {
            layout.setVisibility(View.VISIBLE);
            search_et.setVisibility(View.VISIBLE);
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
        }
        SearchUtil.clearImageButton(search_et, searchClear);
        //search_et.setVisibility(View.GONE);
        return rootView;

    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        int totalRecords = -1;

        /*        if (loginDetails.isAdmin()) {*/
        if (lastInScreen != itemShown) {
            final Toast toast = Toast.makeText(
                    context,
                    lastInScreen + " of " + totalItemCount,
                    Toast.LENGTH_LONG);
            toast.show();

            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    toast.cancel();
                }
            }, 800);
            itemShown = lastInScreen;
        }

    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        WorkInceptionEntity entity = (WorkInceptionEntity) l.getItemAtPosition(position);
        Fragment fragment = new WorkInceptionDraftFragment();
        Bundle bundle1 = new Bundle();
        bundle1.putString("work_name", entity.getWorkName());
        bundle1.putString("referenceNumber", entity.getReferenceNumber());
        bundle1.putString("winCode", entity.getWinCode());
        fragment.setArguments(bundle1);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        transaction.replace(R.id.container, fragment);
        transaction.commit();
//        ((MainActivity) context).runOnUiThread(new Runnable() {
//            @Override
//            public void run() {
//                try {
//                    Fragment fragment = new WorkInceptionDraftFragment();
//                    Bundle bundle1 = new Bundle();
//                    bundle1.putString("work_name", entity.getWorkName());
//                    bundle1.putString("referenceNumber", entity.getReferenceNumber());
//                    bundle1.putString("winCode", entity.getWinCode());
//                    fragment.setArguments(bundle1);
//                    FragmentManager manager = getActivity().getSupportFragmentManager();
//                    FragmentTransaction transaction = manager.beginTransaction();
//                    transaction.addToBackStack(fragment.getClass().getName());
//                    transaction.replace(R.id.container, fragment);
//                    transaction.commit();
//                    Thread.sleep(6000);
//                }catch (Exception e)
//                {
//                    e.printStackTrace();
//                }
//            }
//        });
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    //entering text for search
    @Override
    public void afterTextChanged(Editable s) {
        if (adapter != null) adapter.search(s.toString());
        SearchUtil.searchingList(search_et, searchClear);

    }

    public void onBack() {
        ((MainActivity) getActivity()).onBack();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        Fragment fragment = new WorkInceptionFragment();
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        transaction.replace(R.id.container, fragment);
        transaction.commit();

        return false;
    }

    @Override
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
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
        IntentFilter filter = new IntentFilter("OUTBOX_REFRESH");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // For Android 13 and above
            getActivity().registerReceiver(updateListReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            // For Android 12 and below
            getActivity().registerReceiver(updateListReceiver, filter);
        }
    }

    private class DraftInception extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            return null;
        }
    }
}
