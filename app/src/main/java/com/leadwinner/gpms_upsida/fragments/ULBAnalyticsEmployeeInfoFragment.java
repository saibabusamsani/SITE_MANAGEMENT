package com.leadwinner.gpms_upsida.fragments;

import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ULBAnalyticsEmployeeInfoListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWorkStatusAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsEmployeeEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class ULBAnalyticsEmployeeInfoFragment extends ListFragment {

    private View rootView;
    private ProgressBar progressBar;
    private TextView header_tv;
    private String ulbId;

    private ULBAnalyticsEmployeeEntity secondAnalyticsEntity;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        header_tv = (TextView) rootView.findViewById(R.id.header_tv);


        ulbId = getArguments().getString("ulb_id");


        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getSecondAnalyticsData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        return rootView;
    }
    private void getSecondAnalyticsData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(),ulbId);
        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);
        apiService.getWorkEmployeeData(mobileRequestEntity).enqueue(new Callback<ULBAnalyticsEmployeeEntity>() {
            @Override
            public void onResponse(Call<ULBAnalyticsEmployeeEntity> call, Response<ULBAnalyticsEmployeeEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    secondAnalyticsEntity = response.body();
                    if (secondAnalyticsEntity != null) {

                        List<EmployeeWorkStatusAnalyticsEntity> employeeInfoList = secondAnalyticsEntity.getEmployeeWorkStatus();

                        header_tv.setText(Html.fromHtml("<u>Employee Info for " +  getArguments().getString("circle_name") + "</u>"));
                        header_tv.setVisibility(View.VISIBLE);

                        ULBAnalyticsEmployeeInfoListAdapter adapter = new ULBAnalyticsEmployeeInfoListAdapter(getActivity(), employeeInfoList, ulbId);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));

                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(getContext(),""+msg);
                }  else {
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ULBAnalyticsEmployeeEntity> call, Throwable t) {
               // Utils.failureCase(getContext(), progressBar, t.toString());
            }
        });
    }

    private class GetSecondAnalyticsInfoTask extends AsyncTask<Void, Void, Void> {
        final HttpHelper netHelper = new HttpHelper(getActivity());

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressBar.setVisibility(View.VISIBLE);
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                secondAnalyticsEntity = netHelper.getEmployeeULBAnalyticsInfo(ulbId);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressBar.setVisibility(View.GONE);
            try {

                if (secondAnalyticsEntity != null) {

                    List<EmployeeWorkStatusAnalyticsEntity> employeeInfoList = secondAnalyticsEntity.getEmployeeWorkStatus();



                    ULBAnalyticsEmployeeInfoListAdapter adapter = new ULBAnalyticsEmployeeInfoListAdapter(getActivity(), employeeInfoList, ulbId);
                    setListAdapter(adapter);
                    Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
    }

}
