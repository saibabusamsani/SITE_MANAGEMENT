package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESContractorAnalyticsEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CustomValueFormatter;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContractorAnalyticsFragment extends Fragment implements View.OnClickListener {

    private Context context;
    View view;

    private ProgressDialog progressDialog;
    APIService apiService;
    private String contractorCode;

    private com.github.mikephil.charting.charts.PieChart work_status_pc;
    private com.github.mikephil.charting.charts.HorizontalBarChart amount_wise_hbc;
    private com.github.mikephil.charting.charts.BarChart scheme_wise_bc;
    private WebView scheme_wise_wb, work_status_wb, amount_wise_wb;
    private TextView total_works_tv, work_in_progress_tv, less_tender_works_tv, excess_tender_works_tv;
    private LinearLayout analytics_ll;
    private TESContractorAnalyticsEntity responseEtity;
    private TextView contractor_name_tv;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.tes_contractor_analytics_fragment, container, false);
        context = getActivity();
        init();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.contractor_observation));
        apiService = ApiUtils.getAPIService();
        contractorCode = getArguments().getString("contractorCode");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getContractorAnalticsData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        // showTableData();
        // populateData();
        return view;
    }

    private void getContractorAnalticsData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setContractorCode(contractorCode);
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getContractorAnalticsData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    if (response != null) {
                        JsonObject result = response.body().getAsJsonObject();

                        responseEtity = new Gson().fromJson(result, new TypeToken<TESContractorAnalyticsEntity>() {
                        }.getType());

                        populateData();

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
                //Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }

    private void populateData() {

        total_works_tv.setText("" + responseEtity.getTotalWorks());
        work_in_progress_tv.setText("" + responseEtity.getInProgressWorks());
        less_tender_works_tv.setText("" + responseEtity.getLessTenderWorks());
        excess_tender_works_tv.setText("" + responseEtity.getExcessTenderWorks());
        contractor_name_tv.setText("" + responseEtity.getContractorName());

        if (responseEtity.getSchemeWiseContractorWorks() != null) {
            showSchemeWiseInfo();
        }
        if (responseEtity.getStatusWiseContractorWorks() != null) {
            showPieChart();
        } else {
            work_status_pc.setNoDataText(getString(R.string.no_data));
            work_status_pc.invalidate();
        }
        if (responseEtity.getAmountWiseContractorWorks() != null) {
            showFundTypeAnalyticsHorizontalBarChart();
        } else {
            amount_wise_hbc.setNoDataText(getString(R.string.no_data));
            amount_wise_hbc.invalidate();
        }
    }

    private void showPieChart() {
        ArrayList<Entry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        try {
            for (int i = 0; i < responseEtity.getStatusWiseContractorWorks().size(); i++) {
            // ChartDataEntity chartDataEntity = chartDataList.get(i);
            //  float typePercentage = ((float) chartDataEntity.getNoOfWorks() / firstAnalyticsEntity.getWorkStages().getWorkOrders()) * 100;

               if (!responseEtity.getStatusWiseContractorWorks().get(i).isJsonNull()){
                   if (!responseEtity.getStatusWiseContractorWorks().get(i).getAsJsonObject().get("count").isJsonNull()){
                       entries.add(new Entry((float) responseEtity.getStatusWiseContractorWorks().get(i).getAsJsonObject().get("count").getAsInt(), i));
                   }else {
                       entries.add(new Entry(0, i));
                   }

                   if (!responseEtity.getStatusWiseContractorWorks().get(i).getAsJsonObject().get("name").isJsonNull()){
                       labels.add(responseEtity.getStatusWiseContractorWorks().get(i).getAsJsonObject().get("name").getAsString());
                   }else {
                       labels.add("");
                   }
               }

        }

        PieDataSet dataset = new PieDataSet(entries, "");
        //    dataset.setValueTextSize(11f);
        //    dataset.setValueTextColor(Color.WHITE);
        dataset.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value, Entry entry, int dataSetIndex, ViewPortHandler viewPortHandler) {
                if (value < 5) {
                    return "";
                }
                return String.format("%.2f", value) + "";
            }
        });

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
        }

        dataset.setColors(customColors); // set the color

        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(192, 255, 140)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");

        PieData data = new PieData(labels, dataset); // initialize Piedata
        work_status_pc.setData(data); //set data into chart
        work_status_pc.setNoDataText(getString(R.string.please_wait_dialog));

        //  pieChart.getLegend().setEnabled(false);
        work_status_pc.setDrawSliceText(false);
        //  work_status_pc.setDrawHoleEnabled(drawHole);
        work_status_pc.getLegend().setTextColor(Color.WHITE);
        work_status_pc.animateY(3000);
        String text = "<html style='background-color:rgb(0,0,0);'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        work_status_wb.loadData(text, "text/html", "utf-8");
        work_status_pc.getLegend().setWordWrapEnabled(true);
        work_status_pc.getLegend().setEnabled(false);
        work_status_pc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {

                Bundle bundle = new Bundle();
                bundle.putInt("chart_type", 3);
                bundle.putString("contractorCode", contractorCode);
                bundle.putString("type_name", responseEtity.getStatusWiseContractorWorks().get(e.getXIndex()).getAsJsonObject().get("name").getAsString());

                Fragment fragment = new TESContractorTypewiseWorksFragment();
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

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void showFundTypeAnalyticsHorizontalBarChart() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();
        entries.add(new BarEntry((float) responseEtity.getAmountWiseContractorWorks().get("one").getAsDouble(), 0));
        entries.add(new BarEntry((float) responseEtity.getAmountWiseContractorWorks().get("two").getAsDouble(), 1));
        entries.add(new BarEntry((float) responseEtity.getAmountWiseContractorWorks().get("three").getAsDouble(), 2));
        entries.add(new BarEntry((float) responseEtity.getAmountWiseContractorWorks().get("four").getAsDouble(), 3));
        labels.add("< 5Lakhs - " + (float) responseEtity.getAmountWiseContractorWorks().get("one").getAsDouble() + "  ");
        labels.add("5-10 Lakhs - " + (float) responseEtity.getAmountWiseContractorWorks().get("two").getAsDouble() + "  ");
        labels.add("10-15 Lakhs - " + (float) responseEtity.getAmountWiseContractorWorks().get("three").getAsDouble() + "  ");
        labels.add(">15 lakhs - " + (float) responseEtity.getAmountWiseContractorWorks().get("four").getAsDouble() + "  ");
        emptyLabels.add("< 5Lakhs ");
        emptyLabels.add("5-10 Lakhs");
        emptyLabels.add("10-15 Lakhs");
        emptyLabels.add(">15 lakhs");


        BarDataSet dataSet = new BarDataSet(entries, "");
        // dataSet.setBarSpacePercent(25f);
        // dataSet.setColors(ColorTemplate.JOYFUL_COLORS);

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
        }

        dataSet.setColors(customColors); // set the color

        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(192, 255, 140)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");


        BarData data = new BarData(emptyLabels, dataSet);
        data.setValueFormatter(new CustomValueFormatter());
        data.setValueTextColor(Color.WHITE);
        amount_wise_hbc.getAxisRight().setDrawLabels(false);
        amount_wise_hbc.setData(data);
        amount_wise_hbc.setDescription("");
        amount_wise_hbc.animateXY(3000, 3000);
        amount_wise_hbc.invalidate();
        amount_wise_hbc.getLegend().setEnabled(false);   // Hide the legend
        amount_wise_hbc.getAxisLeft().setTextColor(Color.WHITE);
        amount_wise_hbc.getAxisRight().setTextColor(Color.WHITE);
        amount_wise_hbc.getXAxis().setTextColor(Color.WHITE);
        amount_wise_hbc.getAxisRight().setEnabled(false);
        amount_wise_hbc.getXAxis().setPosition(XAxis.XAxisPosition.BOTH_SIDED);

      /*  amount_wise_hbc.setMarkerView(new AnalyticsCustomMarkerView(context,
                workProgressEntity.getTypeOfFund()));*/

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        amount_wise_wb.setBackgroundColor(Color.TRANSPARENT);
        amount_wise_wb.loadData(text, "text/html", "utf-8");

        amount_wise_hbc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                Bundle bundle = new Bundle();

                if (e.getXIndex() == 0) {
                    bundle.putInt("subType", 1);
                    bundle.putString("type_name", "< 5Lakhs");
                } else if (e.getXIndex() == 1) {
                    bundle.putInt("subType",2);
                    bundle.putString("type_name", "5-10 Lakhs");
                } else if (e.getXIndex() == 2) {
                    bundle.putInt("subType",3);
                    bundle.putString("type_name", "10-15 Lakhs");
                } else {
                    bundle.putInt("subType", 4);
                    bundle.putString("type_name", ">15 lakhs");
                }

                bundle.putInt("chart_type", 5);
                bundle.putString("contractorCode", contractorCode);
                Fragment fragment = new TESContractorTypewiseWorksFragment();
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

    private void showSchemeWiseInfo() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();

        for (int i = 0; i < responseEtity.getSchemeWiseContractorWorks().size(); i++) {

           try {
           if (!responseEtity.getSchemeWiseContractorWorks().get(i).getAsJsonObject().get("count").isJsonNull()) {
               entries.add(new BarEntry((float) responseEtity.getSchemeWiseContractorWorks().get(i).getAsJsonObject().get("count").getAsDouble(), i));
           }else {
               entries.add(new BarEntry(0,i));
           }
               if (!responseEtity.getSchemeWiseContractorWorks().get(i).getAsJsonObject().get("name").isJsonNull()) {
                   labels.add(responseEtity.getSchemeWiseContractorWorks().get(i).getAsJsonObject().get("name").getAsString());
               }else {
                   labels.add("");
               }
            emptyLabels.add("");
           }catch (Exception e){
               Log.e(Utils.EXCEPTION,e.toString());
           }
        }

        BarDataSet dataSet = new BarDataSet(entries, "");
        // dataSet.setBarSpacePercent(25f);
        // dataSet.setColors(ColorTemplate.JOYFUL_COLORS);

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
        }

        dataSet.setColors(customColors); // set the color

        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(192, 255, 140)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");

        BarData data = new BarData(emptyLabels, dataSet);
        data.setValueTextColor(Color.WHITE);
        scheme_wise_bc.getAxisRight().setDrawLabels(false);
        scheme_wise_bc.setData(data);
        scheme_wise_bc.setDescription("");
        scheme_wise_bc.animateXY(3000, 3000);
        scheme_wise_bc.invalidate();
        scheme_wise_bc.getLegend().setEnabled(false);   // Hide the legend
        scheme_wise_bc.getAxisLeft().setTextColor(Color.WHITE);
        scheme_wise_bc.getAxisRight().setTextColor(Color.WHITE);
        scheme_wise_bc.getXAxis().setTextColor(Color.WHITE);
        scheme_wise_bc.getAxisRight().setEnabled(false);
        /*scheme_wise_bc.setMarkerView(new AnalyticsCustomMarkerView(context,
                firstAnalyticsEntity.getMainCategory()));*/

        String text = "<html style='background-color:rgb(0,0,0);'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";

        scheme_wise_wb.loadData(text, "text/html", "utf-8");

        scheme_wise_bc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
             try {
                 Bundle bundle = new Bundle();
                 bundle.putInt("chart_type", 4);
                bundle.putString("contractorCode", contractorCode);
                bundle.putString("type_name", responseEtity.getSchemeWiseContractorWorks().get(e.getXIndex()).getAsJsonObject().get("name").getAsString());

                Fragment fragment = new TESContractorTypewiseWorksFragment();
                fragment.setArguments(bundle);
                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.container, fragment);
                transaction.addToBackStack(fragment.getClass().getName());
                transaction.commit();
             }catch (Exception ex){
                 ex.printStackTrace();
             }
            }

            @Override
            public void onNothingSelected() {

            }
        });
    }

    private void init() {

        work_status_pc = (com.github.mikephil.charting.charts.PieChart) view.findViewById(R.id.work_status_pc);
        amount_wise_hbc = (com.github.mikephil.charting.charts.HorizontalBarChart) view.findViewById(R.id.amount_wise_hbc);
        scheme_wise_bc = (com.github.mikephil.charting.charts.BarChart) view.findViewById(R.id.scheme_wise_bc);
        scheme_wise_wb = (WebView) view.findViewById(R.id.scheme_wise_wb);
        work_status_wb = (WebView) view.findViewById(R.id.work_status_wb);
        amount_wise_wb = (WebView) view.findViewById(R.id.amount_wise_wb);
        total_works_tv = (TextView) view.findViewById(R.id.total_works_tv);
        work_in_progress_tv = (TextView) view.findViewById(R.id.work_in_progress_tv);
        less_tender_works_tv = (TextView) view.findViewById(R.id.less_tender_works_tv);
        excess_tender_works_tv = (TextView) view.findViewById(R.id.excess_tender_works_tv);
        analytics_ll = (LinearLayout) view.findViewById(R.id.analytics_ll);
        contractor_name_tv = (TextView) view.findViewById(R.id.contractor_name_tv);

        total_works_tv.setOnClickListener(this);
        work_in_progress_tv.setOnClickListener(this);
        less_tender_works_tv.setOnClickListener(this);
        excess_tender_works_tv.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        AtomicReference<Fragment> fragment = new AtomicReference<>();
        Bundle bundle = new Bundle();

        // Using a Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.less_tender_works_tv, () -> {
            bundle.putInt("chart_type", 1);
            bundle.putString("contractorCode", contractorCode);
            bundle.putString("type_name", "Less tender works list");
            fragment.set(new TESContractorTypewiseWorksFragment());
        });

        actionsMap.put(R.id.excess_tender_works_tv, () -> {
            bundle.putInt("chart_type", 2);
            bundle.putString("contractorCode", contractorCode);
            bundle.putString("type_name", "Excess tender works list");
            fragment.set(new TESContractorTypewiseWorksFragment());
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(view.getId());
        if (action != null) {
            action.run();

            if (fragment.get() != null) {
                // Handle the fragment transaction
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                fragment.get().setArguments(bundle);
                transaction.addToBackStack(backStackName);
                transaction.replace(R.id.container, fragment.get());
                transaction.commit();
            }
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(context, "No action defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


}
