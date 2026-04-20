package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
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
import com.leadwinner.gpms_upsida.adapters.ULBFinancialDetailsAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBFinancialDetails;
import com.leadwinner.gpms_upsida.dao.entity.WorkTypewiseFinancialDetails;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Chandana Dara. on 1/20/2017.
 */
public class ULBFinancialDetailsFragment extends ListFragment implements Toolbar.OnMenuItemClickListener {

    private View rootView;
    private ProgressBar progressBar;
    private ULBFinancialDetails ulbFinancialDetails;
    private TextView msg_tv, details_tv;
    private Context context;
    private String ulbCode;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.financial_details, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        details_tv = (TextView) rootView.findViewById(R.id.details_tv);
        details_tv.setVisibility(View.VISIBLE);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);

        context = getContext();
        ulbCode = getArguments().getString("ulb_id");
        ((MainActivity)context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        getULBFinancialDetails();

        return rootView;
    }

    private void getULBFinancialDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getULBFinanceData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
        }
    }

    private void getULBFinanceData() {
        APIService apiService = ApiUtils.getAPIService();

        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
        progressBar.setVisibility(View.VISIBLE);
        apiService.getAdminULBFinanceData(mobileRequestEntity).enqueue(new Callback<ULBFinancialDetails>() {
            @Override
            public void onResponse(Call<ULBFinancialDetails> call, Response<ULBFinancialDetails> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    ulbFinancialDetails = response.body();
                    try {
                        if (ulbFinancialDetails == null) {
                            msg_tv.setVisibility(View.VISIBLE);
                        } else {
                            msg_tv.setVisibility(View.GONE);
                            details_tv.setVisibility(View.GONE);
                            details_tv.setText(ulbFinancialDetails.getCircle() + " ");
                            if (ulbFinancialDetails.getWorkTypewiseFinancialDetails() != null
                                    && ulbFinancialDetails.getWorkTypewiseFinancialDetails().size() > 0) {
                                ULBFinancialDetailsAdapter adapter = new ULBFinancialDetailsAdapter(context, ulbFinancialDetails.getWorkTypewiseFinancialDetails());
                                setListAdapter(adapter);
                            }

                            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ULBFinancialDetails> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);

            }

        });
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        WorkTypewiseFinancialDetails details = ulbFinancialDetails.getWorkTypewiseFinancialDetails().get(position);

        Bundle bundle = new Bundle();
        bundle.putString("win_code", details.getWinCode());
        bundle.putString("work_type_name", details.getWorkTypeName());
        bundle.putString("ulb_id",ulbCode);
        bundle.putString("path","ulb");

        Fragment fragment = new WorkTypewiseFinancialDetailsFragment();
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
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
        if (ulbFinancialDetails == null || ulbFinancialDetails.getWorkTypewiseFinancialDetails() == null || ulbFinancialDetails.getWorkTypewiseFinancialDetails().size() == 0) {
            Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_LONG).show();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("work_type_wise_details", (ArrayList) ulbFinancialDetails.getWorkTypewiseFinancialDetails());

        Fragment fragment = new ULBFinancialDetailsViewpagerFragment();
        fragment.setArguments(bundle);

        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        transaction.replace(R.id.container, fragment);
        transaction.commit();

    }
}
