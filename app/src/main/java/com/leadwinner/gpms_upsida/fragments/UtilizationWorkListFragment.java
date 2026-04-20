package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.UtilizationWorksListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationWorksListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UtilizationWorkListFragment extends ListFragment {

    View view;
    Context context;
    Bundle bundle;
    private String udAsnId;
    private List<UtilizationWorksListEntity> utilizationWorksListEntities;
    private ProgressDialog dialog;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.utilization_works_list_fragment, container, false);
            context = getActivity();
            bundle = getArguments();
            TextView ulb_name_tv = view.findViewById(R.id.ulb_name_tv);
            TextView win_lbl_tv = view.findViewById(R.id.win_lbl_tv);
            TextView work_lbl_tv = view.findViewById(R.id.work_lbl_tv);
            if (bundle != null) {
                udAsnId = bundle.getString("udAsnId");
            }
            if (context != null) {
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    getData();
                } else {
                    Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
                }
                ulb_name_tv.setText(SPHelper.getSP(context,"ulbLableName"));
                win_lbl_tv.setText(SPHelper.getSP(context,"winCodeLabel"));
                work_lbl_tv.setText(SPHelper.getSP(context,"workNameLabel"));
            }
        }
        return view;
    }

    @Override
    public void onStart() {
        ((MainActivity) context).setToolbarTitle(MessageFormat.format("{0} Works List", SPHelper.getSP(context, "udAsnLabel")));
        super.onStart();
    }

    private void getData() {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, udAsnId);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getUtilizationWorksDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {

                    assert response.body() != null;
                    utilizationWorksListEntities = new Gson().fromJson(response.body().getAsJsonArray(), new TypeToken<List<UtilizationWorksListEntity>>() {
                    }.getType());

                    if (utilizationWorksListEntities != null) {
                        populateData();

                    }
                    dialog.dismiss();

                } else if (response.code() == Utils.UNAUTHORISED) {
                    dialog.dismiss();

                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        dialog.dismiss();

                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    dialog.dismiss();

                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                dialog.dismiss();

                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void populateData()
    {
      if (utilizationWorksListEntities!=null&&utilizationWorksListEntities.size()>0)
      {
         double totEstimatedContractValue=0.0;
         double totEstimatedAmount=0.0;
         double totPaidAmount=0.0;
         double totNumberOfBills=0.0;
         double agreement_amountTotla=0.0;
         double billInclusiveTaxTotal=0.0;

        for (UtilizationWorksListEntity utilizationWorksListEntity : utilizationWorksListEntities)
        {
            totEstimatedContractValue   =totEstimatedContractValue+utilizationWorksListEntity.getEstimatedContractValue();
            totEstimatedAmount          =totEstimatedAmount+utilizationWorksListEntity.getEstimatedAmount();
            totPaidAmount               =totPaidAmount+utilizationWorksListEntity.getPaidAmount();
            totNumberOfBills            =totNumberOfBills+utilizationWorksListEntity.getNumberOfBills();
            agreement_amountTotla            =agreement_amountTotla+utilizationWorksListEntity.getAgreementAmount();
            billInclusiveTaxTotal            =billInclusiveTaxTotal+utilizationWorksListEntity.getBillAmntIncTax();

        }
        UtilizationWorksListEntity utilizationWorksListEntity=new UtilizationWorksListEntity();
        utilizationWorksListEntity.setWorkName("TOTAL");
        utilizationWorksListEntity.setTotEstimatedContractValue(totEstimatedContractValue);
        utilizationWorksListEntity.setTotEstimatedAmount(totEstimatedAmount);
        utilizationWorksListEntity.setTotPaidAmount(totPaidAmount);
        utilizationWorksListEntity.setTotNumberOfBills(totNumberOfBills);
        utilizationWorksListEntity.setAgreementAmounttotal(agreement_amountTotla);
        utilizationWorksListEntity.setBillInclusiveTaxTotal(billInclusiveTaxTotal);
        utilizationWorksListEntities.add(utilizationWorksListEntity);

        UtilizationWorksListAdapter utilizationWorksListAdapter = new UtilizationWorksListAdapter(getActivity(),utilizationWorksListEntities);
        setListAdapter(utilizationWorksListAdapter);
    }
    }
}
