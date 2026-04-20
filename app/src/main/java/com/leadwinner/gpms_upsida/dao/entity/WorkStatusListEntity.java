package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class WorkStatusListEntity {
    private double agreementAmount;
    private long workOrderCreatedAt;
    private List<String> typeOfWorks;
    private double estimatedContractValue;
    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;
    private long adminSanctionDate;
    private String contractorName;
    private String workName;
    private String contractorMobileNumber;
    private String name;
    private String ulbName;
    private String mainCategory;
    private String designation;
    private String modeOfAllotment;
    private double tenderPercentage;
    private double estimatedAmount;
    private String status;

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public long getWorkOrderCreatedAt() {
        return workOrderCreatedAt;
    }

    public void setWorkOrderCreatedAt(long workOrderCreatedAt) {
        this.workOrderCreatedAt = workOrderCreatedAt;
    }

    public List<String> getTypeOfWorks() {
        return typeOfWorks;
    }

    public void setTypeOfWorks(List<String> typeOfWorks) {
        this.typeOfWorks = typeOfWorks;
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

    public long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public void setAdminSanctionDate(long adminSanctionDate) {
        this.adminSanctionDate = adminSanctionDate;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getContractorMobileNumber() {
        return contractorMobileNumber;
    }

    public void setContractorMobileNumber(String contractorMobileNumber) {
        this.contractorMobileNumber = contractorMobileNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    public double getTenderPercentage() {
        return tenderPercentage;
    }

    public void setTenderPercentage(double tenderPercentage) {
        this.tenderPercentage = tenderPercentage;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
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
                "WorkStatusListEntity{" +
                        "agreementAmount = '" + agreementAmount + '\'' +
                        ",workOrderCreatedAt = '" + workOrderCreatedAt + '\'' +
                        ",typeOfWorks = '" + typeOfWorks + '\'' +
                        ",estimatedContractValue = '" + estimatedContractValue + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",adminSanctionDate = '" + adminSanctionDate + '\'' +
                        ",contractorName = '" + contractorName + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",contractorMobileNumber = '" + contractorMobileNumber + '\'' +
                        ",name = '" + name + '\'' +
                        ",ulbName = '" + ulbName + '\'' +
                        ",mainCategory = '" + mainCategory + '\'' +
                        ",designation = '" + designation + '\'' +
                        ",modeOfAllotment = '" + modeOfAllotment + '\'' +
                        ",tenderPercentage = '" + tenderPercentage + '\'' +
                        ",estimatedAmount = '" + estimatedAmount + '\'' +
                        ",status = '" + status + '\'' +
                        "}";
    }
}