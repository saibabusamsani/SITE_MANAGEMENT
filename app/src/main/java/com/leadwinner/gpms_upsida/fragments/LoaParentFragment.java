package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;

public class LoaParentFragment extends Fragment {
    private static FragmentTabHost mTabHost;

    public FragmentTabHost getmTabHost() {
        return mTabHost;
    }

    public void setmTabHost(FragmentTabHost mTabHost) {
        this.mTabHost = mTabHost;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        mTabHost.addTab(mTabHost.newTabSpec("LOA Generate").setIndicator("LOA Generate"),
                LOAGenerateListFragment.class, getArguments());

        mTabHost.addTab(mTabHost.newTabSpec("Verify LOA").setIndicator("Verify LOA"),
                LOAVerifyIssuedListFragment.class, getArguments());
        return mTabHost;
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }


    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public void onStop() {
        super.onStop();
    }

    public static void changeTabTitle(int count){
        final TextView tv = (TextView) mTabHost.getTabWidget().getChildAt(1).findViewById(android.R.id.title);
        tv.setText("Verify LOA ("+count+")");

    }
}
