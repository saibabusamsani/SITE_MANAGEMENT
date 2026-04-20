package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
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
import android.widget.ProgressBar;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * The type  Work Order Details View Fragment.
 */
public class WorkOrderDetailsViewFragment extends Fragment {
    private View rootView;
    private Context context;
    private TextView wo_view_tv;
    private TextView lr_number_tv;
    private TextView wo_date_tv;
    private TextView wo_date_comment_tv;
    private TextView wincode_tv;
    private TextView contractor_name_tv;
    private TextView mode_of_allotment_tv;
    private TextView work_status_tv;
    private TextView agreement_number_tv;
    private TextView agreement_date_tv;
    private TextView agreement_cost_tv;
    private TextView tender_date_tv;
    private TextView start_date_tv;
    private TextView end_date_tv;
    private TextView emd_amount_tv;
    private TextView tender_percentage_tv;
    private TextView contract_period_tv;
    private TextView defect_liability_period_tv;
    private TextView budget_head_tv;
    private TextView fund_type_tv;
    private ProgressBar progressBar;
    private String winCode;
    private WorkEntity workEntity;
    private TextView approvalLogs;
    private TextView numberTitleTv;
    private TextView dateTitleTv;
    private TextView dateCommentTitleTv;
    private TextView bank_guarantee_amount_tv;
    private TextView performance_guarantee_amount_tv;
    private TextView asdAmountTv;
    private TableRow asdAmountTr;
    private LinearLayout Maincontainer;
    private LinearLayout loa_detailsLl;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.loa_work_order_details, container, false);
        context=getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        wo_view_tv=(TextView)rootView.findViewById(R.id.loa_view_tv);
        wo_date_tv=(TextView)rootView.findViewById(R.id.loa_date_tv);
        lr_number_tv=(TextView)rootView.findViewById(R.id.lr_number_tv);
        wo_date_comment_tv=(TextView)rootView.findViewById(R.id.loa_date_comment_tv);
        wincode_tv=(TextView)rootView.findViewById(R.id.wincode_tv);
        contractor_name_tv=(TextView)rootView.findViewById(R.id.contractor_name_tv);
        mode_of_allotment_tv=(TextView)rootView.findViewById(R.id.mode_of_allotment_tv);
        work_status_tv=(TextView)rootView.findViewById(R.id.work_status_tv);
        agreement_number_tv=(TextView)rootView.findViewById(R.id.agreement_number_tv);
        agreement_date_tv=(TextView)rootView.findViewById(R.id.agreement_date_tv);
        agreement_cost_tv=(TextView)rootView.findViewById(R.id.agreement_cost_tv);
        tender_date_tv=(TextView)rootView.findViewById(R.id.tender_date_tv);
        start_date_tv=(TextView)rootView.findViewById(R.id.start_date_tv);
        end_date_tv=(TextView)rootView.findViewById(R.id.end_date_tv);
        emd_amount_tv=(TextView)rootView.findViewById(R.id.emd_amount_tv);
        tender_percentage_tv=(TextView)rootView.findViewById(R.id.tender_percentage_tv);
        contract_period_tv=(TextView)rootView.findViewById(R.id.contract_period_tv);
        budget_head_tv=(TextView)rootView.findViewById(R.id.budget_head_tv);
        defect_liability_period_tv=(TextView)rootView.findViewById(R.id.defect_liability_period_tv);
        fund_type_tv=(TextView)rootView.findViewById(R.id.fund_type_tv);
        winCode=((MainActivity)context).getAllStagesWorkWincode();
        approvalLogs=(TextView)rootView.findViewById(R.id.approvalLogs);
        numberTitleTv=rootView.findViewById(R.id.numberTitleTv);
        dateTitleTv=rootView.findViewById(R.id.dateTitleTv);
        dateCommentTitleTv=rootView.findViewById(R.id.dateCommentTitleTv);
        bank_guarantee_amount_tv=rootView.findViewById(R.id.bank_guarantee_amount_tv);
        performance_guarantee_amount_tv=rootView.findViewById(R.id.performance_guarantee_amount_tv);
        asdAmountTv=rootView.findViewById(R.id.asdAmountTv);
        asdAmountTr=rootView.findViewById(R.id.asdAmountTr);
        loa_detailsLl=rootView.findViewById(R.id.loa_detailsLl);
        Maincontainer=rootView.findViewById(R.id.Maincontainer);
        workEntity=new WorkEntity();
        getWorkInfo();
        numberTitleTv.setText(getString(R.string.work_order_number));
        dateTitleTv.setText(getString(R.string.work_order_date));
        dateCommentTitleTv.setText(getString(R.string.wo_date_template_name));
        wo_view_tv.setText("WO View");
        wo_view_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Fragment fragment=new WorkOrderView();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                Bundle bundle = new Bundle();
                bundle.putString("win_code", winCode);
                bundle.putBoolean("isFromList", false);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }
        });


        Utils.checkModuleVisibility(context,(ViewGroup) rootView);
        approvalLogs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("detailEstimatedId", "");
                bundle.putString("winCode", winCode);
                bundle.putString("workFlowType","WO");
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");
            }
        });
        if (Utils.isApprovalFlowEnabled(context,Utils.ApprovalStages.WO.name()))
        {
            approvalLogs.setVisibility(View.VISIBLE);
        }else
        {
            approvalLogs.setVisibility(View.GONE);
        }

        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_WO_VIEW))
        {
            wo_view_tv.setVisibility(View.VISIBLE);
        }else
        {
            wo_view_tv.setVisibility(View.GONE);

        }
        ((MainActivity) context).setToolbarTitle(winCode);
        addMenuItem();
        return rootView;
    }
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }

    private void getWorkInfo() {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                getWorksInfo();
            } else {
                Toast.makeText(getActivity(),
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
    }

    private void getWorksInfo() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getSnashotDetails(mobileRequestEntity).enqueue(new Callback<WorkEntity>() {
            @Override
            public void onResponse(Call<WorkEntity> call, Response<WorkEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    workEntity = response.body();
                    Log.w("Http", "" + response.body().toString());
                    try {
                        if (workEntity != null) {
                            populateData();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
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
            public void onFailure(Call<WorkEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });

    }

    private void populateData() {
        if(workEntity.getWorkOrderNumber()!=null) {
            lr_number_tv.setText("" + workEntity.getWorkOrderNumber());
        }else{
            lr_number_tv.setText(" - ");
        }
        if(workEntity.getWorkOrderDate()!=0) {
            wo_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(workEntity.getWorkOrderDate()));
        }else{
            wo_date_tv.setText(" - ");
        }
        if(workEntity.getMasterWorkOrderTemplateEntity()!=null) {
            wo_date_comment_tv.setText("" + workEntity.getMasterWorkOrderTemplateEntity().get("name").getAsString());
        }else{
            wo_date_comment_tv.setText(" - ");
        }
        wincode_tv.setText(""+workEntity.getWinCode());
        if(workEntity.getContractor()!=null) {
            contractor_name_tv.setText("" + workEntity.getContractor());
        }else{
            contractor_name_tv.setText(" - ");
        }

        if(workEntity.getModeOfAllotment()!=null) {
            mode_of_allotment_tv.setText("" + workEntity.getModeOfAllotment());
        }else{
            mode_of_allotment_tv.setText(" - ");
        }

        if(workEntity.getStatus()!=null) {
            work_status_tv.setText("" + workEntity.getStatus());
        }else{
            work_status_tv.setText(" - ");
        }
        if(workEntity.getAgreementNumber()!=null) {
            agreement_number_tv.setText("" + workEntity.getAgreementNumber());
        }else{
            agreement_number_tv.setText(" - ");
        }
        if(workEntity.getAgreementAmount()!=0) {
            agreement_cost_tv.setText("" + Utils.getAmount(workEntity.getAgreementAmount()));
        }else{
            agreement_cost_tv.setText(" - ");
        }
        if(workEntity.getTenderDate()!=0) {
            tender_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(workEntity.getTenderDate()));
        }else{
            tender_date_tv.setText(" - ");
        }

        if(workEntity.getStartDate()!=0) {
            start_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(workEntity.getStartDate()));
        }else{
            start_date_tv.setText(" - ");
        }

        if(workEntity.getEndDate()!=0) {
            end_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(workEntity.getEndDate()));
        }else{
            end_date_tv.setText(" - ");
        }

        if(workEntity.getEmdAmount()!=0) {
            emd_amount_tv.setText("" + Utils.getAmount(workEntity.getEmdAmount()));
        }else{
            emd_amount_tv.setText(" - ");
        }
        tender_percentage_tv.setText(""+workEntity.getTenderPercentage());
        if(workEntity.getContractPeriod()!=0) {
            contract_period_tv.setText("" + workEntity.getContractPeriod());
        }else{
            contract_period_tv.setText(" - ");
        }
        if(workEntity.getDefectLiabilityPeriod()!=0) {
            defect_liability_period_tv.setText("" + workEntity.getDefectLiabilityPeriod());
        }else{
            defect_liability_period_tv.setText(" - ");
        }

        if(workEntity.getBudget()!=null){
            budget_head_tv.setText(""+workEntity.getBudget());
        }else{
            budget_head_tv.setText(" - ");
        }

        if(workEntity.getFund()!=null) {
            fund_type_tv.setText("" + workEntity.getFund());
        }else{
            fund_type_tv.setText(" - ");
        }

        if(workEntity.getAgreementDate()!=0){
            agreement_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(workEntity.getAgreementDate()));
        }else{
            agreement_date_tv.setText("  -  ");
        }

        bank_guarantee_amount_tv.setText("" + Utils.getAmount(workEntity.getBankGuranteeAmount()));
        performance_guarantee_amount_tv.setText("" + Utils.getAmount(workEntity.getPerformanceGuranteeAmount()));
        asdAmountTv.setText("" + Utils.getAmount(workEntity.getAsdAmount()));
        if (getArguments()!=null&&getArguments().containsKey("isFromWo")){
            loa_detailsLl.setVisibility(View.GONE);
            if (getArguments().getString("employeeId").
                equals(Utils.getLoginDetails(context)
                        .getEmployeeDesignationId())){
            ((MainActivity)context).setFromFarwordApproved(true);
            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.WO.name(), winCode, workEntity.getEstimateAmount(), (ViewGroup)
                        Maincontainer, 1, "SUBMIT");
            }
        }
        }

    }
}
