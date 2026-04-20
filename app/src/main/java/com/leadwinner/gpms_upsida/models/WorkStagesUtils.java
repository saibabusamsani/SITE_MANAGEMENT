package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.graphics.Color;
import android.webkit.WebView;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;

public class WorkStagesUtils
{
    /**
     * Gets work stage.
     *
     * @param type the type
     * @return the work stage
     */
    public static String getWorkStage(int type) {
        String stringValue = "";
        switch (type) {
            case 0:
                stringValue = "INPRINCIPLE";
                break;
            case 1:
                stringValue = "INCEPTION";
                break;
            case 2:
                stringValue = "ESTIMATION";
                break;
            case 3:
                stringValue = "DETAILED ESTIMATION";
                break;
            case 4:
                stringValue = "PROCUREMENTS";
                break;
            case 5:
                stringValue = "LOA";
                break;
            case 6:
                stringValue = "WORK ORDERS";
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + type);
        }
        return stringValue;

    }
    /**
     * The enum Work stages.
     */
    public enum WorkStages {
        /**
         * Inprinciple work stages.
         */
        INPRINCIPLE("INPRINCIPLE", 0),
        /**
         * Requisition work stages.
         */
        REQUISITION("REQUISITION", 0),
        /**
         * Inception work stages.
         */
        INCEPTION("INCEPTION", 1),
        /**
         * Estimation work stages.
         */
        ESTIMATION("ESTIMATION", 2),
        /**
         * The Detailed estimation.
         */
        DETAILED_ESTIMATION("DETAILED ESTIMATION", 3),
        /**
         * Procurements work stages.
         */
        PROCUREMENTS("PROCUREMENTS", 4),
        /**
         * Loa work stages.
         */
        LOA("LOA", 5),
        /**
         * The Work orders.
         */
        WORK_ORDERS("WORK ORDERS", 6);
        private String stringValue;
        private int intValue;

        private WorkStages(String toString, int value) {
            stringValue = toString;
            intValue = value;
        }

        @Override
        public String toString() {
            return stringValue;
        }

    }
    /**
     * Work stages pie chart.
     *
     * @param context    the context
     * @param module     the module
     * @param pieChart   the pie chart
     * @param webView    the web view
     * @param jsonObject the json object
     */
    public static void workStagesPieChart(Context context, String module, PieChart pieChart, WebView webView, JsonObject jsonObject) {


        ArrayList<Entry> entries = new ArrayList<>();
        entries.add(new Entry( (float) jsonObject.get("approvedCount").getAsInt(), 1));
        entries.add(new Entry((float) jsonObject.get("pendingCount").getAsInt(), 0));
        ArrayList<String> labels = new ArrayList<String>();
        labels.add("Approved");
        labels.add("Pending");
        if (module.equals(Utils.MODULES.TSN.name())){
            if (jsonObject.has("tsPendingCount")){
                if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
                    entries.add(new Entry((float) jsonObject.get("tsPendingCount").getAsInt(), 2));
                    labels.add(SPHelper.getSP(context,"adminSanctionAbbrevation")+"- Approved");
                }
            }
        }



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

        int[] customColors = null;
        if (module.equals(Utils.MODULES.TSN.name())) {
            if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
                customColors = new int[]{Color.rgb(0, 128, 0),
                        Color.rgb(255, 209, 97), Color.rgb(255, 150, 85)};
            }else {
                customColors = new int[]{Color.rgb(0, 128, 0),
                        Color.rgb(255, 209, 97)};

            }
        }else {
            customColors =   new int[]{Color.rgb(0, 128, 0),
                    Color.rgb(255, 209, 97)};
        }
        // these rgb values should match with customColors
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(0, 128, 0)");
        rgbValues.add("(255, 209, 97)");
        rgbValues.add("(255, 150, 85)");
//        rgbValues.add("(255, 208, 140)");
//        rgbValues.add("(140, 234, 255)");
//        rgbValues.add("(255, 140, 157)");

//        for (int i = 0; i < labels.size(); i++) {
//            customColors[i] =rgbValues.get(i % colorsSize); ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
//        }
        dataset.setColors(customColors); // set the color
        PieData data = new PieData(labels, dataset); // initialize Piedata
        pieChart.setData(data); //set data into chart
        pieChart.getLegend().setTextColor(Color.WHITE);
        pieChart.getLegend().setFormSize(13f);
        pieChart.setDescription("");
        pieChart.invalidate();
        pieChart.setDrawSliceText(false);
      /*  workProgressPiechart.setCenterText(context.getString(R.string.ecv_analytics) + "\n"
                + Utils.getAmount(analyticsEntity.getApprovedVsExecuted().getEstimatedContractValue()));*/
        //    pieChart.setDescription("BOQ Progress");
        //    pieChart.setDescriptionColor(Color.WHITE);
        pieChart.animateY(3000);

        String text = "<html style='background-color:transparent;'> <body>";

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text += "<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb" + rgbValues.get(i % colorsSize) + ";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>" + labels.get(i)+"-"+(int)entries.get(i).getVal() + "</div></div>";
        }

        text += "</body></html>";
        webView.setBackgroundColor(Color.TRANSPARENT);
        webView.loadData(text, "text/html; charset=utf-8", "utf-8");
        pieChart.getLegend().setWordWrapEnabled(true);
        pieChart.getLegend().setEnabled(false);
    }
}
