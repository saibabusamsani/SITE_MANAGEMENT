package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class WardwiseFinancialDetailsEntity {
    private double estimatedAmount;

    private double paidAmount;

    private double unPaidAmount;
    private double outstandingAmount;
    private String wardName;
    private int numberOfWorks;
    private String wardId;

    public double getOutstandingAmount() {
        return outstandingAmount;
    }

    public void setOutstandingAmount(double outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }


    public void setEstimatedAmount(float estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(float paidAmount) {
        this.paidAmount = paidAmount;
    }

    public double getUnPaidAmount() {
        return unPaidAmount;
    }

    public void setUnPaidAmount(float unPaidAmount) {
        this.unPaidAmount = unPaidAmount;
    }

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public int getNumberOfWorks() {
        return numberOfWorks;
    }

    public void setNumberOfWorks(int numberOfWorks) {
        this.numberOfWorks = numberOfWorks;
    }

    public String getWardId() {
        return wardId;
    }

    public void setWardId(String wardId) {
        this.wardId = wardId;
    }

    @Override
    public String toString() {
        return "WardwiseFinancialDetailsEntity{" +
                "estimatedAmount=" + estimatedAmount +
                ", paidAmount=" + paidAmount +
                ", unPaidAmount=" + unPaidAmount +
                ", wardName='" + wardName + '\'' +
                ", numberOfWorks=" + numberOfWorks +
                ", wardId='" + wardId + '\'' +
                '}';
    }
}
