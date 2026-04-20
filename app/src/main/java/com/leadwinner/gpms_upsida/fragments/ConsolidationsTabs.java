package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ConsolidationListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ConsolidationContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.ConsolidationEntity;
import com.leadwinner.gpms_upsida.dao.entity.ContractorSummaryEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 28/03/2018.
 */

public class ConsolidationsTabs extends ListFragment {
    private View rootView;
    private Context context;
    private TextView workName_tv, workName1_tv, msg_tv, winCode_tv;
    private List<ConsolidationContractorEntity> list;
    ConsolidationListAdapter adapter;
    private ProgressDialog dialog;
    private EditText search_et;
    private ListView listView;
    ConsolidationEntity consolidationEntity;
    ContractorSummaryEntity contractorSummaryEntity;
    private ProgressBar progress_bar;
    private TextView approvedAmount_tv, remainingAmount_tv;
    private TextView mbRecordCount_tv, qcCount_tv, dprCount_tv, milestoneCount_tv, progressPercentage_tv;
    private String workName;
    private TextView paid_amount,
            outstanding_amount,
            final_amount;

    @Override
    public View onCreateView(LayoutInflater inflater1, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater1.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        listView = (ListView) rootView.findViewById(android.R.id.list);
        workName1_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        workName1_tv.setVisibility(View.GONE);
        View header = inflater1.inflate(R.layout.header_view_for_consolidation, null);
        workName_tv = (TextView) header.findViewById(R.id.work_name_tv);
        progress_bar = (ProgressBar) header.findViewById(R.id.progress_bar);
        approvedAmount_tv = (TextView) header.findViewById(R.id.approved_amount_tv);
        remainingAmount_tv = (TextView) header.findViewById(R.id.remaining_amount_tv);
        mbRecordCount_tv = (TextView) header.findViewById(R.id.mb_record_count_tv);
        qcCount_tv = (TextView) header.findViewById(R.id.qc_count_tv);
        dprCount_tv = (TextView) header.findViewById(R.id.dpr_count_tv);
        progressPercentage_tv = (TextView) header.findViewById(R.id.progress_percentage_tv);
        paid_amount = (TextView) header.findViewById(R.id.paid_amount);
        outstanding_amount = (TextView) header.findViewById(R.id.outstanding_amount);
        final_amount = (TextView) header.findViewById(R.id.final_amount);
        workName = getArguments().getString("work_name", null);
        // milestoneCount_tv=(TextView)header.findViewById(R.id.milestone_count_tv);
        workName_tv.setText("" + workName);
        listView.addHeaderView(header);

        search_et.setVisibility(View.GONE);
        winCode_tv.setVisibility(View.GONE);

        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.retendering));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getDetails();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }

        Utils.changeLableName(context,(ViewGroup)rootView);

        return rootView;

    }

    private void getDetails() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, getArguments().getString("win_code"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getconsolidationListData(mobileRequestEntity).enqueue(new Callback<ConsolidationEntity>() {
            @Override
            public void onResponse(Call<ConsolidationEntity> call, Response<ConsolidationEntity> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    consolidationEntity = response.body();
                    list = consolidationEntity.getContractorsExecutionInfo();
                    contractorSummaryEntity = consolidationEntity.getSummaryDetails();
                    if (list != null && !list.isEmpty()) {
                        adapter = new ConsolidationListAdapter(getActivity(), list, workName);
                        setListAdapter(adapter);
                        setData();
                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                } else {

                }

            }

            @Override
            public void onFailure(Call<ConsolidationEntity> call, Throwable t) {
                t.printStackTrace();

                dialog.dismiss();
            }
        });
    }

    private void setData() {
        approvedAmount_tv.setText(context.getResources().getString(R.string.approved_amount) + " : "
                + Utils.getAmount(consolidationEntity.getSummaryDetails().getTotalApprovedAmount()));
        remainingAmount_tv.setText(context.getResources().getString(R.string.executed_amount) + " : "
                + Utils.getAmount(consolidationEntity.getSummaryDetails().getTotalExecutedAmount()));
        mbRecordCount_tv.setText("" + consolidationEntity.getSummaryDetails().getMbRecordingsCount());
        qcCount_tv.setText("" + consolidationEntity.getSummaryDetails().getQcInspectionsRecordingsCount());
        dprCount_tv.setText("" + consolidationEntity.getSummaryDetails().getDprRecordingsCount());
        double res = (consolidationEntity.getSummaryDetails().getTotalExecutedAmount() / consolidationEntity.getSummaryDetails().getTotalApprovedAmount()) * 100;
        progress_bar.setProgress((int) Math.round(res));
        progressPercentage_tv.setText((int) Math.round(res) + "%");
        //milestoneCount_tv.setText(""+0);
        paid_amount.setText(context.getResources().getString(R.string.paid_amount) + " : "
                + Utils.getAmount(consolidationEntity.getSummaryDetails().getPaidAmount()));
                outstanding_amount.setText(context.getResources().getString(R.string.outstanding) + " : "
                + Utils.getAmount(consolidationEntity.getSummaryDetails().getOutstandingAmount()));
        final_amount.setText(context.getResources().getString(R.string.final_amount) + " : "
                + Utils.getAmount(consolidationEntity.getSummaryDetails().getFinalAmount()));
    }
}
