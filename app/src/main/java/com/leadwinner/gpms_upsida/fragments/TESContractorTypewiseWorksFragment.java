package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.TESTypewiseWorksAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TypewiseWorkDetails;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TESContractorTypewiseWorksFragment extends ListFragment {

    private View rootView;
    private TextView msg_tv;
    private ProgressBar progressBar;
    private List<TypewiseWorkDetails> typewiseWorksList;
    private int chartType,subType;
    private String contractorCode;
    private Context context;
    private String ulb_id,typeName;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.type_wise_works_frag, null);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView title_tv = (TextView) rootView.findViewById(R.id.header_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        chartType = getArguments().getInt("chart_type");
        contractorCode= getArguments().getString("contractorCode");
        typeName =getArguments().getString("type_name");
        try {
            subType =getArguments().getInt("subType");
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        context = getContext();
        //((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        title_tv.setText(getArguments().getString("type_name"));

        getTypewiseWorksList();
        return rootView;
    }

    private void getTypewiseWorksList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getTypeWiseWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getTypeWiseWorkListData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(),typeName);
        mobileRequestEntity.setType(chartType);
        mobileRequestEntity.setSubType(subType);
        mobileRequestEntity.setContractorCode(contractorCode);
        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);
        apiService.getContractorAnalyticsWorkList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {

                    JsonArray result = response.body().getAsJsonArray();

                    typewiseWorksList = new Gson().fromJson(result, new TypeToken<List<TypewiseWorkDetails>>() {
                    }.getType());

                    if (typewiseWorksList == null || typewiseWorksList.size() == 0) {
                        msg_tv.setVisibility(View.VISIBLE);
                    } else {
                        msg_tv.setVisibility(View.GONE);
                        TESTypewiseWorksAdapter adapter = new TESTypewiseWorksAdapter(context, typewiseWorksList);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(getContext(), progressBar, t.toString());
            }
        });
    }

}
