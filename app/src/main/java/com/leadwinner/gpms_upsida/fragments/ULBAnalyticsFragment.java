package com.leadwinner.gpms_upsida.fragments;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.charts.PieChart;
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
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.ChartDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsFirstEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBFinancialDetails;
import com.leadwinner.gpms_upsida.dao.entity.WorkStagesAnalyticsEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.AnalyticsCustomMarkerView;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import io.codetail.animation.SupportAnimator;
import io.codetail.animation.ViewAnimationUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ULBAnalyticsFragment extends Fragment implements View.OnClickListener, Toolbar.OnMenuItemClickListener {

    private View rootView;
    private LinearLayout revealView_ll;
    private TextView circle_tv, estimations_tv, detailedEstimations_tv, procurements_tv, workOrders_tv, totalWorks_tv,
            estimatedAmount_tv, paidAmount_tv, balanceAmount_tv;
    private PieChart workStatus_pc, natureOfWork_pc;
    private BarChart mainCategory_bc;
    private HorizontalBarChart fundType_hbc;
    private String ulbId;
    private ULBAnalyticsFirstEntity firstAnalyticsEntity;
    private boolean hidden = true;
    // private Menu menu;
    private Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_ulb_analytics, container, false);
        revealView_ll = (LinearLayout) rootView.findViewById(R.id.reveal_items);
        ImageButton work_ib = (ImageButton) rootView.findViewById(R.id.work_ib);
        ImageButton mbook_ib = (ImageButton) rootView.findViewById(R.id.mbook_ib);
        ImageButton employee_ib = (ImageButton) rootView.findViewById(R.id.employee_ib);
        ImageButton finance_ib = (ImageButton) rootView.findViewById(R.id.finance_ib);
        ImageButton visualisation_ib = (ImageButton) rootView.findViewById(R.id.visualisation_ib);
        ImageButton pendingRecords_ib = (ImageButton) rootView.findViewById(R.id.pending_records_ib);
        circle_tv = (TextView) rootView.findViewById(R.id.circle_tv);
        estimations_tv = (TextView) rootView.findViewById(R.id.estimations_tv);
        detailedEstimations_tv = (TextView) rootView.findViewById(R.id.detailed_estimations_tv);
        procurements_tv = (TextView) rootView.findViewById(R.id.procurements_tv);
        workOrders_tv = (TextView) rootView.findViewById(R.id.work_orders_tv);
        totalWorks_tv = (TextView) rootView.findViewById(R.id.total_works_tv);
        estimatedAmount_tv = (TextView) rootView.findViewById(R.id.estimated_amount_tv);
        paidAmount_tv = (TextView) rootView.findViewById(R.id.paid_amount_tv);
        balanceAmount_tv = (TextView) rootView.findViewById(R.id.balance_amount_tv);
        workStatus_pc = (PieChart) rootView.findViewById(R.id.work_status_pc);
        natureOfWork_pc = (PieChart) rootView.findViewById(R.id.nature_of_work_pc);
        mainCategory_bc = (BarChart) rootView.findViewById(R.id.main_category_bc);
        fundType_hbc = (HorizontalBarChart) rootView.findViewById(R.id.fund_type_hbc);
        TextView works_tv = (TextView) rootView.findViewById(R.id.works_tv);
        LinearLayout analytics_ll = (LinearLayout) rootView.findViewById(R.id.analytics_ll);

        revealView_ll.setVisibility(View.INVISIBLE);

        context = getActivity();
        if (getArguments() != null) {
            ulbId = getArguments().getString("ulb_id", null);
        }
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        mainCategory_bc.setNoDataText(getString(R.string.please_wait_dialog));
        workStatus_pc.setNoDataText(getString(R.string.please_wait_dialog));
        natureOfWork_pc.setNoDataText(getString(R.string.please_wait_dialog));
        fundType_hbc.setNoDataText(getString(R.string.please_wait_dialog));

        getFirstAnalyticsInfo();

        works_tv.setOnClickListener(this);
        work_ib.setOnClickListener(this);
        mbook_ib.setOnClickListener(this);
        employee_ib.setOnClickListener(this);
        finance_ib.setOnClickListener(this);
        visualisation_ib.setOnClickListener(this);
        pendingRecords_ib.setOnClickListener(this);
        analytics_ll.setOnClickListener(this);

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if(loginDetails.isSuperAdmin()){
            works_tv.setVisibility(View.GONE);
        }
        return rootView;
    }

    @Override
    public void onClick(View v) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("ulb_id", ulbId);
        bundle.putString("circle_name",getArguments().getString("circle_name"));
        switch (v.getId()) {
            case R.id.work_ib:

                fragment = new ULBAnalyticsWorkInfoFragment();
                break;

            case R.id.mbook_ib:

                fragment = new ULBAnalyticsMBInfoFragment();
                break;

            case R.id.employee_ib:

                fragment = new ULBAnalyticsEmployeeInfoFragment();
                break;

            case R.id.finance_ib:
                fragment = new FinancialAnalyticsTabParent();
                break;

            case R.id.visualisation_ib:
                fragment = new VisualizationFragment();
                break;

            case R.id.pending_records_ib:
                fragment = new PendingRecordListFragment();
                break;

            case R.id.works_tv:
                fragment = new FragmentWorksTabParent();
                break;
            case R.id.analytics_ll:
                hideCircularReveal();
                break;
            case R.id.estimations_tv:
                fragment = new LineEstimationsListFragment();
                bundle.putBoolean("is_internal_page", true);
                break;
            case R.id.detailed_estimations_tv:
                fragment = new DetailedEstimatesListFragment();
                bundle.putBoolean("is_internal_page", true);
                break;
            case R.id.procurements_tv:
                fragment = new ProcurementsListFragment();
                bundle.putBoolean("is_internal_page", true);
                break;
            case R.id.work_orders_tv:
                fragment = new FragmentWorksTabParent();
                break;

        }
        if (fragment != null) {
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    private void getFirstAnalyticsInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           /* getFirstAnalyticsInfoTask = new GetFirstAnalyticsInfoTask();
            getFirstAnalyticsInfoTask.execute();*/
           getAnalyticsData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

            mainCategory_bc.setNoDataText(getString(R.string.no_data));
            workStatus_pc.setNoDataText(getString(R.string.no_data));
            natureOfWork_pc.setNoDataText(getString(R.string.no_data));
            fundType_hbc.setNoDataText(getString(R.string.no_data));
        }
    }

    private void getAnalyticsData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(),ulbId);
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.progress_loading));
        apiService.getUlbTrackerData(mobileRequestEntity).enqueue(new Callback<ULBAnalyticsFirstEntity>() {
            @Override
            public void onResponse(Call<ULBAnalyticsFirstEntity> call, Response<ULBAnalyticsFirstEntity> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    firstAnalyticsEntity = response.body();
                    if (firstAnalyticsEntity != null) {

                        estimations_tv.setOnClickListener(ULBAnalyticsFragment.this);
                        detailedEstimations_tv.setOnClickListener(ULBAnalyticsFragment.this);
                        procurements_tv.setOnClickListener(ULBAnalyticsFragment.this);
                        workOrders_tv.setOnClickListener(ULBAnalyticsFragment.this);

                        if (getArguments() != null) {
                            circle_tv.setText(getArguments().getString("circle_name"));
                        }

                        if (firstAnalyticsEntity.getWorkStages() != null) {
                            showWorkStagesInfo(firstAnalyticsEntity.getWorkStages());
                        }

                        if (firstAnalyticsEntity.getMainCategory() != null && !firstAnalyticsEntity.getMainCategory().isEmpty()) {
                            showMainCategoryAnalyticsVerticalBarChart();
                        } else {
                            mainCategory_bc.setNoDataText(getString(R.string.no_data));
                            mainCategory_bc.invalidate();
                        }

                        if (firstAnalyticsEntity.getStatusOfWork() != null && !firstAnalyticsEntity.getStatusOfWork().isEmpty()) {
                            showPieChart(firstAnalyticsEntity.getStatusOfWork(), workStatus_pc, (WebView) rootView.findViewById(R.id.work_status_wb), false, Utils.CHART_TYPE_STATUS_OF_WORK);
                        } else {
                            workStatus_pc.setNoDataText(getString(R.string.no_data));
                            workStatus_pc.invalidate();
                        }

                        if (firstAnalyticsEntity.getNatureOfWork() != null && !firstAnalyticsEntity.getNatureOfWork().isEmpty()) {
                            showPieChart(firstAnalyticsEntity.getNatureOfWork(), natureOfWork_pc, (WebView) rootView.findViewById(R.id.nature_of_work_wb), true, Utils.CHART_TYPE_NATURE_OF_WORK);
                        } else {
                            natureOfWork_pc.setNoDataText(getString(R.string.no_data));
                            natureOfWork_pc.invalidate();
                        }

                        if (firstAnalyticsEntity.getTypeOfFund() != null && !firstAnalyticsEntity.getTypeOfFund().isEmpty()) {
                            showFundTypeAnalyticsHorizontalBarChart();
                        } else {
                            fundType_hbc.setNoDataText(getString(R.string.no_data));
                            fundType_hbc.invalidate();
                        }
                        if (firstAnalyticsEntity.getFinancialDetails() != null) {
                            showFinancialInfo(firstAnalyticsEntity.getFinancialDetails());
                        }
                    } else {
                        mainCategory_bc.setNoDataText(getString(R.string.no_data));
                        workStatus_pc.setNoDataText(getString(R.string.no_data));
                        natureOfWork_pc.setNoDataText(getString(R.string.no_data));
                        fundType_hbc.setNoDataText(getString(R.string.no_data));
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
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ULBAnalyticsFirstEntity> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @Override
    public void onStart() {
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.more_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId()) {

            case R.id.menu_more:
                int cx = (revealView_ll.getLeft() + revealView_ll.getRight());
//                int cy = (revealView_ll.getTop() + revealView_ll.getBottom())/2;
                int cy = revealView_ll.getTop();

                int radius = Math.max(revealView_ll.getWidth(), revealView_ll.getHeight());

                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {


                    SupportAnimator animator =
                            ViewAnimationUtils.createCircularReveal(revealView_ll, cx, cy, 0, radius);
                    animator.setInterpolator(new AccelerateDecelerateInterpolator());
                    animator.setDuration(200);

                    SupportAnimator animator_reverse = animator.reverse();

                    if (hidden) {
                        revealView_ll.setVisibility(View.VISIBLE);
                        animator.start();
                        hidden = false;
                    } else {
                        animator_reverse.addListener(new SupportAnimator.AnimatorListener() {
                            @Override
                            public void onAnimationStart() {

                            }

                            @Override
                            public void onAnimationEnd() {
                                revealView_ll.setVisibility(View.INVISIBLE);
                                hidden = true;

                            }

                            @Override
                            public void onAnimationCancel() {

                            }

                            @Override
                            public void onAnimationRepeat() {

                            }
                        });
                        animator_reverse.start();

                    }
                } else {
                    if (hidden) {
                        Animator anim = android.view.ViewAnimationUtils.createCircularReveal(revealView_ll, cx, cy, 0, radius);
                        revealView_ll.setVisibility(View.VISIBLE);
                        anim.start();
                        hidden = false;

                    } else {
                        Animator anim = android.view.ViewAnimationUtils.createCircularReveal(revealView_ll, cx, cy, radius, 0);
                        anim.addListener(new AnimatorListenerAdapter() {
                            @Override
                            public void onAnimationEnd(Animator animation) {
                                super.onAnimationEnd(animation);
                                revealView_ll.setVisibility(View.INVISIBLE);
                                hidden = true;
                            }
                        });
                        anim.start();

                    }
                }
                break;
        }
        return false;
    }

   /* @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.more_menu);
        //  inflater.inflate(R.menu.view_image_menu, menu);
        //    this.menu = menu;
        //    menu.getItem(0).setEnabled(false);
    }*/
    /**
     * Displays work stages related info on the screen
     *
     * @param workStages Work stages info to be displayed
     */
    private void showWorkStagesInfo(WorkStagesAnalyticsEntity workStages) {
        int totalWorks = workStages.getEstimations() + workStages.getDetailEstimations()
                + workStages.getProcurements() + workStages.getWorkOrders();
        totalWorks_tv.setText("" + totalWorks);
        estimations_tv.setText("" + workStages.getEstimations());
        detailedEstimations_tv.setText("" + workStages.getDetailEstimations());
        procurements_tv.setText("" + workStages.getProcurements());
        workOrders_tv.setText("" + workStages.getWorkOrders());
    }

    private void showMainCategoryAnalyticsVerticalBarChart() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();

        for (int i = 0; i < firstAnalyticsEntity.getMainCategory().size(); i++) {
            ChartDataEntity chartDataEntity = firstAnalyticsEntity.getMainCategory().get(i);
            float typePercentage = ((float) chartDataEntity.getNoOfWorks() / firstAnalyticsEntity.getWorkStages().getWorkOrders()) * 100;
            entries.add(new BarEntry(chartDataEntity.getNoOfWorks(), i));
            labels.add(chartDataEntity.getTypeName() + " - " + chartDataEntity.getNoOfWorks() + " (" + String.format("%.2f", typePercentage) + "%)");
            emptyLabels.add("");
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
        mainCategory_bc.getAxisRight().setDrawLabels(false);
        mainCategory_bc.setData(data);
        mainCategory_bc.setDescription("");
        mainCategory_bc.animateXY(3000, 3000);
        mainCategory_bc.invalidate();
        mainCategory_bc.getLegend().setEnabled(false);   // Hide the legend
        mainCategory_bc.getAxisLeft().setTextColor(Color.WHITE);
        mainCategory_bc.getAxisRight().setTextColor(Color.WHITE);
        mainCategory_bc.getXAxis().setTextColor(Color.WHITE);
        mainCategory_bc.getAxisRight().setEnabled(false);
        mainCategory_bc.setMarkerView(new AnalyticsCustomMarkerView(context,
                firstAnalyticsEntity.getMainCategory()));

        String text = "<html style='background-color:rgb(0,0,0);'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        WebView webView = (WebView) rootView.findViewById(R.id.work_type_wb);
        webView.loadData(text, "text/html", "utf-8");

        /*fundType_hbc.setMarkerView(new MilestoneAnalyticsCustomMarker(context, R.layout.milestone_analytics_custom_marker,
                    firstAnalyticsEntity.getMileStonesList()));*/
        //    Log.w("FragAnalytics", "Milestone List Not Empty : " + milestonesList);


        mainCategory_bc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                String typeId = firstAnalyticsEntity.getMainCategory().get(e.getXIndex()).getId();

                Bundle bundle = new Bundle();
                bundle.putInt("chart_type", Utils.CHART_TYPE_MAIN_CATEGORY);
                bundle.putString("type_id", typeId);
                bundle.putString("type_name", firstAnalyticsEntity.getMainCategory().get(e.getXIndex()).getTypeName());
                bundle.putString("ulb_id", ulbId);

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
    }

    private void showFundTypeAnalyticsHorizontalBarChart() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();

        for (int i = 0; i < firstAnalyticsEntity.getTypeOfFund().size(); i++) {
            ChartDataEntity chartDataEntity = firstAnalyticsEntity.getTypeOfFund().get(i);
            float typePercentage = ((float) chartDataEntity.getNoOfWorks() / firstAnalyticsEntity.getWorkStages().getWorkOrders()) * 100;
            entries.add(new BarEntry(chartDataEntity.getNoOfWorks(), i));
            labels.add(chartDataEntity.getTypeName() + " - " + chartDataEntity.getNoOfWorks() + " (" + String.format("%.2f", typePercentage) + "%)");
            emptyLabels.add("");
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
        fundType_hbc.getAxisRight().setDrawLabels(false);
        fundType_hbc.setData(data);
        fundType_hbc.setDescription("");
        fundType_hbc.animateXY(3000, 3000);
        fundType_hbc.invalidate();
        fundType_hbc.getLegend().setEnabled(false);   // Hide the legend
        fundType_hbc.getAxisLeft().setTextColor(Color.WHITE);
        fundType_hbc.getAxisRight().setTextColor(Color.WHITE);
        fundType_hbc.getXAxis().setTextColor(Color.WHITE);
        fundType_hbc.getAxisRight().setEnabled(false);
        fundType_hbc.setMarkerView(new AnalyticsCustomMarkerView(context,
                firstAnalyticsEntity.getTypeOfFund()));

        String text = "<html style='background-color:rgb(0,0,0);'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        WebView webView = (WebView) rootView.findViewById(R.id.fund_type_wb);
        webView.loadData(text, "text/html", "utf-8");

        /*fundType_hbc.setMarkerView(new MilestoneAnalyticsCustomMarker(context, R.layout.milestone_analytics_custom_marker,
                    firstAnalyticsEntity.getMileStonesList()));*/
        //    Log.w("FragAnalytics", "Milestone List Not Empty : " + milestonesList);

        fundType_hbc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                String typeId = firstAnalyticsEntity.getTypeOfFund().get(e.getXIndex()).getId();

                Bundle bundle = new Bundle();
                bundle.putInt("chart_type", Utils.CHART_TYPE_FUND_TYPE);
                bundle.putString("type_id", typeId);
                bundle.putString("type_name", firstAnalyticsEntity.getTypeOfFund().get(e.getXIndex()).getTypeName());
                bundle.putString("ulb_id", ulbId);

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
    }

    private void showPieChart(final List<ChartDataEntity> chartDataList, PieChart pieChart, WebView webView, boolean drawHole, final int chartType) {
        ArrayList<Entry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        for (int i = 0; i < chartDataList.size(); i++) {
            ChartDataEntity chartDataEntity = chartDataList.get(i);
            float typePercentage = ((float) chartDataEntity.getNoOfWorks() / firstAnalyticsEntity.getWorkStages().getWorkOrders()) * 100;
            Log.w("AnalyticsFrag", chartDataEntity.getTypeName() + " - " + typePercentage);
            entries.add(new Entry(typePercentage, i));
            labels.add(chartDataEntity.getTypeName() + " - " + chartDataEntity.getNoOfWorks() + " (" + String.format("%.2f", typePercentage) + "%)");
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
                return String.format("%.2f", value) + " % ";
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
        pieChart.setData(data); //set data into chart
        pieChart.setNoDataText(getString(R.string.please_wait_dialog));

        //  pieChart.getLegend().setEnabled(false);
        pieChart.setDrawSliceText(false);
        pieChart.setDrawHoleEnabled(drawHole);
        pieChart.getLegend().setTextColor(Color.WHITE);
        pieChart.animateY(3000);
        String text = "<html style='background-color:rgb(0,0,0);'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        webView.loadData(text, "text/html", "utf-8");
        pieChart.getLegend().setWordWrapEnabled(true);
        pieChart.getLegend().setEnabled(false);
        pieChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                String typeId = chartDataList.get(e.getXIndex()).getId();

                Bundle bundle = new Bundle();
                bundle.putInt("chart_type", chartType);
                bundle.putString("type_id", typeId);
                bundle.putString("type_name", chartDataList.get(e.getXIndex()).getTypeName());
                bundle.putString("ulb_id", ulbId);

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

    }

    /**
     * Displays finance related info on the screen
     *
     * @param financialDetails Financial info to be displayed
     */
    private void showFinancialInfo(ULBFinancialDetails financialDetails) {
        NumberFormat formatter = new DecimalFormat("#0.00");
        estimatedAmount_tv.setText(getString(R.string.rupee) + " " + formatter.format(financialDetails.getEstimatedAmount()));
        paidAmount_tv.setText(getString(R.string.rupee) + " " + formatter.format(financialDetails.getPaidAmount()));
        balanceAmount_tv.setText(getString(R.string.rupee) + " " + formatter.format(financialDetails.getOutstandingAmount()));
    }


    public void hideCircularReveal() {
        if (!hidden) {
            int cx = (revealView_ll.getLeft() + revealView_ll.getRight());
//                int cy = (revealView_ll.getTop() + revealView_ll.getBottom())/2;
            int cy = revealView_ll.getTop();

            int radius = Math.max(revealView_ll.getWidth(), revealView_ll.getHeight());

            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {


                SupportAnimator animator =
                        ViewAnimationUtils.createCircularReveal(revealView_ll, cx, cy, 0, radius);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.setDuration(200);

                SupportAnimator animator_reverse = animator.reverse();

                animator_reverse.addListener(new SupportAnimator.AnimatorListener() {
                    @Override
                    public void onAnimationStart() {

                    }

                    @Override
                    public void onAnimationEnd() {
                        revealView_ll.setVisibility(View.INVISIBLE);
                        hidden = true;

                    }

                    @Override
                    public void onAnimationCancel() {

                    }

                    @Override
                    public void onAnimationRepeat() {

                    }
                });
                animator_reverse.start();

            } else {
                Animator anim = android.view.ViewAnimationUtils.createCircularReveal(revealView_ll, cx, cy, radius, 0);
                anim.addListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        super.onAnimationEnd(animation);
                        revealView_ll.setVisibility(View.INVISIBLE);
                        hidden = true;
                    }
                });
                anim.start();
            }
        } else {
            ((MainActivity) getActivity()).onBack();
        }
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }
}
