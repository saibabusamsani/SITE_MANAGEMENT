package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Srinivasv on 9/24/2017.
 */
public class CommissionerSanctionEntity implements Serializable {

    private String detailedEstimateId;

    private String preambleEmployeeId;

    private String authorityName;

    private String others;

    private String comments;

    private String currentStatus;

    private String adminSanctionNumber;

    private Long adminSanctionDate;

    private String adminSanctionAmount;

    private String nextApproverEmployeeId;

    private String otp;

    private String signature;

    private double estimatedAmount;

    private boolean isAdminSanctioned;

    private boolean isPreambleRecord;

    private String ulbId;

    private String specialType;

    private String ulbGradeId;

    private String adminSanctionBy;

    private String fund;


    private String fundCode;


    private String function;


    private String functionCode;


    private String budget;


    private String budgetCode;


    private String scheme;


    private String schemeCode;


    public String getFund() {
        return fund;
    }

    public void setFund(String fund) {
        this.fund = fund;
    }

    public String getFundCode() {
        return fundCode;
    }

    public void setFundCode(String fundCode) {
        this.fundCode = fundCode;
    }

    public String getFunction() {
        return function;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public String getFunctionCode() {
        return functionCode;
    }

    public void setFunctionCode(String functionCode) {
        this.functionCode = functionCode;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getBudgetCode() {
        return budgetCode;
    }

    public void setBudgetCode(String budgetCode) {
        this.budgetCode = budgetCode;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getSchemeCode() {
        return schemeCode;
    }

    public void setSchemeCode(String schemeCode) {
        this.schemeCode = schemeCode;
    }

    public String getSubScheme() {
        return subScheme;
    }

    public void setSubScheme(String subScheme) {
        this.subScheme = subScheme;
    }

    public String getSubSchemeCode() {
        return subSchemeCode;
    }

    public void setSubSchemeCode(String subSchemeCode) {
        this.subSchemeCode = subSchemeCode;
    }

    private String subScheme;


    private String subSchemeCode;
    private String winCode;
    private String yearOfSanction;
    private String modeOfAllotment;
    private int modeOfAllotmentId;
    private int modeOfAllotmentType;
    private String fileExtension;
    private boolean isAdminSanctionedWork;
    private String udAsnNumber;
    private long udAsnDate;
    private String udAsndescription;
    private String description;
    private String udAsnyearOfSanction;
    private double udAsnAmount;
    private String udAsnFile;

    public String getYearOfSanction() {
        return yearOfSanction;
    }

    public void setYearOfSanction(String yearOfSanction) {
        this.yearOfSanction = yearOfSanction;
    }

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    public boolean isAdminSanctionedWork() {
        return isAdminSanctionedWork;
    }

    public void setAdminSanctionedWork(boolean adminSanctionedWork) {
        isAdminSanctionedWork = adminSanctionedWork;
    }

    public String getUdAsnNumber() {
        return udAsnNumber;
    }

    public void setUdAsnNumber(String udAsnNumber) {
        this.udAsnNumber = udAsnNumber;
    }

    public long getUdAsnDate() {
        return udAsnDate;
    }

    public void setUdAsnDate(long udAsnDate) {
        this.udAsnDate = udAsnDate;
    }

    public String getUdAsndescription() {
        return udAsndescription;
    }

    public void setUdAsndescription(String udAsndescription) {
        this.udAsndescription = udAsndescription;
    }

    public String getUdAsnyearOfSanction() {
        return udAsnyearOfSanction;
    }

    public void setUdAsnyearOfSanction(String udAsnyearOfSanction) {
        this.udAsnyearOfSanction = udAsnyearOfSanction;
    }

    public double getUdAsnAmount() {
        return udAsnAmount;
    }

    public void setUdAsnAmount(double udAsnAmount) {
        this.udAsnAmount = udAsnAmount;
    }

    public String getUdAsnFile() {
        return udAsnFile;
    }

    public void setUdAsnFile(String udAsnFile) {
        this.udAsnFile = udAsnFile;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getModeOfAllotmentId() {
        return modeOfAllotmentId;
    }

    public void setModeOfAllotmentId(int modeOfAllotmentId) {
        this.modeOfAllotmentId = modeOfAllotmentId;
    }

    public int getModeOfAllotmentType() {
        return modeOfAllotmentType;
    }

    public void setModeOfAllotmentType(int modeOfAllotmentType) {
        this.modeOfAllotmentType = modeOfAllotmentType;
    }

    public String getDetailedEstimateId() {
        return detailedEstimateId;
    }

    public void setDetailedEstimateId(String detailedEstimateId) {
        this.detailedEstimateId = detailedEstimateId;
    }

    public String getPreambleEmployeeId() {
        return preambleEmployeeId;
    }

    public void setPreambleEmployeeId(String preambleEmployeeId) {
        this.preambleEmployeeId = preambleEmployeeId;
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public void setAuthorityName(String authorityName) {
        this.authorityName = authorityName;
    }

    public String getOthers() {
        return others;
    }

    public void setOthers(String others) {
        this.others = others;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public void setAdminSanctionNumber(String adminSanctionNumber) {
        this.adminSanctionNumber = adminSanctionNumber;
    }

    public Long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public void setAdminSanctionDate(Long adminSanctionDate) {
        this.adminSanctionDate = adminSanctionDate;
    }

    public String getAdminSanctionAmount() {
        return adminSanctionAmount;
    }

    public void setAdminSanctionAmount(String adminSanctionAmount) {
        this.adminSanctionAmount = adminSanctionAmount;
    }

    public String getNextApproverId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverEmployeeId = nextApproverId;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public boolean isAdminSanctioned() {
        return isAdminSanctioned;
    }

    public void setAdminSanctioned(boolean adminSanctioned) {
        isAdminSanctioned = adminSanctioned;
    }

    public boolean isPreambleRecord() {
        return isPreambleRecord;
    }

    public void setPreambleRecord(boolean preambleRecord) {
        isPreambleRecord = preambleRecord;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public String getSpecialType() {
        return specialType;
    }

    public void setSpecialType(String specialType) {
        this.specialType = specialType;
    }

    public String getUlbGradeId() {
        return ulbGradeId;
    }

    public void setUlbGradeId(String ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

    public String getAdminSanctionBy() {
        return adminSanctionBy;
    }

    public void setAdminSanctionBy(String adminSanctionBy) {
        this.adminSanctionBy = adminSanctionBy;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    @Override
    public String toString() {
        return "CommissionerSanctionEntity{" +
                "detailedEstimateId='" + detailedEstimateId + '\'' +
                ", preambleEmployeeId='" + preambleEmployeeId + '\'' +
                ", authorityName='" + authorityName + '\'' +
                ", others='" + others + '\'' +
                ", comments='" + comments + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", adminSanctionNumber='" + adminSanctionNumber + '\'' +
                ", adminSanctionDate=" + adminSanctionDate +
                ", adminSanctionAmount='" + adminSanctionAmount + '\'' +
                ", nextApproverEmployeeId='" + nextApproverEmployeeId + '\'' +
                ", otp='" + otp + '\'' +
                ", signature='" + signature + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", isAdminSanctioned=" + isAdminSanctioned +
                ", isPreambleRecord=" + isPreambleRecord +
                ", ulbId='" + ulbId + '\'' +
                ", specialType='" + specialType + '\'' +
                ", ulbGradeId='" + ulbGradeId + '\'' +
                ", adminSanctionBy='" + adminSanctionBy + '\'' +
                ", winCode='" + winCode + '\'' +
                ", modeOfAllotment='" + modeOfAllotment + '\'' +
                '}';
    }
}
