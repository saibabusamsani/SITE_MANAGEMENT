package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BillOrWorkSlipsAmountListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BillOrWorkSlipsAmountEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WorkSlipTotalBillApprovedFragment extends ListFragment {

    View view;
    Context context;
    String winCode;
    int type;
    TextView msg_tv;
    private ProgressDialog dialog;
    private List<BillOrWorkSlipsAmountEntity> billOrWorkSlipsAmountEntities;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            context = getActivity();
            view = inflater.inflate(R.layout.general_list, container, false);
            msg_tv = view.findViewById(R.id.msg_tv);
            if (getArguments() != null) {
                winCode = getArguments().getString("winCode");
                type = getArguments().getInt("type");
            }
            getData();
        }
        return view;
    }

    @Override
    public void onStart() {
        if(type==1){
            ((MainActivity) context).setToolbarTitle("All Bills Amount Details");
        }else{
            ((MainActivity) context).setToolbarTitle("All Workslips Amount Details");
        }

        super.onStart();
    }

    private void getData() {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), "");
        mobileRequestEntity.setWinCode(winCode);
        mobileRequestEntity.setType(type);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getBillsOrWorkSlipsAmount(mobileRequestEntity).enqueue(new Callback<List<BillOrWorkSlipsAmountEntity>>() {
            @Override
            public void onResponse(Call<List<BillOrWorkSlipsAmountEntity>> call, Response<List<BillOrWorkSlipsAmountEntity>> response) {
                if (response.isSuccessful()) {
                    {
                        if (response.body() != null) {
                            billOrWorkSlipsAmountEntities = response.body();
                            if (billOrWorkSlipsAmountEntities.size() == 0) {
                                msg_tv.setVisibility(View.VISIBLE);
                                setListAdapter(null);
                            } else {
                                msg_tv.setVisibility(View.GONE);
                                BillOrWorkSlipsAmountListAdapter billOrWorkSlipsAmountListAdapter = new BillOrWorkSlipsAmountListAdapter(context, billOrWorkSlipsAmountEntities,type);
                                setListAdapter(billOrWorkSlipsAmountListAdapter);
                            }
                            dialog.dismiss();
                        } else if (response.code() == Utils.UNAUTHORISED) {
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
                            Toast.makeText(context,
                                    getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();
                        }
                    }
                }
                dialog.dismiss();
            }

            @Override
            public void onFailure(Call<List<BillOrWorkSlipsAmountEntity>> call, Throwable t) {
                dialog.dismiss();
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }
}

