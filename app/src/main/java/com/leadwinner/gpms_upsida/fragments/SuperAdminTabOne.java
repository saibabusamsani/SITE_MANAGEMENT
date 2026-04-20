package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.charts.PieChart;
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
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DivisionAdapter;
import com.leadwinner.gpms_upsida.adapters.WardListAdapter;
import com.leadwinner.gpms_upsida.adapters.WorksStagesListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAOverAllProgessEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAWorkProgressEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAWorkStagesEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CustomValueFormatter;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 5/04/2018.
 */

public class SuperAdminTabOne extends Fragment implements View.OnClickListener {

    public static final int[] VORDIPLOM_COLORS = {
            Color.rgb(209, 72, 21), Color.rgb(227, 190, 24), Color.rgb(98, 227, 24),
            Color.rgb(175, 5, 249), Color.rgb(5, 57, 249)
    };
    public static final int[] CUSTOM_COLORS_FOR_ZONES = {
            Color.rgb(88, 118, 188), Color.rgb(255, 247, 140), Color.rgb(255, 208, 140),
            Color.rgb(140, 234, 255), Color.rgb(255, 140, 157)
    };
    private final boolean temp = false;
    View view;
    Context context;
    SAOverAllProgessEntity progressEntity;
    TextView ward_lable;
    private TextView tv_work_progress, tv_totalAmount, tv_executedAmount, tv_remainingAmount, tv_total;
    private ProgressDialog dialog;
    private PieChart workProgressPiechart, workStatusPiechart, workStagesPiechart;
    private BarChart zone_bc;
    private HorizontalBarChart workwise_hbc;
    private WebView work_progress_wv, work_zone_wv, workwise_wv, work_status_wv, work_stages_wv;
    private SAMainDataEntity responseEntity;
    private LinearLayout ulb_wise_total_works_ll, percentage_wise_works_progress_ll,
            stage_wise_works_ll, work_stages_ll;
    private ListView divisions_lv;
    private GridView workStagesList;
    private WorksStagesListAdapter worksStagesListAdapter;
    private LinearLayout category_details_ll;
    private TextView division_label, division_label_1, tv_wardLable_head;


    private TextView percentage_wise_works_progress_tv;
    private TextView stage_wise_works_tv;
    private TextView work_stages_tv;
    private TextView retenderCountTv;

    private TextView pre_inception;
    private TextView inceptionTv;
    private TextView projectDetails;
    private TextView preliminaryEstimateTv;
    private TextView administrativeSanctionDone;
    private TextView detailedEstimate;
    private TextView iwaTv;
    private TextView tsnDoneTv;
    private TextView tendersProcurementsTv;
    private TextView loaTv;
    private TextView work_order;

    private TextView pre_inceptionCount;
    private TextView inceptionTvCount;
    private TextView projectDetailsCount;
    private TextView preliminaryEstimateTvCount;
    private TextView administrativeSanctionDoneCount;
    private TextView detailedEstimateCount;
    private TextView iwaTvCount;
    private TextView tsnDoneTvCount;
    private TextView tendersProcurementsTvCount;
    private TextView loaTvCount;
    private TextView work_orderCount;
    private TextView agreementCount;
    private TextView agreementTv;


    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        context = getActivity();
        if (view == null) {
            view = inflater.inflate(R.layout.sa_analytics_tab_fragment, container, false);
            context = getActivity();
            init();
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getdata();
            } else {
                Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
            }
        }
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        return view;
    }

    private void init() {
        workProgressPiechart = view.findViewById(R.id.work_progress_piechart);
        work_progress_wv = view.findViewById(R.id.work_progress_wv);
        tv_totalAmount = view.findViewById(R.id.total_amount_tv);
        inceptionTvCount = view.findViewById(R.id.inceptionTvCount);
        retenderCountTv = view.findViewById(R.id.retenderCountTv);
        tv_executedAmount = view.findViewById(R.id.executed_amount_tv);
        tv_remainingAmount = view.findViewById(R.id.remaining_amount_tv);
        zone_bc = view.findViewById(R.id.zone_bc);
        work_zone_wv = view.findViewById(R.id.work_zone_wv);
        workwise_hbc = view.findViewById(R.id.workwise_hbc);
        workwise_wv = view.findViewById(R.id.workwise_wv);
        workStatusPiechart = view.findViewById(R.id.work_status_piechart);
        work_status_wv = view.findViewById(R.id.work_status_wv);
        workStagesPiechart = view.findViewById(R.id.work_stage_piechart);
        work_stages_wv = view.findViewById(R.id.work_stages_wv);
        tv_total = view.findViewById(R.id.total_tv);
        ward_lable = view.findViewById(R.id.ward_lable);
        division_label = view.findViewById(R.id.division_label);
        division_label_1 = view.findViewById(R.id.division_label_1);
        tv_wardLable_head = view.findViewById(R.id.tv_wardLable_head);
        divisions_lv = view.findViewById(R.id.list);
        workStagesList = view.findViewById(R.id.workStagesList);
        category_details_ll = view.findViewById(R.id.category_details_ll);
        ulb_wise_total_works_ll = view.findViewById(R.id.ulb_wise_total_works_ll);
        percentage_wise_works_progress_ll = view.findViewById(R.id.percentage_wise_works_progress_ll);
        stage_wise_works_ll = view.findViewById(R.id.stage_wise_works_ll);
        work_stages_ll = view.findViewById(R.id.work_stages_ll);
        percentage_wise_works_progress_tv = view.findViewById(R.id.percentage_wise_works_progress_tv);
        stage_wise_works_tv = view.findViewById(R.id.stage_wise_works_tv);
        work_stages_tv = view.findViewById(R.id.work_stages_tv);
        projectDetails = view.findViewById(R.id.projectDetails);
        administrativeSanctionDone = view.findViewById(R.id.administrativeSanctionDone);


        pre_inception = view.findViewById(R.id.pre_inception);
        inceptionTv = view.findViewById(R.id.inceptionTv);
        projectDetails = view.findViewById(R.id.projectDetails);
        preliminaryEstimateTv = view.findViewById(R.id.preliminaryEstimateTv);
        administrativeSanctionDone = view.findViewById(R.id.administrativeSanctionDone);
        detailedEstimate = view.findViewById(R.id.detailedEstimate);
        iwaTv = view.findViewById(R.id.iwaTv);
        tsnDoneTv = view.findViewById(R.id.tsnDoneTv);
        tendersProcurementsTv = view.findViewById(R.id.tendersProcurementsTv);
        loaTv = view.findViewById(R.id.loaTv);
        work_order = view.findViewById(R.id.work_order);

        pre_inceptionCount = view.findViewById(R.id.pre_inceptionCount);
        inceptionTvCount = view.findViewById(R.id.inceptionTvCount);
        projectDetailsCount = view.findViewById(R.id.projectDetailsCount);
        preliminaryEstimateTvCount = view.findViewById(R.id.preliminaryEstimateTvCount);
        administrativeSanctionDoneCount = view.findViewById(R.id.administrativeSanctionDoneCount);
        detailedEstimateCount = view.findViewById(R.id.detailedEstimateCount);
        iwaTvCount = view.findViewById(R.id.iwaTvCount);
        tsnDoneTvCount = view.findViewById(R.id.tsnDoneTvCount);
        tendersProcurementsTvCount = view.findViewById(R.id.tendersProcurementsTvCount);
        loaTvCount = view.findViewById(R.id.loaTvCount);
        work_orderCount = view.findViewById(R.id.work_orderCount);
        agreementCount = view.findViewById(R.id.agreementCount);
        agreementTv = view.findViewById(R.id.agreementTv);

        // Here We are Showing only which have Permissions only (Inner Analytics Page)
        if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ULB_TOTAL_WORKS)) {
            ulb_wise_total_works_ll.setVisibility(View.VISIBLE);
        } else {
            ulb_wise_total_works_ll.setVisibility(View.GONE);
        }
        if (Utils.getPermission2(context, Utils.PERMISSION_MOB_PERCENTAGE_WORKS_PROGRESS)) {
            percentage_wise_works_progress_ll.setVisibility(View.VISIBLE);
        } else {
            percentage_wise_works_progress_ll.setVisibility(View.GONE);
        }
        if (Utils.getPermission2(context, Utils.PERMISSION_MOB_STAGE_WISE_WORKS)) {
            stage_wise_works_ll.setVisibility(View.VISIBLE);
            work_stages_ll.setVisibility(View.VISIBLE);
        } else {
            stage_wise_works_ll.setVisibility(View.GONE);
            work_stages_ll.setVisibility(View.GONE);
        }


        if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
            pre_inception.setText(getActivity().getString(R.string.requisition));
        } else if (Utils.isEnabled(context, Utils.MODULES.IPWA)) {
            pre_inception.setText(getActivity().getString(R.string.ipwa));
        }
        inceptionTv.setText("Inception");
        projectDetails.setText(SPHelper.getSP(context, "estimationLabel"));

        if (Utils.isEnabled(context, Utils.MODULES.UDASN)) {
            preliminaryEstimateTv.setVisibility(View.VISIBLE);
            administrativeSanctionDone.setVisibility(View.VISIBLE);
            administrativeSanctionDoneCount.setVisibility(View.VISIBLE);
            preliminaryEstimateTv.setText(SPHelper.getSP(context, "preliminaryEstimateLabel"));
            administrativeSanctionDone.setText(SPHelper.getSP(context, "udAsnLabel") + " Done");
        } else {
            preliminaryEstimateTv.setVisibility(View.GONE);
            administrativeSanctionDone.setVisibility(View.GONE);
            administrativeSanctionDoneCount.setVisibility(View.GONE);
        }

        if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
            detailedEstimate.setText(R.string.detailedEstimate2);
            iwaTv.setText(SPHelper.getSP(context, "adminSanctionAbbrevation"));
        } else {
            iwaTv.setVisibility(View.GONE);
            iwaTvCount.setVisibility(View.GONE);
            detailedEstimate.setText(R.string.detailedEstimate2);
        }
        tsnDoneTv.setText(SPHelper.getSP(context, "technicalSanctionAbbrevation") + " Done");
        tendersProcurementsTv.setText(R.string.tenders_procurements);
        loaTv.setText(R.string.loa);
        work_order.setText(R.string.work_orders);

        pre_inception.setOnClickListener(this);
        inceptionTv.setOnClickListener(this);
        projectDetails.setOnClickListener(this);
        preliminaryEstimateTv.setOnClickListener(this);
        administrativeSanctionDone.setOnClickListener(this);
        detailedEstimate.setOnClickListener(this);
        iwaTv.setOnClickListener(this);
        tsnDoneTv.setOnClickListener(this);
        tendersProcurementsTv.setOnClickListener(this);
        loaTv.setOnClickListener(this);
        work_order.setOnClickListener(this);

        pre_inceptionCount.setOnClickListener(this);
        inceptionTvCount.setOnClickListener(this);
        projectDetailsCount.setOnClickListener(this);
        preliminaryEstimateTvCount.setOnClickListener(this);
        administrativeSanctionDoneCount.setOnClickListener(this);
        detailedEstimateCount.setOnClickListener(this);
        iwaTvCount.setOnClickListener(this);
        tsnDoneTvCount.setOnClickListener(this);
        tendersProcurementsTvCount.setOnClickListener(this);
        loaTvCount.setOnClickListener(this);
        work_orderCount.setOnClickListener(this);
        agreementCount.setOnClickListener(this);
        agreementTv.setOnClickListener(this);


        if (!SPHelper.getBooleanSP(context, getString(R.string.requisition))
                && !Utils.isEnabled(context, Utils.MODULES.IPWA)) {
            pre_inception.setVisibility(View.GONE);
            pre_inceptionCount.setVisibility(View.GONE);
        }
        if (!Utils.isEnabled(context, Utils.MODULES.UDASN)) {
            preliminaryEstimateTv.setVisibility(View.GONE);
            preliminaryEstimateTvCount.setVisibility(View.GONE);
            administrativeSanctionDone.setVisibility(View.GONE);
            administrativeSanctionDoneCount.setVisibility(View.GONE);
        }
        if (!Utils.isEnabled(context, Utils.MODULES.WO)) {
            work_order.setVisibility(View.GONE);
            work_orderCount.setVisibility(View.GONE);
        }

    }

    private void getdata() {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getSuperAdminAnalytics(mobileRequestEntity).enqueue(new Callback<SAMainDataEntity>() {
            @Override
            public void onResponse(Call<SAMainDataEntity> call, Response<SAMainDataEntity> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    responseEntity = response.body();
                    Log.w("Http", responseEntity.toString());


                    if (responseEntity != null) {
                        populateData();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }

            }

            @Override
            public void onFailure(Call<SAMainDataEntity> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                dialog.dismiss();
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void populateData() {

        ward_lable.setText("" + SPHelper.getSP(context, "wardLableName"));
        division_label.setText("" + SPHelper.getSP(context, "ulbLableName") + "  Wise Total " + SPHelper.getSP(context, "worksLabel") + "s");
        division_label_1.setText("" + SPHelper.getSP(context, "ulbLableName"));
//        tv_wardLable_head.setText("No of " + SPHelper.getSP(context, "wardLableName"));
        tv_wardLable_head.setText("No of Districts");
        percentage_wise_works_progress_tv.setText("Percentage wise " + SPHelper.getSP(context, "worksLabel") + "s progress");
        stage_wise_works_tv.setText("Stage wise " + SPHelper.getSP(context, "worksLabel") + "s");
        work_stages_tv.setText(SPHelper.getSP(context, "worksLabel") + " Stages");

//        tv_wardLable_head.setVisibility(View.GONE);


        if (responseEntity.getOverallProgress() != null) {
            progressEntity = responseEntity.getOverallProgress();
            tv_total.setText("Total works - " + progressEntity.getTotalWorks());
            tv_totalAmount.setText(Utils.getAmount(progressEntity.getApprovedAmount()));
            tv_remainingAmount.setText(Utils.getAmount(progressEntity.getRemainingAmount()));
            tv_executedAmount.setText(Utils.getAmount(progressEntity.getExecutedAmount()));
            // showWorkOverAllPieChart();
        }

        if (responseEntity.getWorkProgressCategorisation() != null) {
            showWorkProgressHorizontalBar();
        }

       /* if (responseEntity.getUlbs() != null) {
            showZoneWiseWorkInBarchart();
        }*/

    /*   if(responseEntity.getWards()!=null){
           showDivisionsList();
       }*/

        if (responseEntity.getUlbs() != null) {
            showUlbList();
        }

        if (responseEntity.getMainCategories() != null) {
            showCategorywise();
        }
        if (responseEntity.getWorkStages() != null) {
            showWorkStagesInfo(responseEntity.getWorkStages());
        }
        workStatusPieChart();
        workStagesPieChart();
    }

    private void showUlbList() {
        WardListAdapter adapter = new WardListAdapter(context, responseEntity.getUlbs());
        divisions_lv.setAdapter(adapter);
        ListAdapter listadp = divisions_lv.getAdapter();
        if (listadp != null) {
            int totalHeight = 0;
            for (int i = 0; i < listadp.getCount(); i++) {
                View listItem = listadp.getView(i, null, divisions_lv);
                listItem.measure(0, 0);
                totalHeight += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = divisions_lv.getLayoutParams();
            params.height = totalHeight + (divisions_lv.getDividerHeight() * (listadp.getCount() - 1));
            divisions_lv.setLayoutParams(params);
            divisions_lv.requestLayout();
        }
    }

    @SuppressLint("SetTextI18n")
    private void showCategorywise() {
        for (int i = 0; i < responseEntity.getMainCategories().size(); i++) {
            LayoutInflater inflater = LayoutInflater.from(context);
            View category_view = inflater.inflate(R.layout.sa_category_item_view, null);
            TextView catgegory_name_tv = category_view.findViewById(R.id.catgegory_name_tv);
            TextView no_of_works_tv = category_view.findViewById(R.id.no_of_works_tv);

            catgegory_name_tv.setText("" + responseEntity.getMainCategories().get(i).getMainCategory());
            no_of_works_tv.setText("" + responseEntity.getMainCategories().get(i).getCount());

            category_details_ll.addView(category_view);
        }
    }

    private void showDivisionsList() {
        DivisionAdapter adapter = new DivisionAdapter(context, responseEntity.getWards());
        divisions_lv.setAdapter(adapter);
        ListAdapter listadp = divisions_lv.getAdapter();
        if (listadp != null) {
            int totalHeight = 0;
            for (int i = 0; i < listadp.getCount(); i++) {
                View listItem = listadp.getView(i, null, divisions_lv);
                listItem.measure(0, 0);
                totalHeight += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = divisions_lv.getLayoutParams();
            params.height = totalHeight + (divisions_lv.getDividerHeight() * (listadp.getCount() - 1));
            divisions_lv.setLayoutParams(params);
            divisions_lv.requestLayout();
        }
    }

    private void showWorkProgressHorizontalBar() {

        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();
        SAWorkProgressEntity workProgressEntity = responseEntity.getWorkProgressCategorisation();
        entries.add(new BarEntry(workProgressEntity.getZeroToThirty(), 0));
        entries.add(new BarEntry(workProgressEntity.getThirtyToSixty(), 1));
        entries.add(new BarEntry(workProgressEntity.getSixtyToNinety(), 2));
        entries.add(new BarEntry(workProgressEntity.getGreaterThanNinety(), 3));
        labels.add("0-30% - " + workProgressEntity.getZeroToThirty() + "  ");
        labels.add("31-60% - " + workProgressEntity.getThirtyToSixty() + "  ");
        labels.add("61-90% - " + workProgressEntity.getSixtyToNinety() + "  ");
        labels.add("<90% - " + workProgressEntity.getGreaterThanNinety() + "  ");
        emptyLabels.add("0-30%");
        emptyLabels.add("31-60%");
        emptyLabels.add("61-90%");
        emptyLabels.add(">90%");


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
        workwise_hbc.getAxisRight().setDrawLabels(false);
        workwise_hbc.setData(data);
        workwise_hbc.setDescription("");
        workwise_hbc.animateXY(3000, 3000);
        workwise_hbc.invalidate();
        workwise_hbc.getLegend().setEnabled(false);   // Hide the legend
        workwise_hbc.getAxisLeft().setTextColor(Color.WHITE);
        workwise_hbc.getAxisRight().setTextColor(Color.WHITE);
        workwise_hbc.getXAxis().setTextColor(Color.WHITE);
        workwise_hbc.getAxisRight().setEnabled(false);
        workwise_hbc.getXAxis().setPosition(XAxis.XAxisPosition.BOTH_SIDED);

      /*  workwise_hbc.setMarkerView(new AnalyticsCustomMarkerView(context,
                workProgressEntity.getTypeOfFund()));*/

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        workwise_wv.setBackgroundColor(Color.TRANSPARENT);
        workwise_wv.loadData(text, "text/html", "utf-8");

        workwise_hbc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                //    String typeId = firstAnalyticsEntity.getMainCategory().get(e.getXIndex()).getId();

                Bundle bundle = new Bundle();
                int index = e.getXIndex();
                bundle.putInt("index", index);
                if (e.getXIndex() == 0) {
                    bundle.putString("percentage", "0-30%");
                } else if (e.getXIndex() == 1) {
                    bundle.putString("percentage", "30-60%");
                } else if (e.getXIndex() == 2) {
                    bundle.putString("percentage", "60-90%");
                } else {
                    bundle.putInt("index", 3);
                    bundle.putString("percentage", ">90%");
                }
                Fragment fragment = new SATypewiseWorksFragment();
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


    public void workStatusPieChart() {

        ArrayList<Entry> entries = new ArrayList<>();
//		for (int i = 0; i < responseEntity.getWorkStatus().size(); i++) {
//			if(responseEntity.getWorkStatus().get(i).getStatus()!=null)
//				entries.add(new Entry((float) responseEntity.getWorkStatus().get(i).getCount(), i));
//		}

        ArrayList<String> labels = new ArrayList<>();
        for (int i = 0; i < responseEntity.getWorkStatus().size(); i++) {
            if (responseEntity.getWorkStatus().get(i).getStatus() != null) {
                labels.add(responseEntity.getWorkStatus().get(i).getStatus());
                entries.add(new Entry((float) responseEntity.getWorkStatus().get(i).getCount(), i));
            }
        }
        PieDataSet dataset = new PieDataSet(entries, "");
        dataset.setValueFormatter((value, entry, dataSetIndex, viewPortHandler) -> {
            if (value < 1) {
                return "";
            }
            return String.format("%.0f", value);
        });

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
        }
       /* customColors[0] = Color.rgb(80, 185, 108);
        customColors[1] = Color.rgb(231, 65, 47);
        customColors[2] = Color.rgb(45, 165, 147);
*/
        dataset.setColors(customColors); // set the color
        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
       /* rgbValues.add("(65, 205, 16)");
        rgbValues.add("(218, 30, 42)");
        rgbValues.add("(45, 165, 147)");*/
        rgbValues.add("(192, 255, 140)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");


        try {
            PieData data = new PieData(labels, dataset); // initialize Piedata
            workStatusPiechart.setData(data); //set data into chart
            workStatusPiechart.getLegend().setTextColor(Color.WHITE);
            workStatusPiechart.getLegend().setFormSize(13f);
            workStatusPiechart.setDescription("");
            workStatusPiechart.invalidate();
            workStatusPiechart.setDrawSliceText(false);
      /*  workProgressPiechart.setCenterText(context.getString(R.string.ecv_analytics) + "\n"
                + Utils.getAmount(analyticsEntity.getApprovedVsExecuted().getEstimatedContractValue()));*/
            //    pieChart.setDescription("BOQ Progress");
            //    pieChart.setDescriptionColor(Color.WHITE);
            workStatusPiechart.animateY(3000);

            String text = "<html style='background-color:transparent;'> <body>";

            int colorsSize = rgbValues.size();
            for (int i = 0; i < customColors.length; i++) {
                text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
            }

            text += "</body></html>";
            work_status_wv.setBackgroundColor(Color.TRANSPARENT);
            work_status_wv.loadData(text, "text/html; charset=utf-8", "utf-8");
            workStatusPiechart.getLegend().setWordWrapEnabled(true);
            workStatusPiechart.getLegend().setEnabled(false);

            workStatusPiechart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
                @Override
                public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                    String typeId = responseEntity.getWorkStatus().get(e.getXIndex()).getStatus();

                    Bundle bundle = new Bundle();
                    bundle.putInt("chart_type", 3);
                    bundle.putString("type_id", "");
                    bundle.putString("type_name", responseEntity.getWorkStatus().get(e.getXIndex()).getStatus());
                    bundle.putString("ulb_id", "");

                    Fragment fragment = new TypewiseWorksFragment();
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

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void workStagesPieChart() {

        ArrayList<Entry> entries = new ArrayList<>();
        int index = 0;
        if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
            entries.add(new Entry((float) responseEntity.getWorkStages().getRequisitions(), index));
        } else if (Utils.isEnabled(context, Utils.MODULES.IPWA)) {
            entries.add(new Entry((float) responseEntity.getWorkStages().getInPrincipalWorkApproval(), index));
        }
        entries.add(new Entry((float) responseEntity.getWorkStages().getInceptions(), ++index));
        entries.add(new Entry((float) responseEntity.getWorkStages().getEstimations(), ++index));
        if (Utils.isEnabled(context, Utils.MODULES.UDASN)) {
            entries.add(new Entry((float) responseEntity.getWorkStages().getPreliminaryEstimate(), ++index));
            entries.add(new Entry((float) responseEntity.getWorkStages().getAdminScantionDone(), ++index));
        }
        if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
            entries.add(new Entry((float) responseEntity.getWorkStages().getDetaildEstimations(), ++index));
            entries.add(new Entry((float) responseEntity.getWorkStages().getIwadone(), ++index));
        } else {
            entries.add(new Entry((float) responseEntity.getWorkStages().getDetaildEstimations(), ++index));
        }

        entries.add(new Entry((float) responseEntity.getWorkStages().getTsndone(), ++index));
        entries.add(new Entry((float) responseEntity.getWorkStages().getReadyForLoa(), ++index));
        entries.add(new Entry((float) responseEntity.getWorkStages().getLoa(), ++index));
        entries.add(new Entry((float) responseEntity.getWorkStages().getProcurements(), ++index));
        entries.add(new Entry((float) responseEntity.getWorkStages().getWorkOrders(), ++index));


        ArrayList<String> labels = new ArrayList<String>();
//		labels.add(MessageFormat.format("Ready For {0}", SPHelper.getSP(getContext(), "estimationLabel")));
//		labels.add(MessageFormat.format("Ready for {0}", SPHelper.getSP(context, "udAsnLabel")));
//		labels.add(MessageFormat.format("Ready for {0}", SPHelper.getSP(context, "adminSanctionAbbrevation")));
//		labels.add(MessageFormat.format("Ready for {0}", SPHelper.getSP(context, "technicalSanctionAbbrevation")));
//		labels.add(getActivity().getString(R.string.to_be_tender));
//		labels.add(getActivity().getString(R.string.ready_for_loa));
//		labels.add(getActivity().getString(R.string.ready_for_work_order));
//		labels.add(getActivity().getString(R.string.work_orders));

        if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
            labels.add(getActivity().getString(R.string.requisition));
        } else if (Utils.isEnabled(context, Utils.MODULES.IPWA)) {
            labels.add(getActivity().getString(R.string.ipwa));
        }
        labels.add(getActivity().getString(R.string.inception));

        labels.add(SPHelper.getSP(context, "estimationLabel"));

        if (Utils.isEnabled(context, Utils.MODULES.UDASN)) {
            labels.add(SPHelper.getSP(context, "preliminaryEstimateLabel"));
            labels.add(SPHelper.getSP(context, "udAsnLabel") + " Done");
        }
        if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
            labels.add(getString(R.string.detailedEstimate2));
            labels.add(SPHelper.getSP(context, "adminSanctionAbbrevation"));
        } else {
            labels.add(getString(R.string.detailedEstimate2));
        }
        labels.add(SPHelper.getSP(context, "technicalSanctionAbbrevation") + " Done");
        labels.add(getString(R.string.tenders_procurements));
        labels.add(getString(R.string.loa));
        labels.add(getString(R.string.work_orders));
        labels.add(getString(R.string.agreement_details));


        PieDataSet dataset = new PieDataSet(entries, "");
        dataset.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value, Entry entry, int dataSetIndex, ViewPortHandler viewPortHandler) {
                if (value < 1) {
                    return "";
                }
                return String.format("%.0f", value);
            }
        });

        int[] customColors = new int[labels.size()];

        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(192, 255, 140)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
        }
        dataset.setColors(customColors); // set the color
        PieData data = new PieData(labels, dataset); // initialize Piedata
        workStagesPiechart.setData(data); //set data into chart
        workStagesPiechart.getLegend().setTextColor(Color.WHITE);
        workStagesPiechart.getLegend().setFormSize(13f);
        workStagesPiechart.setDescription("");
        workStagesPiechart.invalidate();
        workStagesPiechart.setDrawSliceText(false);
      /*  workProgressPiechart.setCenterText(context.getString(R.string.ecv_analytics) + "\n"
                + Utils.getAmount(analyticsEntity.getApprovedVsExecuted().getEstimatedContractValue()));*/
        //    pieChart.setDescription("BOQ Progress");
        //    pieChart.setDescriptionColor(Color.WHITE);
        workStagesPiechart.animateY(3000);

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "-" + entries.get(i).getVal() + "</div></div>";
        }

        text += "</body></html>";
        work_stages_wv.setBackgroundColor(Color.TRANSPARENT);
        work_stages_wv.loadData(text, "text/html; charset=utf-8", "utf-8");
        workStagesPiechart.getLegend().setWordWrapEnabled(true);
        workStagesPiechart.getLegend().setEnabled(false);


        workStagesPiechart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                Log.d("index---", dataSetIndex + "" + e.getXIndex());
                //String typeId = responseEntity.getWorkStatus().get(e.getXIndex()).getId();
                Fragment fragment = new WorkStagesListFragment();
                Bundle bundle = new Bundle();
                bundle.putString("ulb_id", "500024");
                bundle.putString("circle_name", "");
//                if (e.getXIndex() == 0) {
//                    fragment = new LineEstimationsListFragment();
//                    bundle.putBoolean("is_internal_page", true);
//                } else if (e.getXIndex() == 1) {
//                    fragment = new DetailedEstimatesListFragment();
//                    bundle.putBoolean("is_internal_page", true);
//                } else if (e.getXIndex() == 2) {
//                    fragment = new ProcurementsListFragment();
//                    bundle.putBoolean("is_internal_page", true);
//                } else {
//                    fragment = new FragmentWorksTabParent();
//                }
//				switch (e.getXIndex()) {
//				case 0:
                if (labels.get(e.getXIndex()).equals(getActivity().getString(R.string.requisition))) {
                    bundle.putString("stage", "" + Utils.Stages.REQUISITIONS);
                    bundle.putInt("type", 0);
                } else if (labels.get(e.getXIndex()).equals(getActivity().getString(R.string.ipwa))) {
                    bundle.putString("stage", "" + Utils.Stages.IN_PRINCIPLE_WORK_APPROVAL);
                    bundle.putInt("type", 0);
                } else if (labels.get(e.getXIndex()).equals(getActivity().getString(R.string.inception))) {
                    bundle.putString("stage", "" + Utils.Stages.INCEPTIONS);
                    bundle.putInt("type", 1);
                } else if (labels.get(e.getXIndex()).equals(SPHelper.getSP(context, "estimationLabel"))) {
                    bundle.putString("stage", "" + Utils.Stages.ESTIMATIONS);
                    bundle.putInt("type", 2);
                } else if (labels.get(e.getXIndex()).equals(SPHelper.getSP(context, "preliminaryEstimateLabel"))) {
                    bundle.putString("stage", "" + Utils.Stages.PRELIMINARY_ESTIMATION);
                    bundle.putInt("type", 3);
                } else if (labels.get(e.getXIndex()).equals(SPHelper.getSP(context, "udAsnLabel") + " Done")) {
                    bundle.putString("stage", "" + Utils.Stages.UDASN);
                    bundle.putInt("type", 4);
                } else if (labels.get(e.getXIndex()).equals(getString(R.string.detailedEstimate2))) {
                    bundle.putString("stage", "" + Utils.Stages.IWA);
                    bundle.putInt("type", 5);
                } else if (labels.get(e.getXIndex()).equals(SPHelper.getSP(context, "adminSanctionAbbrevation"))) {
                    bundle.putString("stage", "" + Utils.Stages.ADMIN_SANCTIONS);
                    bundle.putInt("type", 6);
                } else if (labels.get(e.getXIndex()).equals(SPHelper.getSP(context, "technicalSanctionAbbrevation") + " Done")) {
                    bundle.putString("stage", "" + Utils.Stages.TECHNICAL_SANCTIONS);
                    bundle.putInt("type", 7);
                } else if (labels.get(e.getXIndex()).equals(getString(R.string.tenders_procurements))) {
                    bundle.putString("stage", "" + Utils.Stages.PROCUREMENTS);
                    bundle.putInt("type", 8);
                } else if (labels.get(e.getXIndex()).equals(getString(R.string.loa))) {
                    bundle.putString("stage", "" + Utils.Stages.LOA);
                    bundle.putInt("type", 9);
                } else if (labels.get(e.getXIndex()).equals(getString(R.string.work_orders))) {
                    bundle.putString("stage", "" + Utils.Stages.WORK_ORDERS);
                    bundle.putInt("type", 11);
                } else if (labels.get(e.getXIndex()).equals(getString(R.string.agreement_details))) {
                    bundle.putString("stage", "" + Utils.Stages.AGREEMENT_DETAILS);
                    bundle.putInt("type", 10);
                }
//						break;

//				case 1:
//					bundle.putString("stage", "" + Utils.Stages.INCEPTIONS);
//					bundle.putInt("type", 1);
//					break;
//				//To be changed
//					case 2:
//					bundle.putString("stage", "" + Utils.Stages.ESTIMATIONS);
//					bundle.putInt("type", 2);
//					break;
//				//To be changed end
//				case 3:
//					bundle.putString("stage", "" + Utils.Stages.PRELIMINARY_ESTIMATION);
//					bundle.putInt("type", 3);
//					break;
//				//To be changed
//				case 4:
//					bundle.putString("stage", "" + Utils.Stages.UDASN);
//					bundle.putInt("type", 4);
//					break;
//				//To be changed end
//
//				case 5:
//					bundle.putString("stage", "" + Utils.Stages.IWA);
//					bundle.putInt("type", 5);
//					break;
//				case 6:
//					bundle.putString("stage", "" + Utils.Stages.ADMIN_SANCTIONS);
//					bundle.putInt("type", 6);
//					break;
//				case 7:
//					bundle.putString("stage", "" + Utils.Stages.TECHNICAL_SANCTIONS);
//					bundle.putInt("type", 7);
//					break;
//				case 8:
//					bundle.putString("stage", "" + Utils.Stages.PROCUREMENTS);
//					bundle.putInt("type", 8);
//					break;
//				case 9:
//					bundle.putString("stage", "" + Utils.Stages.LOA);
//					bundle.putInt("type", 9);
//					break;
//				case 10:
//					bundle.putString("stage", "" + Utils.Stages.WORK_ORDERS);
//					bundle.putInt("type", 10);
//					break;
//				}

                FragmentManager manager = getActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }

            @Override
            public void onNothingSelected() {

            }
        });


    }

    private void showWorkStagesInfo(SAWorkStagesEntity workStages) {
        Log.w("AnalyticsCount", "" + workStages);

        if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
            pre_inceptionCount.setText(String.valueOf(workStages.getRequisitions()));
        } else {
            pre_inceptionCount.setText(String.valueOf(workStages.getInPrincipalWorkApproval()));
        }
        inceptionTvCount.setText(String.valueOf(workStages.getInceptions()));
        retenderCountTv.setText(String.valueOf(workStages.getRetenderworks()));
        projectDetailsCount.setText(String.valueOf(workStages.getEstimations()));
        preliminaryEstimateTvCount.setText(String.valueOf(workStages.getPreliminaryEstimate()));
        administrativeSanctionDoneCount.setText(String.valueOf(workStages.getAdminScantionDone()));
        detailedEstimateCount.setText(String.valueOf(workStages.getDetaildEstimations()));
        iwaTvCount.setText(String.valueOf(workStages.getIwadone()));
        tsnDoneTvCount.setText(String.valueOf(workStages.getTsndone()));
        tendersProcurementsTvCount.setText(String.valueOf(workStages.getReadyForLoa()));
        loaTvCount.setText(String.valueOf(workStages.getLoa()));
        work_orderCount.setText(String.valueOf(workStages.getProcurements()));
        agreementCount.setText(String.valueOf(workStages.getWorkOrders()));
        Log.d("TSNCount", "showWorkStagesInfo: " + (workStages.getIwadone()));
    }


    @Override
    public void onClick(View v) {
        Fragment fragment = new WorkStagesListFragment();
        Bundle bundle = new Bundle();
        switch (v.getId()) {
            case R.id.pre_inception:
            case R.id.pre_inceptionCount:
                if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                    bundle.putString("stage", "" + Utils.Stages.REQUISITIONS);
                } else {
                    bundle.putString("stage", "" + Utils.Stages.IN_PRINCIPLE_WORK_APPROVAL);
                }
                bundle.putInt("type", 0);
                break;
            case R.id.inceptionTv:
            case R.id.inceptionTvCount:
                bundle.putString("stage", "" + Utils.Stages.INCEPTIONS);
                bundle.putInt("type", 1);
                break;
            case R.id.projectDetails:
            case R.id.projectDetailsCount:
                bundle.putString("stage", "" + Utils.Stages.ESTIMATIONS);
                bundle.putInt("type", 2);
                break;
            case R.id.preliminaryEstimateTv:
            case R.id.preliminaryEstimateTvCount:
                bundle.putString("stage", "" + Utils.Stages.PRELIMINARY_ESTIMATION);
                bundle.putInt("type", 3);
                break;
            case R.id.administrativeSanctionDone:
            case R.id.administrativeSanctionDoneCount:
                bundle.putString("stage", "" + Utils.Stages.UDASN);
                bundle.putInt("type", 4);
                break;
            case R.id.detailedEstimate:
            case R.id.detailedEstimateCount:
                bundle.putString("stage", "" + Utils.Stages.DETAILED_ESTIMATIONS);
                bundle.putInt("type", 5);
                break;
            case R.id.iwaTv:
            case R.id.iwaTvCount:
                bundle.putString("stage", "" + Utils.Stages.ADMIN_SANCTIONS);
                bundle.putInt("type", 6);
                break;
            case R.id.tsnDoneTv:
            case R.id.tsnDoneTvCount:
                bundle.putString("stage", "" + Utils.Stages.TECHNICAL_SANCTIONS);
                bundle.putInt("type", 7);
                break;
            case R.id.tendersProcurementsTv:
            case R.id.tendersProcurementsTvCount:
                bundle.putString("stage", "" + Utils.Stages.PROCUREMENTS);
                bundle.putInt("type", 8);
                break;
            case R.id.loaTv:
            case R.id.loaTvCount:
                bundle.putString("stage", "" + Utils.Stages.LOA);
                bundle.putInt("type", 9);
                break;
            case R.id.work_order:
            case R.id.work_orderCount:
                bundle.putString("stage", "" + Utils.Stages.WORK_ORDERS);
                bundle.putInt("type", 11);
                break;
            case R.id.agreementTv:
            case R.id.agreementCount:
                bundle.putString("stage", "" + Utils.Stages.AGREEMENT_DETAILS);
                bundle.putInt("type", 10);
                break;
        }
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }
}


