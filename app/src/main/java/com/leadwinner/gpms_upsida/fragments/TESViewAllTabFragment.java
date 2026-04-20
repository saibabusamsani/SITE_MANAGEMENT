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

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESContractorEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TESViewAllTabFragment extends Fragment implements View.OnClickListener {

    private Context context;
    View view;
    private ProgressDialog progressDialog;
    APIService apiService;
    private TextView work_name_tv, wincode_tv, tender_number_tv, tender_date_tv, estimated_cost_tv,
            type_of_cover_tv,type_of_quotation_tv,ecv_value_tv, half_ecv_tv;

    private TextView contractor_tv, approval_logs_tv, documents_tv, other_tv;
    private LinearLayout recall_tv;
    JsonArray contractorData;
    JsonArray nitParameterData;
    String winCode = "WIN/270/2018-19", workName = "aaa";

    private int typeOfCover = 0;
    private boolean isTechnicalEvalutionStageCompleted = false;
    private boolean isSentForFinancialBidApproval = false;
    private boolean hasContractors = false;
    private boolean isRecalledForTender = false;
    private boolean isSentForTechnicalEvalutionApproval = false;

    private RelativeLayout rl_forward, rl_approve, rl_revert, rl_recall;
    LoginResponseEntity loginDetails;
    private LinearLayout card_view_ll;
    View view_forward, view_approve, view_revert, view_recall, view_recall_history;
    List<TESContractorEntity> contractorReqList = new ArrayList();
    private TextView tv_forward_lable;
    String btnStatus = "Submit";


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.tes_view_alltab_fragment, container, false);
            context = getActivity();
            init();

            apiService = ApiUtils.getAPIService();
            if (getArguments() != null) {
                winCode = getArguments().getString("winCode");
            } else {
                winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
            }
            Log.w("******", "" + winCode);

            loginDetails = Utils.getLoginDetails(context);

            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                getTESListData();
            } else {
                Toast.makeText(getActivity(),
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
            // showTableData();
        }
        ((MainActivity) context).setToolbarTitle(winCode);
        Utils.changeLableName(context,(ViewGroup)view);
        addMenuItem();
        return view;
    }
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }

    private void init() {

        tv_forward_lable = (TextView) view.findViewById(R.id.tv_forward_lable);

        type_of_cover_tv= (TextView) view.findViewById(R.id.type_of_cover_tv);
        type_of_quotation_tv= (TextView) view.findViewById(R.id.type_of_quotation_tv);

        view_recall_history = (View) view.findViewById(R.id.view_recall_history);
        recall_tv = (LinearLayout) view.findViewById(R.id.recall_tv);
        work_name_tv = (TextView) view.findViewById(R.id.work_name_tv);
        wincode_tv = (TextView) view.findViewById(R.id.wincode_tv);
        tender_number_tv = (TextView) view.findViewById(R.id.tender_number_tv);
        tender_date_tv = (TextView) view.findViewById(R.id.tender_date_tv);
        estimated_cost_tv = (TextView) view.findViewById(R.id.estimated_cost_tv);
        ecv_value_tv = (TextView) view.findViewById(R.id.ecv_value_tv);
        half_ecv_tv = (TextView) view.findViewById(R.id.half_ecv_tv);
        contractor_tv = (TextView) view.findViewById(R.id.contractor_tv);
        approval_logs_tv = (TextView) view.findViewById(R.id.approval_logs_tv);
        documents_tv = (TextView) view.findViewById(R.id.documents_tv);
        other_tv = (TextView) view.findViewById(R.id.other_tv);
        contractor_tv.setOnClickListener(this);
        approval_logs_tv.setOnClickListener(this);
        documents_tv.setOnClickListener(this);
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

            try {
                typeOfCover = infoObj.get("typeOfCover").getAsInt();
                isTechnicalEvalutionStageCompleted = infoObj.get("isTechnicalEvalutionStageCompleted").getAsBoolean();
                isSentForFinancialBidApproval = infoObj.get("isSentForFinancialBidApproval").getAsBoolean();
                hasContractors = infoObj.get("hasContractors").getAsBoolean();
                isRecalledForTender = infoObj.get("isRecalledForTender").getAsBoolean();
                isSentForTechnicalEvalutionApproval = infoObj.get("isSentForTechnicalEvalutionApproval").getAsBoolean();

                boolean hasRecallHistory = infoObj.get("hasRecallHistory").getAsBoolean();


            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

            work_name_tv.setText("" + infoObj.get("workName").getAsString());
            wincode_tv.setText("" + infoObj.get("winCode").getAsString());
            if(infoObj.get("typeOfCover").getAsInt()==1){
                type_of_cover_tv.setText("Single Cover");
            }else{
                type_of_cover_tv.setText("Double Cover");
            }
            if(infoObj.get("typeOfQuotation").getAsInt()==1){
                type_of_quotation_tv.setText("Work Level");
            }else{
                type_of_quotation_tv.setText("Item Level");
            }
            tender_number_tv.setText("" + infoObj.get("nitNumber").getAsString());
            tender_date_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(infoObj.get("nitDate").getAsLong())));
            estimated_cost_tv.setText("" + Utils.getAmount(infoObj.get("estimatedAmount").getAsDouble()));
            double ecv_amount = infoObj.get("estimatedContractValue").getAsDouble();
            ecv_value_tv.setText("" + Utils.getAmount(ecv_amount));
            half_ecv_tv.setText("" + Utils.getAmount(ecv_amount / 2));

            try {
                contractorData = new Gson().fromJson(object.get("contractorSelectionProcessEntities"), new TypeToken<JsonArray>() {
                }.getType());

                //  showTableData(array1);

            } catch (Exception e) {
                e.getMessage();
            }

            try {

                JsonObject infoObj1 = new Gson().fromJson(object.get("info"), new TypeToken<JsonObject>() {
                }.getType());

                nitParameterData = new Gson().fromJson(infoObj1.get("parameters"), new TypeToken<JsonArray>() {
                }.getType());

            } catch (Exception e) {
                e.getMessage();
            }


        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) context).setToolbarTitle(((MainActivity)context).getAllStagesWorkWincode());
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
                if (contractorData != null) {
                    SPHelper.setSP(context, "contractorData", new Gson().toJson(contractorData));
                    SPHelper.setSP(context, "nitParameterData", new Gson().toJson(nitParameterData));
                    SPHelper.setSP(context, "typeOfCover", typeOfCover + "");
                    SPHelper.setBooleanSP(context, "isTechnicalEvalutionStageCompleted", isTechnicalEvalutionStageCompleted);
                    SPHelper.setBooleanSP(context, "hasContractors", hasContractors);

                    fragment = new RecallTESViewContractorFragment();
                }
                break;
            case R.id.approval_logs_tv:

                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle1 = new Bundle();
                bundle1.putString("detailEstimatedId", "");
                bundle1.putString("winCode", winCode);
                bundle1.putString("workFlowType", "TES");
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
                ((MainActivity) context).setAllStagesWorkWincode(winCode);
                ((MainActivity) context).setProcurementCreated(false);
                ((MainActivity) context).setType(3);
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