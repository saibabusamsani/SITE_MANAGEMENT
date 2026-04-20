package com.leadwinner.gpms_upsida.dao.entity;

public class PrefaceDetails {
    private String prefaceRates;
    private boolean prefaceCompleted;
    private String prefaceDescription;
    private double estimatedContractValue;
    private String prefaceReference;
    private String winCode;
    private Object prefaceCreatedAt;
    private String prefaceModeOfAllotment;

    public String getPrefaceTimePeriod() {
        return prefaceTimePeriod;
    }

    public void setPrefaceTimePeriod(String prefaceTimePeriod) {
        this.prefaceTimePeriod = prefaceTimePeriod;
    }

    private String prefaceTimePeriod;
    private String workName;
    private Object memoNumber;
    private double preliminaryEstAmount;
    private double estimatedAmount;
    private String prefaceScopeOfWork;

    public String getPrefaceRates() {
        return prefaceRates;
    }

    public void setPrefaceRates(String prefaceRates) {
        this.prefaceRates = prefaceRates;
    }

    public boolean isPrefaceCompleted() {
        return prefaceCompleted;
    }

    public void setPrefaceCompleted(boolean prefaceCompleted) {
        this.prefaceCompleted = prefaceCompleted;
    }

    public String getPrefaceDescription() {
        return prefaceDescription;
    }

    public void setPrefaceDescription(String prefaceDescription) {
        this.prefaceDescription = prefaceDescription;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public String getPrefaceReference() {
        return prefaceReference;
    }

    public void setPrefaceReference(String prefaceReference) {
        this.prefaceReference = prefaceReference;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public Object getPrefaceCreatedAt() {
        return prefaceCreatedAt;
    }

    public void setPrefaceCreatedAt(Object prefaceCreatedAt) {
        this.prefaceCreatedAt = prefaceCreatedAt;
    }

    public String getPrefaceModeOfAllotment() {
        return prefaceModeOfAllotment;
    }

    public void setPrefaceModeOfAllotment(String prefaceModeOfAllotment) {
        this.prefaceModeOfAllotment = prefaceModeOfAllotment;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public Object getMemoNumber() {
        return memoNumber;
    }

    public void setMemoNumber(Object memoNumber) {
        this.memoNumber = memoNumber;
    }

    public double getPreliminaryEstAmount() {
        return preliminaryEstAmount;
    }

    public void setPreliminaryEstAmount(double preliminaryEstAmount) {
        this.preliminaryEstAmount = preliminaryEstAmount;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public String getPrefaceScopeOfWork() {
        return prefaceScopeOfWork;
    }

    public void setPrefaceScopeOfWork(String prefaceScopeOfWork) {
        this.prefaceScopeOfWork = prefaceScopeOfWork;
    }

    @Override
    public String toString() {
        return
                "PrefaceDetails{" +
                        "prefaceRates = '" + prefaceRates + '\'' +
                        ",prefaceCompleted = '" + prefaceCompleted + '\'' +
                        ",prefaceDescription = '" + prefaceDescription + '\'' +
                        ",estimatedContractValue = '" + estimatedContractValue + '\'' +
                        ",prefaceReference = '" + prefaceReference + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",prefaceCreatedAt = '" + prefaceCreatedAt + '\'' +
                        ",prefaceModeOfAllotment = '" + prefaceModeOfAllotment + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",memoNumber = '" + memoNumber + '\'' +
                        ",preliminaryEstAmount = '" + preliminaryEstAmount + '\'' +
                        ",estimatedAmount = '" + estimatedAmount + '\'' +
                        ",prefaceScopeOfWork = '" + prefaceScopeOfWork + '\'' +
                        "}";
    }
}
