package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.PredictedListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveEntity;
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
 * Created by Lopamudra on 18/04/2018.
 */

public class SuperAdminTabThree extends Fragment implements
        MainCategoryFilterDailog.MainCategorySelected, View.OnClickListener {
    View view;
    Context context;
    List<SAPredictiveEntity> responseEntity;
    ListView predictive_details_lv;
    PredictedListAdapter adapter;
    boolean Loaded = false;
    private ProgressDialog dialog;
    private String wardName, mainCategory = "", localityName, localityCode;
    private Bundle bundle;
    private FloatingActionButton filter_fab;
    private boolean fromTab = true;
    private TextView fileNumber_tv;


    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.sa_predictable_tab_fragment, container, false);
            context = getActivity();
            fileNumber_tv = view.findViewById(R.id.fileNumber_tv);
            bundle = getArguments();
            if (bundle != null) {
                wardName = bundle.getString("wardName");
                mainCategory = bundle.getString("mainCategory");
                localityName = bundle.getString("localityName");
                localityCode = bundle.getString("localityCode");

                fromTab = false;
            }
            init();
            responseEntity = new ArrayList<SAPredictiveEntity>();
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getdata(mainCategory);
            } else {
                Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
            }
        }
        if (Utils.isEnabled(context, Utils.MODULES.FN)) {
            fileNumber_tv.setVisibility(View.VISIBLE);
        } else {
            fileNumber_tv.setVisibility(View.GONE);
        }

        Utils.changeLableName(context, (ViewGroup) view);

        return view;
    }

    private void getdata(String mainCategory) {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
        if (mainCategory != null) {
            if (mainCategory.equals("All") || mainCategory.isEmpty()) {
                mobileRequestEntity.setMainCategory("");
            } else {
                mobileRequestEntity.setMainCategory(mainCategory);
            }
        } else {
            mobileRequestEntity.setMainCategory("");
        }
        if (bundle != null) {
            mobileRequestEntity.setWardName(wardName);
            mobileRequestEntity.setLocalityName(localityName);
            mobileRequestEntity.setMainCategory(mainCategory);
            mobileRequestEntity.setLocalityCode(localityCode);
        }
        apiService.getSuperAdminPredictiveData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("predictiveanalytics", "" + response.body());
                if (response.isSuccessful()) {
                    responseEntity.clear();
                    responseEntity = new Gson().fromJson(response.body().getAsJsonObject().get("predictiveAnalyticList").getAsJsonArray(), new TypeToken<List<SAPredictiveEntity>>() {
                    }.getType());

                    if (responseEntity != null) {
                        populateData();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void populateData() {
        adapter = new PredictedListAdapter(context, responseEntity);
        predictive_details_lv.setAdapter(adapter);
        if (fromTab) {
            filter_fab.show();
        } else {
            filter_fab.hide();
        }
    }

    private void init() {

        predictive_details_lv = view.findViewById(R.id.predictive_details_lv);
        filter_fab = view.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);

    }

    @Override
    public void selectedName(String mainCategory) {
        getdata(mainCategory);
    }

    @Override
    public void onClick(View v) {

        MainCategoryFilterDailog dialog = MainCategoryFilterDailog.newInstance(getString(R.string.confirmation_message),
                SuperAdminTabThree.this);
        dialog.show(getFragmentManager(), "dialog");


    }

    @Override
    public void onStart() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR);
        super.onStart();
    }

    @Override
    public void onStop() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onStop();
    }

}
