package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;

/**
 * Created by srinivasv on 4/10/2016.
 */
public class FragmentAnalyticsTabParent extends Fragment {
    private FragmentTabHost mTabHost;

    //Mandatory Constructor
    public FragmentAnalyticsTabParent() {
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        //   View rootView = inflater.inflate(R.layout.tabs_layout,container, false);
        mTabHost = new FragmentTabHost(getActivity());

        //   mTabHost = (FragmentTabHost)rootView.findViewById(android.R.id.tabhost);
        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);
        mTabHost.addTab(mTabHost.newTabSpec("Analytics").setIndicator("Analytics"),
                WorkAnalyticsFragment.class, getArguments());
        mTabHost.addTab(mTabHost.newTabSpec("Alerts").setIndicator("Alerts & Messages"),
                AlertsFragment.class, getArguments());
        return mTabHost;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }
}
