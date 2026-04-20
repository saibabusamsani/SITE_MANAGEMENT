package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.HindranceListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.HindranceRegisterEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 7/06/2018.
 */

public class ObservationsHindranceList extends ListFragment implements Toolbar.OnMenuItemClickListener {
    private View rootView;
    private Context context;
    private TextView workName_tv;
    private TextView msg_tv;
    private TextView winCode_tv;
    private List<HindranceRegisterEntity> list;
    private ProgressDialog dialog;
    private HindranceListAdapter adapter;
    private Bundle bundle;
    private EditText search_et;
    private String qcInspectionid;
    private boolean isActiveWork;
    private int pageSize = 99999;
    private int offset =0;
    String stage;
    private String mainCategory;
    private String scheme;
    private String budgetHead;
    private String wards;
    private String workStatus;
    private long strStartDate,strEndDate;
    private String sender;
    private String receiver;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);

        bundle = getArguments();
        workName_tv.setVisibility(View.GONE);
        winCode_tv.setVisibility(View.GONE);
        isActiveWork = getArguments().getBoolean("is_active_work");
        stage = getArguments().getString("stage");
        mainCategory = getArguments().getString("mainCategory");
        scheme= getArguments().getString("scheme");
        budgetHead=getArguments().getString("budgetHead");
        wards=getArguments().getString("wards");
        workStatus=getArguments().getString("workStatus" );
        strStartDate=getArguments().getLong("strStartDate");
        strEndDate=getArguments().getLong("strEndDate");
        sender=getArguments().getString("employeeNameSender");
        receiver=getArguments().getString("employeeNameReciever");
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.hindrances));
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getHindracneList();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
        search_et.setVisibility(View.GONE);
        return rootView;

    }

    private void getHindracneList() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), "");
        APIService apiService = ApiUtils.getAPIService();
        if(strStartDate != 0 || strEndDate !=0){
            mobileRequestEntity.setToDate(strEndDate);
            mobileRequestEntity.setFromDate(strStartDate);
        }else {
            mobileRequestEntity.setToDate(null);
            mobileRequestEntity.setFromDate(null);
        }
        mobileRequestEntity.setStage(stage);
        mobileRequestEntity.setPageSize(pageSize);
        mobileRequestEntity.setOffset(offset);
        mobileRequestEntity.setMainCategory(mainCategory);
        mobileRequestEntity.setWardName(wards);
        mobileRequestEntity.setBudget(budgetHead);
        mobileRequestEntity.setScheme(scheme);
        mobileRequestEntity.setStatus(workStatus);
        mobileRequestEntity.setSender(sender);
        mobileRequestEntity.setReceiver(receiver);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getFilteredWorkList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    JsonObject object = Objects.requireNonNull(response.body()).getAsJsonObject();
                    /*JsonArray arry = new Gson().fromJson(object.get("results"), new TypeToken<JsonArray>() {
                    }.getType());*/
                    JsonElement yourJson = object.get("results");
                    Type listType = new TypeToken<List<HindranceRegisterEntity>>() {}.getType();

                    list = new Gson().fromJson(yourJson, listType);
                    Log.w("Http", "" + yourJson.toString());
                    offset = Integer.parseInt(String.valueOf(object.get("offset")));
                    if (list != null && !list.isEmpty()) {
                        adapter = new HindranceListAdapter(getActivity(), list, msg_tv);
                        setListAdapter(adapter);
                        search_et.setVisibility(View.GONE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        HindranceRegisterEntity entity = (HindranceRegisterEntity) l.getItemAtPosition(position);
        if (entity.getReadStatus() == 0 && NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            Utils.changeReadStatusData(context, entity.getHindrenceReferenceNumber(), Utils.ReadStatusType.HINDRANCE_REGISTER);
        }

        Fragment fragment = new HinderanceViewFragment();
        Bundle bundle1 = new Bundle();
        bundle1.putString("id", entity.getHindrenceReferenceNumber());
        bundle1.putString("work_name", bundle.getString("work_name"));
        bundle1.putString("win_code", entity.getWinCode());
        fragment.setArguments(bundle1);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        fragment.setArguments(bundle1);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
       /* if (loginDetails.isAdmin() || loginDetails.isSuperAdmin()) {
            Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
        } else {*/
            Fragment fragment = new HindranceCreateFragment();
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(getArguments());
            transaction.replace(R.id.container, fragment);
            transaction.commit();
       // }
        return false;
    }


}
