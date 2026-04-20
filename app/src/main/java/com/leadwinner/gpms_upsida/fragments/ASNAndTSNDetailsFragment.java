package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.Date;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ASNAndTSNDetailsFragment extends Fragment {

    int offset = 1;
    private View rootView;
    private Context context;
    private TextView workNameTv;
    private TextView winCodeTv;
    private TextView adminSanctionNumberTv;
    private TextView adminSanctionByTv;
    private TextView adminSanctionAmountTv;
    private TextView technicalSanctionNumberTv;
    private TextView technicalSanctionDateTv;
    private TextView technicalSanctionByTv;
    private TextView adminSanctionDateTv;
    private TextView technicalSanctionAmountTv;
    private TextView plinthAreaTv;
    private TextView csorTv;
    private String winCode;
    private DetailedEstimationsEntity entity;
    private LinearLayout iwaDetailsLl;
    private TableRow plinthAreaTr;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.asn_tsn_details, container, false);
        context = getActivity();
        workNameTv = rootView.findViewById(R.id.work_name_tv);
        winCodeTv = rootView.findViewById(R.id.win_code_tv);
        adminSanctionNumberTv = rootView.findViewById(R.id.admin_sanction_number_tv);
        adminSanctionDateTv = rootView.findViewById(R.id.admin_sanction_date_tv);
        adminSanctionByTv = rootView.findViewById(R.id.admin_sanction_by_tv);
        adminSanctionAmountTv = rootView.findViewById(R.id.admin_sanction_amount_tv);
        technicalSanctionNumberTv = rootView.findViewById(R.id.technical_sanction_number_tv);
        technicalSanctionDateTv = rootView.findViewById(R.id.technical_sanction_date_tv);
        technicalSanctionByTv = rootView.findViewById(R.id.technical_sanction_by_tv);
        technicalSanctionAmountTv = rootView.findViewById(R.id.technical_sanction_amount_tv);
        plinthAreaTv = rootView.findViewById(R.id.plinthArea_tv);
        csorTv = rootView.findViewById(R.id.csor_tv);
        iwaDetailsLl = rootView.findViewById(R.id.iwaDetailsLl);
        plinthAreaTr = rootView.findViewById(R.id.plinthArea_tr);

        TextView tsnTv = rootView.findViewById(R.id.tsn_tv);
        TextView tsnNoTv = rootView.findViewById(R.id.tsn_no_tv);
        TextView tsnDateTv = rootView.findViewById(R.id.tsn_date_tv);
        TextView tsnByTv = rootView.findViewById(R.id.tsn_by_tv);
        TextView tsnAmountTv = rootView.findViewById(R.id.tsn_amount_tv);

        TextView logTv = rootView.findViewById(R.id.log_tv);
        TextView tvAdminworks = rootView.findViewById(R.id.admin_works);
        TextView tvAdminSancNo = rootView.findViewById(R.id.tv_admin_sanc_number);
        TextView tvAdminSancDate = rootView.findViewById(R.id.tv_admin_sanc_date);
        TextView tvAdminSancBy = rootView.findViewById(R.id.tv_admin_sanc_by);
        TextView tvAdminSancAmount = rootView.findViewById(R.id.tv_admin_sanc_amount);
        logTv.setOnClickListener(v -> {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            Bundle bundle = new Bundle();
            bundle.putString("detailEstimatedId", "");
            bundle.putString("winCode", winCode);
            bundle.putString("workFlowType", "DETAILED_ESTIMATION");
            DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
            historyListFragment.setArguments(bundle);
            historyListFragment.setCancelable(false);
            historyListFragment.show(fragmentTransaction, "Dialog");
        });

        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (getArguments() != null && getArguments().containsKey("winCode")) {
            winCode = getArguments().getString("winCode");
        }
        getDeatilEstimationsEntity();

        tvAdminworks.setText(SPHelper.getSP(context, getString(R.string.adminSanctionLabel)));
        tvAdminSancNo.setText(MessageFormat.format("{0} Number ", SPHelper.getSP(context, getString(R.string.adminSanctionLabel))));
        tvAdminSancDate.setText(MessageFormat.format("{0} Date ", SPHelper.getSP(context, getString(R.string.adminSanctionLabel))));
        tvAdminSancBy.setText(MessageFormat.format("{0} By ", SPHelper.getSP(context, getString(R.string.adminSanctionLabel))));
        tvAdminSancAmount.setText(MessageFormat.format("{0} Amount ", SPHelper.getSP(context, getString(R.string.adminSanctionLabel))));

        tsnTv.setText(SPHelper.getSP(context, getString(R.string.technicalSanctionLabel)));
        tsnNoTv.setText(MessageFormat.format("{0} Number", SPHelper.getSP(context, getString(R.string.technicalSanctionLabel))));
        tsnDateTv.setText(MessageFormat.format("{0} Date", SPHelper.getSP(context, getString(R.string.technicalSanctionLabel))));
        tsnByTv.setText(MessageFormat.format("{0} By", SPHelper.getSP(context, getString(R.string.technicalSanctionLabel))));
        tsnAmountTv.setText(MessageFormat.format("{0} Amount", SPHelper.getSP(context, getString(R.string.technicalSanctionLabel))));

        ((MainActivity) context).setToolbarTitle(winCode);
        addMenuItem();
        return rootView;
    }

    public void addMenuItem() {
        AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel
                (context, winCode, Utils.MODULES.INCP.name(), R.menu.alerts_messages);

    }

    private void getDeatilEstimationsEntity() {
        if (Utils.isEnabled(context, Utils.MODULES.PA)) {
            plinthAreaTr.setVisibility(View.VISIBLE);
        } else {
            plinthAreaTr.setVisibility(View.GONE);
        }
        if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
            iwaDetailsLl.setVisibility(View.VISIBLE);
        } else {
            iwaDetailsLl.setVisibility(View.GONE);
        }
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            sendData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    public void sendData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        APIService apiService = ApiUtils.getAPIService();
        Log.e("API_called", "ASN_TSN -" + winCode + "  - " + offset + " - ");

        apiService.getIWAAndTSNDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.e("API_called", "ASN_TSN -" + response.toString());
                try {
                    if (response.isSuccessful()) {
                        Log.w("Http", "" + Objects.requireNonNull(response.body()).toString());
                        entity = new Gson().fromJson(response.body().getAsJsonObject().get("info").getAsJsonObject(), new TypeToken<DetailedEstimationsEntity>() {
                        }.getType());
                        populateData();
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = Objects.requireNonNull(response.errorBody()).string();
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    } else {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Log.w("Http", "" + t.toString());

            }
        });
    }

    private void populateData() {
        workNameTv.setText(entity.getWorkName());
        winCodeTv.setText(winCode);
        if (entity.getAdminSanctionNumber() != null) {
            adminSanctionNumberTv.setText(entity.getAdminSanctionNumber());
            if (entity.getAdminSanctionBy() != null && !entity.getAdminSanctionBy().isEmpty()) {
                adminSanctionByTv.setText(entity.getAdminSanctionBy());
            } else {
                adminSanctionByTv.setText(getString(R.string.null_data));
            }
            if (entity.getAdminSanctionDate() != 0) {
                adminSanctionDateTv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(entity.getAdminSanctionDate())));
            } else {
                adminSanctionDateTv.setText(R.string.null_data);
            }
            adminSanctionAmountTv.setText(Utils.getAmount(entity.getAdminSanctionAmount()));
        } else {
            adminSanctionNumberTv.setText(R.string.null_data);
            adminSanctionByTv.setText(R.string.null_data);
            adminSanctionDateTv.setText(R.string.null_data);
            adminSanctionAmountTv.setText(R.string.null_data);
        }

        if (entity.getTechnicalSanctionNumber() != null) {
            technicalSanctionNumberTv.setText(entity.getTechnicalSanctionNumber());
            if (entity.getTechnicalSanctionDate() != 0) {
                technicalSanctionDateTv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(entity.getTechnicalSanctionDate())));
            } else {
                technicalSanctionDateTv.setText(R.string.null_data);
            }
            if (entity.getTechnicalSanctionBy() != null && !entity.getTechnicalSanctionBy().isEmpty()) {
                technicalSanctionByTv.setText(entity.getTechnicalSanctionBy());
            } else {
                technicalSanctionByTv.setText(R.string.null_data);
            }
            technicalSanctionAmountTv.setText(Utils.getAmount(entity.getTechnicalSanctionAmount()));
            plinthAreaTv.setText(MessageFormat.format("{0}", entity.getPlinthArea()));
            csorTv.setText(entity.getCssr());

        } else {
            technicalSanctionNumberTv.setText(R.string.null_data);
            technicalSanctionDateTv.setText(R.string.null_data);
            technicalSanctionByTv.setText(R.string.null_data);
            technicalSanctionAmountTv.setText(R.string.null_data);
            plinthAreaTv.setText(R.string.null_data);
            csorTv.setText(R.string.null_data);

        }
        Utils.addFileNumberUI(context, winCode, entity.getFileNumber(), (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);

    }

}
