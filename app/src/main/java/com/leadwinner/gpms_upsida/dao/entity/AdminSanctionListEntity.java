package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class AdminSanctionListEntity implements Serializable {
    private String id;
    private String nextApproverDesignation;
    private long modifiedAt;
    public long getWorkModifiedAt() {
        return workModifiedAt;
    }

    public void setWorkModifiedAt(long workModifiedAt) {
        this.workModifiedAt = workModifiedAt;
    }

    private long workModifiedAt;
    public long getDetailedEstimateModifiedAt() {
        return detailedEstimateModifiedAt;
    }

    public void setDetailedEstimateModifiedAt(long detailedEstimateModifiedAt) {
        this.detailedEstimateModifiedAt = detailedEstimateModifiedAt;
    }

    private long detailedEstimateModifiedAt;

    public long getTechnicalSanctionCreatedAt() {
        return technicalSanctionCreatedAt;
    }

    public void setTechnicalSanctionCreatedAt(long technicalSanctionCreatedAt) {
        this.technicalSanctionCreatedAt = technicalSanctionCreatedAt;
    }

    private long technicalSanctionCreatedAt;

    public long getDetailedEstimateCreatedAt() {
        return detailedEstimateCreatedAt;
    }

    public void setDetailedEstimateCreatedAt(long detailedEstimateCreatedAt) {
        this.detailedEstimateCreatedAt = detailedEstimateCreatedAt;
    }

    private long detailedEstimateCreatedAt;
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

    private String fileNumber;
    private String currentApproverId;
    private String workName;
    private String nextApproverEmployeeId;
    private String nextApproverName;

    public String getNextApproverEmployee() {
        return nextApproverEmployee;
    }

    public void setNextApproverEmployee(String nextApproverEmployee) {
        this.nextApproverEmployee = nextApproverEmployee;
    }

    private String nextApproverEmployee;
    private boolean isPreambleRecord;
    private String modeOfExecution;
    private int modeOfAllotmentId;
    private int modeOfAllotmentType;
    private boolean isPreliminaryEstimate;
    private String fund;
    private String budgetHead;
    private String ulbId;
    private String ulbName;
    private String specialType;
    private String ulbGradeId;
    private String nextApproverId;
    private int readStatus;
    private String currentApproverEmployeeName;

    public String getCurrentApproverName() {
        return currentApproverName;
    }

    public void setCurrentApproverName(String currentApproverName) {
        this.currentApproverName = currentApproverName;
    }

    private String currentApproverName;
    private String currentApproverEmployeeId;
    private double estimatedContractValue;
    private boolean isAdminSanctionedWork;

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getNextApproverName() {
        return nextApproverName;
    }

    public void setNextApproverName(String nextApproverName) {
        this.nextApproverName = nextApproverName;
    }

    public String getModeOfAllotment() {
        return modeOfExecution;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfExecution = modeOfAllotment;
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

    public boolean isPreliminaryEstimate() {
        return isPreliminaryEstimate;
    }

    public void setPreliminaryEstimate(boolean preliminaryEstimate) {
        isPreliminaryEstimate = preliminaryEstimate;
    }

    public String getNextApproverId() {
        return nextApproverId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverId = nextApproverId;
    }

    public String getId() {
        return id;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getCurrentApproverId() {
        return currentApproverId;
    }

    public String getWorkName() {
        return workName;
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

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public double getEcv() {
        return estimatedContractValue;
    }

    public boolean isAdminSanctionedWork() {
        return isAdminSanctionedWork;
    }

    public void setAdminSanctionedWork(boolean adminSanctionedWork) {
        isAdminSanctionedWork = adminSanctionedWork;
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
