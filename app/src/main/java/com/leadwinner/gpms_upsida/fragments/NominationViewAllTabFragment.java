package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.network.HttpHelper.IMAGE_URL;

public class NominationViewAllTabFragment extends Fragment implements View.OnClickListener {
    private View rootView;
    private Context context;
    private TextView ulbname_tv, workName_tv, uid_tv, modeOfExecution_tv, contractorName_tv, contractorMobileNo_tv, contractorCode_tv;
    private ProcurementEntity procurementEntity;
    private ProgressBar progressBar;
    private String winCode;
    private ProgressDialog progressDialog;


    private TextView comments_tv, status_tv, employee_tv, other_tv, approval_logs_tv, approval_logs_tv1,
            contractor_tv, tv_emd_date, designation_tv, tv_emd_branch, tv_emd_dd_num, tv_emd_exemption, tv_agreement_amount,
            tv_emd_amount, tv_tender_percentage, contractor_mobile_no_tv, contractor_name_tv, mode_of_execution_tv,
            wincode_tv, work_name_tv, tv_dd_amount;

    private ProgressBar progress_bar;

    LoginResponseEntity loginDetails;

    APIService apiService;
    private TextView tv_forward_lable;
    String btnStatus = "Submit";
    private LinearLayout recall_tv;
    private TableRow tr_dd_num, tr_emd_branch, tr_emd_date, tr_dd_amount;
    private TableRow tr_emd_document;
    private TextView tv_emd_documents;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.nomination_detailed_alltab_view, null);
        loginDetails = Utils.getLoginDetails(context);
        initializeData();
        apiService = ApiUtils.getAPIService();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getProcurmentDetailsForView();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.nomination));

        Utils.changeLableName(context,(ViewGroup) rootView);
        addMenuItem();
        return rootView;
    }
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }

    private void initializeData() {

        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (winCode.isEmpty()) {
            winCode = getArguments().getString("winCode");
        }
        tr_emd_document = (TableRow) rootView.findViewById(R.id.tr_emd_document);
        tv_emd_documents = (TextView) rootView.findViewById(R.id.tv_emd_documents);

        tv_dd_amount = (TextView) rootView.findViewById(R.id.tv_dd_amount);
        tr_dd_amount = (TableRow) rootView.findViewById(R.id.tr_dd_amount);

        tr_dd_num = (TableRow) rootView.findViewById(R.id.tr_dd_num);
        tr_emd_branch = (TableRow) rootView.findViewById(R.id.tr_emd_branch);
        tr_emd_date = (TableRow) rootView.findViewById(R.id.tr_emd_date);
        tv_forward_lable = (TextView) rootView.findViewById(R.id.tv_forward_lable);
        recall_tv = (LinearLayout) rootView.findViewById(R.id.recall_tv);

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

        work_name_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });

        approval_logs_tv.setOnClickListener(this);
        // documents_tv.setOnClickListener(this);
        other_tv.setOnClickListener(this);
        other_tv.setVisibility(View.GONE);
        recall_tv.setOnClickListener(this);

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
            tv_emd_documents.setText(Html.fromHtml("<u>"+procurementEntity.getEmd1DDScannedCopy()+"</u>"));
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

                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle1 = new Bundle();
                bundle1.putString("winCode", winCode);
                bundle1.putString("workFlowType", "nomination");
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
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
