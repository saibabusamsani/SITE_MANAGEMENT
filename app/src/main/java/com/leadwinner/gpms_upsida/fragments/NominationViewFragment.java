package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESApprovalEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.network.HttpHelper.IMAGE_URL;

public class NominationViewFragment extends Fragment implements View.OnClickListener, Toolbar.OnMenuItemClickListener {
    LoginResponseEntity loginDetails;
    APIService apiService;
    String btnStatus = "Submit";
    private View rootView;
    private Context context;
    private ProcurementEntity procurementEntity;
    private String winCode;
    private View view_recall, view_revert, view_approve, view_forward;
    private TextView  status_tv, employee_tv, other_tv, approval_logs_tv, approval_logs_tv1,
            contractor_tv, tv_emd_date, designation_tv, tv_emd_branch, tv_emd_dd_num, tv_emd_exemption, tv_agreement_amount,
            tv_emd_amount, tv_tender_percentage, contractor_mobile_no_tv, contractor_name_tv, mode_of_execution_tv,
            wincode_tv, work_name_tv, tv_dd_amount;
    private RelativeLayout rl_approve, rl_revert, rl_recall, rl_forward;
    private ProgressBar progress_bar;
    private EditText comments_et;
    private Button submit_btn;
    private LinearLayout comment_ll, selection_LL, flow_ll, revert_ll;
    private ImageView checked_tick_mark_iv, resubmit_tick_mark_iv, reject_tick_mark_iv, non_relavent_tick_mark_iv, engineering_signature_iv;
    private DesignationParentEntity designationParentEntity = null;
    private boolean signatureCaptured = false;
    private TESApprovalEntity approvalEntity;
    private TextView tv_forward_lable;
    private LinearLayout recall_tv;
    private TableRow tr_dd_num, tr_emd_branch, tr_emd_date, tr_dd_amount;
    private TableRow tr_emd_document;
    private TextView tv_emd_documents;
    private TextView contractPeriodTv;
    private TextView defectLiabilityPeriodTv;
    private LinearLayout Maincontainer;
    private TextView tv_advertisement_charges;
    private TextView corpusFund;
    private TextView asdAmount;
    private TextView period;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.nomination_detailed_view, null);
        loginDetails = Utils.getLoginDetails(context);
        initializeData();
        approvalEntity = new TESApprovalEntity();
        apiService = ApiUtils.getAPIService();

        tv_advertisement_charges = rootView.findViewById(R.id.tv_advertisement_charges);


        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (getArguments()!=null&&getArguments().containsKey("winCode")) {
            winCode = getArguments().getString("winCode");
        }
        ((MainActivity)(context)).setAllStagesWorkWincode(winCode);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getProcurmentDetailsForView();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        ((MainActivity) context).setToolbarTitle(winCode);

        Maincontainer =  rootView.findViewById(R.id.container);

        Utils.changeLableName(context, (ViewGroup) rootView);
//        addMenuItem();

        return rootView;
    }
//    public void addMenuItem(){
//       new AlertsAndMessagesModel
//                (context,winCode, Utils.MODULES.NOM.name(),R.menu.alerts_messages);
//
//    }
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        switch (item.getItemId()) {
            case R.id.alert_messages:
                AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.NOM.name());
                alertsAndMessagesModel.getAlertsAndMessages(context, winCode, Utils.MODULES.NOM.name());
                break;
            default:
                break;
        }
        return false;
    }

    @Override
    public void onStart() {
        super.onStart();

   //     ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.doc);
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.alerts_messages);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

    }
    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        }catch (Exception e){
        }
    }


    private void initializeData() {

        tr_emd_document =  rootView.findViewById(R.id.tr_emd_document);
        tv_emd_documents =  rootView.findViewById(R.id.tv_emd_documents);

        tv_dd_amount =  rootView.findViewById(R.id.tv_dd_amount);
        tr_dd_amount =  rootView.findViewById(R.id.tr_dd_amount);

        tr_dd_num =  rootView.findViewById(R.id.tr_dd_num);
        tr_emd_branch =  rootView.findViewById(R.id.tr_emd_branch);
        tr_emd_date =  rootView.findViewById(R.id.tr_emd_date);
        tv_forward_lable =  rootView.findViewById(R.id.tv_forward_lable);
        recall_tv =  rootView.findViewById(R.id.recall_tv);

        progress_bar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        status_tv =  rootView.findViewById(R.id.status_tv);
        employee_tv =  rootView.findViewById(R.id.employee_tv);
        other_tv =  rootView.findViewById(R.id.other_tv);
        approval_logs_tv =  rootView.findViewById(R.id.approval_logs_tv);
        approval_logs_tv1 =  rootView.findViewById(R.id.approval_logs_tv1);
        contractor_tv =  rootView.findViewById(R.id.contractor_tv);
        tv_emd_date =  rootView.findViewById(R.id.tv_emd_date);
        designation_tv =  rootView.findViewById(R.id.designation_tv);
        tv_emd_branch =  rootView.findViewById(R.id.tv_emd_branch);
        tv_emd_dd_num =  rootView.findViewById(R.id.tv_emd_dd_num);
        tv_emd_exemption =  rootView.findViewById(R.id.tv_emd_exemption);
        tv_agreement_amount =  rootView.findViewById(R.id.tv_agreement_amount);
        tv_emd_amount =  rootView.findViewById(R.id.tv_emd_amount);
        tv_tender_percentage =  rootView.findViewById(R.id.tv_tender_percentage);
        contractor_mobile_no_tv =  rootView.findViewById(R.id.contractor_mobile_no_tv);
        contractor_name_tv =  rootView.findViewById(R.id.contractor_name_tv);
        mode_of_execution_tv =  rootView.findViewById(R.id.mode_of_execution_tv);
        wincode_tv =  rootView.findViewById(R.id.wincode_tv);
        work_name_tv =  rootView.findViewById(R.id.work_name_tv);

        contractPeriodTv = rootView.findViewById(R.id.contractPeriodTv);
        defectLiabilityPeriodTv = rootView.findViewById(R.id.defectLiabilityPeriodTv);
        corpusFund = rootView.findViewById(R.id.corpusFund);
        asdAmount = rootView.findViewById(R.id.asdAmount);
        period = rootView.findViewById(R.id.period);

        flow_ll =  rootView.findViewById(R.id.flow_ll);
        comment_ll =  rootView.findViewById(R.id.comment_ll);
        selection_LL =  rootView.findViewById(R.id.selection_LL);
        revert_ll =  rootView.findViewById(R.id.revert_ll);
        selection_LL.setVisibility(View.GONE);
        comment_ll.setVisibility(View.GONE);
        revert_ll.setVisibility(View.GONE);


        comments_et = (EditText) rootView.findViewById(R.id.comments_et);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);

        checked_tick_mark_iv =  rootView.findViewById(R.id.checked_tick_mark_iv);
        resubmit_tick_mark_iv =  rootView.findViewById(R.id.resubmit_tick_mark_iv);
        reject_tick_mark_iv =  rootView.findViewById(R.id.reject_tick_mark_iv);
        non_relavent_tick_mark_iv =  rootView.findViewById(R.id.non_relevent_tick_mark_iv);
        engineering_signature_iv =  rootView.findViewById(R.id.engg_signature_iv);


        ImageView checked_circle_iv =  rootView.findViewById(R.id.checked_iv);
        ImageView resubmit_circle_iv =  rootView.findViewById(R.id.resubmit_iv);
        ImageView reject_circle_iv =  rootView.findViewById(R.id.reject_iv);
        ImageView non_relevent_iv =  rootView.findViewById(R.id.non_relevent_iv);


        rl_forward =  rootView.findViewById(R.id.rl_forward);
        rl_approve =  rootView.findViewById(R.id.rl_approve);
        rl_revert =  rootView.findViewById(R.id.rl_revert);
        rl_recall =  rootView.findViewById(R.id.rl_recall);

        rl_forward.setVisibility(View.GONE);
        rl_approve.setVisibility(View.GONE);
        rl_revert.setVisibility(View.GONE);
        rl_recall.setVisibility(View.GONE);

        view_forward =  rootView.findViewById(R.id.view_forward);
        view_approve =  rootView.findViewById(R.id.view_approve);
        view_revert =  rootView.findViewById(R.id.view_revert);
        view_recall =  rootView.findViewById(R.id.view_recall);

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
        recall_tv.setOnClickListener(this);

        Utils.changeLableName(context, (ViewGroup) rootView);


    }


    private void getProcurmentDetailsForView() {
        progress_bar.setVisibility(View.VISIBLE);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getProcurementViewDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progress_bar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonObject object = response.body().getAsJsonObject();
                    procurementEntity = new Gson().fromJson(object, new TypeToken<ProcurementEntity>() {
                    }.getType());
                    if (procurementEntity != null) {
                        populateData();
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
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progress_bar, t.toString());
            }
        });
    }

    private void populateData() {
        // uid_tv.setText(""+winCode);


        if (procurementEntity.isHasRecallHistory()) {
            recall_tv.setVisibility(View.VISIBLE);
        }

        wincode_tv.setText(winCode);
        work_name_tv.setText(procurementEntity.getWorkName());
        mode_of_execution_tv.setText(procurementEntity.getModeOfAllotment());
        contractor_name_tv.setText(procurementEntity.getContractorName());
        // contractorCode_tv.setText(procurementEntity.getContractorCode());
        contractor_mobile_no_tv.setText(procurementEntity.getContractorMobileNumber());

        tv_agreement_amount.setText("" + Utils.getAmount(procurementEntity.getAgreementAmount()));
        if (procurementEntity.isEmdExemption()) {
            tv_emd_exemption.setText("Yes");
            tr_dd_num.setVisibility(View.GONE);
            tr_emd_branch.setVisibility(View.GONE);
            tr_emd_date.setVisibility(View.GONE);
            tr_dd_amount.setVisibility(View.GONE);
            tr_emd_document.setVisibility(View.GONE);
        } else {
            tv_emd_exemption.setText("No");
        }

        if (procurementEntity.getTenderPercentage() < 0) {
            tv_tender_percentage.setText("" + Math.abs(procurementEntity.getTenderPercentage()) + "% Less");
        } else if (procurementEntity.getTenderPercentage() > 0) {
            tv_tender_percentage.setText("" + procurementEntity.getTenderPercentage() + "% Excess");
        } else {
            tv_tender_percentage.setText("" + procurementEntity.getTenderPercentage() + "%");
        }
        tv_emd_amount.setText("" + Utils.getAmount(procurementEntity.getEmdAmount()));
        if (procurementEntity.getEmd1DDNumber() != null) {
            tv_emd_dd_num.setText(procurementEntity.getEmd1DDNumber());
        } else {
            tv_emd_dd_num.setText("-");
        }
        if (procurementEntity.getEmd1Branch() != null) {
            tv_emd_branch.setText(procurementEntity.getEmd1Branch());
        } else {
            tv_emd_branch.setText("-");
        }
        if (procurementEntity.getEmd1Date() != 0) {
            tv_emd_date.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(procurementEntity.getEmd1Date())));
        } else {
            tv_emd_date.setText("-");
        }

        if (procurementEntity.getEmd1Amount() != 0) {
            tv_dd_amount.setText("" + Utils.getAmount(procurementEntity.getEmd1Amount()));
        } else {
            tv_dd_amount.setText("-");
        }

        if (procurementEntity.getEmd1DDScannedCopy() != null) {
            tv_emd_documents.setText(Html.fromHtml("<u>" + procurementEntity.getEmd1DDScannedCopy() + "</u>"));
            tv_emd_documents.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(IMAGE_URL + procurementEntity.getEmd1DDScannedCopy()));
                    startActivity(browserIntent);
                }
            });
        } else {
            tv_emd_documents.setText("-");
        }

        if (procurementEntity.getContractPeriod() != 0) {
            contractPeriodTv.setText(String.valueOf(procurementEntity.getContractPeriod()));
        } else {
            contractPeriodTv.setText("-");
        }
        if (procurementEntity.getDefectLiabilityPeriod() != 0) {
            defectLiabilityPeriodTv.setText(String.valueOf(procurementEntity.getDefectLiabilityPeriod()));
        } else {
            defectLiabilityPeriodTv.setText("-");
        }
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.NOM.name())&&procurementEntity.getNextApproverEmployeeId()!=null&&procurementEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
            ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.NOM.name(), winCode, procurementEntity.getEstimatedAmount(), (ViewGroup) Maincontainer, 1, "SUBMIT");
        }
        tv_advertisement_charges.setText(Utils.getAmount(procurementEntity.getAdvCharges()));

        if (procurementEntity.getCorpusFund() != 0) {
            corpusFund.setText(Utils.getAmount(procurementEntity.getCorpusFund()));
        } else {
            corpusFund.setText("-");
        }
        if (procurementEntity.getAsdAmount() != 0) {
            asdAmount.setText(Utils.getAmount(procurementEntity.getAsdAmount()));
        } else {
            asdAmount.setText("-");
        }
        if (procurementEntity.getPeriod() != 0) {
            period.setText(Utils.roundTwoDecimalsBigDec(procurementEntity.getPeriod())+"(In months)");
        } else {
            period.setText("-");
        }


		Utils.addFileNumberUI(context, winCode, procurementEntity.getFileNumber(), (ViewGroup) rootView, 4, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);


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

            case R.id.approval_logs_tv:
              showApprovalLogs(winCode);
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

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);

            String encodedImage = Utils.convertToBase64Sign(path);
            Drawable sign = Drawable.createFromPath(path);
            approvalEntity.setSignature(encodedImage);
            engineering_signature_iv.setImageDrawable(sign);
            signatureCaptured = true;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
    private void showApprovalLogs(String winCode){
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        bundle.putString("detailEstimatedId", "");
        bundle.putString("winCode", winCode);
        bundle.putString("workFlowType", "NOM");
        DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
        historyListFragment.setArguments(bundle);
        historyListFragment.setCancelable(false);
        historyListFragment.show(fragmentTransaction, "Dialog");
    }
}
