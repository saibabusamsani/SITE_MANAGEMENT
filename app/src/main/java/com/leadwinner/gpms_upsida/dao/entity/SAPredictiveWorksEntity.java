package com.leadwinner.gpms_upsida.dao.entity;

import java.util.HashMap;

/**
 * Created by Lopamudra on 20/04/2018.
 */

public class SAPredictiveWorksEntity {

    HashMap<String,Double> workInfo;
    WorksAnalyticsChartDataEntity chartData;

    public HashMap<String,Double> getWorkInfo() {
        return workInfo;
    }

    public WorksAnalyticsChartDataEntity getChartData() {
        return chartData;
    }

    @Override
    public String toString() {
        return "SAPredictiveWorksEntity{" +
                "workInfo=" + workInfo +
                ", chartData=" + chartData +
                '}';
    }
}
