package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.RevertDesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESApprovalEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class RecallNominationViewFragment extends Fragment implements View.OnClickListener{
    private View rootView;
    private Context context;
    private TextView ulbname_tv, workName_tv, uid_tv, modeOfExecution_tv, contractorName_tv, contractorMobileNo_tv, contractorCode_tv;
    private ProcurementEntity procurementEntity;
    private ProgressBar progressBar;
    private String winCode;
    private ProgressDialog progressDialog;

    private CardView card_view;
    private View view_recall, view_revert, view_approve, view_forward;
    private TextView comments_tv, status_tv, employee_tv, other_tv, approval_logs_tv, approval_logs_tv1,
            contractor_tv, tv_emd_date, designation_tv, tv_emd_branch, tv_emd_dd_num, tv_emd_exemption, tv_agreement_amount,
            tv_emd_amount, tv_tender_percentage, contractor_mobile_no_tv, contractor_name_tv, mode_of_execution_tv,
            wincode_tv, work_name_tv;
    private Spinner designation_spinner, revert_employee_spinner, employee_spinner;
    private RelativeLayout rl_approve, rl_revert, rl_recall, rl_forward;
    private ProgressBar progress_bar;

    LoginResponseEntity loginDetails;

    private Spinner designation_spn, employee_spn, revert_employee_spn;
    private EditText comments_et;
    private Button submit_btn;
    private LinearLayout comment_ll, selection_LL, flow_ll, revert_ll;
    private ImageView checked_tick_mark_iv, resubmit_tick_mark_iv, reject_tick_mark_iv, non_relavent_tick_mark_iv, engineering_signature_iv;
    private String selectedDesignationId = null;
    private List<EmployeNamesListEntity> employeeNamesList = null;
    private String employeeId = "-1";
    private String toEmpdesignationName = " - ";
    private String toEmpName = " - ";
    private List<RevertDesignationEntity> revertDesignationEntity;
    private LinearLayout card_view_ll;
    private Spinner mode_of_selection_spinner;
    private DesignationParentEntity designationParentEntity = null;
    private boolean signatureCaptured = false;
    private TESApprovalEntity approvalEntity;
    APIService apiService;
    private TextView tv_forward_lable;
    String btnStatus = "Submit";
    JsonObject recallHistoryData;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.recall_nomination_detailed_view, null);
        loginDetails = Utils.getLoginDetails(context);
        initializeData();
        approvalEntity = new TESApprovalEntity();
        apiService = ApiUtils.getAPIService();

        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.recall_history));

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

        JsonArray array = recallHistoryData.get("nomination").getAsJsonArray();
        JsonObject object = array.get(0).getAsJsonObject();
        procurementEntity = new Gson().fromJson(object, new TypeToken<ProcurementEntity>() {
        }.getType());

        populateData();
        Utils.changeLableName(context,(ViewGroup) rootView);

        return rootView;
    }

    private void initializeData() {

        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (winCode.isEmpty()) {
            winCode = getArguments().getString("winCode");
        }

        tv_forward_lable = (TextView) rootView.findViewById(R.id.tv_forward_lable);

        progress_bar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        status_tv = (TextView) rootView.findViewById(R.id.status_tv);
        employee_tv = (TextView) rootView.findViewById(R.id.employee_tv);
        other_tv = (TextView) rootView.findViewById(R.id.other_tv);
        approval_logs_tv = (TextView) rootView.findViewById(R.id.approval_logs_tv);
        approval_logs_tv1 = (TextView) rootView.findViewById(R.id.approval_logs_tv1);
        contractor_tv = (TextView) rootView.findViewById(R.id.contractor_tv);
        tv_emd_date = (TextView) rootView.findViewById(R.id.tv_emd_date);
        designation_tv = (TextView) rootView.findViewById(R.id.designation_tv);
        tv_emd_branch = (TextView) rootView.findViewById(R.id.tv_emd_branch);
        tv_emd_dd_num = (TextView) rootView.findViewById(R.id.tv_emd_dd_num);
        tv_emd_exemption = (TextView) rootView.findViewById(R.id.tv_emd_exemption);
        tv_agreement_amount = (TextView) rootView.findViewById(R.id.tv_agreement_amount);
        tv_emd_amount = (TextView) rootView.findViewById(R.id.tv_emd_amount);
        tv_tender_percentage = (TextView) rootView.findViewById(R.id.tv_tender_percentage);
        contractor_mobile_no_tv = (TextView) rootView.findViewById(R.id.contractor_mobile_no_tv);
        contractor_name_tv = (TextView) rootView.findViewById(R.id.contractor_name_tv);
        mode_of_execution_tv = (TextView) rootView.findViewById(R.id.mode_of_execution_tv);
        ulbname_tv = (TextView) rootView.findViewById(R.id.ulbname_tv);
        wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);

        flow_ll = (LinearLayout) rootView.findViewById(R.id.flow_ll);
        comment_ll = (LinearLayout) rootView.findViewById(R.id.comment_ll);
        selection_LL = (LinearLayout) rootView.findViewById(R.id.selection_LL);
        revert_ll = (LinearLayout) rootView.findViewById(R.id.revert_ll);
        selection_LL.setVisibility(View.GONE);
        comment_ll.setVisibility(View.GONE);
        revert_ll.setVisibility(View.GONE);

        card_view_ll = (LinearLayout) rootView.findViewById(R.id.card_view_ll);

        designation_spn = (Spinner) rootView.findViewById(R.id.designation_spinner);
        employee_spn = (Spinner) rootView.findViewById(R.id.employee_spinner);
        revert_employee_spn = (Spinner) rootView.findViewById(R.id.revert_employee_spinner);
        mode_of_selection_spinner = (Spinner) rootView.findViewById(R.id.mode_of_selection_spinner);
        comments_et = (EditText) rootView.findViewById(R.id.comments_et);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);

        checked_tick_mark_iv = (ImageView) rootView.findViewById(R.id.checked_tick_mark_iv);
        resubmit_tick_mark_iv = (ImageView) rootView.findViewById(R.id.resubmit_tick_mark_iv);
        reject_tick_mark_iv = (ImageView) rootView.findViewById(R.id.reject_tick_mark_iv);
        non_relavent_tick_mark_iv = (ImageView) rootView.findViewById(R.id.non_relevent_tick_mark_iv);
        engineering_signature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);


        ImageView checked_circle_iv = (ImageView) rootView.findViewById(R.id.checked_iv);
        ImageView resubmit_circle_iv = (ImageView) rootView.findViewById(R.id.resubmit_iv);
        ImageView reject_circle_iv = (ImageView) rootView.findViewById(R.id.reject_iv);
        ImageView non_relevent_iv = (ImageView) rootView.findViewById(R.id.non_relevent_iv);


        rl_forward = (RelativeLayout) rootView.findViewById(R.id.rl_forward);
        rl_approve = (RelativeLayout) rootView.findViewById(R.id.rl_approve);
        rl_revert = (RelativeLayout) rootView.findViewById(R.id.rl_revert);
        rl_recall = (RelativeLayout) rootView.findViewById(R.id.rl_recall);

        rl_forward.setVisibility(View.GONE);
        rl_approve.setVisibility(View.GONE);
        rl_revert.setVisibility(View.GONE);
        rl_recall.setVisibility(View.GONE);

        view_forward = (View) rootView.findViewById(R.id.view_forward);
        view_approve = (View) rootView.findViewById(R.id.view_approve);
        view_revert = (View) rootView.findViewById(R.id.view_revert);
        view_recall = (View) rootView.findViewById(R.id.view_recall);

        view_forward.setVisibility(View.GONE);
        view_approve.setVisibility(View.GONE);
        view_revert.setVisibility(View.GONE);
        view_recall.setVisibility(View.GONE);

        work_name_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });

        approval_logs_tv.setOnClickListener(this);
        // documents_tv.setOnClickListener(this);
        other_tv.setOnClickListener(this);
        checked_circle_iv.setOnClickListener(this);
        resubmit_circle_iv.setOnClickListener(this);
        reject_circle_iv.setOnClickListener(this);
        non_relevent_iv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        engineering_signature_iv.setOnClickListener(this);

    }

    private void populateData() {
        // uid_tv.setText(""+winCode);
        progress_bar.setVisibility(View.GONE);
        card_view_ll.setVisibility(View.GONE);
        submit_btn.setVisibility(View.GONE);

        JsonObject infoObj = new Gson().fromJson(recallHistoryData.get("info"), new TypeToken<JsonObject>() {
        }.getType());

        wincode_tv.setText(winCode);
        work_name_tv.setText("" + infoObj.get("workName").getAsString());
        mode_of_execution_tv.setText("Nomination");
        contractor_name_tv.setText(procurementEntity.getContractorName());
        // contractorCode_tv.setText(procurementEntity.getContractorCode());
        if(procurementEntity.getContractorMobileNumber()!=null) {
            contractor_mobile_no_tv.setText(procurementEntity.getContractorMobileNumber());
        }else{
            contractor_mobile_no_tv.setText("-");
        }
        tv_agreement_amount.setText("" + Utils.getAmount(infoObj.get("estimatedContractValue").getAsDouble()));

        if (procurementEntity.getTenderPercentage() < 0) {
            tv_tender_percentage.setText("" + Math.abs(procurementEntity.getTenderPercentage()) + " Less");
        } else if (procurementEntity.getTenderPercentage() > 0) {
            tv_tender_percentage.setText("" + procurementEntity.getTenderPercentage() + " Excess");
        } else {
            tv_tender_percentage.setText("" + procurementEntity.getTenderPercentage() + "");
        }
        tv_emd_amount.setText("" + Utils.getAmount(procurementEntity.getTenderContractValue()));

    }

    @Override
    public void onClick(View view) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        switch (view.getId()) {

            case R.id.approval_logs_tv:

                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle1 = new Bundle();
                bundle1.putString("winCode", winCode);
                bundle1.putString("workFlowType", "nomination");
                bundle1.putString("data", recallHistoryData.get("nominationLogsHistory").getAsJsonArray().toString());
                DialogFragment historyListFragment = RecallProcurementApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle1);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");

                break;
            case R.id.documents_tv:
                bundle.putInt("page_no", 1);
                bundle.putString("win_code", winCode);
                bundle.putString("work_name", procurementEntity.getWorkName());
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
