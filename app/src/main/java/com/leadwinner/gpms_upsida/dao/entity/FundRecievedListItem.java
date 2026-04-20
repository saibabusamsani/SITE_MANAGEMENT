package com.leadwinner.gpms_upsida.dao.entity;

public class FundRecievedListItem {

    private double allocatedAmount;

    private long createdAt;

    private String employeeName;

    private long fundDate;

    private String fundNumber;

    private boolean isSurrended;

    public double getAllocatedAmount() {
        return allocatedAmount;
    }

    public void setAllocatedAmount(double allocatedAmount) {
        this.allocatedAmount = allocatedAmount;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public long getFundDate() {
        return fundDate;
    }

    public void setFundDate(long fundDate) {
        this.fundDate = fundDate;
    }

    public String getFundNumber() {
        return fundNumber;
    }

    public void setFundNumber(String fundNumber) {
        this.fundNumber = fundNumber;
    }

    public boolean isIsSurrended() {
        return isSurrended;
    }

    public void setIsSurrended(boolean isSurrended) {
        this.isSurrended = isSurrended;
    }

    @Override
    public String toString() {
        return
                "FundRecievedListItem{" +
                        "allocatedAmount = '" + allocatedAmount + '\'' +
                        ",createdAt = '" + createdAt + '\'' +
                        ",employeeName = '" + employeeName + '\'' +
                        ",fundDate = '" + fundDate + '\'' +
                        ",fundNumber = '" + fundNumber + '\'' +
                        ",isSurrended = '" + isSurrended + '\'' +
                        "}";
    }
}