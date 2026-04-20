package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 9/03/2017.
 */
public class MBookRecordsViewEntity implements Serializable {

    private String id;

    private long createdAt;

    private long recordingDate;

    private String gpsLocation;     //For MBook Record Overwriting

    private String gpsAddress;

    private String currentStatus;

    private String comments;

    private String workName;

    private String winCode; // workOrderId is changed to winCode

    private String mbReferenceNumber;

    private String mbookId;

    private String senderId;

    private String senderDesignation;

    private String contractorName;

    private String engineerSignature;

    private String contractorSignature;

    private List<String> mbImagesList;

    private List<ImageEntity> mBookRecordingImages;      //For MBook Record Overwriting

    private List<BOQMeasurementEntity> mbRecordingBOQs;

    private String senderEmployeeName;

    private boolean isRecordedFromCloud;
    private double checkedPercentage;
    private String periodOfWork;

    public String getTenderNumber() {
        return tenderNumber;
    }

    public void setTenderNumber(String tenderNumber) {
        this.tenderNumber = tenderNumber;
    }

    private String tenderNumber;

    public String getWorkOrderNumber() {
        return workOrderNumber;
    }

    public void setWorkOrderNumber(String workOrderNumber) {
        this.workOrderNumber = workOrderNumber;
    }

    private String workOrderNumber;

    public String getAgreementNumber() {
        return agreementNumber;
    }

    public void setAgreementNumber(String agreementNumber) {
        this.agreementNumber = agreementNumber;
    }

    private String agreementNumber;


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
    public void setId() {
        this.id = null;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getRecordingDate() {
        return recordingDate;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getGpsAddress() {
        return gpsAddress;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWorkOrderId() {
        return winCode;
    }

    public String getMbReferenceNumber() {
        return mbReferenceNumber;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getSenderDesignation() {
        return senderDesignation;
    }

    public String getContractorName() {
        return contractorName;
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

    public List<String> getMbImagesList() {
        return mbImagesList;
    }

    public List<ImageEntity> getmBookRecordingImages() {
        return mBookRecordingImages;
    }

    public void setmBookRecordingImages(List<ImageEntity> mBookRecordingImages) {
        this.mBookRecordingImages = mBookRecordingImages;
    }

    public List<BOQMeasurementEntity> getBoqMeasurementsList() {
        return mbRecordingBOQs;
    }

    public double getCheckedPercentage() {
        return checkedPercentage;
    }

    public void setCheckedPercentage(double checkedPercentage) {
        this.checkedPercentage = checkedPercentage;
    }

    public String getSenderEmployeeName() {
        return senderEmployeeName;
    }

    public boolean isRecordedFromCloud() {
        return isRecordedFromCloud;
    }

    public void setRecordedFromCloud(boolean recordedFromCloud) {
        isRecordedFromCloud = recordedFromCloud;
    }

    @Override
    public String toString() {
        return "MBookRecordsViewEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", recordingDate=" + recordingDate +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", gpsAddress='" + gpsAddress + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", comments='" + comments + '\'' +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", mbReferenceNumber='" + mbReferenceNumber + '\'' +
                ", mbookId='" + mbookId + '\'' +
                ", senderId='" + senderId + '\'' +
                ", senderDesignation='" + senderDesignation + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", mbImagesList=" + mbImagesList +
                ", mBookRecordingImages=" + mBookRecordingImages +
                ", mbRecordingBOQs=" + mbRecordingBOQs +
                ", senderEmployeeName='" + senderEmployeeName + '\'' +
                ", isRecordedFromCloud=" + isRecordedFromCloud +
                '}';
    }
}
