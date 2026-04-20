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
import com.leadwinner.gpms_upsida.dao.entity.WardwiseFinancialDetailsEntity;
import com.leadwinner.gpms_upsida.utils.WardwiseFragmentAnalyticsCustomMarker;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class WardwiseFinancialGraphFragment extends Fragment {
    private HorizontalBarChart barChart;
    private List<WardwiseFinancialDetailsEntity> wardwiseFinancialDetailsList;
    private TextView title_tv;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.ulb_financial_details_graph, container, false);
        barChart = (HorizontalBarChart) rootView.findViewById(R.id.barchart);
        title_tv = (TextView) rootView.findViewById(R.id.title_tv);
        wardwiseFinancialDetailsList = (List<WardwiseFinancialDetailsEntity>) getArguments().getSerializable("wardwise_details");
        showMilestonesAnalyticsBarChart();
        return rootView;
    }

    private void showMilestonesAnalyticsBarChart() {
        if (wardwiseFinancialDetailsList != null && !wardwiseFinancialDetailsList.isEmpty()) {

            ArrayList<BarEntry> entries = new ArrayList<BarEntry>();
            ArrayList<String> labels = new ArrayList<>();

            String type = getArguments().getString("type");

            if (type.equals("estimated_amount")) {
                title_tv.setText("Estimated Amount");
            } else if (type.equals("paid_amount")) {
                title_tv.setText("Paid Amount");
            } else {
                title_tv.setText("Outstanding Amount");
            }

            for (int i = 0; i < wardwiseFinancialDetailsList.size(); i++) {
                WardwiseFinancialDetailsEntity entity = wardwiseFinancialDetailsList.get(i);

                if (type.equals("estimated_amount")) {
                    entries.add(new BarEntry(((Double)entity.getEstimatedAmount()).floatValue(), i));
                } else if (type.equals("paid_amount")) {
                    entries.add(new BarEntry(((Double)entity.getPaidAmount()).floatValue(), i));
                } else {
                    entries.add(new BarEntry(((Double)entity.getUnPaidAmount()).floatValue(), i));
                }

                labels.add(entity.getWardName());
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
            barChart.setMarkerView(new WardwiseFragmentAnalyticsCustomMarker(getContext(), R.layout.analytics_custom_marker,
                    wardwiseFinancialDetailsList, type));
        } else {
            barChart.setNoDataText(getString(R.string.no_data));
            barChart.invalidate();
            barChart.setVisibility(View.GONE);
        }
    }
}
