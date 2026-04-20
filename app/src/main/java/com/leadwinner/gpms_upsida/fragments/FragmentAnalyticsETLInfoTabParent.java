package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;

import java.util.Objects;

public class FragmentAnalyticsETLInfoTabParent extends Fragment {

    private FragmentTabHost fragmentTabHost;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        fragmentTabHost = new FragmentTabHost(Objects.requireNonNull(getActivity()));
        fragmentTabHost.setup(getActivity(),getChildFragmentManager(), R.id.realtabcontent);
        fragmentTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);
        fragmentTabHost.addTab(fragmentTabHost.newTabSpec("ETL Migration Work").setIndicator("ETL Migration Work"),
                ETLInfoListFragment.class, getArguments());
        fragmentTabHost.addTab(fragmentTabHost.newTabSpec("ETL Work Report").setIndicator("ETL Work Report"),
                ETLWorkReportFragment.class, getArguments());
        return fragmentTabHost;

    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        fragmentTabHost = null;
    }
}
