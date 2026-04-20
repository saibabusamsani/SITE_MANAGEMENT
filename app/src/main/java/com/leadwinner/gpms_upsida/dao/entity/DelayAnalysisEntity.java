package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

import com.google.gson.annotations.SerializedName;


public class DelayAnalysisEntity {

    @SerializedName("extremelyDelayed")
    private int extremelyDelayed;

    @SerializedName("badlyDelayed")
    private int badlyDelayed;

    @SerializedName("delayed")
    private int delayed;

    @SerializedName("ulb")
    private List<UlbItem> ulb;

    private String name;

    private int count;

    private String ulbCode;

    private String clientName;

    private int clientCode;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public int getClientCode() {
        return clientCode;
    }

    public void setClientCode(int clientCode) {
        this.clientCode = clientCode;
    }

    public int getExtremelyDelayed() {
        return extremelyDelayed;
    }

    public void setExtremelyDelayed(int extremelyDelayed) {
        this.extremelyDelayed = extremelyDelayed;
    }

    public int getBadlyDelayed() {
        return badlyDelayed;
    }

    public void setBadlyDelayed(int badlyDelayed) {
        this.badlyDelayed = badlyDelayed;
    }

    public int getDelayed() {
        return delayed;
    }

    public void setDelayed(int delayed) {
        this.delayed = delayed;
    }

    public List<UlbItem> getUlb() {
        return ulb;
    }

    public void setUlb(List<UlbItem> ulb) {
        this.ulb = ulb;
    }

    @Override
    public String toString() {
        return
                "UtilizationReportViewEntity{" +
                        "extremelyDelayed = '" + extremelyDelayed + '\'' +
                        ",badlyDelayed = '" + badlyDelayed + '\'' +
                        ",delayed = '" + delayed + '\'' +
                        ",ulb = '" + ulb + '\'' +
                        "}";
    }
}