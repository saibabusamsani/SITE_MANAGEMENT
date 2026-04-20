package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DeliveryListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSDeliveryEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 8/30/2016.
 */
public class FragmementSMSFunctionary extends ListFragment {
    private Context context;
    private ProgressDialog progressDialog;
    private HttpHelper netHelper;
    private String messageId;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sms_functionary, null);
        View headerView = inflater.inflate(R.layout.fragment_sms, null);
        ListView listView = (ListView) view.findViewById(android.R.id.list);
        listView.addHeaderView(headerView);
        context = getActivity();
        netHelper = new HttpHelper(context);
        messageId = getArguments().getString("messageId");


        getFunctionaryList();
        return view;
    }

    private void getFunctionaryList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getFunctionaryListData();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getFunctionaryListData() {

        APIService apiService = ApiUtils.getAPIService();
        progressDialog = ProgressDialog.show(context, "", getString(R.string.loading));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, messageId);
        apiService.getSMSFunctionaryList(mobileRequestEntity).enqueue(new Callback<List<SMSDeliveryEntity>>() {
            @Override
            public void onResponse(Call<List<SMSDeliveryEntity>> call, Response<List<SMSDeliveryEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    List<SMSDeliveryEntity> smsDeliveryEntities = response.body();
                    if (smsDeliveryEntities != null && !smsDeliveryEntities.isEmpty()) {
                        setListAdapter(new DeliveryListAdapter(getContext(), smsDeliveryEntities));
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
            public void onFailure(Call<List<SMSDeliveryEntity>> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();

            }

        });
    }

    private class GetFunctionaryTask extends AsyncTask<Void, Void, Void> {
        private List<SMSDeliveryEntity> smsDeliveryEntities;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.loading));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                smsDeliveryEntities = netHelper.getSmsFunctionaryList(messageId);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressDialog.dismiss();
            if (smsDeliveryEntities != null && !smsDeliveryEntities.isEmpty()) {
                setListAdapter(new DeliveryListAdapter(getContext(), smsDeliveryEntities));
            }
        }
    }
}
