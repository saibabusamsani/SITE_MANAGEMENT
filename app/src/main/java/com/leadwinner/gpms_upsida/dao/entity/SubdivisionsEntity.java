package com.leadwinner.gpms_upsida.dao.entity;

public class SubdivisionsEntity {

    private int localitiesCount, notStarted, inprogress, intialized, onhold, totalWorks;
    private double executedAmount, remainingAmount, approvedAmount;
    private float percentage;
    private String localityCode, localityName, wardName;

    public int getLocalitiesCount() {
        return localitiesCount;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getInprogress() {
        return inprogress;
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

    public String getLocalityCode() {
        return localityCode;
    }

    public String getLocalityName() {
        return localityName;
    }

    public String getWardName() {
        return wardName;
    }

    @Override
    public String toString() {
        return "SubdivisionsEntity{" +
                "localitiesCount=" + localitiesCount +
                ", notStarted=" + notStarted +
                ", inprogress=" + inprogress +
                ", intialized=" + intialized +
                ", onhold=" + onhold +
                ", totalWorks=" + totalWorks +
                ", executedAmount=" + executedAmount +
                ", remainingAmount=" + remainingAmount +
                ", approvedAmount=" + approvedAmount +
                ", percentage=" + percentage +
                ", localityCode='" + localityCode + '\'' +
                ", localityName='" + localityName + '\'' +
                ", wardName='" + wardName + '\'' +
                '}';
    }
}
