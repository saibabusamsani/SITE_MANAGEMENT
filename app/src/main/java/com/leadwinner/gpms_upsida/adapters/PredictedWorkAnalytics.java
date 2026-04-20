package com.leadwinner.gpms_upsida.adapters;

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
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveWorksEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentAnalyticsTabParent;
import com.leadwinner.gpms_upsida.fragments.FragmentImagesMenuParent;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 19/04/2018.
 */

public class PredictedWorkAnalytics extends Fragment {

    View view;
    Context context;
    private ProgressDialog dialog;
    LineChart work_progress_linechart;
    private String winCode, workName;
    TextView tv_work_progress, tv_eoat, tv_hindrances, tv_retendering,wincode_tv;
    SAPredictiveWorksEntity responseEntity;
    private Button tracker_btn, images_btn;
    private Bundle bundle_for_images;


    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.sa_predictable_work_analytics_fragment, container, false);
        context = getActivity();
        workName = getArguments().getString("work_name", null);
        winCode = getArguments().getString("win_code", null);

        init();
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.statistics));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getdata();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }

        bundle_for_images = getArguments();
        return view;
    }

    private void getdata() {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, winCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getSuperAdminWorkAnalytics(mobileRequestEntity).enqueue(new Callback<SAPredictiveWorksEntity>() {
            @Override
            public void onResponse(Call<SAPredictiveWorksEntity> call, Response<SAPredictiveWorksEntity> response) {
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
            public void onFailure(Call<SAPredictiveWorksEntity> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                dialog.dismiss();
            }
        });
    }

    private void populateData() {

        HashMap<String, Double> workInfo = responseEntity.getWorkInfo();
        if (workInfo != null) {
            try {
                tv_eoat.setText("EOAT \n" + workInfo.get("eoatCount").intValue());
                tv_hindrances.setText("Hindrances \n" + workInfo.get("hindrancesCount").intValue());
                tv_retendering.setText("Retendered \n" + workInfo.get("retenderCount").intValue());
                tv_work_progress.setText("Work percentage \n" + workInfo.get("workProgressPercentage").floatValue() + " %");

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        showWorkPregressLineChart();
    }

    private void showWorkPregressLineChart() {


        TreeMap<Long, Double> mainData, engineerData, contractorData;
        mainData = responseEntity.getChartData().getMainData();
        engineerData = responseEntity.getChartData().getEngineerData();
        contractorData = responseEntity.getChartData().getContractorData();
        // get the legend (only possible after setting data)

        float ecvAmount = 0;
        for (Double value : mainData.values()) {
            ecvAmount = +value.intValue();
        }

        setData(mainData, engineerData, contractorData, ecvAmount);
        Legend l = work_progress_linechart.getLegend();

        // modify the legend ...
        // l.setPosition(LegendPosition.LEFT_OF_CHART);
        l.setForm(Legend.LegendForm.LINE);
        work_progress_linechart.getLegend().setTextColor(Color.WHITE);
        // no description text
        // work_progress_linechart.setDescription("Demo Line Chart");
        //work_progress_linechart.setNoDataTextDescription("You need to provide data for the chart.");

        // enable touch gestures
        work_progress_linechart.setTouchEnabled(true);

        // enable scaling and dragging
        work_progress_linechart.setDragEnabled(true);
        work_progress_linechart.setScaleEnabled(true);
        // work_progress_linechart.setScaleXEnabled(true);
        // work_progress_linechart.setScaleYEnabled(true);


        YAxis leftAxis = work_progress_linechart.getAxisLeft();
        leftAxis.removeAllLimitLines(); // reset all limit lines to avoid overlapping lines

        //  leftAxis.setAxisMaxValue(100);
        //  leftAxis.setAxisMinValue(0f);
        //leftAxis.setYOffset(20f);
        leftAxis.enableGridDashedLine(10f, 10f, 0f);
        leftAxis.setDrawZeroLine(false);

        // limit lines are drawn behind data (and not on top)
        leftAxis.setDrawLimitLinesBehindData(true);

        work_progress_linechart.getAxisRight().setEnabled(false);

        //work_progress_linechart.getViewPortHandler().setMaximumScaleY(2f);
        //work_progress_linechart.getViewPortHandler().setMaximumScaleX(2f);

        work_progress_linechart.animateX(2500, Easing.EasingOption.EaseInOutQuart);

        //  dont forget to refresh the drawing
        work_progress_linechart.invalidate();
        work_progress_linechart.getAxisLeft().setTextColor(Color.WHITE);
        work_progress_linechart.getAxisRight().setTextColor(Color.WHITE);
        work_progress_linechart.getXAxis().setTextColor(Color.WHITE);
        work_progress_linechart.getAxisRight().setEnabled(true);
    }


    private List<String> setDates(TreeMap<Long, Double> mainData, TreeMap<Long, Double> engineerData) {
        List<String> xValsAllDates = new ArrayList<>();
        List<Long> xVals = new ArrayList<>();

        for (Long dates : engineerData.keySet()) {
            xVals.add(dates);
        }

        for (Long dates : mainData.keySet()) {
            xVals.add(dates);
        }

        Set<Long> set =new TreeSet<Long>(new Comparator<Long>() {
            @Override
            public int compare(Long s, Long t1) {
                return s.compareTo(t1);
            }
        });
        set.addAll(xVals);
        List<Long> dateList = new ArrayList<>(set);

        long startDate = dateList.get(0);
        long endDate = dateList.get(dateList.size()-1);


        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        Date date_start = null, date_end = null;
        try {
            date_start = sdf.parse(DateAndTimeUtils.getTotalDateFormatted(startDate));
            date_end = sdf.parse(DateAndTimeUtils.getTotalDateFormatted(endDate));

            startDate = date_start.getTime();
            endDate = date_end.getTime();

        } catch (ParseException e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        long days = (endDate - startDate) / (24 * 60 * 60 * 1000);

        Log.w("days", "" + days);

        int diffDays = 0, i = 0;
        diffDays = (int) days;

        for (int k = 0; k <= diffDays; k++) {
            Calendar c = Calendar.getInstance();
            c.setTime(new Date(startDate));
            SimpleDateFormat df = new SimpleDateFormat("dd MMM yyyy");
            c.add(Calendar.DATE, k );  // number of days to add
            String end_date = df.format(c.getTime());
            xValsAllDates.add(end_date);
        }
        return xValsAllDates;
    }

    private ArrayList<Entry> setYAxisEngineerValues(TreeMap<Long, Double> engineerData, float ecvAmount) {
        ArrayList<Entry> yVals = new ArrayList<Entry>();

        int i = 0;
        for (Double value : engineerData.values()) {
            yVals.add(new Entry(value.intValue() / ecvAmount * 100, i));
            i++;
        }

        return yVals;
    }

    private ArrayList<Entry> setYAxisContractorValues(TreeMap<Long, Double> contractorData, float ecvAmount) {
        ArrayList<Entry> yVals = new ArrayList<Entry>();
        int i = 0;
       try{
           if (contractorData!=null){
               for (Double value : contractorData.values()) {
                   yVals.add(new Entry(value.intValue() / ecvAmount * 100, i));
                   i++;
               }
           }
       }catch (Exception e){
           Log.e(Utils.EXCEPTION,e.toString());
       }

        return yVals;
    }

    private ArrayList<Entry> recordingsRequired(TreeMap<Long, Double> mainData, int lastPos, float ecvAmount) {

        ArrayList<Entry> yVals = new ArrayList<>();

        ArrayList<Long> dateList = new ArrayList();
        for (long date : mainData.keySet()) {
            dateList.add(date);
        }
        long startDate = dateList.get(0);
        long endDate = dateList.get(1);


        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date date_start = null, date_end = null;
        try {
            date_start = sdf.parse(DateAndTimeUtils.getTotalDateFormatted(startDate));
            date_end = sdf.parse(DateAndTimeUtils.getTotalDateFormatted(endDate));

            startDate = date_start.getTime();
            endDate = date_end.getTime();

        } catch (ParseException e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        long days = (endDate - startDate) / (24 * 60 * 60 * 1000);

        Log.w("days", "" + days);

        int diffDays = 0, i = 0;
        diffDays = (int) days;
        for (Double value : mainData.values()) {
          /*  yVals.add(new Entry(value.intValue()/ecvAmount*100, i));
            i=i+diffDays;*/
            if (value.intValue() == 0) {
                yVals.add(new Entry(0, 0));
            } else {
                yVals.add(new Entry(100, diffDays));
            }
        }

        return yVals;
    }

    /*private ArrayList<Entry> recordingsRequired(TreeMap<Long, Double> mainData, int lastPos) {

        ArrayList<Entry> yVals = new ArrayList<Entry>();

        Log.w("4444", "" + mainData.keySet());
        Log.w("4444", "" + mainData.values());

        yVals.add(new Entry(0, 0));
        int i = 0;
        for (Double value : mainData.values()) {
            yVals.add(new Entry(value.intValue(), lastPos));
            i++;
        }

        return yVals;
    }*/

    private void setData(TreeMap<Long, Double> mainData, TreeMap<Long, Double> engineerData,
                         TreeMap<Long, Double> contractorData, float ecvAmount) {
        List<String> dateData = setDates(mainData, engineerData);

        ArrayList<Entry> yValsEngineer = setYAxisEngineerValues(engineerData, ecvAmount);

        ArrayList<Entry> yValsRequired = recordingsRequired(mainData, engineerData.size(), ecvAmount);

        ArrayList<Entry> yValsContractor = setYAxisContractorValues(contractorData, ecvAmount);

        LineDataSet set1;

        LineDataSet set2;

        LineDataSet set3;

        // create a dataset and give it a type
        set1 = new LineDataSet(yValsEngineer, "Engineer Mbook Recording");

        set1.setFillAlpha(110);
        // set1.setFillColor(Color.RED);

        // set the line to be drawn like this "- - - - - -"
        //   set1.enableDashedLine(10f, 5f, 0f);
        // set1.enableDashedHighlightLine(10f, 5f, 0f);
        set1.setColor(Color.GREEN);
        set1.setCircleColor(Color.GREEN);
        set1.setLineWidth(1f);
        set1.setCircleRadius(3f);
        set1.setDrawCircleHole(false);
        set1.setValueTextSize(9f);
        //set1.setDrawFilled(true);

        set2 = new LineDataSet(yValsRequired, "Required");

        set2.setFillAlpha(110);
        set2.setColor(Color.YELLOW);
        set2.setCircleColor(Color.YELLOW);
        set2.setLineWidth(1f);
        set2.setCircleRadius(3f);
        set2.setDrawCircleHole(false);
        set2.setValueTextSize(9f);
        set3 = new LineDataSet(yValsContractor, "Contractor Mbook Recording");

        set3.setFillAlpha(110);
        set3.setColor(Color.RED);
        set3.setCircleColor(Color.RED);
        set3.setLineWidth(1f);
        set3.setCircleRadius(3f);
        set3.setDrawCircleHole(false);
        set3.setValueTextSize(9f);


        ArrayList<ILineDataSet> recordingsData = new ArrayList<ILineDataSet>();
        recordingsData.add(set1); // add the datasets
        recordingsData.add(set2);
        recordingsData.add(set3);
        // create a data object with the datasets
        LineData data = new LineData(dateData, recordingsData);
        Log.d("dataLine", "setData: "+data);

        // set data
        work_progress_linechart.setData(data);

    }

    private void init() {

        work_progress_linechart = (LineChart) view.findViewById(R.id.work_progress_linechart);
        tv_work_progress = (TextView) view.findViewById(R.id.tv_work_progress);
        tv_eoat = (TextView) view.findViewById(R.id.tv_eoat);
        tv_hindrances = (TextView) view.findViewById(R.id.tv_hindrances);
        tv_retendering = (TextView) view.findViewById(R.id.tv_retendering);
        tracker_btn=(Button)view.findViewById(R.id.tracker_btn);
        images_btn = (Button) view.findViewById(R.id.images_btn);
        wincode_tv = (TextView) view.findViewById(R.id.wincode_tv);
        wincode_tv.setText("" + winCode);
        tracker_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putString("win_code", winCode);
                bundle.putString("work_name", workName);

                Fragment fragment = new FragmentAnalyticsTabParent();
                FragmentTransaction transaction = getFragmentManager().beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }
        });
        images_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               /* Fragment childFragment = new FragmentImagesMenuParent();
                childFragment.setArguments(bundle_for_images);
                FragmentTransaction ft = getFragmentManager().beginTransaction();
                ft.replace(R.id.container, childFragment);
                ft.commit();*/

                Fragment fragment = new FragmentImagesMenuParent();
                FragmentTransaction transaction = getFragmentManager().beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle_for_images);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }
        });

    }


}
