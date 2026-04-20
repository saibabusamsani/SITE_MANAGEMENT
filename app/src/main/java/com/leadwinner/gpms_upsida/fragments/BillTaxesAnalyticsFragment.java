package com.leadwinner.gpms_upsida.fragments;

import static com.leadwinner.gpms_upsida.utils.Utils.OK;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BillsTaxesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BillTaxesAnalyticsFragment extends Fragment {
    private Context context;
    private LayoutInflater inflater;
    private List<BillsTaxesEntity> billsTaxesEntities;
    private LinearLayout ll_view;
    private TextView msgTv;
    private TextView header;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        this.inflater = inflater;
        View rootView = inflater.inflate(R.layout.bill_taxes_list, container, false);
        context = getContext();

        ll_view = rootView.findViewById(R.id.ll_view);
        msgTv = rootView.findViewById(R.id.msg_tv);
        header = rootView.findViewById(R.id.header);
        msgTv.setTypeface(Typeface.DEFAULT);
        header.setTypeface(Typeface.DEFAULT);


        getData();

        return rootView;

    }

    private void getData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
            if (!loginResponseEntity.isSuperAdmin()) {
                getCumulativeTaxes(loginResponseEntity.getUlbCode());
            } else {
                getCumulativeTaxes("");
            }
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    public void getCumulativeTaxes(String ulbCode) {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, null);
        mobileRequestEntity.setUlbCode(ulbCode);
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getAllBillTaxes(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                dialog.dismiss();
                if (response.code() == OK) {
                    JsonArray object = Objects.requireNonNull(response.body()).getAsJsonArray();
                    billsTaxesEntities = new Gson().fromJson(object, new TypeToken<List<BillsTaxesEntity>>() {
                    }.getType());
                    if (billsTaxesEntities != null && !billsTaxesEntities.isEmpty()) {
                        populateData();
                    } else {
                        msgTv.setVisibility(View.VISIBLE);
                        header.setVisibility(View.GONE);
                    }
                } else {
                    msgTv.setVisibility(View.VISIBLE);
                    header.setVisibility(View.GONE);
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    public void populateData() {
        @SuppressLint("InflateParams") View footerView = inflater.inflate(R.layout.bills_boqs_list_footer, null);
        ll_view.addView(footerView);
        LinearLayout provisional_ll = footerView.findViewById(R.id.provision_ll);
        @SuppressLint("InflateParams") View provisionView1 = inflater.inflate(R.layout.provision_item, null);
        provisional_ll.addView(provisionView1);
        TextView taxes = provisionView1.findViewById(R.id.taxes);
        taxes.setTypeface(Typeface.DEFAULT);
        taxes.setVisibility(View.VISIBLE);
        for (int i = 0; i < billsTaxesEntities.size(); i++) {
            BillsTaxesEntity provisionsEntity = billsTaxesEntities.get(i);
            if (provisionsEntity.isAddition()) {
                @SuppressLint("InflateParams") View provisionView = inflater.inflate(R.layout.provision_item, null);
                provisional_ll.addView(provisionView);
                TextView name_tv = provisionView.findViewById(R.id.name_tv);
                TextView value_tv = provisionView.findViewById(R.id.value_tv);
                name_tv.setTypeface(Typeface.DEFAULT);
                value_tv.setTypeface(Typeface.DEFAULT);
                name_tv.setTextColor(context.getResources().getColor(R.color.green_dark));
                value_tv.setTextColor(context.getResources().getColor(R.color.green_dark));
                name_tv.setText(provisionsEntity.getName());
                value_tv.setText(Utils.getAmount(provisionsEntity.getTotalVal()));
            }
        }
        @SuppressLint("InflateParams") View provisionView2 = inflater.inflate(R.layout.provision_item, null);
        provisional_ll.addView(provisionView2);
        TextView deductions = provisionView2.findViewById(R.id.deductions);
        deductions.setTypeface(Typeface.DEFAULT);
        deductions.setVisibility(View.VISIBLE);
        for (int i = 0; i < billsTaxesEntities.size(); i++) {
            BillsTaxesEntity provisionsEntity = billsTaxesEntities.get(i);
            if (!provisionsEntity.isAddition()) {
                @SuppressLint("InflateParams") View provisionView = inflater.inflate(R.layout.provision_item, null);
                provisional_ll.addView(provisionView);
                TextView name_tv = provisionView.findViewById(R.id.name_tv);
                TextView value_tv = provisionView.findViewById(R.id.value_tv);
                name_tv.setTypeface(Typeface.DEFAULT);
                value_tv.setTypeface(Typeface.DEFAULT);
                name_tv.setTextColor(context.getResources().getColor(R.color.red_light));
                value_tv.setTextColor(context.getResources().getColor(R.color.red_light));
                name_tv.setText(provisionsEntity.getName());
                value_tv.setText(Utils.getAmount(provisionsEntity.getTotalVal()));
            }
        }
    }
}
