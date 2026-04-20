package com.leadwinner.gpms_upsida.dao.entity;

public class TopTenDelayedWorksEntity {
    private float workPercentage;
    private long endDate;
    private int daysDelay;
    private String name;
    private String winCode;
    private String workName;
    private boolean skipAgreement;
    private long startDate;
    private String status;
    private String physicalStatus;
    private String dprDelayReasons;

    public String getPhysicalStatus() {
        return physicalStatus;
    }

    public void setPhysicalStatus(String physicalStatus) {
        this.physicalStatus = physicalStatus;
    }

    public String getDprDelayReasons() {
        return dprDelayReasons;
    }

    public void setDprDelayReasons(String dprDelayReasons) {
        this.dprDelayReasons = dprDelayReasons;
    }

    public float getWorkPercentage() {
        return workPercentage;
    }

    public void setWorkPercentage(int workPercentage) {
        this.workPercentage = workPercentage;
    }

    public long getEndDate() {
        return endDate;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public int getDaysDelay() {
        return daysDelay;
    }

    public void setDaysDelay(int daysDelay) {
        this.daysDelay = daysDelay;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public boolean isSkipAgreement() {
        return skipAgreement;
    }

    public void setSkipAgreement(boolean skipAgreement) {
        this.skipAgreement = skipAgreement;
    }

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return
                "TopTenDelayedWorksEntity{" +
                        "workPercentage = '" + workPercentage + '\'' +
                        ",endDate = '" + endDate + '\'' +
                        ",daysDelay = '" + daysDelay + '\'' +
                        ",name = '" + name + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",skipAgreement = '" + skipAgreement + '\'' +
                        ",startDate = '" + startDate + '\'' +
                        ",status = '" + status + '\'' +
                        "}";
    }
}
