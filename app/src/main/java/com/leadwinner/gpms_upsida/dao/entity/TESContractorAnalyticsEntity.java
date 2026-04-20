package com.leadwinner.gpms_upsida.dao.entity;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.Serializable;
import java.util.List;

public class TESContractorAnalyticsEntity implements Serializable {

    private String contractorName;

    private int totalWorks;
    private int inProgressWorks;
    private int excessTenderWorks;
    private int lessTenderWorks;

    private List<ChartDataEntity> chartDataList;

    private JsonObject amountWiseContractorWorks;

    private JsonArray schemeWiseContractorWorks;

    private JsonArray statusWiseContractorWorks;

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public int getTotalWorks() {
        return totalWorks;
    }

    public void setTotalWorks(int totalWorks) {
        this.totalWorks = totalWorks;
    }

    public int getInProgressWorks() {
        return inProgressWorks;
    }

    public void setInProgressWorks(int inProgressWorks) {
        this.inProgressWorks = inProgressWorks;
    }

    public int getExcessTenderWorks() {
        return excessTenderWorks;
    }

    public void setExcessTenderWorks(int excessTenderWorks) {
        this.excessTenderWorks = excessTenderWorks;
    }

    public int getLessTenderWorks() {
        return lessTenderWorks;
    }

    public void setLessTenderWorks(int lessTenderWorks) {
        this.lessTenderWorks = lessTenderWorks;
    }

    public List<ChartDataEntity> getChartDataList() {
        return chartDataList;
    }

    public void setChartDataList(List<ChartDataEntity> chartDataList) {
        this.chartDataList = chartDataList;
    }

    public JsonObject getAmountWiseContractorWorks() {
        return amountWiseContractorWorks;
    }

    public void setAmountWiseContractorWorks(JsonObject amountWiseContractorWorks) {
        this.amountWiseContractorWorks = amountWiseContractorWorks;
    }

    public JsonArray getSchemeWiseContractorWorks() {
        return schemeWiseContractorWorks;
    }

    public JsonArray getStatusWiseContractorWorks() {
        return statusWiseContractorWorks;
    }
}
