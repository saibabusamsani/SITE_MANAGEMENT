package com.leadwinner.gpms_upsida.fragments;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ULBsListAdapter;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Shows list of ULBs.
 */
public class ULBsListFragment extends ListFragment implements Toolbar.OnMenuItemClickListener {
    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        getULBsList();

        Context context = getActivity();

        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        return rootView;
    }

    /**
     * Fetches list of ULBs from database and shows in a listview.
     */
    private void getULBsList() {
        Context context = getActivity(); // Use context from the Activity
        if (context == null) {
            return;
        }
//        ContentResolver resolver = getActivity().getContentResolver();
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null, null, null, null);
        List<ULBEntity> ulbsList = ULBDAO.loadAllULBs(context);
        if (ulbsList == null || ulbsList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        }
        ULBsListAdapter adapter = new ULBsListAdapter(getActivity(), ulbsList);
        setListAdapter(adapter);
        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));
        progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.daily_update_for_admin_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
    }

    @Override
    public void onStop() {
        super.onStop();
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            Fragment fragment = new SummeryListFragment();
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        return false;
    }
}
