package com.leadwinner.gpms_upsida.fragments;



import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorkStagesProgressListAdapter;
import com.leadwinner.gpms_upsida.dao.MilestoneDAO;
import com.leadwinner.gpms_upsida.dao.WorkStageDAO;
import com.leadwinner.gpms_upsida.dao.entity.StageEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class WorkStagesProgressListFragment extends Fragment {

    private View rootView;
    private String ulbCode;
    private String winCode;
    private Context context;
    private final boolean isActiveWork = false;
    List<StageEntity> workStagesList;
    private TextView user_dept_tv;
    private BarChart barchart_work_stages;
    private WebView work_stages;
    ListView works_stages_list;
    String mainCategory;
    private TextView main_category_tv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.works_stages_progress_fragment, container, false);
        context = getActivity();
        barchart_work_stages = rootView.findViewById(R.id.barchart_work_stages);
        work_stages = rootView.findViewById(R.id.wv_user_dept);
        works_stages_list = rootView.findViewById(R.id.works_stages_list);
        main_category_tv = rootView.findViewById(R.id.main_category_tv);

        if (getArguments() != null && getArguments().containsKey("mainCategory")) {
            mainCategory = getArguments().getString("mainCategory");
            winCode = getArguments().getString("winCode");
            if (mainCategory != null) {
                main_category_tv.setText(getString(R.string.main_category) + " : " + mainCategory);

                List<Integer> stageIds = MilestoneDAO.getStageIds(context, winCode);
//             StringBuilder inList = new StringBuilder(stageIds.size() * 2);
//        for (int i = 0; i < stageIds.size(); i++) {
//            if (i > 0) {
//                inList.append(",");
//            }
//            inList.append("?");
//        }
//        Cursor cursor =  context.getContentResolver().query(OperationsProvider.CONTENT_URI_WORK_STAGES, null,
//                WorkStage.ID + " IN (" + inList.toString() + ")", stageIds.toArray(new String[stageIds.size()]),
//                null);

            /*Cursor cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_WORK_STAGES, null,
                    WorkStage.MAINCATEGORY + "=?", new String[]{mainCategory}, null);
*/
                workStagesList = WorkStageDAO.loadAllWorkStage(context, winCode, stageIds);
                Collections.reverse(workStagesList);
                if (workStagesList != null && !workStagesList.isEmpty()) {
                    WorkStagesProgressListAdapter workStagesProgressListAdapter = new WorkStagesProgressListAdapter(context, workStagesList);
                    works_stages_list.setAdapter(workStagesProgressListAdapter);
                    Utils.expandListView(works_stages_list);
                    ShowWorkStagesBarChart();
                } else {
                    Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
                }
            } else {
                main_category_tv.setText("-");

            }
        }
        return rootView;
    }


    private void ShowWorkStagesBarChart() {

        if (workStagesList != null && !workStagesList.isEmpty()) {

            ArrayList<BarEntry> entries1 = new ArrayList<BarEntry>();

            ArrayList<String> labels = new ArrayList<String>();
            ArrayList<String> count = new ArrayList<String>();

            for (int i = 0; i < workStagesList.size(); i++) {
                StageEntity entity = workStagesList.get(i);
                entries1.add(new BarEntry((float) entity.getProgressPercentage(), i));
                labels.add(entity.getStageName());
                count.add("" + entity.getProgressPercentage());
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
            barchart_work_stages.setData(data);
            barchart_work_stages.setDescription("");
            barchart_work_stages.animateXY(1000, 1000);
            barchart_work_stages.invalidate();
            barchart_work_stages.getLegend().setEnabled(true);   // Hide the legend
            barchart_work_stages.getLegend().setTextColor(Color.WHITE);
            barchart_work_stages.getAxisLeft().setTextColor(Color.WHITE);
            //   category_bc.getAxisRight().setTextColor(Color.WHITE);
            barchart_work_stages.getAxisRight().setEnabled(false);
            barchart_work_stages.getXAxis().setTextColor(Color.WHITE);

            String text = "<html style='background-color:rgb(0,0,0);'> <body>";

            for (int i = 0; i < labels.size(); i++) {
                text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + customColors[1] + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i) + " - " + count.get(i) + "</div></div>";
            }

            text += "</body></html>";
            work_stages.loadData(text, "text/html", "utf-8");
            barchart_work_stages.setVisibleXRangeMaximum(20); // allow 20 values to be displayed at once on the x-axis, not more
            barchart_work_stages.moveViewToX(10);
        } else {
            barchart_work_stages.setNoDataText(getString(R.string.no_data));
            barchart_work_stages.invalidate();
//            BOQchart_header_tv.setVisibility(View.GONE);
//            boqBarchart.setVisibility(View.GONE);
        }

        barchart_work_stages.setOnChartValueSelectedListener(new OnChartValueSelectedListener() {
            @Override
            public void onValueSelected(Entry e, int dataSetIndex, Highlight h) {
            }

            @Override
            public void onNothingSelected() {

            }
        });

    }


}

