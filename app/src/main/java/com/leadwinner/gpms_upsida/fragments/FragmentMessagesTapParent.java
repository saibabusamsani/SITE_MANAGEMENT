package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;

/**
 * Created by Srinivasv on 8/26/2016.
 */
public class FragmentMessagesTapParent extends Fragment {
    private FragmentTabHost mTabHost;


    // Mandatory Constructor
    public FragmentMessagesTapParent() {
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        Bundle inbox = new Bundle();
        inbox.putString("type", "inbox");
        if (getArguments() != null) {
            inbox.putString("win_code", getArguments().getString("win_code"));
        }
        mTabHost.addTab(mTabHost.newTabSpec("Inbox").setIndicator("Inbox"),
                FragmentMessages.class, inbox);

        Bundle sent = new Bundle();
        sent.putString("type", "sent");
        if (getArguments() != null) {
            sent.putString("win_code", getArguments().getString("win_code"));
        }
        mTabHost.addTab(mTabHost.newTabSpec("Sent").setIndicator("Sent"),
                FragmentMessages.class, sent);

        Context context = getActivity();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.messages));

        return mTabHost;
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }

}
