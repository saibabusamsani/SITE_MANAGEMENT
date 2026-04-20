package com.leadwinner.gpms_upsida.dao.entity;

public class UserDepartmentWorksListEntity {
    private double agreementAmount;
    private String scheme;
    private long workOrderCreatedAt;
    private double estimatedContractValue;
    private String winCode;
    private String workName;
    private double executedAmount;
    private int type;
    private String subScheme;
    private String modeOfAllotment;
    private double estimatedAmount;
    private double workProgressPercentage;
    private String status;

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public long getWorkOrderCreatedAt() {
        return workOrderCreatedAt;
    }

    public void setWorkOrderCreatedAt(long workOrderCreatedAt) {
        this.workOrderCreatedAt = workOrderCreatedAt;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getSubScheme() {
        return subScheme;
    }

    public void setSubScheme(String subScheme) {
        this.subScheme = subScheme;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public double getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    public void setWorkProgressPercentage(double workProgressPercentage) {
        this.workProgressPercentage = workProgressPercentage;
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
                "UserDepartmentWorksListEntity{" +
                        "agreementAmount = '" + agreementAmount + '\'' +
                        ",scheme = '" + scheme + '\'' +
                        ",workOrderCreatedAt = '" + workOrderCreatedAt + '\'' +
                        ",estimatedContractValue = '" + estimatedContractValue + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",executedAmount = '" + executedAmount + '\'' +
                        ",type = '" + type + '\'' +
                        ",subScheme = '" + subScheme + '\'' +
                        ",modeOfAllotment = '" + modeOfAllotment + '\'' +
                        ",estimatedAmount = '" + estimatedAmount + '\'' +
                        ",workProgressPercentage = '" + workProgressPercentage + '\'' +
                        ",status = '" + status + '\'' +
                        "}";
    }
}
