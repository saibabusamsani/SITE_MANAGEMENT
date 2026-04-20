package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;

/**
 * Created by Lopamudra on 5/06/2018.
 */

public class ULBAnalyticsTabParent extends Fragment {

    private FragmentTabHost mTabHost;


    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        mTabHost.addTab(mTabHost.newTabSpec("Divisionwise").setIndicator("Tracker"),
                ULBAnalyticsFragment.class, getArguments());

        mTabHost.addTab(mTabHost.newTabSpec("Typewise").setIndicator("Observation"),
                ULBObersrvationFragment.class, getArguments());

        return mTabHost;
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }
}