package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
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
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SchemesAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainDataEntity;
import com.leadwinner.gpms_upsida.models.EnumUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CategoryMarker;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 5/04/2018.
 */

public class SuperAdminTabTwo extends Fragment {
    View view;
    private LinearLayout category_details_ll, scheme_details_ll,category_stage_wise_list_ll,scheme_wise_list_ll,status_of_work_ll;
    Context context;
    private ProgressDialog dialog;
    private BarChart category_bc;
    private WebView category_wv;
    private SAMainDataEntity responseEntity;
    private TextView tv_mile_stone_not_achieved, tv_work_order_issued, tv_to_be_started, tv_initialized,
            tv_in_progress, total_works_tv;
    private PieChart status_of_works_piechart;
    private WebView need_attension_wv;
    private ListView schemes_lv;
    private TextView status_of_work_tv;


    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.sa_overall_tab_fragment, container, false);
            context = getContext();
            init();
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getdata();
            } else {
                Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
            }
        }
        return view;
    }

    private void init() {
        category_bc = (BarChart) view.findViewById(R.id.category_bc);
        category_wv = (WebView) view.findViewById(R.id.category_wv);
        tv_work_order_issued = (TextView) view.findViewById(R.id.tv_work_order_issued);
        tv_to_be_started = (TextView) view.findViewById(R.id.tv_to_be_started);
        tv_initialized = (TextView) view.findViewById(R.id.tv_initialized);
        tv_in_progress = (TextView) view.findViewById(R.id.tv_in_progress);
        category_details_ll = (LinearLayout) view.findViewById(R.id.category_details_ll);
        status_of_works_piechart = (PieChart) view.findViewById(R.id.status_of_works_piechart);
        need_attension_wv = (WebView) view.findViewById(R.id.need_attension_wv);
        tv_mile_stone_not_achieved = (TextView) view.findViewById(R.id.tv_mile_stone_not_achieved);
        schemes_lv=(ListView)view.findViewById(R.id.schemes_lv);
        category_stage_wise_list_ll =  view.findViewById(R.id.category_stage_wise_list_ll);
        scheme_wise_list_ll = view.findViewById(R.id.scheme_wise_list_ll);
        status_of_work_ll = view.findViewById(R.id.status_of_work_ll);
        total_works_tv = view.findViewById(R.id.total_works_tv);
        status_of_work_tv = view.findViewById(R.id.status_of_work_tv);
        total_works_tv.setText("No Of "+ SPHelper.getSP(context, "worksLabel")+"s");
        status_of_work_tv.setText("Status Of "+ SPHelper.getSP(context, "worksLabel")+"s");

        // Here We are Showing only which have Permissions only (Inner Analytics Page)
        if(Utils.getPermission2(context, Utils.PERMISSION_MOB_CATEGORY_STAGE_LIST)){
            category_stage_wise_list_ll.setVisibility(View.VISIBLE);
        }else{
            category_stage_wise_list_ll.setVisibility(View.GONE);
        }
        if(Utils.getPermission2(context, Utils.PERMISSION_MOB_CATEGORY_STAGE_LIST)){
            category_stage_wise_list_ll.setVisibility(View.VISIBLE);
        }else{
            category_stage_wise_list_ll.setVisibility(View.GONE);
        }
        if(Utils.getPermission2(context, Utils.MOB_SCHEME_WISE_WORKS)){
            scheme_wise_list_ll.setVisibility(View.VISIBLE);
        }else{
            scheme_wise_list_ll.setVisibility(View.GONE);
        }
        if(Utils.getPermission2(context, Utils.MOB_STATUS_OF_WORKS)){
            status_of_work_ll.setVisibility(View.VISIBLE);
        }else{
            status_of_work_ll.setVisibility(View.GONE);
        }
    }

    private void getdata() {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getSuperAdmin(mobileRequestEntity).enqueue(new Callback<SAMainDataEntity>() {
            @Override
            public void onResponse(Call<SAMainDataEntity> call, Response<SAMainDataEntity> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    responseEntity = response.body();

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


    private void populateData() {

        for (int i = 0; i < responseEntity.getMainCategories().size(); i++) {
            LayoutInflater inflater = LayoutInflater.from(context);
            View category_view = inflater.inflate(R.layout.sa_finance_item_view, null);
            TextView tv_categoy_name = (TextView) category_view.findViewById(R.id.tv_categoy_name);
            TextView tv_no_of_work = (TextView) category_view.findViewById(R.id.tv_no_of_work);
            TextView tv_approved_amount = (TextView) category_view.findViewById(R.id.tv_approved_amount);
            TextView tv_executed_amount = (TextView) category_view.findViewById(R.id.tv_executed_amount);
            TextView tv_s_no = (TextView) category_view.findViewById(R.id.s_no_tv);
            TextView tv_initilized = (TextView) category_view.findViewById(R.id.tv_initilized);
            TextView tv_not_started = (TextView) category_view.findViewById(R.id.tv_not_started);
            TextView tv_in_progress = (TextView) category_view.findViewById(R.id.tv_in_progress);
            TextView tv_on_hold = (TextView) category_view.findViewById(R.id.tv_on_hold);
            TextView tv_completed = (TextView) category_view.findViewById(R.id.tv_completed);
            TextView tv_percentage = (TextView) category_view.findViewById(R.id.tv_percentage);
            tv_percentage.setVisibility(View.GONE);

            tv_categoy_name.setText(responseEntity.getMainCategories().get(i).getMainCategory());
            tv_no_of_work.setText("" + responseEntity.getMainCategories().get(i).getCount());
            tv_approved_amount.setVisibility(View.GONE);
            tv_executed_amount.setVisibility(View.GONE);
            tv_approved_amount.setText("" + Utils.getAmount(responseEntity.getMainCategories().get(i).getApprovedAmount()));
            tv_executed_amount.setText("" + Utils.getAmount(responseEntity.getMainCategories().get(i).getExecutedAmount()));

            double initPer=(responseEntity.getMainCategories().get(i).getIntialized()/(double)responseEntity.getMainCategories().get(i).getCount())*100;
            double getNotStarted=(responseEntity.getMainCategories().get(i).getNotStarted()/(double)responseEntity.getMainCategories().get(i).getCount())*100;
            double getInprogress=(responseEntity.getMainCategories().get(i).getInprogress()/(double)responseEntity.getMainCategories().get(i).getCount())*100;
            double getOnhold=(responseEntity.getMainCategories().get(i).getOnhold()/(double)responseEntity.getMainCategories().get(i).getCount())*100;
            double getCompleted=(responseEntity.getMainCategories().get(i).getCompleted()/(double)responseEntity.getMainCategories().get(i).getCount())*100;

            tv_initilized.setText("" + responseEntity.getMainCategories().get(i).getIntialized()+"("+ String.format("%.2f",Float.parseFloat(String.valueOf(initPer)))+"%)");
            tv_not_started.setText("" + responseEntity.getMainCategories().get(i).getNotStarted()+"("+ String.format("%.2f",Float.parseFloat(String.valueOf(getNotStarted)))+"%)");
            tv_in_progress.setText("" + responseEntity.getMainCategories().get(i).getInprogress()+"("+ String.format("%.2f",Float.parseFloat(String.valueOf(getInprogress)))+"%)");
            tv_on_hold.setText("" + responseEntity.getMainCategories().get(i).getOnhold()+"("+ String.format("%.2f",Float.parseFloat(String.valueOf(getOnhold)))+"%)");
            tv_completed.setText("" + responseEntity.getMainCategories().get(i).getCompleted()+"("+ String.format("%.2f",Float.parseFloat(String.valueOf(getCompleted)))+"%)");
//            tv_percentage.setText("" + String.format("%.0f",Float.parseFloat(responseEntity.getMainCategories().get(i).getPercentage())) + " %");

            int count = i + 1;
            tv_s_no.setText("" + count);
            category_details_ll.addView(category_view);
        }

        SchemesAdapter adapter=new SchemesAdapter(context, responseEntity.getSchemes());
        schemes_lv.setAdapter(adapter);
        ListAdapter listadp = schemes_lv.getAdapter();
        if (listadp != null) {
            int totalHeight = 0;
            for (int i = 0; i < listadp.getCount(); i++) {
                View listItem = listadp.getView(i, null, schemes_lv);
                listItem.measure(0, 0);
                totalHeight += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = schemes_lv.getLayoutParams();
            params.height = totalHeight + (schemes_lv.getDividerHeight() * (listadp.getCount() - 1));
            schemes_lv.setLayoutParams(params);
            schemes_lv.requestLayout();
        }

       /* for (int i = 0; i < responseEntity.getSchemes().size(); i++) {
            LayoutInflater inflater = LayoutInflater.from(context);
            View category_view = inflater.inflate(R.layout.sa_schemes_item_view, null);
            TextView tv_scheme_name = (TextView) category_view.findViewById(R.id.tv_scheme_name);
            TextView tv_scheme_code = (TextView) category_view.findViewById(R.id.tv_scheme_code);
            TextView tv_no_of_work = (TextView) category_view.findViewById(R.id.tv_no_of_work);
            TextView tv_estimate_amount = (TextView) category_view.findViewById(R.id.tv_estimate_amount);
            TextView tv_expenditure_amount = (TextView) category_view.findViewById(R.id.tv_expenditure_amount);
            TextView tv_percentage = (TextView) category_view.findViewById(R.id.tv_percentage);
            TextView tv_s_no = (TextView) category_view.findViewById(R.id.s_no_tv);

            if (responseEntity.getSchemes().get(i).getScheme() != null) {
                tv_scheme_name.setText("" + responseEntity.getSchemes().get(i).getScheme());
            }
            tv_no_of_work.setText("" + responseEntity.getSchemes().get(i).getTotalWorks());
            tv_estimate_amount.setText("" + Utils.getAmount(responseEntity.getSchemes().get(i).getTotalEstimatedCost()));
            if (responseEntity.getSchemes().get(i).getSchemeCode() != null) {
                tv_scheme_code.setText("" + responseEntity.getSchemes().get(i).getSchemeCode());
            }
            int count = i + 1;
            tv_s_no.setText("" + count);
            scheme_details_ll.addView(category_view);
        }
*/

        showCategoryBarChart();
        tv_work_order_issued.setText("" + responseEntity.getNeedsAttention().getWorkOrderIssued());
        tv_initialized.setText("" + responseEntity.getNeedsAttention().getIntialized());
        tv_to_be_started.setText("" + responseEntity.getNeedsAttention().getNotStarted());
        tv_in_progress.setText("" + responseEntity.getNeedsAttention().getInProgress());
        tv_mile_stone_not_achieved.setText(""+responseEntity.getNeedsAttention().getCompleted());

        ObservetionsPieChart();
    }

    private void showCategoryBarChart() {

        List<SAMainCategoryEntity> categoryList = responseEntity.getMainCategories();

        if (categoryList != null && !categoryList.isEmpty()) {

            ArrayList<BarEntry> entries1 = new ArrayList<BarEntry>();
            ArrayList<BarEntry> entries2 = new ArrayList<BarEntry>();
            ArrayList<BarEntry> entries3 = new ArrayList<BarEntry>();
            ArrayList<BarEntry> entries4 = new ArrayList<BarEntry>();
            ArrayList<BarEntry> entries5 = new ArrayList<BarEntry>();
            ArrayList<String> labels = new ArrayList<String>();


            for (int i = 0; i < categoryList.size(); i++) {
                SAMainCategoryEntity entity = categoryList.get(i);
              /*  entries1.add(new BarEntry((float) entity.getApprovedAmount(), i));
                entries2.add(new BarEntry((float) entity.getExecutedAmount(), i));
*/
                entries1.add(new BarEntry((float) entity.getNotStarted(), i));
                entries2.add(new BarEntry((float) entity.getIntialized(), i));
                entries3.add(new BarEntry((float) entity.getInprogress(), i));
                entries4.add(new BarEntry((float) entity.getOnhold(), i));
                entries5.add(new BarEntry((float) entity.getCompleted(), i));

                //  labels.add(categoryList.get(i).getMainCategory() + "");
                labels.add((i + 1) + "");

            }

           /* for (int i = 0; i < categoryList.size(); i++) {
                SAMainCategoryEntity entity = categoryList.get(i);
                entries2.add(new BarEntry((float) entity.getExecutedAmount(), i));
            }*/

            int[] customColors = new int[5];
          /*  customColors[0] = Color.rgb(65, 205, 16);
            customColors[1] = Color.rgb(223, 165, 47);
            customColors[2] = Color.rgb(65, 205, 16);
            customColors[3] = Color.rgb(223, 165, 47);
            customColors[4] = Color.rgb(223, 165, 47);
*/
            customColors[0] = Color.rgb(240, 248, 0);
            customColors[1] = Color.rgb(110, 239, 241);
            customColors[2] = Color.rgb(113, 222, 136);
            customColors[3] = Color.rgb(248, 4, 0);
            customColors[4] = Color.rgb(65, 205, 16);

            BarDataSet barDataSet1 = new BarDataSet(entries1, " To be started ");
            barDataSet1.setBarSpacePercent(25f);
            barDataSet1.setColor(customColors[0]);
            //    barDataSet1.setColor(getResources().getColor(android.R.color.white));
            BarDataSet barDataSet2 = new BarDataSet(entries2, "Initialized");
            barDataSet2.setBarSpacePercent(25f);
            barDataSet2.setColor(customColors[1]);

            BarDataSet barDataSet3 = new BarDataSet(entries3, "In progress");
            barDataSet3.setBarSpacePercent(25f);
            barDataSet3.setColor(customColors[2]);

            BarDataSet barDataSet4 = new BarDataSet(entries4, "On hold");
            barDataSet4.setBarSpacePercent(25f);
            barDataSet4.setColor(customColors[3]);

            BarDataSet barDataSet5 = new BarDataSet(entries5, "Completed");
            barDataSet5.setBarSpacePercent(25f);
            barDataSet5.setColor(customColors[4]);
            //    barDataSet2.setColor(getResources().getColor(android.R.color.holo_orange_dark));

            ArrayList dataSets = new ArrayList();
            dataSets.add(barDataSet1);
            dataSets.add(barDataSet2);
            dataSets.add(barDataSet3);
            dataSets.add(barDataSet4);
            dataSets.add(barDataSet5);

            BarData data = new BarData(labels, dataSets); // initialize the Bardata with argument labels and dataSet<br />
            data.setValueTextColor(Color.WHITE);
            data.setDrawValues(false);
            category_bc.setData(data);
            category_bc.setDescription("");
            category_bc.animateXY(1000, 1000);
            category_bc.invalidate();
            category_bc.getLegend().setEnabled(true);   // Hide the legend
            category_bc.getLegend().setTextColor(Color.WHITE);
            category_bc.getAxisLeft().setTextColor(Color.WHITE);
            //   category_bc.getAxisRight().setTextColor(Color.WHITE);
            category_bc.getAxisRight().setEnabled(false);
            category_bc.getXAxis().setTextColor(Color.WHITE);


            category_bc.setMarkerView(new CategoryMarker(context,
                    categoryList));

              /*  // these rgb values should match with customColors
                ArrayList<String> rgbValues = new ArrayList<>();
                rgbValues.add("(65, 205, 16)");
                rgbValues.add("(218, 30, 42)");

                String text = "<html style='background-color:rgb(0,0,0);'> <body>";

                int colorsSize = rgbValues.size();
                for (int i = 0; i < customColors.length; i++) {
                    text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
                }

                text += "</body></html>";
                category_wv.loadData(text, "text/html", "utf-8");
*/

        } else {
            category_bc.setNoDataText(getString(R.string.no_data));
            category_bc.invalidate();
//            BOQchart_header_tv.setVisibility(View.GONE);
//            boqBarchart.setVisibility(View.GONE);
        }

    }

    public void ObservetionsPieChart() {

        ArrayList<Entry> entries = new ArrayList<>();
        //entries.add(new Entry((float) responseEntity.getNeedsAttention().getEoatCount(),0));
        entries.add(new Entry((float) responseEntity.getNeedsAttention().getIntialized(), 0));
        entries.add(new Entry((float) responseEntity.getNeedsAttention().getNotStarted(), 1));
        entries.add(new Entry((float) responseEntity.getNeedsAttention().getInProgress(), 2));
        entries.add(new Entry((float) responseEntity.getNeedsAttention().getCompleted(), 3));


        ArrayList<String> labels = new ArrayList<String>();
        // labels.add("Eoat");
        labels.add("Initialized");
        labels.add("To be started");
        labels.add("In progress");
        labels.add("Completed");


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
       /* for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.LIBERTY_COLORS[i % ColorTemplate.LIBERTY_COLORS.length];
        }*/
        customColors[0] = Color.rgb(80, 185, 108);
        customColors[1] = Color.rgb(231, 65, 47);
        customColors[2] = Color.rgb(45, 165, 147);
        customColors[3] = Color.rgb(223, 165, 47);

        dataset.setColors(customColors); // set the color
        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(65, 205, 16)");
        rgbValues.add("(218, 30, 42)");
        rgbValues.add("(45, 165, 147)");
        rgbValues.add("(223, 165, 47)");


        PieData data = new PieData(labels, dataset); // initialize Piedata
        status_of_works_piechart.setData(data); //set data into chart
        status_of_works_piechart.getLegend().setTextColor(Color.WHITE);
        status_of_works_piechart.getLegend().setFormSize(13f);
        status_of_works_piechart.setDescription("");
        status_of_works_piechart.invalidate();
        status_of_works_piechart.setDrawSliceText(false);
      /*  workProgressPiechart.setCenterText(context.getString(R.string.ecv_analytics) + "\n"
                + Utils.getAmount(analyticsEntity.getApprovedVsExecuted().getEstimatedContractValue()));*/
        //    pieChart.setDescription("BOQ Progress");
        //    pieChart.setDescriptionColor(Color.WHITE);
        status_of_works_piechart.animateY(3000);

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        need_attension_wv.setBackgroundColor(Color.TRANSPARENT);
        need_attension_wv.loadData(text, "text/html; charset=utf-8", "utf-8");
        status_of_works_piechart.getLegend().setWordWrapEnabled(true);
        status_of_works_piechart.getLegend().setEnabled(false);

        status_of_works_piechart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                Fragment fragment = new WorkStatusListFragment();
                Bundle bundle = new Bundle();
                switch (e.getXIndex()) {
                    case 0:
                        bundle.putString("status", EnumUtils.WorkOrderStatus.INITIALIZED.toString());
                        break;
                    case 1:
                        bundle.putString("status", EnumUtils.WorkOrderStatus.TO_BE_STARTED.toString());
                        break;
                    case 2:
                        bundle.putString("status", EnumUtils.WorkOrderStatus.IN_PROGRESS.toString());
                        break;
                    case 3:
                        bundle.putString("status", EnumUtils.WorkOrderStatus.COMPLETED.toString());
                        break;
                }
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


}
