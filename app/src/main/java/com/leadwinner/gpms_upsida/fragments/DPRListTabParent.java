package com.leadwinner.gpms_upsida.fragments;


import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTabHost;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.Utils;


/**
 * Created by Srinivasv on 8/31/2017.
 */
public class DPRListTabParent extends Fragment implements Toolbar.OnMenuItemClickListener {

    private FragmentTabHost mTabHost;
    String work_name, win_code;
    boolean is_active_work;
    private Context context;


    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        context=getActivity();
        mTabHost = new FragmentTabHost(requireActivity());
        mTabHost.setup(requireActivity(), getChildFragmentManager(), R.id.realtabcontent);
        Bundle dprAllBoqsListBundle = new Bundle();
        Bundle dprApproveBoqListBundle = new Bundle();
        if (getArguments() != null) {
            work_name = getArguments().getString("work_name", null);
            win_code = getArguments().getString("win_code", null);
            is_active_work = getArguments().getBoolean("is_active_work");
        } else {
            win_code = ((ConsolidationTabParent) requireParentFragment()).getWorkName();
            win_code = ((ConsolidationTabParent) requireParentFragment()).getWinCode();
            is_active_work = false;
        }
        dprAllBoqsListBundle.putString("dpr_boq_status_list", "dprAllBoqList");
        dprAllBoqsListBundle.putString("work_name", work_name);
        dprAllBoqsListBundle.putString("win_code", win_code);
        dprAllBoqsListBundle.putBoolean("is_active_work", is_active_work);

        dprApproveBoqListBundle.putString("dpr_boq_status_list", "dprApproveBoqList");
        dprApproveBoqListBundle.putString("work_name", work_name);
        dprApproveBoqListBundle.putString("win_code", win_code);
        dprApproveBoqListBundle.putBoolean("is_active_work", is_active_work);


        mTabHost.addTab(mTabHost.newTabSpec("All").setIndicator("All"),
                DPRListFragment.class, dprAllBoqsListBundle);

        mTabHost.addTab(mTabHost.newTabSpec("Completed BOQ's").setIndicator("Completed BOQ's"),
                DPRListFragment.class, dprApproveBoqListBundle);

        return mTabHost;
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
            Fragment fragment = new DPRFormFragment();
            FragmentManager manager = requireActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(getArguments());
            transaction.replace(R.id.container, fragment);
            transaction.commit();
             return false;
    }

    @Override
    public void onStart() {
        super.onStart();
            ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.create_dpr);
            ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
        Menu menu=((MainActivity) requireActivity()).toolbar.getMenu();
        MenuItem dpr_create = menu.findItem(R.id.create);


        try {
            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_DPR_CREATE);
            dpr_create.setVisible(ii);
        }catch ( Exception e)
        {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }
}
