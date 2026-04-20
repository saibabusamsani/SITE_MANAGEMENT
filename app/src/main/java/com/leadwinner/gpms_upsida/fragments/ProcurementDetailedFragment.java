package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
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
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.ContractorDetailsUtils;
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

/**
 * Created by Chandana Dara on 2/7/2017.
 */
public class ProcurementDetailedFragment extends Fragment implements View.OnClickListener{

    private View rootView;
    private Context context;
    private TextView ulbname_tv, workName_tv, uid_tv, modeOfExecution_tv/* contractorName_tv, contractorMobileNo_tv, contractorCode_tv*/;
    private ProcurementEntity procurementEntity;
    private ProgressBar progressBar;
    private String winCode;

    private TextView tv_tender_number, tv_tender_percentage, tv_nit_number, tv_nit_date,
            tv_emd_dd_num, tv_emd_branch, tv_emd_date;

    private TextView tv_percentage_tv;
    private TextView emd_amount_tv;
    private TextView tv_tes, tv_fb, tv_nomination;
    private View view_tes, view_fb;
    private LinearLayout ll_tes, ll_fb, ll_nomination, ll_recall_history;
    private TextView tv_emd_amount;
    private TextView bank_guarantee_amount_tv;
    private TextView performance_guarantee_amount_tv;
    private TextView tv_advertisement_charges;
    private TextView tv_billType;
    private TableRow bill_type_tr;
    private TextView contractPeriodTv;
    private TextView defectLiabilityPeriodTv;
    private TextView corpusFund;
    private TextView asdAmount;
    private TextView period;
    private TextView contractor_name_tv;
    private LinearLayout Maincontainer;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.procurement_detailed_view, null);
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (getArguments()!=null&&getArguments().containsKey("win_code")) {
            winCode = getArguments().getString("win_code");
        }
        ((MainActivity)(context)).setAllStagesWorkWincode(winCode);
        ((MainActivity) context).setToolbarTitle(winCode);
        initializeData();
        getProcurementDetails();
        addMenuItem();
        return rootView;
    }
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }
    private void initializeData() {
        ll_recall_history = rootView.findViewById(R.id.ll_recall_history);
        ll_tes = rootView.findViewById(R.id.ll_tes);
        ll_fb = rootView.findViewById(R.id.ll_fb);
        ll_nomination = rootView.findViewById(R.id.ll_nomination);
        view_tes = rootView.findViewById(R.id.view_tes);
        view_fb = rootView.findViewById(R.id.view_fb);

        tv_tes = rootView.findViewById(R.id.tv_tes);
        tv_fb = rootView.findViewById(R.id.tv_fb);
        tv_nomination = rootView.findViewById(R.id.tv_nomination);
        emd_amount_tv = rootView.findViewById(R.id.emd_amount_tv);
        tv_emd_amount = rootView.findViewById(R.id.tv_emd_amount);
        bank_guarantee_amount_tv = rootView.findViewById(R.id.bank_guarantee_amount_tv);
        performance_guarantee_amount_tv = rootView.findViewById(R.id.performance_guarantee_amount_tv);
        tv_advertisement_charges = rootView.findViewById(R.id.tv_advertisement_charges);
        tv_billType = rootView.findViewById(R.id.tv_billType);
        bill_type_tr = rootView.findViewById(R.id.bill_type_tr);
        contractPeriodTv = rootView.findViewById(R.id.contractPeriodTv);
        defectLiabilityPeriodTv = rootView.findViewById(R.id.defectLiabilityPeriodTv);
        corpusFund = rootView.findViewById(R.id.corpusFund);
        asdAmount = rootView.findViewById(R.id.asdAmount);
        period = rootView.findViewById(R.id.period);
        contractor_name_tv = rootView.findViewById(R.id.contractor_name_tv);

        tv_tes.setOnClickListener(this);
        tv_fb.setOnClickListener(this);
        tv_nomination.setOnClickListener(this);
        ll_recall_history.setVisibility(View.GONE);
        ll_recall_history.setOnClickListener(this);

        progressBar = rootView.findViewById(R.id.progress_bar);
        workName_tv = rootView.findViewById(R.id.work_name_tv);
        ulbname_tv = rootView.findViewById(R.id.ulbname_tv);
        uid_tv = rootView.findViewById(R.id.wincode_tv);
        modeOfExecution_tv = rootView.findViewById(R.id.mode_of_execution_tv);

        tv_tender_number = rootView.findViewById(R.id.tv_tender_number);
        tv_tender_percentage = rootView.findViewById(R.id.tv_tender_percentage);
        tv_emd_amount = rootView.findViewById(R.id.tv_emd_amount);
        tv_nit_number = rootView.findViewById(R.id.tv_nit_number);
        tv_nit_date = rootView.findViewById(R.id.tv_nit_date);
        tv_emd_dd_num = rootView.findViewById(R.id.tv_emd_dd_num);
        tv_emd_branch = rootView.findViewById(R.id.tv_emd_branch);
        tv_emd_date = rootView.findViewById(R.id.tv_emd_date);
        Maincontainer = rootView.findViewById(R.id.Maincontainer);

        workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });

        Utils.changeLableName(context, (ViewGroup) rootView);

    }

    private void getProcurementDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getProcurmentDetailsForView();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getProcurmentDetailsForView() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getProcurementViewDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressBar.setVisibility(View.GONE);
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
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    private void populateData() {

        int modeOfAllotmentType = procurementEntity.getModeOfAllotmentType();
        if (modeOfAllotmentType == 3) {
            ll_tes.setVisibility(View.VISIBLE);
            view_tes.setVisibility(View.VISIBLE);
            if (procurementEntity.getTypeOfCover() == 2) {
                ll_fb.setVisibility(View.VISIBLE);
                view_fb.setVisibility(View.VISIBLE);
            }
        } else if (modeOfAllotmentType == 1) {
            ll_nomination.setVisibility(View.VISIBLE);
            // view_nomination.setVisibility(View.VISIBLE);
        } else {

        }

        if (procurementEntity.isHasRecallHistory()) {
            ll_recall_history.setVisibility(View.VISIBLE);
        }

        uid_tv.setText("" + winCode);
        if (procurementEntity.getWorkName() != null && !procurementEntity.getWorkName().isEmpty()) {
            workName_tv.setText(procurementEntity.getWorkName());
        } else {
            workName_tv.setText(" - ");
        }
        if (procurementEntity.getModeOfAllotment() != null) {
            modeOfExecution_tv.setText(procurementEntity.getModeOfAllotment());

        } else {
            modeOfExecution_tv.setText("-");

        }
        if (Utils.isEnabled(context, Utils.MODULES.BILL_TYPE)) {
            bill_type_tr.setVisibility(View.VISIBLE);
            if (procurementEntity.getBillTypeName() != null) {
                tv_billType.setText(procurementEntity.getBillTypeName());

            } else {
                tv_billType.setText("-");

            }
        }else {
            bill_type_tr.setVisibility(View.GONE);
        }


        /*contractorName_tv.setText(procurementEntity.getContractorName());
        contractorCode_tv.setText(procurementEntity.getContractorCode());
        contractorMobileNo_tv.setText(procurementEntity.getContractorMobileNumber());*/
       /* adminSactionNumber_tv.setText(procurementEntity.getAdminSanctionNumber());
        adminSanctionBy_tv.setText(procurementEntity.getAdminSanctionBy());
        adminSanctionDate_tv.setText(Utils.getStatusHistoryFormattedDate(new Date(procurementEntity.getAdminSanctionDate())));
        technicalSanctionNumber_tv.setText(procurementEntity.getTechnicalSanctionNumber());
        technicalSanctionBy_tv.setText(procurementEntity.getTechnicalSanctionBy());
        technicalSanctionDate_tv.setText(Utils.getStatusHistoryFormattedDate(new Date(procurementEntity.getTechnicalSanctionDate())));*/
        ulbname_tv.setText(procurementEntity.getUlbName());
        if (procurementEntity.getTenderNumber() != null) {
            tv_tender_number.setText(procurementEntity.getTenderNumber());
        } else {
            tv_tender_number.setText("-");
        }
        if (procurementEntity.getTenderPercentage() < 0) {
            tv_tender_percentage.setText("" + Math.abs(procurementEntity.getTenderPercentage()) + "% Less");
        } else if (procurementEntity.getTenderPercentage() > 0) {
            tv_tender_percentage.setText(procurementEntity.getTenderPercentage() + "% Excess");
        } else {
            tv_tender_percentage.setText("" + procurementEntity.getTenderPercentage() + "");
        }
        tv_emd_amount.setText(Utils.getAmount(procurementEntity.getNewEMDAmount()));
        bank_guarantee_amount_tv.setText(Utils.getAmount(procurementEntity.getBankGuranteeAmount()));
        performance_guarantee_amount_tv.setText(Utils.getAmount(procurementEntity.getPerformanceGuranteeAmount()));
        tv_advertisement_charges.setText(Utils.getAmount(procurementEntity.getAdvCharges()));
        if (procurementEntity.getNitNumber() != null) {
            tv_nit_number.setText(procurementEntity.getNitNumber());
        } else {
            tv_nit_number.setText("-");
        }

        if (procurementEntity.getNitDate() != 0) {
            tv_nit_date.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(procurementEntity.getNitDate())));
        } else {
            tv_nit_date.setText("-");
        }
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
            tv_emd_date.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(procurementEntity.getEmd1Date())));
        } else {
            tv_emd_date.setText("-");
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
        contractor_name_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContractorDetailsUtils.getContractorData(context,procurementEntity.getContractorCode());
            }
        });
        if (procurementEntity.getContractorName() != null) {
            contractor_name_tv.setText(procurementEntity.getContractorName());
        } else {
            contractor_name_tv.setText("-");
        }
            if (getArguments()!=null&&getArguments().containsKey("modeOfAllotmentType")&&getArguments().getString("employeeId").
                    equals(Utils.getLoginDetails(context).getEmployeeDesignationId())){
                ((MainActivity)context).setFromFarwordApproved(true);
                if (getArguments().getString("modeOfAllotmentType").equals("3")){
                   ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.TES.name(), winCode, procurementEntity.getEstimatedAmount(), (ViewGroup) Maincontainer, 1, "SUBMIT");

               }else if (getArguments().getString("modeOfAllotmentType").equals("1")){
                   ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.NOM.name(), winCode, procurementEntity.getEstimatedAmount(), (ViewGroup) Maincontainer, 1, "SUBMIT");
               }
           }

		Utils.addFileNumberUI(context, winCode, procurementEntity.getFileNumber(), (ViewGroup) rootView, 0, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);

    }

    @Override
    public void onClick(View view) {
        Fragment fragment = null;
        switch (view.getId()) {
            case R.id.tv_tes:
                fragment = new TESViewAllTabFragment();
                break;
            case R.id.tv_fb:
                fragment = new FinancialBiddingViewAllTabFragment();
                break;
            case R.id.tv_nomination:
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle1 = new Bundle();
                bundle1.putString("winCode", winCode);
                bundle1.putString("workFlowType", "NOM");
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle1);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");

                break;

            case R.id.ll_recall_history:
                ((MainActivity) context).setAllStagesWorkWincode(winCode);
                ((MainActivity) context).setProcurementCreated(true);
                fragment = new RecalledHistoryFragment();
                break;
        }


        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("winCode", winCode);
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        }
    }
}
