package com.leadwinner.gpms_upsida.fragments;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ULBFinancialDetailsPagerAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Chandana Dara on 1/23/2017.
 */
public class ULBFinancialDetailsViewpagerFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.ulb_financial_details_viewpager, container, false);
        ViewPager vpPager = (ViewPager) rootView.findViewById(R.id.vpPager);

        List<Bundle> bundleList = new ArrayList<>();

        Bundle estimatedAmount = new Bundle();
        estimatedAmount.putSerializable("work_type_wise_details", getArguments().getSerializable("work_type_wise_details"));
        estimatedAmount.putString("type", "estimated_amount");
        bundleList.add(estimatedAmount);

        Bundle paidAmount = new Bundle();
        paidAmount.putSerializable("work_type_wise_details", getArguments().getSerializable("work_type_wise_details"));
        paidAmount.putString("type", "paid_amount");
        bundleList.add(paidAmount);

        Bundle balanceAmount = new Bundle();
        balanceAmount.putSerializable("work_type_wise_details", getArguments().getSerializable("work_type_wise_details"));
        balanceAmount.putString("type", "balance_amount");
        bundleList.add(balanceAmount);

        ULBFinancialDetailsPagerAdapter adapterViewPager = new ULBFinancialDetailsPagerAdapter(getActivity().getSupportFragmentManager(), bundleList);
        vpPager.setAdapter(adapterViewPager);

        return rootView;
    }

    @Override
    public void onStart() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        super.onStart();
    }

    @Override
    public void onStop() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onStop();
    }
}
