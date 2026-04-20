package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "mbookRecording")
public class MbookRecordingRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long id; // _id is auto-generated

    @ColumnInfo(name = "mbRecordingId")
    private String mbRecordingId;

    @ColumnInfo(name = "workOrderId")
    private String workOrderId;

    @ColumnInfo(name = "workName")
    private String workName;

    @ColumnInfo(name = "createdBy")
    private String createdBy;

    @ColumnInfo(name = "ulbId")
    private String ulbId;

    @ColumnInfo(name = "recordingDate")
    private long recordingDate; // Integer (Unix timestamp)

    @ColumnInfo(name = "createdAt")
    private long createdAt; // Integer (Unix timestamp)

    @ColumnInfo(name = "employeeId")
    private String employeeId;

    @ColumnInfo(name = "gpsLocation")
    private String gpsLocation;

    @ColumnInfo(name = "comments")
    private String comments;

    @ColumnInfo(name = "previousComments")
    private String previousComments;

    @ColumnInfo(name = "defectsDescription")
    private String defectsDescription;

    @ColumnInfo(name = "actionToBeTaken")
    private String actionToBeTaken;

    @ColumnInfo(name = "referenceNumber")
    private String referenceNumber;

    @ColumnInfo(name = "engineerSignature")
    private String engineerSignature;

    @ColumnInfo(name = "contractorSignature")
    private String contractorSignature;

    @ColumnInfo(name = "winCode")
    private String winCode;

    @ColumnInfo(name = "mbReferenceNumber")
    private String mbReferenceNumber;

    @ColumnInfo(name = "mbookId")
    private String mbookId;

    @ColumnInfo(name = "senderFirstName")
    private String senderFirstName;

    @ColumnInfo(name = "senderLastName")
    private String senderLastName;

    @ColumnInfo(name = "senderDesignation")
    private String senderDesignation;

    @ColumnInfo(name = "contractorName")
    private String contractorName;

    @ColumnInfo(name = "syncStatus")
    private int syncStatus;

    @ColumnInfo(name = "isCheckMeasurement")
    private int isCheckMeasurement;

    @ColumnInfo(name = "readStatus")
    private int readStatus;

    @ColumnInfo(name = "isApproved")
    private int isApproved;

    @ColumnInfo(name = "isFinalApprover")
    private int isFinalApprover;

    @ColumnInfo(name = "boqStatus")
    private int boqStatus;

    @ColumnInfo(name = "readStatusSent")
    private int readStatusSent;

    @ColumnInfo(name = "nextApprover")
    private String nextApprover;

    @ColumnInfo(name = "isCheckMeasureInDraft")
    private int isCheckMeasureInDraft;

    @ColumnInfo(name = "draftMbReferenceNumber")
    private String draftMbReferenceNumber;

    @ColumnInfo(name = "isRecordedFromCloud")
    private int isRecordedFromCloud;

    @ColumnInfo(name = "checkedPercentage")
    private float checkedPercentage;

    @ColumnInfo(name = "hierarchyLevel")
    private int hierarchyLevel;

    @ColumnInfo(name = "mbookReferenceNumber")
    private String mbookReferenceNumber;

    @ColumnInfo(name = "hierarchyOrder")
    private int hierarchyOrder;

    @ColumnInfo(name = "fileNumber")
    private String fileNumber;

    @ColumnInfo(name = "periodOfWork")
    private String periodOfWork;

    @ColumnInfo(name = "dateOfMeasurement")
    private long dateOfMeasurement; // Integer (Unix timestamp)

    // Getters and setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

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

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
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

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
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

    public int getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(int isApproved) {
        this.isApproved = isApproved;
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

    public int getReadStatusSent() {
        return readStatusSent;
    }

    public void setReadStatusSent(int readStatusSent) {
        this.readStatusSent = readStatusSent;
    }

    public String getNextApprover() {
        return nextApprover;
    }

    public void setNextApprover(String nextApprover) {
        this.nextApprover = nextApprover;
    }

    public int getIsCheckMeasureInDraft() {
        return isCheckMeasureInDraft;
    }

    public void setIsCheckMeasureInDraft(int isCheckMeasureInDraft) {
        this.isCheckMeasureInDraft = isCheckMeasureInDraft;
    }

    public String getDraftMbReferenceNumber() {
        return draftMbReferenceNumber;
    }

    public void setDraftMbReferenceNumber(String draftMbReferenceNumber) {
        this.draftMbReferenceNumber = draftMbReferenceNumber;
    }

    public int getIsRecordedFromCloud() {
        return isRecordedFromCloud;
    }

    public void setIsRecordedFromCloud(int isRecordedFromCloud) {
        this.isRecordedFromCloud = isRecordedFromCloud;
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
