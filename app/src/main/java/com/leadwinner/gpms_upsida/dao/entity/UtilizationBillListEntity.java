package com.leadwinner.gpms_upsida.dao.entity;

public class UtilizationBillListEntity {
    private long createdAt;
    private double outstandingAmount;
    private double finalAmount;
    private String billNumber;
    private double paidAmount;
    private String status;



    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public double getOutstandingAmount() {
        return outstandingAmount;
    }

    public void setOutstandingAmount(double outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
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
                "UtilizationBillListEntity{" +
                        "createdAt = '" + createdAt + '\'' +
                        ",outstandingAmount = '" + outstandingAmount + '\'' +
                        ",finalAmount = '" + finalAmount + '\'' +
                        ",billNumber = '" + billNumber + '\'' +
                        ",paidAmount = '" + paidAmount + '\'' +
                        ",status = '" + status + '\'' +
                        "}";
    }
}
