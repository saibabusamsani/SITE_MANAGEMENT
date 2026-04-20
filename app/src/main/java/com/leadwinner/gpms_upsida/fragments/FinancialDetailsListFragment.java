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
import com.leadwinner.gpms_upsida.adapters.WardwiseFinancialDetailsAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardwiseFinancialDetailsEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class FinancialDetailsListFragment extends ListFragment implements Toolbar.OnMenuItemClickListener {

    private View rootView;
    private ProgressBar progressBar;
    private List<WardwiseFinancialDetailsEntity> wardwiseFinancialDetails;
    private TextView msg_tv;
    private Context context;
    private String ulbId;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.financial_details, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);

        context = getContext();
        ((MainActivity)context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        getWardwiseFinancialDetails();

        return rootView;
    }

    private void getWardwiseFinancialDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
          getWardwiseFinancialData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
        }
    }

    private void getWardwiseFinancialData() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        progressBar.setVisibility(View.VISIBLE);
        apiService.getFinanceDetails(mobileRequestEntity).enqueue(new Callback<List<WardwiseFinancialDetailsEntity>>() {
            @Override
            public void onResponse(Call<List<WardwiseFinancialDetailsEntity>> call, Response<List<WardwiseFinancialDetailsEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    wardwiseFinancialDetails = response.body();
                    try {
                        if (wardwiseFinancialDetails == null) {
                            msg_tv.setVisibility(View.VISIBLE);
                        } else {
                            try {
                                msg_tv.setVisibility(View.GONE);
                                if (wardwiseFinancialDetails != null
                                        && wardwiseFinancialDetails.size() > 0) {
                                    WardwiseFinancialDetailsAdapter adapter = new WardwiseFinancialDetailsAdapter(context, wardwiseFinancialDetails);
                                    setListAdapter(adapter);
                                    Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                                }}catch (Exception e){
                                Log.e(Utils.EXCEPTION,e.toString());
                            }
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
            public void onFailure(Call<List<WardwiseFinancialDetailsEntity>> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);

            }

        });
    }

    @Override
    public void onStart() {
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

        super.onStart();
    }

    @Override
    public void onStop() {
        super.onStop();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        ((MainActivity) getActivity()).toolbar.getMenu().clear();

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
        if (wardwiseFinancialDetails == null || wardwiseFinancialDetails.size() == 0) {
            Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_LONG).show();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("wardwise_details", (ArrayList) wardwiseFinancialDetails);

        Fragment fragment = new WardwiseFinancialDetailsViewpagerFragment();
        fragment.setArguments(bundle);

        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        transaction.replace(R.id.container, fragment);
        transaction.commit();

    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
   /*     WardwiseFinancialDetailsEntity details = wardwiseFinancialDetails.get(position);

        Bundle bundle = new Bundle();
        bundle.putString("ward_id", details.getWardId());
        bundle.putString("ward_name", details.getWardName());
        bundle.putString("ulb_id",ulbId);
        bundle.putString("path","ward");

        Fragment fragment = new WorkTypewiseFinancialDetailsFragment();
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();*/
    }


}
