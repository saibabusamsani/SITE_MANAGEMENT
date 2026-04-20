package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkslipViewEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.Serializable;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WorkslipDetailedFragment extends Fragment implements View.OnClickListener {

    private TextView name_tv, tv_winCode, bill_no_tv, submitted_by_tv, status_tv, admin_sanction_amt_tv,
            technical_sanction_Amt_tv, ecv_tv, total_executed_amount_tv, on_asn_tv, on_tsn_tv, on_ecv_tv, agreement_amount_tv, tot_bill_apprvd_amt, tot_wrkslp_apprvd_amt;

    private Button detailed_view_btn;
    private LinearLayout functionaries_ll;
    private ProgressBar progressBar;
    private WorkslipViewEntity workslipViewEntity;
    private String winCode;
    private String workslipRefNumber;
    private Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_workslip_details, container, false);
        name_tv = (TextView) rootView.findViewById(R.id.name_tv);
        tv_winCode = (TextView) rootView.findViewById(R.id.tv_winCode);
        bill_no_tv = (TextView) rootView.findViewById(R.id.bill_no_tv);
        submitted_by_tv = (TextView) rootView.findViewById(R.id.submitted_by_tv);
        status_tv = (TextView) rootView.findViewById(R.id.status_tv);
        admin_sanction_amt_tv = (TextView) rootView.findViewById(R.id.admin_sanction_amt_tv);
        technical_sanction_Amt_tv = (TextView) rootView.findViewById(R.id.technical_sanction_Amt_tv);
        ecv_tv = (TextView) rootView.findViewById(R.id.ecv_tv);
        total_executed_amount_tv = (TextView) rootView.findViewById(R.id.total_executed_amount_tv);
        on_asn_tv = (TextView) rootView.findViewById(R.id.on_asn_tv);
        on_tsn_tv = (TextView) rootView.findViewById(R.id.on_tsn_tv);
        on_ecv_tv = (TextView) rootView.findViewById(R.id.on_ecv_tv);
        agreement_amount_tv = (TextView) rootView.findViewById(R.id.agreement_amount_tv);
        tot_bill_apprvd_amt = (TextView) rootView.findViewById(R.id.tot_bill_apprvd_amt);
        tot_wrkslp_apprvd_amt = (TextView) rootView.findViewById(R.id.tot_wrkslp_apprvd_amt);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        detailed_view_btn = (Button) rootView.findViewById(R.id.detailed_view_btn);
        context = getActivity();
        winCode = getArguments().getString("win_code", null);
        if (getArguments() != null && getArguments().containsKey("workslipRefNumber")) {
            workslipRefNumber = getArguments().getString("workslipRefNumber", null);
        }

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getWorksInfo();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }

        detailed_view_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Fragment fragment = new WorkslipDetailsBOQViewFragment();

                Bundle bundle = new Bundle();
                bundle.putString("winCode", winCode);
                bundle.putString("bill_num", workslipViewEntity.getWorkSlipView().getBillNumber());
                bundle.putFloat("tenderPercentage", 0);
                bundle.putBoolean("isFromWorkslip", true);
                bundle.putSerializable("billView", null);
                bundle.putSerializable("workSlipList", (Serializable) workslipViewEntity.getWorkSlipBoqs());
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.addToBackStack(fragment.getClass().getName());
                fragmentTransaction.commit();

            }
        });
        tot_bill_apprvd_amt.setOnClickListener(this);
        tot_wrkslp_apprvd_amt.setOnClickListener(this);
        Utils.checkModuleVisibility(context, (ViewGroup) rootView);
        return rootView;
    }


    private void getWorksInfo() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), workslipRefNumber);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getWorkslipDetails(mobileRequestEntity).enqueue(new Callback<WorkslipViewEntity>() {
            @Override
            public void onResponse(Call<WorkslipViewEntity> call, Response<WorkslipViewEntity> response) {
                // Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    workslipViewEntity = response.body();
                    try {
                        if (workslipViewEntity != null) {
                            populateData();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null)
                            msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
            }

            @Override
            public void onFailure(Call<WorkslipViewEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });

    }

    private void populateData() {
        progressBar.setVisibility(View.GONE);
        ((MainActivity) context).setToolbarTitle("" + workslipViewEntity.getWorkSlipView().getWorkName());
        name_tv.setText(workslipViewEntity.getWorkSlipView().getWorkName());
        ecv_tv.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getEstimatedContractValue()));
        tv_winCode.setText(winCode);
        bill_no_tv.setText(getArguments().getString("bill_num"));
        submitted_by_tv.setText(getArguments().getString("empDetails"));

        status_tv.setText(getArguments().getString("status"));
        admin_sanction_amt_tv.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getAdminSanctionAmount()));
        technical_sanction_Amt_tv.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getTechnicalSanctionAmount()));
        ecv_tv.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getEstimatedContractValue()));
        total_executed_amount_tv.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getTotalExecutedAmount()));

        if (!Double.isInfinite(workslipViewEntity.getWorkSlipView().getAsnPercentage())) {
            if (workslipViewEntity.getWorkSlipView().getAsnPercentage() < 0) {
                on_asn_tv.setText("" + Math.abs(Utils.roundTwoDecimalsBigDec(workslipViewEntity.getWorkSlipView().getAsnPercentage())) + "% Less");
            } else if (workslipViewEntity.getWorkSlipView().getAsnPercentage() > 0) {
                on_asn_tv.setText("" + Utils.roundTwoDecimalsBigDec(workslipViewEntity.getWorkSlipView().getAsnPercentage()) + "% Excess");
            } else {
                on_asn_tv.setText("-");
            }
        } else {
            on_asn_tv.setText("-");
        }
        if (!Double.isInfinite(workslipViewEntity.getWorkSlipView().getTsnPercentage())) {
            if (workslipViewEntity.getWorkSlipView().getTsnPercentage() < 0) {
                on_tsn_tv.setText("" + Math.abs(Utils.roundTwoDecimalsBigDec(workslipViewEntity.getWorkSlipView().getTsnPercentage())) + "% Less");
            } else if (workslipViewEntity.getWorkSlipView().getTsnPercentage() > 0) {
                on_tsn_tv.setText("" + Utils.roundTwoDecimalsBigDec(workslipViewEntity.getWorkSlipView().getTsnPercentage()) + "% Excess");
            } else {
                on_tsn_tv.setText("-");
            }
        } else {
            on_tsn_tv.setText("-");
        }
        if (workslipViewEntity.getWorkSlipView().getEcvPercentage() < 0) {
            on_ecv_tv.setText("" + Math.abs(Utils.roundTwoDecimalsBigDec(workslipViewEntity.getWorkSlipView().getEcvPercentage())) + "% Less");
        } else if (workslipViewEntity.getWorkSlipView().getEcvPercentage() > 0) {
            on_ecv_tv.setText("" + Utils.roundTwoDecimalsBigDec(workslipViewEntity.getWorkSlipView().getEcvPercentage()) + "% Excess");
        } else {
            on_ecv_tv.setText("-" + workslipViewEntity.getWorkSlipView().getEcvPercentage() + "");
        }
        agreement_amount_tv.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getAgreementAmount()));
        tot_bill_apprvd_amt.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getFinalAmount()));
        tot_wrkslp_apprvd_amt.setText(Utils.getAmount(workslipViewEntity.getWorkSlipView().getTotalWorkslipAmount()));
    }

    @Override
    public void onClick(View v) {
        Fragment fragment = new WorkSlipTotalBillApprovedFragment();
        Bundle bundle = new Bundle();
        bundle.putString("winCode", workslipViewEntity.getWorkSlipView().getWinCode());
        switch (v.getId()) {
            case R.id.tot_bill_apprvd_amt:
                bundle.putInt("type", 1);
                break;
            case R.id.tot_wrkslp_apprvd_amt:
                bundle.putInt("type", 2);
                break;

        }
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        fragment.setArguments(bundle);
        transaction.addToBackStack(backStackName);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }
}
