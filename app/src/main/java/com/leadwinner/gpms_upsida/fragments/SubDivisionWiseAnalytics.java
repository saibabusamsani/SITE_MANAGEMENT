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
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.TypewiseWorksAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.TypewiseWorkDetails;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 19/04/2018.
 */

public class SubDivisionWiseAnalytics extends Fragment {

    View view;
    Context context;
    private ProgressDialog dialog;
    private BarChart sub_division_bc,sub_category_bc;
    private WebView sub_division_wv,sub_category_wv;
    ListView works_list;
    private List<TypewiseWorkDetails> typewiseWorksList;
    private String typeName;
    private int chartType;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.sa_subdivision_analytics_tab_fragment, container, false);
            context = getActivity();
            init();
            typeName =getArguments().getString("type_name");
            chartType = getArguments().getInt("chart_type");

            ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.statistics));
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getdata();
                getTypeWiseWorkListData();
            } else {
                Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
            }
        }
        return view;
    }

    private void getdata() {

    }

    private void init() {
       // works_list = (ListView) view.findViewById(R.id.works_list);

    }
    private void getTypeWiseWorkListData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(),typeName);
        mobileRequestEntity.setType(chartType);
        APIService apiService = ApiUtils.getAPIService();
        Log.w("Http", "" + mobileRequestEntity.toString());
        apiService.getAdminTypeWiseWork(mobileRequestEntity).enqueue(new Callback<List<TypewiseWorkDetails>>() {
            @Override
            public void onResponse(Call<List<TypewiseWorkDetails>> call, Response<List<TypewiseWorkDetails>> response) {
                Log.w("Http", "" + response.toString());
                if (response.code() == Utils.OK) {
                    typewiseWorksList = response.body();
                    if (typewiseWorksList == null || typewiseWorksList.size() == 0) {
                    } else {
                        TypewiseWorksAdapter adapter = new TypewiseWorksAdapter(context, typewiseWorksList);
                        works_list.setAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) view.findViewById(android.R.id.list));
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<TypewiseWorkDetails>> call, Throwable t) {
               // Utils.failureCase(getContext(), progressBar, t.toString());
            }
        });
    }
}
