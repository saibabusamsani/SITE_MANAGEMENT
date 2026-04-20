package com.leadwinner.gpms_upsida.dao.entity;

public class PreliminaryEstDetails {

    private String currentStatus;
    private boolean isPreliminaryEstimate;
    private boolean isAdminSanctioned;
    private String winCode;
    private double preliminaryEstAmount;
    private String preliminaryDocument;
    private String workName;
    private String fileExtension;

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    private boolean isPrefaceCompleted;
    public boolean isPrefaceCompleted() {
        return isPrefaceCompleted;
    }

    public void setIsPrefaceCompleted(boolean isPrefaceCompleted) {
        this.isPrefaceCompleted = isPrefaceCompleted;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public boolean isIsPreliminaryEstimate() {
        return isPreliminaryEstimate;
    }

    public void setIsPreliminaryEstimate(boolean isPreliminaryEstimate) {
        this.isPreliminaryEstimate = isPreliminaryEstimate;
    }

    public boolean isIsAdminSanctioned() {
        return isAdminSanctioned;
    }

    public void setIsAdminSanctioned(boolean isAdminSanctioned) {
        this.isAdminSanctioned = isAdminSanctioned;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public double getPreliminaryEstAmount() {
        return preliminaryEstAmount;
    }

    public void setPreliminaryEstAmount(double preliminaryEstAmount) {
        this.preliminaryEstAmount = preliminaryEstAmount;
    }

    public String getPreliminaryDocument() {
        return preliminaryDocument;
    }

    public void setPreliminaryDocument(String preliminaryDocument) {
        this.preliminaryDocument = preliminaryDocument;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    @Override
    public String toString() {
        return
                "PreliminaryEstDetails{" +
                        "isPrefaceCompleted = '" + isPrefaceCompleted + '\'' +
                        ",currentStatus = '" + currentStatus + '\'' +
                        ",isPreliminaryEstimate = '" + isPreliminaryEstimate + '\'' +
                        ",isAdminSanctioned = '" + isAdminSanctioned + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",preliminaryEstAmount = '" + preliminaryEstAmount + '\'' +
                        ",preliminaryDocument = '" + preliminaryDocument + '\'' +
                        ",workName = '" + workName + '\'' +
                        "}";
    }
}
