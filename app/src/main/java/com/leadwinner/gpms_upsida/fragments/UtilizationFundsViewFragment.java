package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.UtilizationFundsViewAdapter;
import com.leadwinner.gpms_upsida.dao.entity.FundRecievedListItem;

import java.util.List;

public class UtilizationFundsViewFragment extends ListFragment {
    View view;
    Context context;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            context = getActivity();
            view = inflater.inflate(R.layout.general_list, container, false);
            TextView msg_tv = view.findViewById(R.id.msg_tv);
            List<FundRecievedListItem> fundRecievedListItems = (List<FundRecievedListItem>) getArguments().getSerializable("fundRecievedList");
            if (fundRecievedListItems == null || fundRecievedListItems.size() == 0) {
                msg_tv.setVisibility(View.VISIBLE);
                setListAdapter(null);
            } else {
                UtilizationFundsViewAdapter utilizationFundsViewAdapter = new UtilizationFundsViewAdapter(getActivity(), fundRecievedListItems);
                setListAdapter(utilizationFundsViewAdapter);
                msg_tv.setVisibility(View.GONE);
            }
            ((MainActivity) context).setToolbarTitle(context.getResources().getString(R.string.funds_list));
        }
        return view;
    }

}
