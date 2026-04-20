package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerAdapter;
import com.leadwinner.gpms_upsida.adapters.TopTenDelayedWorksListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DelayAnalysisEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TopTenDelayedWorksEntity;
import com.leadwinner.gpms_upsida.dao.entity.UlbItem;
import com.leadwinner.gpms_upsida.dao.entity.WorkAnalyticsEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class DelayAnalysis extends Fragment implements View.OnClickListener, AdapterView.OnItemClickListener,DelayedAnalysisDialogueFragment.ULBSelected {

    // private LinearLayout milestones_ll;
    private View rootView;
    private BarChart barchart_user_dept, barchart_divisions, boqBarChart;
    private PieChart pieChart;

    private LinearLayout delay_user_dept_ll;
    private String winCode, workName;
    private WorkAnalyticsEntity analyticsEntity;
    private List<DelayAnalysisEntity> delayedByDivisions;
    private List<DelayAnalysisEntity> delayedByUserDept;
    private Context context;
    private boolean isActiveWork = false;
    private TextView delayed;
    private TextView badly_delayed;
    private TextView extremelyDelayed;
    private TextView win_code_tv;
    private TextView workname_tv;
    private List<TopTenDelayedWorksEntity> topTenDelayedWorks;
    private TopTenDelayedWorksListAdapter topTenDelayedWorksAdapter;
    ListView physical_financial_details_lv;
    private WebView wv_user_dept;
    private WebView wv_divisions;
    private TextView work_percentage_tv;
    private TextView uld_title;
    private Spinner ulb_spinner;
    private String ulbCode;
    ArrayList<UlbItem> ulbItems=new ArrayList<>();
    CustomSpinnerAdapter customSpinnerAdapter;
    private FloatingActionButton filter_fab;
    ArrayList ulbList = new ArrayList<String>();
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.delay_analysis, container, false);
        context = getActivity();

        ulb_spinner = (Spinner) rootView.findViewById(R.id.ulb_spinner);
        work_percentage_tv = (TextView)rootView.findViewById(R.id.work_percentage_tv);
        work_percentage_tv.setText(SPHelper.getSP(context, "worksLabel") + " Percentage");

        barchart_user_dept = rootView.findViewById(R.id.barchart_user_dept);
        barchart_divisions = rootView.findViewById(R.id.barchart_divisions);

        win_code_tv = rootView.findViewById(R.id.win_code_tv);
        workname_tv = rootView.findViewById(R.id.workname_tv);
        delayed = rootView.findViewById(R.id.delayed);
        badly_delayed = rootView.findViewById(R.id.badly_delayed);
        extremelyDelayed = rootView.findViewById(R.id.extremelyDelayed);
        physical_financial_details_lv = rootView.findViewById(R.id.topTenDelayedWorksList);
        delay_user_dept_ll = rootView.findViewById(R.id.delay_user_dept_ll);
        wv_divisions = (WebView) rootView.findViewById(R.id.wv_divisions);
        wv_user_dept = (WebView) rootView.findViewById(R.id.wv_user_dept);
        uld_title = (TextView) rootView.findViewById(R.id.uld_title);
        filter_fab=rootView.findViewById(R.id.filter_fab);
        physical_financial_details_lv.setOnItemClickListener(this);

        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            filter_fab.show();
        } else filter_fab.hide();
        filter_fab.setOnClickListener(this);

        win_code_tv.setText("" + SPHelper.getSP(context, "winCodeLabel"));
        workname_tv.setText("" + SPHelper.getSP(context, "workNameLabel"));
        uld_title.setText("" + SPHelper.getSP(context, "ulbLableName"));
        delay_user_dept_ll.setVisibility(View.GONE);

        setHasOptionsMenu(true);

        delayed.setOnClickListener(this);
        badly_delayed.setOnClickListener(this);
        extremelyDelayed.setOnClickListener(this);

        barchart_user_dept.setNoDataText(getString(R.string.please_wait_dialog));
        barchart_divisions.setNoDataText(getString(R.string.please_wait_dialog));

        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            ulbCode = null;
        } else {
            ulbCode = Utils.getLoginDetails(context).getUlbCode();

        }

        getAnalyticsInfo();
        getDivisionsDelayed();
        if (Utils.isEnabled(context, Utils.MODULES.CLIENT)) {
            getUserDepartmentDelayed();
            delay_user_dept_ll.setVisibility(View.VISIBLE);
        }

        getTopTenDelayedData();

        ulb_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (ulb_spinner.getSelectedItemPosition()==0||
                        ulb_spinner.getSelectedItem().toString().equals("All")) {
                    ulbCode = null;
                    getAnalyticsInfo();
                } else if (!ulb_spinner.getSelectedItem().toString().equals("All") &&
                        ulb_spinner.getSelectedItemPosition() != 0) {
                    try {
                        ulbCode = ulbItems.get(ulb_spinner.getSelectedItemPosition() - 2).getUlbCode();
                        getAnalyticsInfo();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());

                    }

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        //((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        return rootView;
    }

    private void getAnalyticsInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            /*getAnalyticsInfoTask = new GetAnalyticsInfoTask();
            getAnalyticsInfoTask.execute();*/
            getDelayedData("");
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

            pieChart.setNoDataText(getString(R.string.no_data));
//            lineChart.setNoDataText(getString(R.string.no_data));
            barchart_user_dept.setNoDataText(getString(R.string.no_data));
            barchart_divisions.setNoDataText(getString(R.string.no_data));

        }
    }

    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();
        Bundle bundle = new Bundle();

        // Define actions for each view
        actionsMap.put(R.id.work_name_tv, () ->
                Utils.showContentDialog(context, workName)
        );

        actionsMap.put(R.id.delayed, () -> {
            bundle.putInt("type", 1);
            openFragment(new DelayByMonthsViewFragment(), bundle);
        });

        actionsMap.put(R.id.badly_delayed, () -> {
            bundle.putInt("type", 2);
            openFragment(new DelayByMonthsViewFragment(), bundle);
        });

        actionsMap.put(R.id.extremelyDelayed, () -> {
            bundle.putInt("type", 3);
            openFragment(new DelayByMonthsViewFragment(), bundle);
        });

        actionsMap.put(R.id.filter_fab, () -> {
            DelayedAnalysisDialogueFragment dialog = DelayedAnalysisDialogueFragment.newInstance(
                    getString(R.string.confirmation_message), DelayAnalysis.this);
            dialog.show(getFragmentManager(), "dialog");
        });

    /* Uncomment and implement if needed
    actionsMap.put(R.id.snapshot_tv, () -> openFragment(new SnapshotFragment(), bundle));
    actionsMap.put(R.id.works_tv, () -> openFragment(new WorkDetailsGridFragment(), bundle));
    actionsMap.put(R.id.call_iv, () -> callToNumber(v.getTag().toString()));
    */

        // Execute the action associated with the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }

    private void openFragment(Fragment fragment, Bundle bundle) {
        bundle.putString("win_code", winCode);
        bundle.putString("work_name", workName);
        bundle.putBoolean("is_active_work", isActiveWork);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }


    /*@Override
    public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
        MilestoneAnalyticsEntity entity = analyticsEntity.getMileStonesList().get(e.getXIndex());
        Log.w("AnalyticsFrag", entity.toString());
        *//*RectF bounds = new RectF();
        barChart.getBarBounds((BarEntry) e);
        MPPointF position = barChart.getPosition(e, YAxis.AxisDependency.LEFT);*//*

    }

    @Override
    public void onNothingSelected() {

    }*/
    private void getDelayedData(String ulbCodeFilter) {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        if(!ulbCodeFilter.equals("")) {
            mobileRequestEntity.setUlbCode(ulbCodeFilter);
        }else
        {
            LoginResponseEntity loginResponseEntity=Utils.getLoginDetails(context);
            mobileRequestEntity.setUlbCode(loginResponseEntity.getUlbCode());
        }
        apiService.getDelayedwworks(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                dialog.dismiss();
                if (response.isSuccessful()) {
                   try {
                    JsonObject jsonObject = response.body().getAsJsonObject();
                    delayed.setText(jsonObject.get("delayed").getAsString());
                    extremelyDelayed.setText(jsonObject.get("extremelyDelayed").getAsString());
                    badly_delayed.setText(jsonObject.get("badlyDelayed").getAsString());


                       if (Utils.getLoginDetails(context).isSuperAdmin()) {
                           ulb_spinner.setVisibility(View.VISIBLE);

                           if (customSpinnerAdapter==null) {
                               ulbList.clear();
                               ulbItems=new Gson().fromJson(jsonObject.get("ulb").getAsJsonArray(),new TypeToken<List<UlbItem>>(){}.getType());
                               ulbList.add("Select " + SPHelper.getSP(context, "ulbLableName"));
                               ulbList.add("All");
                               for (UlbItem ulbItem : ulbItems) {
                                   ulbList.add(ulbItem.getName());
                               }
                                customSpinnerAdapter = new CustomSpinnerAdapter(context, ulbList);
                                ulb_spinner.setAdapter(customSpinnerAdapter);
                           }
                       } else {
                           ulb_spinner.setVisibility(View.GONE);
                       }
                   }catch (Exception e){
                       Log.e(Utils.EXCEPTION,e.toString());
                   }
                    //ulbList = new Gson().fromJson(jsonObject,new TypeToken<Ulb>(){}.getType());

                    //  Log.w("Http", jsonObject.toString());
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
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
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void getDivisionsDelayed() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getDivDelayed(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                dialog.dismiss();
                if (response.isSuccessful()) {
                    JsonArray object = response.body().getAsJsonArray();
                    delayedByDivisions = new Gson().fromJson(object, new TypeToken<List<DelayAnalysisEntity>>() {
                    }.getType());

                    showDivisiionsBarChart();

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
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
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void showDivisiionsBarChart() {

        if (delayedByDivisions != null && !delayedByDivisions.isEmpty()) {

            ArrayList<BarEntry> entries1 = new ArrayList<BarEntry>();

            ArrayList<String> labels = new ArrayList<String>();
            ArrayList<String> count = new ArrayList<String>();


            for (int i = 0; i < delayedByDivisions.size(); i++) {
                DelayAnalysisEntity entity = delayedByDivisions.get(i);
                entries1.add(new BarEntry((float) entity.getCount(), i));
                labels.add(entity.getName());
                count.add(""+entity.getCount());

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
            barchart_divisions.setData(data);
            barchart_divisions.setDescription("");
            barchart_divisions.animateXY(1000, 1000);
            barchart_divisions.invalidate();
            barchart_divisions.getLegend().setEnabled(true);   // Hide the legend
            barchart_divisions.getLegend().setTextColor(Color.WHITE);
            barchart_divisions.getAxisLeft().setTextColor(Color.WHITE);
            //   category_bc.getAxisRight().setTextColor(Color.WHITE);
            barchart_divisions.getAxisRight().setEnabled(false);
            barchart_divisions.getXAxis().setTextColor(Color.WHITE);

            String text = "<html style='background-color:rgb(0,0,0);'> <body>";

            for (int i = 0; i < labels.size(); i++) {
                text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + customColors[1] + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) +" - "+count.get(i)+ "</div></div>";
            }

            text += "</body></html>";
            wv_divisions.loadData(text, "text/html", "utf-8");

        } else {
            barchart_divisions.setNoDataText(getString(R.string.no_data));
            barchart_divisions.invalidate();
//            BOQchart_header_tv.setVisibility(View.GONE);
//            boqBarchart.setVisibility(View.GONE);
        }

        barchart_divisions.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                Bundle bundle = new Bundle();
                bundle.putString("ulbCode", delayedByDivisions.get(e.getXIndex()).getUlbCode());
                bundle.putInt("clientCode", delayedByDivisions.get(e.getXIndex()).getClientCode());

                Fragment fragment = new DelayDivisionsViewFragment();
                fragment.setArguments(bundle);

                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.container, fragment);
                transaction.addToBackStack(fragment.getClass().getName());
                transaction.commit();
            }

            @Override
            public void onNothingSelected() {

            }
        });

    }

    private void getUserDepartmentDelayed() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getUserDeptDelayed(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                  try {
                    JsonArray object = response.body().getAsJsonArray();
                    delayedByUserDept = new Gson().fromJson(object, new TypeToken<List<DelayAnalysisEntity>>() {
                    }.getType());

                    ShowUserDeptBarChart();
                  }catch (Exception e){
                      Log.e(Utils.EXCEPTION,e.toString());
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
        });
    }

    private void ShowUserDeptBarChart() {

        if (delayedByUserDept != null && !delayedByUserDept.isEmpty()) {

            ArrayList<BarEntry> entries1 = new ArrayList<BarEntry>();

            ArrayList<String> labels = new ArrayList<String>();
            ArrayList<String> count = new ArrayList<String>();

            for (int i = 0; i < delayedByUserDept.size(); i++) {
                DelayAnalysisEntity entity = delayedByUserDept.get(i);
                entries1.add(new BarEntry((float) entity.getCount(), i));
                labels.add(entity.getClientName());
                count.add(""+entity.getCount());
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
                bundle.putInt("clientCode", delayedByUserDept.get(e.getXIndex()).getClientCode());
                // int index= e.getXIndex();
                /*bundle.putInt("index",index);
                if(e.getXIndex()==0) {
                    bundle.putString("percentage", "0-30%");
                }else if(e.getXIndex()==1) {
                    bundle.putString("percentage", "30-60%");
                }else if(e.getXIndex()==2) {
                    bundle.putString("percentage", "60-90%");
                }else {
                    bundle.putString("percentage", ">90%");
                }*/
                Fragment fragment = new DelayUserDeptViewFragment();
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

    @Override
    public void selectedName(String name) {
        getDelayedData(name);
    }

    private class GetAnalyticsInfoTask extends AsyncTask<Void, Void, Void> {
        final HttpHelper netHelper = new HttpHelper(getActivity());

        @Override
        protected Void doInBackground(Void... params) {
            try {
                analyticsEntity = netHelper.getWorkAnalyticsInfo(winCode);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            Log.w("AnalyticsFrag", "WorkAnalyticsEntity : " + analyticsEntity);
            if (analyticsEntity != null) {
                //    menu.getItem(0).setEnabled(true);
                //showBOQAnalyticsPieChart();
                // showBOQAnalyticsBarChart();
                //    showBOQAnalyticsLineChart();
                // showMilestonesAnalyticsBarChart();
                //showOtherInfo();
            }
        }
    }



    private void getTopTenDelayedData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getTopTenDelayList(mobileRequestEntity).enqueue(new Callback<List<TopTenDelayedWorksEntity>>() {
            @Override
            public void onResponse(Call<List<TopTenDelayedWorksEntity>> call, Response<List<TopTenDelayedWorksEntity>> response) {
                Log.w("Http", response.toString());

                dialog.dismiss();

                if (response.code() == Utils.OK) {

                    // JsonArray jsonObject=response.body().getAsJsonArray();

                    //topTenDelayedWorks = new Gson().fromJson(jsonObject,new TypeToken<TopTenDelayedWorksEntity>(){}.getType());
                    topTenDelayedWorks = response.body();

                    if (topTenDelayedWorks != null && topTenDelayedWorks.size() > 0) {

                        Collections.reverse(topTenDelayedWorks);
                        topTenDelayedWorksAdapter = new TopTenDelayedWorksListAdapter(getActivity(), topTenDelayedWorks);
                        physical_financial_details_lv.setAdapter(topTenDelayedWorksAdapter);
                        ListAdapter listadp = physical_financial_details_lv.getAdapter();
                        if (listadp != null) {
                            int totalHeight = 0;
                            for (int i = 0; i < listadp.getCount(); i++) {
                                View listItem = listadp.getView(i, null, physical_financial_details_lv);
                                listItem.measure(0, 0);
                                totalHeight += listItem.getMeasuredHeight();
                            }
                            ViewGroup.LayoutParams params = physical_financial_details_lv.getLayoutParams();
                            params.height = totalHeight + (physical_financial_details_lv.getDividerHeight() * (listadp.getCount() - 1));
                            physical_financial_details_lv.setLayoutParams(params);
                            physical_financial_details_lv.requestLayout();
                        }

                    }


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";

                    //  msg = response.errorBody().string().toString();

                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<List<TopTenDelayedWorksEntity>> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    public void populateData() {
        topTenDelayedWorksAdapter = new TopTenDelayedWorksListAdapter(getActivity(), topTenDelayedWorks);
        physical_financial_details_lv.setAdapter(topTenDelayedWorksAdapter);
        ListAdapter listadp = physical_financial_details_lv.getAdapter();
        if (listadp != null) {
            int totalHeight = 0;
            for (int i = 0; i < listadp.getCount(); i++) {
                View listItem = listadp.getView(i, null, physical_financial_details_lv);
                listItem.measure(0, 0);
                totalHeight += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = physical_financial_details_lv.getLayoutParams();
            params.height = totalHeight + (physical_financial_details_lv.getDividerHeight() * (listadp.getCount() - 1));
            physical_financial_details_lv.setLayoutParams(params);
            physical_financial_details_lv.requestLayout();
        }

    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

        Fragment fragment = new FragmentWorksTabParent();
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.container, fragment);
        fragmentTransaction.addToBackStack(fragment.getClass().getName());
        fragmentTransaction.commit();
    }




    public void onStart() {
        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    /**
     * This methos will do a call to a given number.
     *
     * @param phoneNumber
     */
    private void callToNumber(String phoneNumber) {
        Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            // Load your data here or do network operations here
            if (workName != null) {
                ((MainActivity) context).setToolbarTitle("" + workName);
            }// to display from consolidation tabs
        }
    }

}

