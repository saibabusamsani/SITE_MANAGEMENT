package com.leadwinner.gpms_upsida.dao.entity;

public class DivisionsEntity {

    private int localitiesCount, inprogress, notStarted, completed, intialized, onhold, totalWorks;
    private double executedAmount, remainingAmount, approvedAmount;
    private float percentage;
    private String wardCode, wardName;

    public int getLocalitiesCount() {
        return localitiesCount;
    }

    public int getInprogress() {
        return inprogress;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getCompleted() {
        return completed;
    }

    public int getIntialized() {
        return intialized;
    }

    public int getOnhold() {
        return onhold;
    }

    public int getTotalWorks() {
        return totalWorks;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public float getPercentage() {
        return percentage;
    }

    public String getWardCode() {
        return wardCode;
    }

    public String getWardName() {
        return wardName;
    }

    @Override
    public String toString() {
        return "DivisionsEntity{" +
                "localitiesCount=" + localitiesCount +
                ", inprogress=" + inprogress +
                ", notStarted=" + notStarted +
                ", completed=" + completed +
                ", intialized=" + intialized +
                ", onhold=" + onhold +
                ", totalWorks=" + totalWorks +
                ", executedAmount=" + executedAmount +
                ", remainingAmount=" + remainingAmount +
                ", approvedAmount=" + approvedAmount +
                ", percentage=" + percentage +
                ", wardCode='" + wardCode + '\'' +
                ", wardName='" + wardName + '\'' +
                '}';
    }
}
