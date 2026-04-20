package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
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
import com.leadwinner.gpms_upsida.adapters.WorkTypewiseFinancialDetailsAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkFinancialDetails;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Chandana Dara on 1/21/2017.
 */
public class WorkTypewiseFinancialDetailsFragment extends ListFragment implements Toolbar.OnMenuItemClickListener, Callback<ArrayList<WorkFinancialDetails>> {

    private View rootView;
    private ProgressBar progressBar;
    private ArrayList<WorkFinancialDetails> workFinancialDetailsList;
    private TextView msg_tv;
    private Context context;
    private String workTypeId, wardId;
    private String ulb_id;
    private String mainCategoryName,ward_name;
    String path = "";

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.work_wise_financial_details, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView header_tv = (TextView) rootView.findViewById(R.id.header_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);

        context = getContext();
        workTypeId = getArguments().getString("win_code");
        wardId = getArguments().getString("ward_id", wardId);
        mainCategoryName=getArguments().getString("work_type_name");
        ward_name = getArguments().getString("ward_name");
        if(mainCategoryName!= null){
            header_tv.setText(mainCategoryName);
        }else {
            header_tv.setText(ward_name);
        }
        ulb_id = getArguments().getString("ulb_id");
        path = getArguments().getString("path");
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        getWorkTypewiseFinancialDetails();

        return rootView;
    }

    private void getWorkTypewiseFinancialDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getWorkTypeWiseData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getWorkTypeWiseData() {
        APIService apiService = ApiUtils.getAPIService();

        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context,"");
        progressBar.setVisibility(View.VISIBLE);

        if (path.equals("ulb")) {
            mobileRequestEntity.setUlbCode(ulb_id);
            mobileRequestEntity.setMainCategory(mainCategoryName);
            apiService.getAdminWorkTypewiseFinancialDetails(mobileRequestEntity).enqueue(this);
        } else {
            mobileRequestEntity.setUlbCode(ulb_id);
            mobileRequestEntity.setWardName(ward_name);
            apiService.getAdminWardwiseFinancialDetails(mobileRequestEntity).enqueue(this);
        }
    }

    @Override
    public void onResponse(Call<ArrayList<WorkFinancialDetails>> call, Response<ArrayList<WorkFinancialDetails>> response) {
        progressBar.setVisibility(View.GONE);
        workFinancialDetailsList = response.body();
        if (workFinancialDetailsList == null || workFinancialDetailsList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);

            WorkTypewiseFinancialDetailsAdapter adapter = new WorkTypewiseFinancialDetailsAdapter(context, workFinancialDetailsList);
            setListAdapter(adapter);
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

        }
    }

    @Override
    public void onFailure(Call<ArrayList<WorkFinancialDetails>> call, Throwable t) {
       // Log.w("Http", "" + t.toString());
        progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        WorkFinancialDetails details = workFinancialDetailsList.get(position);

        Bundle bundle = new Bundle();
        bundle.putString("win_code", details.getWinCode());
        bundle.putString("work_name", details.getWorkName());

        Fragment fragment = new FragmentAnalyticsTabParent();
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }

    @Override
    public void onStart() {
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.financial_details_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId()) {

            case R.id.graph:
                graphClick();
                break;
        }
        return false;
    }

    private void graphClick() {
        if (workFinancialDetailsList == null || workFinancialDetailsList.size() == 0) {
            Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_LONG).show();
            return;
        }

        Bundle bundle = new Bundle();
        bundle.putSerializable("work_details", workFinancialDetailsList);

        Fragment fragment = new WorkTypewiseFinancialDetailsViewPagerFragment();
        fragment.setArguments(bundle);

        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        transaction.replace(R.id.container, fragment);
        transaction.commit();

    }
}
