package com.leadwinner.gpms_upsida.fragments;

import android.graphics.Color;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkTypewiseFinancialDetails;
import com.leadwinner.gpms_upsida.utils.ULBFragmentAnalyticsCustomMarker;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Chandana Dara on 1/23/2017.
 */
public class ULBFinancialDetailsGraphFragment extends Fragment {

    private HorizontalBarChart barChart;
    private List<WorkTypewiseFinancialDetails> workTypewiseFinancialDetailsList;
    private TextView title_tv;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.ulb_financial_details_graph, container, false);
        barChart = (HorizontalBarChart) rootView.findViewById(R.id.barchart);
        title_tv = (TextView) rootView.findViewById(R.id.title_tv);
        workTypewiseFinancialDetailsList = (List<WorkTypewiseFinancialDetails>) getArguments().getSerializable("work_type_wise_details");
        showAnalyticsBarChart();
        return rootView;
    }

    private void showAnalyticsBarChart() {
        if (workTypewiseFinancialDetailsList != null && !workTypewiseFinancialDetailsList.isEmpty()) {

            ArrayList<BarEntry> entries = new ArrayList<>();
            ArrayList<String> labels = new ArrayList<>();

            String type = getArguments().getString("type");

            switch (type) {
                case "estimated_amount":
                    title_tv.setText("Estimated Amount");
                    break;
                case "paid_amount":
                    title_tv.setText("Paid Amount");
                    break;
                default:
                    title_tv.setText("Balance Amount");
                    break;
            }

            for (int i = 0; i < workTypewiseFinancialDetailsList.size(); i++) {
                WorkTypewiseFinancialDetails entity = workTypewiseFinancialDetailsList.get(i);

                switch (type) {
                    case "estimated_amount":
                        entries.add(new BarEntry(((Double)entity.getEstimatedAmount()).floatValue(), i));
                        break;
                    case "paid_amount":
                        entries.add(new BarEntry(((Double)entity.getPaidAmount()).floatValue(), i));
                        break;
                    default:
                        entries.add(new BarEntry(((Double)entity.getBalanceAmount()).floatValue(), i));
                        break;
                }

                labels.add(entity.getWorkTypeName());
            }

            BarDataSet dataSet = new BarDataSet(entries, "% Completed");
            dataSet.setBarSpacePercent(25f);
            dataSet.setColors(ColorTemplate.VORDIPLOM_COLORS);

            BarData data = new BarData(labels, dataSet);
            data.setValueTextColor(Color.WHITE);
            barChart.setData(data);
            barChart.setDescription("");
            barChart.animateXY(2000, 2000);
            barChart.invalidate();
            barChart.getLegend().setEnabled(false);   // Hide the legend
            barChart.getAxisLeft().setTextColor(Color.WHITE);
            barChart.getAxisRight().setTextColor(Color.WHITE);
            barChart.getXAxis().setTextColor(Color.WHITE);
            barChart.setMarkerView(new ULBFragmentAnalyticsCustomMarker(getContext(),
                    workTypewiseFinancialDetailsList, type));
        } else {
            barChart.setNoDataText(getString(R.string.no_data));
            barChart.invalidate();
            barChart.setVisibility(View.GONE);
        }
    }
}
