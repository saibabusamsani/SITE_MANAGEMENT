package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "partialMBookRecording")

public class PartialMBookRecordingEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int _id;

    @ColumnInfo(name = "id")
    private String id;

    public String getId() {
        return id;
    }

    private String mbRecordingId;
    private String workOrderId;
    private String ulbId;
    private String workName;
    private long recordingDate;
    private long createdAt;
    private String employeeId;
    private String gpsLocation;
    private String comments;
    private String previousComments;
    private String defectsDescription;
    private String actionToBeTaken;
    private String referenceNumber;
    private String engineerSignature;
    private String contractorSignature;
    private String winCode;
    private String mbReferenceNumber;
    private String mbookId;
    private String senderFirstName;
    private String senderLastName;
    private String senderDesignation;
    private String contractorName;
    private int isCheckMeasurement;
    private int readStatus;
    private int isFinalApprover;
    private int boqStatus;
    private int isFirstRequest;
    private int syncStatus;
    private int shared;
    private String draftMbReferenceNumber;
    private String mainMbReferenceNumber;
    private int isDraft;
    private float checkedPercentage;
    private int hierarchyLevel;
    private String mbookReferenceNumber;
    private int hierarchyOrder;
    private String fileNumber;
    private String periodOfWork;
    private long dateOfMeasurement;

    public void setId(String id) {
        this.id = id;
    }

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    // Getters and Setters

    public String getMbRecordingId() {
        return mbRecordingId;
    }

    public void setMbRecordingId(String mbRecordingId) {
        this.mbRecordingId = mbRecordingId;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public long getRecordingDate() {
        return recordingDate;
    }

    public void setRecordingDate(long recordingDate) {
        this.recordingDate = recordingDate;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getPreviousComments() {
        return previousComments;
    }

    public void setPreviousComments(String previousComments) {
        this.previousComments = previousComments;
    }

    public String getDefectsDescription() {
        return defectsDescription;
    }

    public void setDefectsDescription(String defectsDescription) {
        this.defectsDescription = defectsDescription;
    }

    public String getActionToBeTaken() {
        return actionToBeTaken;
    }

    public void setActionToBeTaken(String actionToBeTaken) {
        this.actionToBeTaken = actionToBeTaken;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getMbReferenceNumber() {
        return mbReferenceNumber;
    }

    public void setMbReferenceNumber(String mbReferenceNumber) {
        this.mbReferenceNumber = mbReferenceNumber;
    }

    public String getMbookId() {
        return mbookId;
    }

    public void setMbookId(String mbookId) {
        this.mbookId = mbookId;
    }

    public String getSenderFirstName() {
        return senderFirstName;
    }

    public void setSenderFirstName(String senderFirstName) {
        this.senderFirstName = senderFirstName;
    }

    public String getSenderLastName() {
        return senderLastName;
    }

    public void setSenderLastName(String senderLastName) {
        this.senderLastName = senderLastName;
    }

    public String getSenderDesignation() {
        return senderDesignation;
    }

    public void setSenderDesignation(String senderDesignation) {
        this.senderDesignation = senderDesignation;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public int getIsCheckMeasurement() {
        return isCheckMeasurement;
    }

    public void setIsCheckMeasurement(int isCheckMeasurement) {
        this.isCheckMeasurement = isCheckMeasurement;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public void setReadStatus(int readStatus) {
        this.readStatus = readStatus;
    }

    public int getIsFinalApprover() {
        return isFinalApprover;
    }

    public void setIsFinalApprover(int isFinalApprover) {
        this.isFinalApprover = isFinalApprover;
    }

    public int getBoqStatus() {
        return boqStatus;
    }

    public void setBoqStatus(int boqStatus) {
        this.boqStatus = boqStatus;
    }

    public int getIsFirstRequest() {
        return isFirstRequest;
    }

    public void setIsFirstRequest(int isFirstRequest) {
        this.isFirstRequest = isFirstRequest;
    }

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
    }

    public int getShared() {
        return shared;
    }

    public void setShared(int shared) {
        this.shared = shared;
    }

    public String getDraftMbReferenceNumber() {
        return draftMbReferenceNumber;
    }

    public void setDraftMbReferenceNumber(String draftMbReferenceNumber) {
        this.draftMbReferenceNumber = draftMbReferenceNumber;
    }

    public String getMainMbReferenceNumber() {
        return mainMbReferenceNumber;
    }

    public void setMainMbReferenceNumber(String mainMbReferenceNumber) {
        this.mainMbReferenceNumber = mainMbReferenceNumber;
    }

    public int getIsDraft() {
        return isDraft;
    }

    public void setIsDraft(int isDraft) {
        this.isDraft = isDraft;
    }

    public float getCheckedPercentage() {
        return checkedPercentage;
    }

    public void setCheckedPercentage(float checkedPercentage) {
        this.checkedPercentage = checkedPercentage;
    }

    public int getHierarchyLevel() {
        return hierarchyLevel;
    }

    public void setHierarchyLevel(int hierarchyLevel) {
        this.hierarchyLevel = hierarchyLevel;
    }

    public String getMbookReferenceNumber() {
        return mbookReferenceNumber;
    }

    public void setMbookReferenceNumber(String mbookReferenceNumber) {
        this.mbookReferenceNumber = mbookReferenceNumber;
    }

    public int getHierarchyOrder() {
        return hierarchyOrder;
    }

    public void setHierarchyOrder(int hierarchyOrder) {
        this.hierarchyOrder = hierarchyOrder;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getPeriodOfWork() {
        return periodOfWork;
    }

    public void setPeriodOfWork(String periodOfWork) {
        this.periodOfWork = periodOfWork;
    }

    public long getDateOfMeasurement() {
        return dateOfMeasurement;
    }

    public void setDateOfMeasurement(long dateOfMeasurement) {
        this.dateOfMeasurement = dateOfMeasurement;
    }
}
