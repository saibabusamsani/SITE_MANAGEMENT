package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.PreviousContractorsListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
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
 * Created by Lopamudra on 28/03/2018.
 */

public class PreviousContractorRecordsTab extends ListFragment {
    private View rootView;
    private Context context;
    private TextView workName_tv, msg_tv, winCode_tv;
    private List<String> list;
    PreviousContractorsListAdapter adapter;
    private ProgressDialog dialog;
    private EditText search_et;

    @Override
    public View onCreateView(LayoutInflater inflater1, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater1.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);


        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.eoat));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
          //  getContractorsList();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }

        list = new ArrayList<>();
        list.add("aaaaa");
        list.add("bbbbbb");
        list.add("cccccc");
        list.add("dddddddd");
        adapter = new PreviousContractorsListAdapter(getActivity(), list);
        setListAdapter(adapter);
        search_et.setVisibility(View.GONE);
        winCode_tv.setVisibility(View.GONE);
        workName_tv.setVisibility(View.GONE);
        return rootView;


    }

/*    private void getContractorsList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, getArguments().getString("win_code"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getEOATListData(mobileRequestEntity).enqueue(new Callback<List<EoatEntity>>() {
            @Override
            public void onResponse(Call<List<EoatEntity>> call, Response<List<EoatEntity>> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                  *//*  list = response.body();
                    if (list != null && !list.isEmpty()) {
                        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                        adapter = new EOATListAdapter(getActivity(), list, msg_tv,
                                bundle.getDouble("estimateAmount"),bundle.getString("win_code"),
                                bundle.getString("work_name"),loginDetails.getEmployeeDesignationId());
                        setListAdapter(adapter);
                        //search_et.setVisibility(View.VISIBLE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }*//*
                } else {
                    msg_tv.setVisibility(View.VISIBLE);
                    msg_tv.setText(getString(R.string.no_data_found));
                }

            }

            @Override
            public void onFailure(Call<List<EoatEntity>> call, Throwable t) {
                t.printStackTrace();
                msg_tv.setVisibility(View.VISIBLE);
                msg_tv.setText(getString(R.string.no_data_found));
                dialog.dismiss();
            }
        });
    }*/
}
