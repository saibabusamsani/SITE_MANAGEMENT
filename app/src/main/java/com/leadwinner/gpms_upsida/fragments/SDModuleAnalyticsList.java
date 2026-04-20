package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SDAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SDEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SDModuleAnalyticsList extends Fragment implements View.OnClickListener, ETLInfoFilterDialogueFragment.ULBSelected {
    private Context context;
    private List<SDEntity> sdEntities;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView msgTv;
    private FloatingActionButton filterFab;
    private SDAdapter sdAdapter;
    private String ulbcode;
    private LinearLayout listParent;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.sd_analytics_list, null);
        recyclerView = rootView.findViewById(R.id.recyclerView);
        progressBar = rootView.findViewById(R.id.progress_bar);
        msgTv = rootView.findViewById(R.id.msg_tv);
        filterFab = rootView.findViewById(R.id.filter_fab);
        listParent = rootView.findViewById(R.id.listParent);
        context = getContext();
        sdEntities = new ArrayList<>();
        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            filterFab.show();
        } else filterFab.hide();
        filterFab.setOnClickListener(this);
        getData();
        return rootView;
    }

    @SuppressLint("RestrictedApi")
    private void getData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
            if (!loginResponseEntity.isSuperAdmin()) {
                getSDModuleData(loginResponseEntity.getUlbCode());
            } else {
                getSDModuleData("");
            }
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    public void getSDModuleData(String ulbCode) {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setUlbCode(ulbCode);
        apiService.getSDModuleListData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @SuppressLint("RestrictedApi")
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressBar.setVisibility(View.VISIBLE);
                if (response.isSuccessful()) {
                    sdEntities.clear();
                    progressBar.setVisibility(View.GONE);
                    JsonObject object = Objects.requireNonNull(response.body()).getAsJsonObject();
                    sdEntities = new Gson().fromJson(object.get("response").getAsJsonObject().get("results").getAsJsonArray(), new TypeToken<List<SDEntity>>() {
                    }.getType());
                }
                if (sdEntities != null && !sdEntities.isEmpty()) {
                    recyclerView.setVisibility(View.VISIBLE);
                    listParent.setVisibility(View.VISIBLE);
                    msgTv.setVisibility(View.GONE);
                    populateData();
                } else {
                    recyclerView.setVisibility(View.GONE);
                    listParent.setVisibility(View.GONE);
                    msgTv.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(getActivity(),
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void populateData() {
        sdAdapter = new SDAdapter(context, sdEntities);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(sdAdapter);
    }

    @Override
    public void onClick(View view) {
        filterFab.setOnClickListener(view1 -> {
            ETLInfoFilterDialogueFragment dialog = ETLInfoFilterDialogueFragment.newInstance(
                    getString(R.string.confirmation_message), SDModuleAnalyticsList.this);
            dialog.show(getFragmentManager(), "dialog");
        });

    }

    @Override
    public void selectedName(String ulbCode) {
        getSDModuleData(ulbCode);
        ulbcode = ulbCode;

    }
}
