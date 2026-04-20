package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SentRecordsListAdapter;
import com.leadwinner.gpms_upsida.dao.data.Outbox;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by office999 on 24/05/2016.
 */

public class FragmentSentItems extends ListFragment {
    private LinearLayout layout;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.general_list, container, false);
        ProgressBar progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        TextView msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        layout=rootView.findViewById(R.id.linear);
        Context context = getActivity();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.sent_record));

        String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
        List<Outbox> sentItemsList = new DBUtils(context).loadSentItems(employeeId);
        if (sentItemsList != null && !sentItemsList.isEmpty()) {
            layout.setVisibility(View.VISIBLE);
            setListAdapter(new SentRecordsListAdapter(context, sentItemsList));
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
        } else {
            layout.setVisibility(View.GONE);
            msg_tv.setVisibility(View.VISIBLE);
        }
        progressBar.setVisibility(View.GONE);
        return rootView;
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
}
