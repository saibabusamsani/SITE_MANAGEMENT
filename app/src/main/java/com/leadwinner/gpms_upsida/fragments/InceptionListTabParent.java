package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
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
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.models.AnalitcsUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Objects;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class InceptionListTabParent extends Fragment implements Toolbar.OnMenuItemClickListener {
    private FragmentTabHost mTabHost;
    private String winCode;
    private boolean isActiveWork;
    private Context context;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        context=getActivity();
        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        mTabHost.addTab(mTabHost.newTabSpec("Inceptions").setIndicator("Inceptions"),
                InceptionListFragment.class, getArguments());

        mTabHost.addTab(mTabHost.newTabSpec("Inceptions Drafts").setIndicator("Inceptions Drafts"),
                    DraftInceptionListFragment.class, getArguments());
        return mTabHost;
    }


    @Override
    public void onStart() {
        super.onStart();


    }

    @Override
    public void onResume() {
        super.onResume();

        try{
            ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.create_new_inception);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        Menu menu=((MainActivity) getActivity()).toolbar.getMenu();
        MenuItem inceptio_create = menu.findItem(R.id.create);
        MenuItem Ivanalytics = menu.findItem(R.id.Ivanalytics);


        try {
            boolean ii= Utils.getPermission2(context, Utils.PERMISSION_INCEPTION_CREATE);
            Log.e("getPermission12",ii+"");
            if (ii)
            {
                inceptio_create.setVisible(true);
            }else
            {
                inceptio_create.setVisible(false);

            }
            if (Utils.isApprovalFlowEnabled(context,Utils.getApprovalFlowConstant(Utils.WORK_STAGES.INCEPTIONS.name()))){
                Ivanalytics.setVisible(true);
            }else {
                Ivanalytics.setVisible(false);
            }
        }catch ( Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        }catch (Exception e){
        }
    }

    @Override
    public void onStop() {

        super.onStop();
    }

    public void onBack() {
        ((MainActivity) getActivity()).onBack();
    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId()){
        case R.id.Ivanalytics:{
            AnalitcsUtils.getAnalitcsByModule(context,Utils.WORK_STAGES.INCEPTIONS.name());
            break;
        }
        case R.id.create:{
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        Fragment fragment = new WorkInceptionFragment();
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        transaction.replace(R.id.container, fragment);
        transaction.commit();
        break;
    }


    }
    return false;
}
}
