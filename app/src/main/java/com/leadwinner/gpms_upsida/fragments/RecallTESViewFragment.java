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

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.FinancialBidContratorAdapter;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class RecallTESViewFragment extends Fragment implements View.OnClickListener {

    private Context context;
    View view;
    private ProgressDialog progressDialog;
    APIService apiService;
    private TextView work_name_tv, wincode_tv, tender_number_tv, tender_date_tv, estimated_cost_tv,
            type_of_cover_tv,type_of_quotation_tv,ecv_value_tv, half_ecv_tv;

    private TextView contractor_tv, tes_approval_logs_tv, documents_tv, other_tv,fb_approval_logs_tv;
    JsonArray contractorData;
    JsonArray nitParameterData;
    String winCode = "WIN/270/2018-19", workName = "aaa";

    private int typeOfCover = 0;
    private boolean hasContractors = false;

    LoginResponseEntity loginDetails;
    JsonObject recallHistoryData;

    ArrayList<FinancialBidContractorEntity> contractorList = new ArrayList<>();
    ArrayList<FinancialBidContractorEntity> tempContractorList;
    private RecyclerView rv_contractor_list;
    private FinancialBidContratorAdapter contratorAdapter;
    private LinearLayout ll_financial_bid;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.recall_tes_view_fragment, container, false);
            context = getActivity();
            init();
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.recall_history));
            apiService = ApiUtils.getAPIService();
            if (getArguments() != null) {
                winCode = getArguments().getString("winCode");
            } else {
                winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
            }
            Log.w("******", "" + winCode);

            try {
                recallHistoryData = ((RecalledHistoryFragment)getParentFragment()).getRecallHistoryData();
            }catch (Exception e){
                Log.e(Utils.EXCEPTION,e.toString());
            }

            loginDetails = Utils.getLoginDetails(context);

           populateData();
        }
        Utils.changeLableName(context,(ViewGroup) view);

        return view;
    }

    private void init() {

        ll_financial_bid = (LinearLayout)view.findViewById(R.id.ll_financial_bid);

        type_of_cover_tv= (TextView) view.findViewById(R.id.type_of_cover_tv);

        work_name_tv = (TextView) view.findViewById(R.id.work_name_tv);
        wincode_tv = (TextView) view.findViewById(R.id.wincode_tv);
        estimated_cost_tv = (TextView) view.findViewById(R.id.estimated_cost_tv);
        ecv_value_tv = (TextView) view.findViewById(R.id.ecv_value_tv);
        half_ecv_tv = (TextView) view.findViewById(R.id.half_ecv_tv);
        contractor_tv = (TextView) view.findViewById(R.id.contractor_tv);
        tes_approval_logs_tv = (TextView) view.findViewById(R.id.tes_approval_logs_tv);
        fb_approval_logs_tv = (TextView)view.findViewById(R.id.fb_approval_logs_tv);

        documents_tv = (TextView) view.findViewById(R.id.documents_tv);
        other_tv = (TextView) view.findViewById(R.id.other_tv);
        contractor_tv.setOnClickListener(this);
        tes_approval_logs_tv.setOnClickListener(this);
        fb_approval_logs_tv.setOnClickListener(this);
        documents_tv.setOnClickListener(this);
        other_tv.setOnClickListener(this);

        rv_contractor_list = (RecyclerView) view.findViewById(R.id.recycler_view);

    }

    private void populateData() {

        try {

            JsonObject infoObj = new Gson().fromJson(recallHistoryData.get("info"), new TypeToken<JsonObject>() {
            }.getType());

            try {
                typeOfCover = infoObj.get("typeOfCover").getAsInt();
                hasContractors = infoObj.get("hasContractors").getAsBoolean();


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

            estimated_cost_tv.setText("" + Utils.getAmount(infoObj.get("estimatedAmount").getAsDouble()));
            double ecv_amount = infoObj.get("estimatedContractValue").getAsDouble();
            ecv_value_tv.setText("" + Utils.getAmount(ecv_amount));
            half_ecv_tv.setText("" + Utils.getAmount(ecv_amount / 2));

            try {
                contractorData = new Gson().fromJson(recallHistoryData.get("contractorSelectionProcessEntities"), new TypeToken<JsonArray>() {
                }.getType());

            } catch (Exception e) {
                e.getMessage();
            }

            try {

                JsonObject infoObj1 = new Gson().fromJson(recallHistoryData.get("info"), new TypeToken<JsonObject>() {
                }.getType());

                nitParameterData = new Gson().fromJson(infoObj1.get("parameters"), new TypeToken<JsonArray>() {
                }.getType());

            } catch (Exception e) {
                e.getMessage();
            }

            if(recallHistoryData.get("financialBiddingHistory").getAsJsonArray()!=null && recallHistoryData.get("financialBiddingHistory").getAsJsonArray().size()>0) {
                SPHelper.setBooleanSP(context, "isTechnicalEvalutionStageCompleted", true);

                ll_financial_bid.setVisibility(View.VISIBLE);
                tempContractorList = new Gson().fromJson(recallHistoryData.get("contractorSelectionProcessEntities"), new TypeToken<List<FinancialBidContractorEntity>>() {
                }.getType());
                int i=0 ;
                for(FinancialBidContractorEntity entity : tempContractorList){
                    if(!tempContractorList.get(i).isDeleted()){
                        entity.setEstimatedContractValue(ecv_amount);
                        contractorList.add(entity);
                    }
                    i++;
                }

                contratorAdapter = new FinancialBidContratorAdapter(true,0,true, true, winCode, contractorList, getContext()
                        , new FinancialBidContratorAdapter.OnItemClickListener() {

                    @Override
                    public void onItemClick(View view, int position, FinancialBidContractorEntity entity) {

                    }
                });
                rv_contractor_list.setAdapter(contratorAdapter);
                rv_contractor_list.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            }else{
                SPHelper.setBooleanSP(context, "isTechnicalEvalutionStageCompleted", false);
            }

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.recall_history));
    }

    @Override
    public void onClick(View view) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        switch (view.getId()) {
            case R.id.contractor_tv:
                if (contractorData != null) {
                    SPHelper.setSP(context, "contractorData", new Gson().toJson(contractorData));
                    SPHelper.setSP(context, "nitParameterData", new Gson().toJson(nitParameterData));
                    SPHelper.setSP(context, "typeOfCover", typeOfCover + "");
                    SPHelper.setBooleanSP(context, "hasContractors", hasContractors);

                    fragment = new RecallTESViewContractorFragment();
                }
                break;
            case R.id.tes_approval_logs_tv:

                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle1 = new Bundle();
                bundle1.putString("winCode", winCode);
                bundle1.putString("workFlowType", "TES");
                bundle1.putString("data", recallHistoryData.get("technicalEvalutionStageHistory").getAsJsonArray().toString());
                DialogFragment historyListFragment = RecallProcurementApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle1);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");

                break;

            case R.id.fb_approval_logs_tv:

                FragmentManager manager1 = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction1 = manager1.beginTransaction();
                Bundle bundle2 = new Bundle();
                bundle2.putString("winCode", winCode);
                bundle2.putString("workFlowType", "TES");
                bundle2.putString("data", recallHistoryData.get("financialBiddingHistory").getAsJsonArray().toString());
                DialogFragment historyListFragment1 = RecallProcurementApprovalHistoryListFragment.newInstance();
                historyListFragment1.setArguments(bundle2);
                historyListFragment1.setCancelable(false);
                historyListFragment1.show(fragmentTransaction1, "Dialog");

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