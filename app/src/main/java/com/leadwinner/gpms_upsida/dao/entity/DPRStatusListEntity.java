package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Administrator on 8/29/2017.
 */

public class DPRStatusListEntity {

    private String id;

    private String boqItemNumber;

    private long createdAt;


    private String dprReferenceNumber;

    private int readStatus;

    private String winCode;

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    private String gpsLocation;
    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    private String comments;
    private String boqId;
    private List<ImageEntity> imageEntities;

    private List<DPRImageEntity> dprImagesEntities;

    private String nextApproverDesignation;
    private long modifiedAt;
    private String budgetHeadDescription;
    private String currentApproverDesignation;
    private String currentStatus;
    private String dprStatus;
    private double estimatedAmount;
    private String currentApproverId;
    private String workName;
    private boolean isPreambleRecord;
    private String fund;
    private String budgetHead;
    private String ulbId;
    private String ulbName;
    private String specialType;
    private String ulbGradeId;
    private String currentApproverEmployeeName;
    private String currentApproverEmployeeId;
    private double estimatedContractValue;
    private String nextApproverId;
    private String delayReasons;
    private String delayReasonsId;
    private String sender;
    private String status;
    private String contractorName;
    private String engineerEmployeeName;
    private String employeeId;
    private String nextApproverEmployeeId;
    private String nextApproverEmployeeName;
    private String createdByEmployeeName;
    private String createdByEmployeeDesignation;
    private String contractorSignature;
    private String engineerSignature;
    private String physicalStatus;
    private List<String> dprImages;

    public List<String> getDprImages() {
        return dprImages;
    }

    public void setDprImages(List<String> dprImages) {
        this.dprImages = dprImages;
    }

    private List<DPRBOQListEntity> contractorDPRBOQsEntities;

    public List<DPRImageEntity> getDprImageEntityList() {
        return dprImagesEntities;
    }

    public void setDprImageEntityList(List<DPRImageEntity> dprImagesEntities) {
        this.dprImagesEntities = dprImagesEntities;
    }

    public List<ImageEntity> getDprImagesEntities() {
        return imageEntities;
    }

    public void setDprImagesEntities(List<ImageEntity> imageEntities) {
        this.imageEntities = imageEntities;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getNextApproverEmployeeName() {
        return nextApproverEmployeeName;
    }

    public void setNextApproverEmployeeName(String nextApproverEmployeeName) {
        this.nextApproverEmployeeName = nextApproverEmployeeName;
    }

    public String getCreatedByEmployeeName() {
        return createdByEmployeeName;
    }

    public void setCreatedByEmployeeName(String createdByEmployeeName) {
        this.createdByEmployeeName = createdByEmployeeName;
    }

    public String getCreatedByEmployeeDesignation() {
        return createdByEmployeeDesignation;
    }

    public void setCreatedByEmployeeDesignation(String createdByEmployeeDesignation) {
        this.createdByEmployeeDesignation = createdByEmployeeDesignation;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    ;

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

    public String getEngineerEmployeeName() {
        return engineerEmployeeName;
    }

    public void setEngineerEmployeeName(String engineerEmployeeName) {
        this.engineerEmployeeName = engineerEmployeeName;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getPhysicalStatus() {
        return physicalStatus;
    }

    public void setPhysicalStatus(String physicalStatus) {
        this.physicalStatus = physicalStatus;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDprStatus() {
        return dprStatus;
    }

    public void setDprStatus(String dprStatus) {
        this.dprStatus = dprStatus;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getNextApproverId() {
        return nextApproverId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverId = nextApproverId;
    }

    public String getDelayReasons() {
        return delayReasons;
    }

    public void setDelayReasons(String delayReasons) {
        this.delayReasons = delayReasons;
    }

    public String getDelayReasonsId() {
        return delayReasonsId;
    }

    public void setDelayReasonsId(String delayReasonsId) {
        this.delayReasonsId = delayReasonsId;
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

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public String getCurrentApproverId() {
        return currentApproverId;
    }

    public void setCurrentApproverId(String currentApproverId) {
        this.currentApproverId = currentApproverId;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getBudgetHead() {
        return budgetHead;
    }

    public void setBudgetHead(String budgetHead) {
        this.budgetHead = budgetHead;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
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

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public String getBoqId() {
        return boqId;
    }

    public void setBoqId(String boqId) {
        this.boqId = boqId;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getDprReferenceNumber() {
        return dprReferenceNumber;
    }

    public void setDprReferenceNumber(String dprReferenceNumber) {
        this.dprReferenceNumber = dprReferenceNumber;
    }

    public List<DPRBOQListEntity> getContractorDPRBOQsEntities() {
        return contractorDPRBOQsEntities;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    @Override
    public String toString() {
        return "DPRStatusListEntity{" +
                "id='" + id + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", createdAt=" + createdAt +
                ", dprReferenceNumber='" + dprReferenceNumber + '\'' +
                ", readStatus=" + readStatus +
                ", winCode='" + winCode + '\'' +
                ", contractorDPRBOQsEntities=" + contractorDPRBOQsEntities +
                '}';
    }
}
