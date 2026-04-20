package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorkStatusListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkStatusListEntity;
import com.leadwinner.gpms_upsida.models.EnumUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WorkStatusListFragment extends Fragment {
    private View view;
    private Context context;
    private String status;
    private List<WorkStatusListEntity> workStatusListEntities;
    private WorkStatusListAdapter workStatusListAdapter;
    ListView work_status_details_lv;
    LinearLayout fileNumberLl;
    private TextView  fileNumber_tv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.fragment_work_status, container, false);
            work_status_details_lv = view.findViewById(R.id.work_status_details_lv);
            fileNumberLl = view.findViewById(R.id.fileNumberLl);
            fileNumber_tv = view.findViewById(R.id.fileNumber_tv);
            context = getContext();
            if (getArguments() != null) {
                status = getArguments().getString("status");
                if (status != null) {
                    switch (status) {
                        case "INITIALIZED":
                            ((MainActivity) context).setToolbarTitle(EnumUtils.WorkOrderStatus.INITIALIZED.toString() + " Projects List");
                            break;
                        case "TO_BE_STARTED":
                            ((MainActivity) context).setToolbarTitle(EnumUtils.WorkOrderStatus.TO_BE_STARTED.toString() + " Projects List");
                            break;
                        case "IN_PROGRESS":
                            ((MainActivity) context).setToolbarTitle(EnumUtils.WorkOrderStatus.IN_PROGRESS.toString() + " Projects List");
                            break;
                        case "COMPLETED":
                            ((MainActivity) context).setToolbarTitle(EnumUtils.WorkOrderStatus.COMPLETED.toString() + " Projects List");
                            break;
                    }
                }
            }
            workStatusListEntities = new ArrayList<>();
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getStatusWorkListData();
            } else {
                Toast.makeText(getActivity(),
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
            if (Utils.isEnabled(context, Utils.MODULES.FN)) {
                fileNumber_tv.setVisibility(View.VISIBLE);

            }else {
                fileNumber_tv.setVisibility(View.GONE);

            }

//            Utils.addFileNumberUI(context, "", "File Number", (ViewGroup) fileNumberLl, 13, true, false, 2, null, R.color.background);

        }
        return view;
    }

    private void getStatusWorkListData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, status);
        APIService apiService = ApiUtils.getAPIService();
        mobileRequestEntity.setType(3);
        apiService.getWorkStatusListData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    JsonObject jsonObject;
                    if (response.body() != null) {
                        jsonObject = response.body().getAsJsonObject();
                        List<WorkStatusListEntity> statusListEntities = new Gson().fromJson(jsonObject.get("results").getAsJsonArray(), new TypeToken<List<WorkStatusListEntity>>() {
                        }.getType());
                        if (statusListEntities != null) {
                            workStatusListEntities.addAll(statusListEntities);
                            workStatusListAdapter = new WorkStatusListAdapter(context, workStatusListEntities);
                            work_status_details_lv.setAdapter(workStatusListAdapter);
                        }
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().toString();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
            }
        });
    }
}
