package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.UtilizationBillListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationBillListEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UtilizationBillListFragment extends ListFragment {
    View view;
    Context context;
    String winCode;
    TextView msg_tv;
    private List<UtilizationBillListEntity> utilizationBillListEntities;
    private ProgressDialog dialog;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            context = getActivity();
            view = inflater.inflate(R.layout.general_list, container, false);
            msg_tv = view.findViewById(R.id.msg_tv);
            if (getArguments() != null) {
                winCode = getArguments().getString("winCode");
            }
            getData();
        }

        return view;
    }

    @Override
    public void onStart() {
        ((MainActivity) context).setToolbarTitle("Bills List");
        super.onStart();
    }

    private void getData() {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getUtilizationBillsDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        utilizationBillListEntities = new Gson().fromJson(response.body().getAsJsonArray(), new TypeToken<List<UtilizationBillListEntity>>() {
                        }.getType());
                        if (utilizationBillListEntities == null || utilizationBillListEntities.size() == 0) {
                            msg_tv.setVisibility(View.VISIBLE);
                            setListAdapter(null);
                        } else {
                            msg_tv.setVisibility(View.GONE);
                            UtilizationBillListAdapter utilizationBillListAdapter = new UtilizationBillListAdapter(context, utilizationBillListEntities);
                            setListAdapter(utilizationBillListAdapter);
                        }
                        dialog.dismiss();
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            if (response.errorBody() != null) {
                                msg = response.errorBody().string();
                            }
                        } catch (Exception e) {
                            dialog.dismiss();
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    } else {
                        dialog.dismiss();
                        Toast.makeText(context,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                dialog.dismiss();
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }
}
