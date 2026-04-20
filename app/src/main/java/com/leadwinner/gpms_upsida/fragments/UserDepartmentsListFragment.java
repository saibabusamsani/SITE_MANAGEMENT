package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.UserDepartmentListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UserDepartmentListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UserDepartmentsListFragment extends Fragment implements View.OnClickListener {

    private View rootView;
    private String ulbCode;
    private String winCode;
    private Context context;
    private boolean isActiveWork = false;
    ListView user_dept_list;
    List<UserDepartmentListEntity> userDepartmentListEntities;
    private TextView user_dept_tv;
    private BarChart barchart_user_dept;
    private WebView wv_user_dept;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.user_departments_fragment, container, false);
        context = getActivity();
        user_dept_list=rootView.findViewById(R.id.user_dept_list);
        barchart_user_dept=rootView.findViewById(R.id.barchart_user_dept);
        wv_user_dept=rootView.findViewById(R.id.wv_user_dept);

        user_dept_tv = (TextView) rootView.findViewById(R.id.client_lable_tv);

        user_dept_tv.setText("" + SPHelper.getSP(context, "clientLabel"));

        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            ulbCode = null;
        } else {
            ulbCode = Utils.getLoginDetails(context).getUlbCode();
        }
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getUserDepartmentList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }


        return rootView;
    }


    @Override
    public void onClick(View v) {
    }


    private void getUserDepartmentList() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setUlbCode(ulbCode);
        apiService.getUserDepartmentList(mobileRequestEntity).enqueue(new Callback< JsonElement>() {
            @Override
            public void onResponse(Call< JsonElement> call, Response< JsonElement> response) {

                dialog.dismiss();
                if (response.isSuccessful()) {
                   JsonArray jsonObject=response.body().getAsJsonArray();
                    userDepartmentListEntities = new Gson().fromJson(jsonObject,new TypeToken<List<UserDepartmentListEntity>>(){}.getType());
                    UserDepartmentListAdapter spillOverAnalysisListAdapter=new UserDepartmentListAdapter(context,userDepartmentListEntities,1);
                    user_dept_list.setAdapter(spillOverAnalysisListAdapter);
                    Utils.expandListView(user_dept_list);
                    ShowUserDeptBarChart();
                    //ulbList = new Gson().fromJson(jsonObject,new TypeToken<Ulb>(){}.getType());

                    //  Log.w("Http", jsonObject.toString());
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call< JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void ShowUserDeptBarChart() {

        if (userDepartmentListEntities != null && !userDepartmentListEntities.isEmpty()) {

            ArrayList<BarEntry> entries1 = new ArrayList<BarEntry>();

            ArrayList<String> labels = new ArrayList<String>();
            ArrayList<String> count = new ArrayList<String>();

            for (int i = 0; i < userDepartmentListEntities.size(); i++) {
                UserDepartmentListEntity entity = userDepartmentListEntities.get(i);
                entries1.add(new BarEntry((float) entity.getTotalWorks(), i));
                labels.add(entity.getClientName());
                count.add(""+entity.getTotalWorks());
            }
            int[] customColors = new int[5];

            customColors[0] = Color.rgb(240, 248, 0);
            customColors[1] = Color.rgb(110, 239, 241);
            customColors[2] = Color.rgb(113, 222, 136);
            customColors[3] = Color.rgb(248, 4, 0);
            customColors[4] = Color.rgb(65, 205, 16);

            BarDataSet barDataSet2 = new BarDataSet(entries1, "");
            barDataSet2.setBarSpacePercent(25f);
            barDataSet2.setColor(customColors[1]);

            ArrayList dataSets = new ArrayList();

            dataSets.add(barDataSet2);

            BarData data = new BarData(labels, dataSets); // initialize the Bardata with argument labels and dataSet<br />
            data.setValueTextColor(Color.WHITE);
            data.setDrawValues(false);
            barchart_user_dept.setData(data);
            barchart_user_dept.setDescription("");
            barchart_user_dept.animateXY(1000, 1000);
            barchart_user_dept.invalidate();
            barchart_user_dept.getLegend().setEnabled(true);   // Hide the legend
            barchart_user_dept.getLegend().setTextColor(Color.WHITE);
            barchart_user_dept.getAxisLeft().setTextColor(Color.WHITE);
            //   category_bc.getAxisRight().setTextColor(Color.WHITE);
            barchart_user_dept.getAxisRight().setEnabled(false);
            barchart_user_dept.getXAxis().setTextColor(Color.WHITE);

            String text = "<html style='background-color:rgb(0,0,0);'> <body>";

            for (int i = 0; i < labels.size(); i++) {
                text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + customColors[1] + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) +" - "+count.get(i)+ "</div></div>";
            }

            text += "</body></html>";
            wv_user_dept.loadData(text, "text/html", "utf-8");
            barchart_user_dept.setVisibleXRangeMaximum(20); // allow 20 values to be displayed at once on the x-axis, not more
            barchart_user_dept.moveViewToX(10);
        } else {
            barchart_user_dept.setNoDataText(getString(R.string.no_data));
            barchart_user_dept.invalidate();
//            BOQchart_header_tv.setVisibility(View.GONE);
//            boqBarchart.setVisibility(View.GONE);
        }

        barchart_user_dept.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                //    String typeId = firstAnalyticsEntity.getMainCategory().get(e.getXIndex()).getId();

                Bundle bundle = new Bundle();
                bundle.putInt("clientCode", userDepartmentListEntities.get(e.getXIndex()).getClientCode());
                bundle.putString("clientName",userDepartmentListEntities.get(e.getXIndex()).getClientName());

                Fragment fragment = new UserDepartmentsWiseWorksListFragment();
                fragment.setArguments(bundle);

                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.container, fragment);
                transaction.addToBackStack(fragment.getClass().getName());
                transaction.commit();
                // getInnerPagesOfUserDept();

            }

            @Override
            public void onNothingSelected() {

            }
        });

    }



}

