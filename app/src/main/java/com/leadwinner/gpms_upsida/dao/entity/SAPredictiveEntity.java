package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 18/04/2018.
 */

public class SAPredictiveEntity {

    private String winCode, workName, mainCategory, ulbName;

    private int contractPeriod, remainingDays;

    private long startDate, endDate, predictedDate,workModifiedAt;
    private String fileNumber;
    private double estimatedContractValue, totalExecutedAmount, excecutedAmount, financialAmount,physicalProgressPercentageBasedOnAmount,agreementAmount,
            asPerSubstitutionModifiedAmount;
    private float totalProgressPercentage, currentProductivtyPercentagePerDay,
            requiredProductivtyPercentagePerDay, financialPercentage, physicalPercentage;

    public String getFileNumber() {
        return fileNumber;
    }

    public long getWorkModifiedAt() {
        return workModifiedAt;
    }

    public void setWorkModifiedAt(long workModifiedAt) {
        this.workModifiedAt = workModifiedAt;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public void setTotalExecutedAmount(double totalExecutedAmount) {
        this.totalExecutedAmount = totalExecutedAmount;
    }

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

    public double getAsPerSubstitutionModifiedAmount() {
        return asPerSubstitutionModifiedAmount;
    }

    public void setAsPerSubstitutionModifiedAmount(double asPerSubstitutionModifiedAmount) {
        this.asPerSubstitutionModifiedAmount = asPerSubstitutionModifiedAmount;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public int getContractPeriod() {
        return contractPeriod;
    }

    public long getStartDate() {
        return startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public float getTotalProgressPercentage() {
        return totalProgressPercentage;
    }

    public int getRemainingDays() {
        return remainingDays;
    }

    public double getTotalExecutedAmount() {
        return totalExecutedAmount;
    }

    public long getPredictedDate() {
        return predictedDate;
    }

    public float getCurrentProductivtyPercentagePerDay() {
        return currentProductivtyPercentagePerDay;
    }

    public float getRequiredProductivtyPercentagePerDay() {
        return requiredProductivtyPercentagePerDay;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public double getExcecutedAmount() {
        return excecutedAmount;
    }

    public void setExcecutedAmount(double excecutedAmount) {
        this.excecutedAmount = excecutedAmount;
    }

    public double getFinancialAmount() {
        return financialAmount;
    }

    public void setFinancialAmount(double financialAmount) {
        this.financialAmount = financialAmount;
    }

    public float getFinancialPercentage() {
        return financialPercentage;
    }

    public void setFinancialPercentage(float financialPercentage) {
        this.financialPercentage = financialPercentage;
    }

    public float getPhysicalPercentage() {
        return physicalPercentage;
    }

    public void setPhysicalPercentage(float physicalPercentage) {
        this.physicalPercentage = physicalPercentage;
    }

    @Override
    public String toString() {
        return "SAPredictiveEntity{" +
                "winCode='" + winCode + '\'' +
                ", workName='" + workName + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", contractPeriod=" + contractPeriod +
                ", remainingDays=" + remainingDays +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", predictedDate=" + predictedDate +
                ", estimatedContractValue=" + estimatedContractValue +
                ", totalExecutedAmount=" + totalExecutedAmount +
                ", totalProgressPercentage=" + totalProgressPercentage +
                ", currentProductivtyPercentagePerDay=" + currentProductivtyPercentagePerDay +
                ", requiredProductivtyPercentagePerDay=" + requiredProductivtyPercentagePerDay +
                '}';
    }
}
