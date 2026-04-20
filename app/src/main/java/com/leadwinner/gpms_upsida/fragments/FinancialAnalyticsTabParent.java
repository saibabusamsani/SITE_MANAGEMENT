package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.SPHelper;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class FinancialAnalyticsTabParent extends Fragment {

    private FragmentTabHost mTabHost;


    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        mTabHost.addTab(mTabHost.newTabSpec("Divisionwise").setIndicator(""+ SPHelper.getSP(getActivity(), "wardLableName")+" wise"),
                WardWiseFinancialDetailsFragment.class, getArguments());

        mTabHost.addTab(mTabHost.newTabSpec("Typewise").setIndicator("Worktype Wise"),
                ULBFinancialDetailsFragment.class, getArguments());

        return mTabHost;
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }
}
