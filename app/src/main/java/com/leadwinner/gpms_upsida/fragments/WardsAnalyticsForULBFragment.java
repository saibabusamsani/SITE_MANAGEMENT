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
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SetupAreasEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardEntity;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CustomValueFormatter;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.fragments.SuperAdminTabOne.CUSTOM_COLORS_FOR_ZONES;

public class WardsAnalyticsForULBFragment extends Fragment {
    private View view;
    private Context context;
    private BarChart subdivision_bc, category_bc;
    private WebView sub_division_wv, category_wv;
    private List<WardEntity> subDivisionsList;
    private List<SAMainCategoryEntity> categoryEntityList;
    private ProgressDialog dialog;
    LinearLayout sub_division_ll;
    private String ulbName, ulbCode;
    private TextView sub_division_name_tv, division_name_tv, tv_head_wardlable, tv_head_wardcodelable;
    List<SetupAreasEntity> areasEntities;
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.ward_analytics_list, container, false);
            context = getContext();
            division_name_tv = (TextView) view.findViewById(R.id.division_name_tv);
            tv_head_wardlable = (TextView) view.findViewById(R.id.tv_head_wardlable);
            tv_head_wardcodelable = (TextView) view.findViewById(R.id.tv_head_wardcodelable);
            subdivision_bc = (BarChart) view.findViewById(R.id.sub_division_bc);
            sub_division_wv = (WebView) view.findViewById(R.id.sub_division_wv);
            sub_division_ll = (LinearLayout) view.findViewById(R.id.sub_division_ll);
            sub_division_name_tv = (TextView) view.findViewById(R.id.sub_division_name_tv);
            category_bc = (BarChart) view.findViewById(R.id.category_bc);
            category_wv = (WebView) view.findViewById(R.id.category_wv);
            Bundle bundle = getArguments();
            ulbCode = bundle.getString("ulbCode");
            ulbName = bundle.getString("ulbName");
            division_name_tv.setText("" + ulbName);


         try {

             areasEntities= AreaHierarchyUtils.getAreaHierarchy(context);
             tv_head_wardlable.setText(""+ areasEntities.get(0).getName());
             tv_head_wardcodelable.setVisibility(View.GONE);
             tv_head_wardcodelable.setText(""+ SPHelper.getSP(context,"wardLableName")+" Code");
         }catch (Exception e)
         {
             Log.e(Utils.EXCEPTION,e.toString());
         }
            getdata();
        }
        return view;
    }


    private void getdata() {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
        mobileRequestEntity.setUlbCode(ulbCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getWardsList(mobileRequestEntity).enqueue(new Callback<List<WardEntity>>() {
            @Override
            public void onResponse(Call<List<WardEntity>> call, Response<List<WardEntity>> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    subDivisionsList = response.body();
                    Log.w("Http", subDivisionsList.toString());

                    if (subDivisionsList != null) {
                        populateData();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }

            }

            @Override
            public void onFailure(Call<List<WardEntity>> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                dialog.dismiss();
            }
        });
    }

    private void populateData() {
        for (int i = 0; i < subDivisionsList.size(); i++) {
            LayoutInflater inflater = LayoutInflater.from(context);
            View subdivision_item_view = inflater.inflate(R.layout.sub_divisions_list_item, null);
            TextView tv_sub_division_name = (TextView) subdivision_item_view.findViewById(R.id.sub_division_name_tv);
            TextView tv_no_of_work = (TextView) subdivision_item_view.findViewById(R.id.tv_no_of_work);
            TextView s_no_tv = (TextView) subdivision_item_view.findViewById(R.id.s_no_tv);
            TextView tv_locality_code = (TextView) subdivision_item_view.findViewById(R.id.tv_locality_code);
            TextView remaining_amount_tv = (TextView) subdivision_item_view.findViewById(R.id.remaining_amount_tv);
            TextView executed_amount_tv = (TextView) subdivision_item_view.findViewById(R.id.executed_amount_tv);

            tv_sub_division_name.setText(subDivisionsList.get(i).getWardName());
            tv_no_of_work.setText("" + subDivisionsList.get(i).getTotalWorks());
            tv_locality_code.setText("" + subDivisionsList.get(i).getWardCode());
            remaining_amount_tv.setVisibility(View.GONE);
            executed_amount_tv.setVisibility(View.GONE);
            remaining_amount_tv.setText("" + Utils.getAmount(subDivisionsList.get(i).getRemainingAmount()));
            executed_amount_tv.setText("" + Utils.getAmount(subDivisionsList.get(i).getExecutedAmount()));

            int count = i + 1;
            s_no_tv.setText("" + count);
            sub_division_ll.addView(subdivision_item_view);
        }
        subDivisionBarchart();


    }


    private void subDivisionBarchart() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();

        for (int i = 0; i < subDivisionsList.size(); i++) {
            WardEntity entity = subDivisionsList.get(i);
            entries.add(new BarEntry((float) entity.getTotalWorks(), i));
            labels.add(entity.getWardName() + " - " + entity.getTotalWorks());
            emptyLabels.add((i + 1) + "");
        }

        BarDataSet dataSet = new BarDataSet(entries, "");
        // dataSet.setBarSpacePercent(25f);
        // dataSet.setColors(ColorTemplate.JOYFUL_COLORS);

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = CUSTOM_COLORS_FOR_ZONES[i % CUSTOM_COLORS_FOR_ZONES.length];
        }

        dataSet.setColors(customColors); // set the color

        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(88, 118, 188)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");

        BarData data = new BarData(emptyLabels, dataSet);
        data.setValueFormatter(new CustomValueFormatter());
        data.setValueTextColor(Color.WHITE);
        subdivision_bc.getAxisRight().setDrawLabels(false);
        subdivision_bc.setData(data);
        subdivision_bc.setDescription("");
        subdivision_bc.animateXY(3000, 3000);
        subdivision_bc.invalidate();
        subdivision_bc.getLegend().setEnabled(false);   // Hide the legend
        subdivision_bc.getAxisLeft().setTextColor(Color.WHITE);
        subdivision_bc.getAxisRight().setTextColor(Color.WHITE);
        subdivision_bc.getXAxis().setTextColor(Color.WHITE);
        subdivision_bc.getAxisRight().setEnabled(false);

/* zone_bc.setMarkerView(new AnalyticsCustomMarkerView(context,
                    firstAnalyticsEntity.getMainCategory()));
*/

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        sub_division_wv.setBackgroundColor(Color.TRANSPARENT);
        sub_division_wv.loadData(text, "text/html", "utf-8");


/*fundType_hbc.setMarkerView(new MilestoneAnalyticsCustomMarker(context, R.layout.milestone_analytics_custom_marker,
                    firstAnalyticsEntity.getMileStonesList()));*/

        //    Log.w("FragAnalytics", "Milestone List Not Empty : " + milestonesList);


        subdivision_bc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                getCategoryBarChartdata(subDivisionsList.get(e.getXIndex()).getWardName(), subDivisionsList.get(e.getXIndex()).getWardCode());
                Log.w("dataSetIndex", ":" + dataSetIndex);
            }

            @Override
            public void onNothingSelected() {

            }
        });


        if (subDivisionsList.size() > 0) {
            getCategoryBarChartdata(subDivisionsList.get(0).getWardName(), subDivisionsList.get(0).getWardCode());
        }
    }

    private void getCategoryBarChartdata(final String wardName, final String wardCode) {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, wardCode);
      //  mobileRequestEntity.setWard(wardName);
        mobileRequestEntity.setAreaId(Integer.parseInt(wardCode));
        mobileRequestEntity.setUlbCode(ulbCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getCategoryListFromSubdivision(mobileRequestEntity).enqueue(new Callback<List<SAMainCategoryEntity>>() {
            @Override
            public void onResponse(Call<List<SAMainCategoryEntity>> call, Response<List<SAMainCategoryEntity>> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    categoryEntityList = response.body();
                    Log.w("Http", categoryEntityList.toString());

                    if (categoryEntityList != null) {
                        categoryBarchart(wardName, wardCode);
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }

            }

            @Override
            public void onFailure(Call<List<SAMainCategoryEntity>> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                dialog.dismiss();
            }
        });
    }


    private void categoryBarchart(final String wardName, final String wardCode) {
        //todo subdivision name should be dynamic
        sub_division_name_tv.setText("" + wardName + " Category wise works");
        ArrayList<BarEntry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<String>();
        ArrayList<String> emptyLabels = new ArrayList<>();

        for (int i = 0; i < categoryEntityList.size(); i++) {
            SAMainCategoryEntity entity = categoryEntityList.get(i);
            entries.add(new BarEntry(entity.getCount(), i));
            labels.add(entity.getName());
            emptyLabels.add("");
        }

        BarDataSet dataSet = new BarDataSet(entries, "");
        // dataSet.setBarSpacePercent(25f);
        // dataSet.setColors(ColorTemplate.JOYFUL_COLORS);

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = CUSTOM_COLORS_FOR_ZONES[i % CUSTOM_COLORS_FOR_ZONES.length];
        }

        dataSet.setColors(customColors); // set the color

        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(88, 118, 188)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");

        BarData data = new BarData(emptyLabels, dataSet);
        data.setValueFormatter(new CustomValueFormatter());
        data.setValueTextColor(Color.WHITE);
        category_bc.getAxisRight().setDrawLabels(false);
        category_bc.setData(data);
        category_bc.setDescription("");
        category_bc.animateXY(3000, 3000);
        category_bc.invalidate();
        category_bc.getLegend().setEnabled(false);   // Hide the legend
        category_bc.getAxisLeft().setTextColor(Color.WHITE);
        category_bc.getAxisRight().setTextColor(Color.WHITE);
        category_bc.getXAxis().setTextColor(Color.WHITE);
        category_bc.getAxisRight().setEnabled(false);

/* zone_bc.setMarkerView(new AnalyticsCustomMarkerView(context,
                    firstAnalyticsEntity.getMainCategory()));
*/

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + "</div></div>";
        }

        text += "</body></html>";
        category_wv.setBackgroundColor(Color.TRANSPARENT);
        category_wv.loadData(text, "text/html", "utf-8");


        category_bc.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
                //    String typeId = firstAnalyticsEntity.getMainCategory().get(e.getXIndex()).getId();

                Bundle bundle = new Bundle();
                bundle.putString("mainCategory", categoryEntityList.get(e.getXIndex()).getName());
                bundle.putString("ulbName", ulbName);
                bundle.putString("wardName", wardName);
                bundle.putString("wardCode", wardCode);

                Fragment fragment = new WorksListSuperAdminFragment();
                //  Fragment fragment = new SuperAdminTabThree();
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


}
