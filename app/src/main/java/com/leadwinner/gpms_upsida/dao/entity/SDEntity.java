package com.leadwinner.gpms_upsida.dao.entity;

public class SDEntity {
    private double agreementAmount;
    private String fileNumber;
    private String currentStatus;
    private long modifiedAt;
    private String sdNo;
    private double estimatedContractValue;
    private String winCode;
    private String workName;
    private double totalSDAmount;
    private double releasedAmount;
    private String mainCategory;
    private String ulbName;
    private String contractorName;
    private String currentApproverName;
    private String senderApproverDesignation;
    private String nextApproverName;
    private String nextApproverDesignation;
    private double upToDatePaidAmount;

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public String getSdNo() {
        return sdNo;
    }

    public void setSdNo(String sdNo) {
        this.sdNo = sdNo;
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

    public double getTotalSDAmount() {
        return totalSDAmount;
    }

    public void setTotalSDAmount(double totalSDAmount) {
        this.totalSDAmount = totalSDAmount;
    }

    public double getReleasedAmount() {
        return releasedAmount;
    }

    public void setReleasedAmount(double releasedAmount) {
        this.releasedAmount = releasedAmount;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public double getUpToDatePaidAmount() {
        return upToDatePaidAmount;
    }

    public void setUpToDatePaidAmount(double upToDatePaidAmount) {
        this.upToDatePaidAmount = upToDatePaidAmount;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getCurrentApproverName() {
        return currentApproverName;
    }

    public void setCurrentApproverName(String currentApproverName) {
        this.currentApproverName = currentApproverName;
    }

    public String getSenderApproverDesignation() {
        return senderApproverDesignation;
    }

    public void setSenderApproverDesignation(String senderApproverDesignation) {
        this.senderApproverDesignation = senderApproverDesignation;
    }

    public String getNextApproverName() {
        return nextApproverName;
    }

    public void setNextApproverName(String nextApproverName) {
        this.nextApproverName = nextApproverName;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }
}