package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 7/04/2018.
 */

public class SAOverAllProgessEntity {

    private double remainingAmount, approvedAmount, executedAmount;

    private float percentage;

    private int totalWorks;

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public float getPercentage() {
        return percentage;
    }

    public int getTotalWorks() {
        return totalWorks;
    }

    @Override
    public String toString() {
        return "SAOverAllProgessEntity{" +
                "remainingAmount=" + remainingAmount +
                ", approvedAmount=" + approvedAmount +
                ", executedAmount=" + executedAmount +
                ", percentage=" + percentage +
                ", totalWorks=" + totalWorks +
                '}';
    }
}
