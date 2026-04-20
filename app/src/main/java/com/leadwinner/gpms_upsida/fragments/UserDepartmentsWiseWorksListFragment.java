package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.UserDepartmentWiseWorksListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UserDepartmentWorksListEntity;
import com.leadwinner.gpms_upsida.models.EnumUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UserDepartmentsWiseWorksListFragment extends Fragment implements
        View.OnClickListener,Callback<JsonElement> {

    private View rootView;
    private String winCode;
    private int clientCode;
    private String worksStage;
    private Context context;
    private boolean isActiveWork = false;
    ListView user_dept_list;
    List<UserDepartmentWorksListEntity> userDepartmentworksListEntities;
    private TextView winCode_workname_label;
    private TextView total_number_of_ongoing_works;
    private TextView total_number_of_completed_works;
    private TextView aggregate_percentage_completion_of_all_works;
    private TextView high_valued_works;
    private TextView user_dept_label;
    private BarChart barchart_user_dept;
    private WebView wv_user_dept;
    private ProgressDialog dialog;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.user_department_inner_page_works, container, false);
        context = getActivity();
        user_dept_list=rootView.findViewById(R.id.user_dept_list);
        barchart_user_dept=rootView.findViewById(R.id.barchart_user_dept);
        wv_user_dept=rootView.findViewById(R.id.wv_user_dept);

        winCode_workname_label = (TextView) rootView.findViewById(R.id.winCode_workname_label);
        total_number_of_ongoing_works = (TextView) rootView.findViewById(R.id.total_number_of_ongoing_works);
        total_number_of_completed_works = (TextView) rootView.findViewById(R.id.total_number_of_completed_works);
        aggregate_percentage_completion_of_all_works = (TextView) rootView.findViewById(R.id.aggregate_percentage_completion_of_all_works);
        high_valued_works = (TextView) rootView.findViewById(R.id.high_valued_works);
        user_dept_label = (TextView) rootView.findViewById(R.id.user_dept_label);

        total_number_of_ongoing_works.setOnClickListener(this);
        total_number_of_completed_works.setOnClickListener(this);
        aggregate_percentage_completion_of_all_works.setOnClickListener(this);
        high_valued_works.setOnClickListener(this);

        clientCode=getArguments().getInt("clientCode");
        winCode_workname_label.setText(SPHelper.getSP(context, "winCodeLabel")+"&" + SPHelper.getSP(context, "workNameLabel"));
        user_dept_label.setText(getArguments().getString("clientName"));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getStageWiseCount();
            getUserDepartmentList(1);

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }






        return rootView;
    }


    @Override
    public void onClick(View v) {
    switch (v.getId()){
        case R.id.total_number_of_ongoing_works:{
            worksStage= EnumUtils.WorkOrderStatus.IN_PROGRESS.name();
            getUserDepartmentList(2);
            user_dept_label.setText(getString(R.string.total_number_of_ongoing_works)+" Stage");


            break;
        }
        case R.id.total_number_of_completed_works:{
            worksStage=EnumUtils.WorkOrderStatus.COMPLETED.name();
            user_dept_label.setText(getString(R.string.total_number_of_completed_works)+" Stage");
            getUserDepartmentList(2);
            break;
        }
        case R.id.aggregate_percentage_completion_of_all_works:{
            worksStage=EnumUtils.WorkOrderStatus.INITIALIZED.name();
            user_dept_label.setText(getString(R.string.aggregate_percentage_completion_of_all_works)+" Stage");
            getUserDepartmentList(2);
            break;
        }
        case R.id.high_valued_works:{
            worksStage=EnumUtils.WorkOrderStatus.ON_HOLD.name();
            user_dept_label.setText(getString(R.string.high_valued_works)+" Stage");
            getUserDepartmentList(2);
            break;
        }
    }
    }


    private void getStageWiseCount() {
        APIService apiService = ApiUtils.getAPIService();
      //  final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setClientCode(clientCode);
        apiService.getCountOfStages(mobileRequestEntity).enqueue(new Callback< JsonElement>() {
            @Override
            public void onResponse(Call< JsonElement> call, Response< JsonElement> response) {

                if (response.isSuccessful()) {
                   JsonObject jsonObject=response.body().getAsJsonObject();
                    total_number_of_ongoing_works.setText(jsonObject.get("inProgress").getAsString());
                    total_number_of_completed_works.setText(jsonObject.get("completed").getAsString());
                    aggregate_percentage_completion_of_all_works.setText(jsonObject.get("initialized").getAsString());
                    high_valued_works.setText(jsonObject.get("onHold").getAsString());
                  //  dialog.dismiss();

                } else if (response.code() == Utils.UNAUTHORISED) {
                   // dialog.dismiss();
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    //dialog.dismiss();
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call< JsonElement> call, Throwable t) {
                t.printStackTrace();
               // dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }
    private void getUserDepartmentList(final int type){
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setClientCode(clientCode);
        if (type==1){
           apiService.getUserDepartmentWorksList(mobileRequestEntity).enqueue(this);
       }else {
            mobileRequestEntity.setUdWorkStatus(worksStage);
            apiService.getWorksListByStages(mobileRequestEntity).enqueue(this);

       }
    }



    @Override
    public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
        if (response.isSuccessful()) {
            JsonArray jsonObject=response.body().getAsJsonArray();
            userDepartmentworksListEntities = new Gson().fromJson(jsonObject,new TypeToken<List<UserDepartmentWorksListEntity>>(){}.getType());
           // Collections.reverse(userDepartmentworksListEntities);
            UserDepartmentWiseWorksListAdapter userDepartmentsWiseWorksListFragment=new UserDepartmentWiseWorksListAdapter(context,userDepartmentworksListEntities,1);
            user_dept_list.setAdapter(userDepartmentsWiseWorksListFragment);
            Utils.expandListView(user_dept_list);
            dialog.dismiss();


        } else if (response.code() == Utils.UNAUTHORISED) {
            dialog.dismiss();

            String msg = "Session expired";
            try {
                assert response.errorBody() != null;
                msg = response.errorBody().string();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            Utils.sessionExpired(context, "" + msg);
        } else {
            dialog.dismiss();

            Toast.makeText(context,
                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    @Override
    public void onFailure(Call<JsonElement> call, Throwable t) {
        t.printStackTrace();
        dialog.dismiss();
        Toast.makeText(context,
                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                .show();
    }


}

