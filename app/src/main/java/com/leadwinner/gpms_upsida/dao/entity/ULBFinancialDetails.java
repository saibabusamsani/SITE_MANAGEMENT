package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Chandana Dara on 1/19/2017.
 */
public class ULBFinancialDetails {

    private double paidAmount;

    private String paidAmountInWords;

    private double balance;

    private String balanceAmountInWords;

    private double estimatedAmount;

    private String estimatedAmountInWords;

    private String zone;

    private String circle;

    private float outstandingAmount;

    private List<WorkTypewiseFinancialDetails> workTypewiseFinancialDetails;

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getBalanceAmount() {
        return balance;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public List<WorkTypewiseFinancialDetails> getWorkTypewiseFinancialDetails() {
        return workTypewiseFinancialDetails;
    }

    public String getCircle() {
        return circle;
    }

    public float getOutstandingAmount() {
        return outstandingAmount;
    }

    @Override
    public String toString() {
        return "ULBFinancialDetails{" +
                "paidAmount=" + paidAmount +
                ", paidAmountInWords='" + paidAmountInWords + '\'' +
                ", balance=" + balance +
                ", balanceAmountInWords='" + balanceAmountInWords + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", estimatedAmountInWords='" + estimatedAmountInWords + '\'' +
                ", zone='" + zone + '\'' +
                ", circle='" + circle + '\'' +
                ", outstandingAmount=" + outstandingAmount +
                ", workTypewiseFinancialDetails=" + workTypewiseFinancialDetails +
                '}';
    }
}
