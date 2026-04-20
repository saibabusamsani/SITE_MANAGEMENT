package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

public class FinanceBidderFragment extends Fragment {

    private View rootView;
    private Context context;
    String winCode;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.procurement_technical_evaluation, null);

        initializeData();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getProcurmentDetailsForView();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        return rootView;
    }



    private void initializeData() {


    }

    private void getProcurmentDetailsForView() {

        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        /*apiService.getProcurementTechEvaluation(mobileRequestEntity).enqueue(new Callback<ProcurementEntity>() {
            @Override
            public void onResponse(Call<ProcurementEntity> call, PreliminaryDeatilsEntity<ProcurementEntity> response) {

                if (response.code() == Utils.OK) {
                   *//* procurementEntity = response.body();
                    if (procurementEntity != null) {
                        populateData();
                    }*//*
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
            }

            @Override
            public void onFailure(Call<ProcurementEntity> call, Throwable t) {
                //Utils.failureCase(context, progressBar, t.toString());
            }
        });*/
    }


}
