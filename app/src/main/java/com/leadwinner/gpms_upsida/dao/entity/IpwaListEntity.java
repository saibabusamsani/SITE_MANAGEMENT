package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class IpwaListEntity implements Serializable {
    private String id;

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    private String nextApproverDesignation;
    private long modifiedAt;
    private String budgetHeadDescription;
    private String currentApproverDesignation;
    private String currentStatus;
    private double estimatedAmount;
    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }
    public long getWorkModifiedAt() {
        return workModifiedAt;
    }

    public void setWorkModifiedAt(long workModifiedAt) {
        this.workModifiedAt = workModifiedAt;
    }

    private long workModifiedAt;
    private String fileNumber;
    private String currentApproverId;
    private String workName;
    private boolean isPreambleRecord;
    private String fund;
    private String budgetHead;
    private String ulbId;
    private String ulbName;
    private String specialType;
    private String ulbGradeId;
    private String inPrincipleWorkApprovalFile;

    public void setReadStatus(int readStatus) {
        this.readStatus = readStatus;
    }

    public void setUlbGradeId(String ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

    public void setSpecialType(String specialType) {
        this.specialType = specialType;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public String getFund() {
        return fund;
    }

    public void setFund(String fund) {
        this.fund = fund;
    }

    public String getBudgetHead() {
        return budgetHead;
    }

    public void setBudgetHead(String budgetHead) {
        this.budgetHead = budgetHead;
    }

    public boolean isPreambleRecord() {
        return isPreambleRecord;
    }

    public void setPreambleRecord(boolean preambleRecord) {
        isPreambleRecord = preambleRecord;
    }

    public void setCurrentApproverId(String currentApproverId) {
        this.currentApproverId = currentApproverId;
    }

    public String getBudgetHeadDescription() {
        return budgetHeadDescription;
    }

    public void setBudgetHeadDescription(String budgetHeadDescription) {
        this.budgetHeadDescription = budgetHeadDescription;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public void setModifiedAt(long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    private int readStatus;
    private String currentApproverEmployeeName;
    private String currentApproverEmployeeId;
    private String employeeId;
    private String phoneNumber;

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    private double estimatedContractValue;
    private String signature;
    private boolean hasApprove;
    private String resolutionName;
    private String resolutionDate;
    private String resolutionNumber;
    private String nextApproverEmployeeId;
    private String inPrincipleWorkApprovalName;
    private String inPrincipleWorkApprovalNumber;
    private long inPrincipleWorkApprovalDate;
    private boolean isInPrincipleWorkApproved;
    private String inPrincipleWorkApprovalComment;
    private String inPrincipleWorkApprovalByEmployeeId;
    private String mainCategory;

    public String getNextApproverEmployee() {
        return nextApproverEmployee;
    }

    public void setNextApproverEmployee(String nextApproverEmployee) {
        this.nextApproverEmployee = nextApproverEmployee;
    }

    private String nextApproverEmployee;


    public String getInPrincipleWorkApprovalFile() {
        return inPrincipleWorkApprovalFile;
    }

    public void setInPrincipleWorkApprovalFile(String inPrincipleWorkApprovalFile) {
        this.inPrincipleWorkApprovalFile = inPrincipleWorkApprovalFile;
    }

    public String getResolutionName() {
        return resolutionName;
    }

    public void setResolutionName(String resolutionName) {
        this.resolutionName = resolutionName;
    }

    public String getResolutionDate() {
        return resolutionDate;
    }

    public void setResolutionDate(String resolutionDate) {
        this.resolutionDate = resolutionDate;
    }

    public String getResolutionNumber() {
        return resolutionNumber;
    }

    public void setResolutionNumber(String resolutionNumber) {
        this.resolutionNumber = resolutionNumber;
    }


    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public boolean isHasApprove() {
        return hasApprove;
    }

    public void setHasApprove(boolean hasApprove) {
        this.hasApprove = hasApprove;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getInPrincipleWorkApprovalName() {
        return inPrincipleWorkApprovalName;
    }

    public void setInPrincipleWorkApprovalName(String inPrincipleWorkApprovalName) {
        this.inPrincipleWorkApprovalName = inPrincipleWorkApprovalName;
    }

    public String getInPrincipleWorkApprovalNumber() {
        return inPrincipleWorkApprovalNumber;
    }

    public void setInPrincipleWorkApprovalNumber(String inPrincipleWorkApprovalNumber) {
        this.inPrincipleWorkApprovalNumber = inPrincipleWorkApprovalNumber;
    }

    public long getInPrincipleWorkApprovalDate() {
        return inPrincipleWorkApprovalDate;
    }

    public void setInPrincipleWorkApprovalDate(long inPrincipleWorkApprovalDate) {
        this.inPrincipleWorkApprovalDate = inPrincipleWorkApprovalDate;
    }

    public boolean isInPrincipleWorkApproved() {
        return isInPrincipleWorkApproved;
    }

    public void setInPrincipleWorkApproved(boolean inPrincipleWorkApproved) {
        isInPrincipleWorkApproved = inPrincipleWorkApproved;
    }

    public String getInPrincipleWorkApprovalComment() {
        return inPrincipleWorkApprovalComment;
    }

    public void setInPrincipleWorkApprovalComment(String inPrincipleWorkApprovalComment) {
        this.inPrincipleWorkApprovalComment = inPrincipleWorkApprovalComment;
    }

    public String getInPrincipleWorkApprovalByEmployeeId() {
        return inPrincipleWorkApprovalByEmployeeId;
    }

    public void setInPrincipleWorkApprovalByEmployeeId(String inPrincipleWorkApprovalByEmployeeId) {
        this.inPrincipleWorkApprovalByEmployeeId = inPrincipleWorkApprovalByEmployeeId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getCurrentApproverId() {
        return currentApproverId;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getUlbId() {
        return ulbId;
    }

    public String getUlbName() {
        return ulbName;
    }

    public String getSpecialType() {
        return specialType;
    }

    public String getUlbGradeId() {
        return ulbGradeId;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public double getEcv() {
        return estimatedContractValue;
    }

    @Override
    public String toString() {
        return "AdminSanctionListEntity{" +
                "id='" + id + '\'' +
                ", nextApproverDesignation='" + nextApproverDesignation + '\'' +
                ", modifiedAt=" + modifiedAt +
                ", budgetHeadDescription='" + budgetHeadDescription + '\'' +
                ", currentApproverDesignation='" + currentApproverDesignation + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", winCode='" + winCode + '\'' +
                ", currentApproverId='" + currentApproverId + '\'' +
                ", workName='" + workName + '\'' +
                ", isPreambleRecord=" + isPreambleRecord +
                ", fund='" + fund + '\'' +
                ", budgetHead='" + budgetHead + '\'' +
                ", ulbId='" + ulbId + '\'' +
                ", ulbName='" + ulbName + '\'' +
                ", specialType='" + specialType + '\'' +
                ", ulbGradeId='" + ulbGradeId + '\'' +
                ", readStatus=" + readStatus +
                ", currentApproverEmployeeName='" + currentApproverEmployeeName + '\'' +
                ", currentApproverEmployeeId='" + currentApproverEmployeeId + '\'' +
                ", ecv=" + estimatedContractValue +
                '}';
    }
}
