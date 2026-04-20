package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 30/03/2017.
 */
public class ApprovedVsExecutedAnalyticsEntity {

    private double estimatedContractValue;

    private double sumOfFinalAmounts;
    private double agreementAmount;
    private double workProgressPercentage;
    private double physicalPercentage;
    private double physicalProgressAgreementPercentage;
    private double physicalProgressPercentageBasedOnAmount;


    public double getPhysicalProgressPercentageBasedOnAmount() {
        return physicalProgressPercentageBasedOnAmount;
    }

    public void setPhysicalProgressPercentageBasedOnAmount(double physicalProgressPercentageBasedOnAmount) {
        this.physicalProgressPercentageBasedOnAmount = physicalProgressPercentageBasedOnAmount;
    }

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public double getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    public void setWorkProgressPercentage(double workProgressPercentage) {
        this.workProgressPercentage = workProgressPercentage;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public double getSumOfFinalAmounts() {
        return sumOfFinalAmounts;
    }

    public void setSumOfFinalAmounts(double sumOfFinalAmounts) {
        this.sumOfFinalAmounts = sumOfFinalAmounts;
    }

    public double getPhysicalPercentage() {
        return physicalPercentage;
    }

    public void setPhysicalPercentage(double physicalPercentage) {
        this.physicalPercentage = physicalPercentage;
    }

    public double getPhysicalProgressAgreementPercentage() {
        return physicalProgressAgreementPercentage;
    }

    public void setPhysicalProgressAgreementPercentage(double physicalProgressAgreementPercentage) {
        this.physicalProgressAgreementPercentage = physicalProgressAgreementPercentage;
    }

    @Override
    public String toString() {
        return "ApprovedVsExecutedAnalyticsEntity{" +
                "estimatedContractValue=" + estimatedContractValue +
                ", sumOfFinalAmounts=" + sumOfFinalAmounts +
                '}';
    }
}
