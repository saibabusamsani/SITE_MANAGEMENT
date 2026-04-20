package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.FinancialBidContratorAdapter;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FinancialBiddingViewAllTabFragment extends Fragment implements View.OnClickListener{


    private Context context;
    View view;
    private ProgressDialog progressDialog;
    APIService apiService;
    private TextView work_name_tv, wincode_tv, tender_number_tv, tender_date_tv, estimated_cost_tv, ecv_value_tv, half_ecv_tv;

    private TextView contractor_tv, approval_logs_tv, documents_tv, other_tv;
    JsonArray contractorData;
    String winCode = "WIN/270/2018-19", workName = "aaa";

    private int typeOfCover = 0;
    private boolean isTechnicalEvalutionStageCompleted = false;
    private boolean isSentForFinancialBidApproval = false;
    private boolean hasContractors = false;
    private boolean isRecalledForTender = false;
    private boolean isSentForTechnicalEvalutionApproval = false;
    private boolean isReverted = false;
    private boolean isFinancialBidStageCompleted = false;
    private boolean isProcurementCreated = false;
    private int typeOfQuotation = 0;

    LoginResponseEntity loginDetails;

    ArrayList<FinancialBidContractorEntity> contractorList;
    private RecyclerView rv_contractor_list;
    private FinancialBidContratorAdapter contratorAdapter;
    private TextView tv_forward_lable;
    String btnStatus = "Submit";
    private LinearLayout recall_tv;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.financial_bidding_view_alltab_fragment, container, false);
        context = getActivity();
        init();

        apiService = ApiUtils.getAPIService();
        if(getArguments()!= null) {
            winCode = getArguments().getString("winCode");
        }else {
            winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        }
        loginDetails = Utils.getLoginDetails(context);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getFinancialBiddingData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        ((MainActivity) context).setToolbarTitle(winCode);
        Utils.changeLableName(context,(ViewGroup) view);
        addMenuItem();
        return view;
    }
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }

    private void getFinancialBiddingData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getFinancialBidListData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    if (response != null) {
                        JsonObject object = response.body().getAsJsonObject();

                        populateData(object);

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
                //Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }

    private void init() {

        recall_tv = (LinearLayout) view.findViewById(R.id.recall_tv);

        tv_forward_lable = (TextView) view.findViewById(R.id.tv_forward_lable);

        rv_contractor_list = (RecyclerView) view.findViewById(R.id.recycler_view);

        work_name_tv = (TextView) view.findViewById(R.id.work_name_tv);
        wincode_tv = (TextView) view.findViewById(R.id.wincode_tv);
        //  tender_number_tv = (TextView) view.findViewById(R.id.tender_number_tv);
        tender_date_tv = (TextView) view.findViewById(R.id.tender_date_tv);
        estimated_cost_tv = (TextView) view.findViewById(R.id.estimated_cost_tv);
        ecv_value_tv = (TextView) view.findViewById(R.id.ecv_value_tv);
        //   half_ecv_tv = (TextView) view.findViewById(R.id.half_ecv_tv);
        // contractor_tv = (TextView) view.findViewById(R.id.contractor_tv);
        approval_logs_tv = (TextView) view.findViewById(R.id.approval_logs_tv);
        //  documents_tv = (TextView) view.findViewById(R.id.documents_tv);
        other_tv = (TextView) view.findViewById(R.id.other_tv);
        //  contractor_tv.setOnClickListener(this);
        approval_logs_tv.setOnClickListener(this);
        // documents_tv.setOnClickListener(this);
        other_tv.setOnClickListener(this);

        recall_tv.setOnClickListener(this);

    }

    private void getTESListData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getTESViewData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    if (response != null) {
                        JsonObject object = response.body().getAsJsonObject();

                        populateData(object);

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
                //Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }

    private void populateData(JsonObject object) {

        try {

            JsonObject infoObj = new Gson().fromJson(object.get("info"), new TypeToken<JsonObject>() {
            }.getType());

            contractorList = new Gson().fromJson(object.get("contractorSelectionProcessEntities"), new TypeToken<List<FinancialBidContractorEntity>>() {
            }.getType());

            try {
                isRecalledForTender = infoObj.get("isRecalledForTender").getAsBoolean();
                isFinancialBidStageCompleted = infoObj.get("isFinancialBidStageCompleted").getAsBoolean();
                isProcurementCreated = infoObj.get("isProcurementCreated").getAsBoolean();
                typeOfQuotation = infoObj.get("typeOfQuotation").getAsInt();
            }catch (Exception e){
                Log.e(Utils.EXCEPTION,e.toString());
            }


            boolean hasRecallHistory = infoObj.get("hasRecallHistory").getAsBoolean();
            if (hasRecallHistory) {
                //recall_tv.setVisibility(View.VISIBLE);
            }

            contratorAdapter = new FinancialBidContratorAdapter(false,typeOfQuotation,false,true,winCode, contractorList, getContext()
                    , new FinancialBidContratorAdapter.OnItemClickListener() {

                @Override
                public void onItemClick(View view, int position, FinancialBidContractorEntity entity) {


                }
            });
            rv_contractor_list.setAdapter(contratorAdapter);
            rv_contractor_list.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));

            work_name_tv.setText("" + infoObj.get("workName").getAsString());
            wincode_tv.setText("" + infoObj.get("winCode").getAsString());

            try {
                contractorData = new Gson().fromJson(object.get("contractorSelectionProcessEntities"), new TypeToken<JsonArray>() {
                }.getType());

            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    @Override
    public void onClick(View view) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        switch (view.getId()) {

            case R.id.recall_tv:
                ((MainActivity) context).setAllStagesWorkWincode(winCode);
                ((MainActivity) context).setProcurementCreated(false);
                fragment = new RecalledHistoryFragment();
                break;

            case R.id.contractor_tv:
                if (contractorList != null && contractorList.size() > 0) {
                    SPHelper.setSP(context, "contractorList", new Gson().toJson(contractorList));
                    fragment = new FinancialBiddingContractorListFragment();
                }
                break;
            case R.id.approval_logs_tv:

                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle1 = new Bundle();
                bundle1.putString("winCode", winCode);
                bundle1.putString("workFlowType", "FB");
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle1);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");

                break;
            case R.id.documents_tv:
                bundle.putInt("page_no", 1);
                bundle.putString("win_code", winCode);
                bundle.putString("work_name", workName);
                fragment = new DocumentsListFragment();

                break;
            case R.id.other_tv:
                bundle.putString("winCode", winCode);
                ((MainActivity) context).setAllStagesWorkWincode(winCode);
                ((MainActivity) context).setProcurementCreated(false);
                ((MainActivity) context).setType(7);
                fragment = new AllTabsViewFragment();

                break;

        }
        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            fragment.setArguments(bundle);
            transaction.addToBackStack(backStackName);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }


}
