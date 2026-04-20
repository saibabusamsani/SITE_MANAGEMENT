package com.leadwinner.gpms_upsida.fragments;

import static com.leadwinner.gpms_upsida.utils.Utils.OK;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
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
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BillsTaxesEntity;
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

public class BillTaxesFragment extends Fragment {
    private Context context;
    private String winCode;
    private LayoutInflater inflater;
    private List<BillsTaxesEntity> billsTaxesEntities;
    private LinearLayout ll_view;
    private TextView msgTv;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        this.inflater = inflater;
        View rootView = inflater.inflate(R.layout.bill_taxes_list, container, false);
        context = getContext();
        winCode = getArguments().getString("winCode");
        ll_view = rootView.findViewById(R.id.ll_view);
        msgTv = rootView.findViewById(R.id.msg_tv);
        msgTv.setTypeface(Typeface.DEFAULT);
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.billsTaxes));
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(context))) {
            getCumulativeTaxes();
        }
        return rootView;
    }

    public void getCumulativeTaxes() {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, null);
        mobileRequestEntity.setWinCode(winCode);
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getCumulativeTaxesData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                dialog.dismiss();
                if (response.code() == OK) {
                    JsonArray object = response.body().getAsJsonArray();
                    billsTaxesEntities = new Gson().fromJson(object, new TypeToken<List<BillsTaxesEntity>>() {
                    }.getType());
                    if (billsTaxesEntities != null && !billsTaxesEntities.isEmpty()) {
                        populateData();
                    } else {
                        msgTv.setVisibility(View.VISIBLE);
                    }
                } else {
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
        View footerView = inflater.inflate(R.layout.bills_boqs_list_footer, null);
        ll_view.addView(footerView);
        LinearLayout provisional_ll = footerView.findViewById(R.id.provision_ll);
        View provisionView1 = inflater.inflate(R.layout.provision_item, null);
        provisional_ll.addView(provisionView1);
        TextView taxes = provisionView1.findViewById(R.id.taxes);
        taxes.setTypeface(Typeface.DEFAULT);
        taxes.setVisibility(View.VISIBLE);
        for (int i = 0; i < billsTaxesEntities.size(); i++) {
            BillsTaxesEntity provisionsEntity = billsTaxesEntities.get(i);
            if (provisionsEntity.isAddition()) {
                View provisionView = inflater.inflate(R.layout.provision_item, null);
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
        View provisionView2 = inflater.inflate(R.layout.provision_item, null);
        provisional_ll.addView(provisionView2);
        TextView deductions = provisionView2.findViewById(R.id.deductions);
        deductions.setTypeface(Typeface.DEFAULT);
        deductions.setVisibility(View.VISIBLE);
        for (int i = 0; i < billsTaxesEntities.size(); i++) {
            BillsTaxesEntity provisionsEntity = billsTaxesEntities.get(i);
            if (!provisionsEntity.isAddition()) {
                View provisionView = inflater.inflate(R.layout.provision_item, null);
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
