package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Chandana Dara on 1/19/2017.
 */
public class WorkTypewiseFinancialDetails {

    private String workTypeName;

    private String winCode;

    private double paidAmount;

    private double balanceAmount;

    private double estimatedAmount;

    private int numberOfWorks;

    private List<WorkFinancialDetails> workFinancialDetails;

    public String getWorkTypeName() {
        return workTypeName;
    }

    public String getWinCode() {
        return winCode;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getBalanceAmount() {
        return balanceAmount;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public int getNumberOfWorks() {
        return numberOfWorks;
    }

    @Override
    public String toString() {
        return "WorkTypewiseFinancialDetails{" +
                "workTypeName='" + workTypeName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", paidAmount=" + paidAmount +
                ", balanceAmount=" + balanceAmount +
                ", estimatedAmount=" + estimatedAmount +
                ", numberOfWorks=" + numberOfWorks +
                ", workFinancialDetails=" + workFinancialDetails +
                '}';
    }
}
