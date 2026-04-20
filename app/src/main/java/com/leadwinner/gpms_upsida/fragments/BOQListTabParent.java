package com.leadwinner.gpms_upsida.fragments;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;

import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Objects;

/**
 * Created by Lopamudra on 24/01/`.
 */
public class BOQListTabParent extends Fragment  {
    private FragmentTabHost mTabHost;


    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        mTabHost.addTab(mTabHost.newTabSpec("Approved").setIndicator("Measurement Book"),
                BOQListFragment.class, getArguments());

     /*   if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(getActivity())) &&
                Utils.isApprovalFlowEnabled(getActivity(), Utils.ApprovalStages.NEW_BOQ.name())) {

            mTabHost.addTab(mTabHost.newTabSpec("UnApproved").setIndicator("UnApproved"),
                    NewBOQListFragment.class, getArguments());
        }*/
        assert getArguments() != null;
        return mTabHost;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();

    }

}
