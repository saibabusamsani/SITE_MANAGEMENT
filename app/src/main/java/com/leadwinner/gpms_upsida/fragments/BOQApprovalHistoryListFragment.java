package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BOQApprovalHistoryListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.NewBOQApprovalHistoryEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by Lopamudra on 30/11/2016.
 */
public class BOQApprovalHistoryListFragment extends ListFragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.general_list, container, false);
        ProgressBar progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        progressBar.setVisibility(View.VISIBLE);
        TextView msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);

        List<NewBOQApprovalHistoryEntity> historyList = (List<NewBOQApprovalHistoryEntity>) getArguments().getSerializable("boq_approval_history");
        if(historyList ==null || historyList.isEmpty()){
            msg_tv.setVisibility(View.VISIBLE);
        }else {
            BOQApprovalHistoryListAdapter adapter = new BOQApprovalHistoryListAdapter(getActivity(), historyList);
            setListAdapter(adapter);
        }

        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));
        progressBar.setVisibility(View.GONE);
        return rootView;
    }
}
