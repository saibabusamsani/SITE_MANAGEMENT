 package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FundRecievedListItem;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationReportViewEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.Serializable;
import java.text.MessageFormat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UtilizationReportViewFragment extends Fragment implements View.OnClickListener {
    View view;
    Context context;
    private Bundle bundle;
    private String winCode;
    private String udAsnNumber;
    //    private ProgressBar progressBar;
    private UtilizationReportViewEntity utilizationReportViewEntity;
    private TextView work_name_tv;
    private TextView wincode_tv;
    private TextView total_funds_allocated;
    private TextView total_funds_yet_recieved;
    private TextView total_bills_paid;
    private TextView total_funds_surrended;
    private TextView total_balance;
    private TextView go_order_details;
    private TextView NetFundrecived;
    private TextView go_order_number_tv;
    private TextView go_order_number;
    private TextView go_order_date_tv;
    private TextView go_order_date;
    private TextView yearOfSanction_tv;
    private TextView go_order_amount_tv;
    private TextView go_order_amount;
    private TextView description_tv;
    private TableRow workName;
    private TableRow winCodetable;
    private ProgressDialog dialog;
    private String udAsnId;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.utilization_report_view_fragment, container, false);
            context = getActivity();
            bundle = getArguments();
            init();
            if (bundle != null && bundle.containsKey("winCode")) {
                winCode = bundle.getString("winCode");
            }if (bundle != null && bundle.containsKey("udAsnNumber")) {
                udAsnNumber = bundle.getString("udAsnNumber");
                workName.setVisibility(View.GONE);
                winCodetable.setVisibility(View.GONE);
            }
            udAsnId=bundle.getString("udAsnId");
            if (context != null) {
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    getData();
                } else {
                    Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
                }
            }

        }
        Utils.changeLableName(context, (ViewGroup) view);

        return view;
    }

    @Override
    public void onStart() {
        ((MainActivity) context).setToolbarTitle(context.getString(R.string.utilization_report));
        super.onStart();
    }

    private void init() {
        work_name_tv = view.findViewById(R.id.work_name_tv);
        wincode_tv = view.findViewById(R.id.wincode_tv);
        total_funds_allocated = view.findViewById(R.id.total_funds_allocated);
        total_funds_yet_recieved = view.findViewById(R.id.total_funds_yet_recieved);
        total_bills_paid = view.findViewById(R.id.total_bills_paid);
        total_funds_surrended = view.findViewById(R.id.total_funds_surrended);
        total_balance = view.findViewById(R.id.total_balance);
        NetFundrecived = view.findViewById(R.id.netFundrecived);
        go_order_details = view.findViewById(R.id.go_order_details);
        go_order_number_tv = view.findViewById(R.id.go_order_number_tv);
        go_order_number = view.findViewById(R.id.go_order_number);
        go_order_date_tv = view.findViewById(R.id.go_order_date_tv);
        go_order_date = view.findViewById(R.id.go_order_date);
        yearOfSanction_tv = view.findViewById(R.id.yearOfSanction_tv);
        go_order_amount_tv = view.findViewById(R.id.go_order_amount_tv);
        go_order_amount = view.findViewById(R.id.go_order_amount);
        description_tv = view.findViewById(R.id.description_tv);
        workName=view.findViewById(R.id.workName);
        winCodetable=view.findViewById(R.id.winCodeTable);
        TextView view_funds_list_tv = view.findViewById(R.id.view_funds_list_tv);
        TextView view_works_list_tv = view.findViewById(R.id.view_works_list_tv);
        view_funds_list_tv.setOnClickListener(this);
        view_works_list_tv.setOnClickListener(this);
    }

    private void getData() {
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        if (bundle != null) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
            mobileRequestEntity.setUdAsnNumber(udAsnNumber);
            mobileRequestEntity.setUdAsnId(udAsnId);

            apiService.getUtilizationReportsDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
                @Override
                public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
//                    progressBar.setVisibility(View.GONE);
                    Log.d("utilizationTab", "onResponse: "+response.body());
                    if (response.isSuccessful()) {
                        try {
                            if (response.body() != null) {
                                Log.d("utilizationTab1", "onResponse: "+response.body());
                                utilizationReportViewEntity = new Gson().fromJson(response.body().getAsJsonObject(), new TypeToken<UtilizationReportViewEntity>() {
                                }.getType());
                                populateData();
                                dialog.dismiss();
                            }

                        } catch (Exception e) {
                            dialog.dismiss();
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        dialog.dismiss();
                        String msg = "Session expired";
                        try {
                            if (response.errorBody() != null) {
                                msg = response.errorBody().string();
                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    } else {
                        dialog.dismiss();
                        Toast.makeText(context,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                }

                @Override
                public void onFailure(Call<JsonElement> call, Throwable t) {
                    dialog.dismiss();

                    Toast.makeText(context,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
//                    progressBar.setVisibility(View.GONE);
                }
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    private void populateData() {
        double recievedAmount = 0;
        double surrendedAmount = 0;
        for (FundRecievedListItem fundRecievedListItem : utilizationReportViewEntity.getFundRecievedList()) {
            if (fundRecievedListItem.isIsSurrended()) {
                surrendedAmount += fundRecievedListItem.getAllocatedAmount();
            } else {
                recievedAmount += fundRecievedListItem.getAllocatedAmount();
            }
        }
        double netFund=recievedAmount-surrendedAmount;
        work_name_tv.setText(utilizationReportViewEntity.getAsnView().getWorkName());
        wincode_tv.setText(utilizationReportViewEntity.getAsnView().getWinCode());
        total_funds_allocated.setText(Utils.getAmount(recievedAmount));
        total_bills_paid.setText(Utils.getAmount(utilizationReportViewEntity.getFundDetails().getPaidAmount()));
        total_funds_yet_recieved.setText(Utils.getAmount(utilizationReportViewEntity.getAsnView().getUdAsnAmount() - netFund));
        total_funds_surrended.setText(Utils.getAmount(surrendedAmount));
        NetFundrecived.setText(Utils.getAmount(netFund));
        total_balance.setText(Utils.getAmount((recievedAmount - surrendedAmount)-(utilizationReportViewEntity.getFundDetails().getPaidAmount())));
        go_order_details.setText(MessageFormat.format("{0} Details", SPHelper.getSP(context, "udAsnLabel")));
        go_order_number_tv.setText(MessageFormat.format("{0} Number", SPHelper.getSP(context, "udAsnLabel")));
        go_order_number.setText(utilizationReportViewEntity.getAsnView().getUdAsnNumber());
        go_order_date_tv.setText(MessageFormat.format("{0} Date", SPHelper.getSP(context, "udAsnLabel")));
        go_order_date.setText(DateAndTimeUtils.getTotalDateFormatted(utilizationReportViewEntity.getAsnView().getUdAsnDate()));
        yearOfSanction_tv.setText(utilizationReportViewEntity.getAsnView().getYearOfSanction());
        go_order_amount_tv.setText(MessageFormat.format("{0} Amount", SPHelper.getSP(context, "udAsnLabel")));
        go_order_amount.setText(Utils.getAmount(utilizationReportViewEntity.getAsnView().getUdAsnAmount()));
        description_tv.setText(utilizationReportViewEntity.getAsnView().getDescription());
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        switch (v.getId()) {
            case R.id.view_funds_list_tv:
                bundle.putSerializable("fundRecievedList", (Serializable) utilizationReportViewEntity.getFundRecievedList());
                fragment = new UtilizationFundsViewFragment();
                break;
            case R.id.view_works_list_tv:
                if(utilizationReportViewEntity.getAsnView().getId()!=null) {
                    bundle.putString("udAsnId", utilizationReportViewEntity.getAsnView().getId());
                }else
                {
                    Toast.makeText(context,getString(R.string.toast_login_failure),Toast.LENGTH_SHORT).show();
                }
                fragment = new UtilizationWorkListFragment();
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + v.getId());
        }
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        if (fragment != null) {
            String backStackName = fragment.getClass().getName();
            fragment.setArguments(bundle);
            transaction.addToBackStack(backStackName);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }
}
