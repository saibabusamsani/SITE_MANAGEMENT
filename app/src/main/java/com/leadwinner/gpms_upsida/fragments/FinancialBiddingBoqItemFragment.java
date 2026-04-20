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
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.FBBoqItemAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FinancialBiddingBoqItemFragment extends ListFragment {

    private View rootView;
    private TextView workName_tv, msg_tv, winCode_tv, ecv_value_tv, total_tcv_tv;
    private EditText search_et;
    private List<BOQEntity> boqList;
    private Context context;
    public FBBoqItemAdapter adapter;
    private ProgressDialog dialog;

    ListView list;
    private String contractorSelectionId;
    private double estimatedContractValue;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.context = getContext();
        rootView = inflater.inflate(R.layout.fb_boq_list, container, false);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        ecv_value_tv = (TextView) rootView.findViewById(R.id.ecv_value_tv);
        total_tcv_tv = (TextView) rootView.findViewById(R.id.total_tcv_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        list = (ListView) rootView.findViewById(android.R.id.list);
        search_et.setVisibility(View.GONE);
        contractorSelectionId = getArguments().getString("contractorSelectionId");
        estimatedContractValue= Double.parseDouble(getArguments().getString("estimatedContractValue"));
         winCode_tv.setText(SPHelper.getSP(context,"winCodeFB"));
         workName_tv.setText(SPHelper.getSP(context,"worknameFB"));
         ecv_value_tv.setText(""+Utils.getAmount(estimatedContractValue));
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        boqList = new ArrayList<>();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getBoqListData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }

        return rootView;
    }

    private void getBoqListData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), contractorSelectionId);
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getFBBOQItemsData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    JsonArray responseList = response.body().getAsJsonArray();

                    boqList = new Gson().fromJson(responseList, new TypeToken<List<BOQEntity>>() {
                    }.getType());

                    if (boqList != null && !boqList.isEmpty()) {

                        adapter = new FBBoqItemAdapter(context, boqList);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));
                        double totalTCV = 0;
                        for(int i=0;i<boqList.size();i++){
                            totalTCV = totalTCV+boqList.get(i).getQoutedAmount();
                        }
                        total_tcv_tv.setText(""+Utils.getAmount(totalTCV));

                        search_et.setVisibility(View.GONE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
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
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                dialog.dismiss();
            }
        });
    }
}
