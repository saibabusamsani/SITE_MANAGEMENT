package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class MBookRecordingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    private long createdAt;

    private String createdBy;

    private String employeeId;

    private String workOrderId;

    private String workName;        //for adhoc works

    private long recordingDate;

    private String gpsLocation;

    private String gpsAddress;      //for getting address from server in test check

    private String referenceNumber;

    private String engineerSignature;

    private String contractorSignature;

    private String comments;

    private String defectsDescription;

    private String actionToBeTaken;

    private List<ImageEntity> mbRecordingImages;// property name is changed

    private List<BOQMeasurementEntity> mbRecordingBOQs;//property name is changed
    private String periodOfWork;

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

    private long dateOfMeasurement;
    //for check measurement
    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String mbReferenceNumber;

    private String mbookId;

    private String senderEmployeeName;

    private String senderDesignation;

    private String contractorName;

    private int isCheckMeasurement;

    private int readStatus;

    private List<ImageEntity> mBookRecordingPreviousImages;

    private boolean isTransitRecord;

    private boolean isApproved;

    private boolean isFinalApprover;    //for check measurement(for showing or hiding Approve button)

    private int boqStatus;

    private String previousComments;    //for showing previous comments in test check

    private int isFirstRequest;     //for sending drafts to server

    private String ulbCode; //TODO pass ublCode instead of ulbId

    private String nextApprover;

    private boolean isShared;

    private boolean isCheckMeasureInDraft;

    private String draftMbReferenceNumber, mainMbReferenceNumber, currentStatus;

    private boolean isRecordedFromCloud;

    private boolean isDraft;
    private double checkedPercentage;
    private int hierarchyLevel;
    private String mbookReferenceNumber;
    private int hierarchyOrder;

    public double getCheckedPercentage() {
        return checkedPercentage;
    }

    public void setCheckedPercentage(double checkedPercentage) {
        this.checkedPercentage = checkedPercentage;
    }

    public int getHierarchyOrder() {
        return hierarchyOrder;
    }

    public void setHierarchyOrder(int hierarchyOrder) {
        this.hierarchyOrder = hierarchyOrder;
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

    public String getUlbId() {
        return ulbCode;
    }

    public void setUlbId(String ulbId) {
        this.ulbCode = ulbId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getWorkOrderId() {
        return winCode;
    }

    public void setWorkOrderId(String workOrderId) {
        this.winCode = workOrderId;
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

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getGpsAddress() {
        return gpsAddress;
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

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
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

    public List<ImageEntity> getmBookRecordingImages() {
        return mbRecordingImages;
    }

    public void setmBookRecordingImages(List<ImageEntity> mBookRecordingImages) {
        this.mbRecordingImages = mBookRecordingImages;
    }

    public List<BOQMeasurementEntity> getBoqMeasurementsList() {
        return mbRecordingBOQs;
    }

    public void setBoqMeasurementsList(List<BOQMeasurementEntity> boqMeasurementsList) {
        this.mbRecordingBOQs = boqMeasurementsList;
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
        return senderEmployeeName;
    }

    public void setSenderFirstName(String senderFirstName) {
        this.senderEmployeeName = senderFirstName;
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

    public List<ImageEntity> getmBookRecordingPreviousImages() {
        return mBookRecordingPreviousImages;
    }

    public void setmBookRecordingPreviousImages(List<ImageEntity> mBookRecordingPreviousImages) {
        this.mBookRecordingPreviousImages = mBookRecordingPreviousImages;
    }

    public void setTransitRecord() {
        isTransitRecord = true;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setIsApproved(boolean isApproved) {
        this.isApproved = isApproved;
    }

    public boolean isFinalApprover() {
        return isFinalApprover;
    }

    public void setIsFinalApprover(boolean isFinalApprover) {
        this.isFinalApprover = isFinalApprover;
    }

    public int getBoqStatus() {
        return boqStatus;
    }

    public void setBoqStatus(int boqStatus) {
        this.boqStatus = boqStatus;
    }

    public String getPreviousComments() {
        return previousComments;
    }

    public void setPreviousComments(String previousComments) {
        this.previousComments = previousComments;
    }

    public int isFirstRequest() {
        return isFirstRequest;
    }

    public void setIsFirstRequest(int isFirstRequest) {
        this.isFirstRequest = isFirstRequest;
    }

    public String getNextApprover() {
        return nextApprover;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public boolean isShared() {
        return isShared;
    }

    public void setShared(boolean shared) {
        isShared = shared;
    }

    public boolean isCheckMeasureInDraft() {
        return isCheckMeasureInDraft;
    }

    public void setCheckMeasureInDraft(boolean checkMeasureInDraft) {
        isCheckMeasureInDraft = checkMeasureInDraft;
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

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public boolean isRecordedFromCloud() {
        return isRecordedFromCloud;
    }

    public void setRecordedFromCloud(boolean recordedFromCloud) {
        isRecordedFromCloud = recordedFromCloud;
    }

    public boolean isDraft() {
        return isDraft;
    }

    public void setDraft(boolean draft) {
        isDraft = draft;
    }

    @Override
    public String toString() {
        return "MBookRecordingEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", createdBy='" + createdBy + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", workOrderId='" + workOrderId + '\'' +
                ", workName='" + workName + '\'' +
                ", recordingDate=" + recordingDate +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", gpsAddress='" + gpsAddress + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", comments='" + comments + '\'' +
                ", defectsDescription='" + defectsDescription + '\'' +
                ", actionToBeTaken='" + actionToBeTaken + '\'' +
                ", mbRecordingImages=" + mbRecordingImages +
                ", mbRecordingBOQs=" + mbRecordingBOQs +
                ", winCode='" + winCode + '\'' +
                ", mbReferenceNumber='" + mbReferenceNumber + '\'' +
                ", mbookId='" + mbookId + '\'' +
                ", senderEmployeeName='" + senderEmployeeName + '\'' +
                ", senderDesignation='" + senderDesignation + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", isCheckMeasurement=" + isCheckMeasurement +
                ", readStatus=" + readStatus +
                ", mBookRecordingPreviousImages=" + mBookRecordingPreviousImages +
                ", isTransitRecord=" + isTransitRecord +
                ", isApproved=" + isApproved +
                ", isFinalApprover=" + isFinalApprover +
                ", boqStatus=" + boqStatus +
                ", previousComments='" + previousComments + '\'' +
                ", isFirstRequest=" + isFirstRequest +
                ", ulbCode='" + ulbCode + '\'' +
                ", nextApprover='" + nextApprover + '\'' +
                ", isShared=" + isShared +
                ", isCheckMeasureInDraft=" + isCheckMeasureInDraft +
                ", draftMbReferenceNumber='" + draftMbReferenceNumber + '\'' +
                ", mainMbReferenceNumber='" + mainMbReferenceNumber + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", isRecordedFromCloud=" + isRecordedFromCloud +
                '}';
    }
}
