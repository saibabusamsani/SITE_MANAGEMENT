package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ProcurementHistoryListItemAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ToBeCheckedHistoryListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProcurementApprovalHistoryListFragment extends DialogFragment {

    private Context context;
    private ListView listView;
    private HttpHelper netHelper;
    private List<ToBeCheckedHistoryListEntity> toBeCheckedHistoryList = null;
    private ProgressBar progressBar;
    private String winCode, workFlowType;
    private TextView close_tv;
    private String url;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, android.R.style.Theme_Dialog);
    }

    public static ProcurementApprovalHistoryListFragment newInstance() {
        ProcurementApprovalHistoryListFragment frag = new ProcurementApprovalHistoryListFragment();
        Bundle args = new Bundle();
        args.putString("title", "Approval History");
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {


        netHelper = new HttpHelper(context);
        View rootView = inflater.inflate(R.layout.sanction_approval_history_list_view, container, false);
        context = getActivity();
        listView = (ListView) rootView.findViewById(android.R.id.list);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        close_tv = (TextView) rootView.findViewById(R.id.close_tv);
        close_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        winCode = getArguments().getString("winCode");
        workFlowType = getArguments().getString("workFlowType");
        getHistoryList();

        return rootView;
    }

    private void getHistoryList() {

        netHelper = new HttpHelper(context);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getApproverList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getApproverList() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        //  mobileRequestEntity.setWorkFlowType(workFlowType);
        if (workFlowType.contains("FB")) {
            url = "procurement/approval/approval/logs";
        } else if (workFlowType.contains("TES")) {
            url = "procurement/approval/approval/logs";
        } else {
            url = "procurement/approval/nomination/approval/logs";
        }
        apiService.getNominationApprovalHistoryData(url, mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressBar.setVisibility(View.GONE);
                try {


                    if (response.code() == Utils.OK) {
                        if (workFlowType.contains("FB")) {

                           /* JsonObject responseList1 = response.body().getAsJsonObject();

                            ArrayList<ToBeCheckedHistoryListEntity> techList = new Gson().fromJson(responseList1.get("technicalevalutionApprovalLogs"),
                                    new TypeToken<List<ToBeCheckedHistoryListEntity>>() {
                                    }.getType());*/

                            JsonObject responseList = response.body().getAsJsonObject();

                            toBeCheckedHistoryList = new Gson().fromJson(responseList.get("financialBiddingApprovalLogs"),
                                    new TypeToken<List<ToBeCheckedHistoryListEntity>>() {
                                    }.getType());

                           // toBeCheckedHistoryList.addAll(techList);
                        } else if (workFlowType.contains("TES")) {
                            JsonObject responseList = response.body().getAsJsonObject();

                            toBeCheckedHistoryList = new Gson().fromJson(responseList.get("technicalevalutionApprovalLogs"),
                                    new TypeToken<List<ToBeCheckedHistoryListEntity>>() {
                                    }.getType());
                        } else {
                            JsonObject responseList = response.body().getAsJsonObject();

                            toBeCheckedHistoryList = new Gson().fromJson(responseList.get("nominationApprovalLogs"),
                                    new TypeToken<List<ToBeCheckedHistoryListEntity>>() {
                                    }.getType());
                        }

                        //toBeCheckedHistoryList=response.body();
                        if (toBeCheckedHistoryList != null && toBeCheckedHistoryList.size() > 0) {
                            ProcurementHistoryListItemAdapter adapter = new ProcurementHistoryListItemAdapter(getContext(), toBeCheckedHistoryList);
                            listView.setAdapter(adapter);
                        } else {
                            Toast.makeText(context, context.getString(R.string.no_data_found), Toast.LENGTH_LONG).show();
                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string().toString();
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());

            }
        });
    }
}
