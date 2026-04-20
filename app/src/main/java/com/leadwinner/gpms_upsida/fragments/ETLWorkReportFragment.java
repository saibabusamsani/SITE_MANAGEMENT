package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ETLDataCountListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ActiveCountsItem;
import com.leadwinner.gpms_upsida.dao.entity.ETLDataCount;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.NonScrollListView;
import com.leadwinner.gpms_upsida.utils.Utils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ETLWorkReportFragment extends Fragment {

    private Context context;
    private ProgressDialog dialog;
    private String winCode;
    private NonScrollListView etlDataList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.etl_work_report,container,false);
        context=getActivity();
        etlDataList=rootView.findViewById(R.id.etlDataList);
       // winCode=getArguments().getString("winCode");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)){
            getETLData();
        }else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }

        return rootView;
    }
    private void getETLData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        APIService apiService = ApiUtils.getAPIService();
//        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getETLDAta(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                if (response.code() == Utils.OK) {
//                    dialog.dismiss();
//                    JsonObject object = response.body().getAsJsonObject();
                    ETLDataCount etlDataCountListEntity = new Gson().fromJson(response.body().getAsJsonObject(),new TypeToken<ETLDataCount>(){}.getType());
                    etlDataCountListEntity.getActiveCounts().add(new ActiveCountsItem());
                    ETLDataCountListAdapter etlDataCountListAdapter=new ETLDataCountListAdapter(context,etlDataCountListEntity);
                    etlDataList.setAdapter(etlDataCountListAdapter);
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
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
//                Utils.failureCase(context, dialog, t.toString());
            }

        });

    }

}
