package com.leadwinner.gpms_upsida.dao.entity;

import java.util.TreeMap;

/**
 * Created by Lopamudra on 20/04/2018.
 */

public class WorksAnalyticsChartDataEntity {

    TreeMap<Long, Double> mainData, engineerData, contractorData;

    public TreeMap<Long, Double> getMainData() {
        return mainData;
    }

    public TreeMap<Long, Double> getEngineerData() {
        return engineerData;
    }

    public TreeMap<Long, Double> getContractorData() {
        return contractorData;
    }

    @Override
    public String toString() {
        return "WorksAnalyticsChartDataEntity{" +
                "mainData=" + mainData +
                ", engineerData=" + engineerData +
                ", contractorData=" + contractorData +
                '}';
    }
}
