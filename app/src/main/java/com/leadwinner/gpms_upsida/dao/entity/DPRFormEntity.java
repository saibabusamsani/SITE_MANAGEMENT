package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.List;

/**
 * Created by Srinivasv on 8/30/2017.
 */
@Entity
public class DPRFormEntity {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo
    private Long winCodeNumber;

    @ColumnInfo
    private long createdAt;

    @ColumnInfo
    private long modifiedAt;

    @ColumnInfo
    private String workOrderId;

    @ColumnInfo
    private String winCode;

    @ColumnInfo
    private String gpsAddress;

    @ColumnInfo
    private String gpsLocation;

    @ColumnInfo
    private String contractorSignature;

    @ColumnInfo
    private String engineerEmployeeName;

    @ColumnInfo
    private String signature;

    @ColumnInfo
    private String contractorCode;

    @ColumnInfo
    private List<String> dprImages;

    @Ignore
    private List<DPRBOQListEntity> contractorDPRBOQsEntities;
    @Ignore
    private List<DPRBOQListEntity> dprBOQsEntities;
    @Ignore
    private List<ImageEntity> dprImagesEntities;

    @Ignore
    private List<DPRImageEntity> imageEntities;

    @ColumnInfo
    private String employeeId;
    @ColumnInfo
    private boolean isFromEngineer;
    @ColumnInfo
    private String dprReferenceNumber;
    @ColumnInfo
    private String dprImagesAsString;
    @ColumnInfo
    private String engineerSignature;
    @ColumnInfo
    private String physicalStatus;
    @ColumnInfo
    private String delayReasons;
    @ColumnInfo
    private String delayReasonsName;
    @ColumnInfo
    private String delayReasonsId;
    @ColumnInfo
    private String dprStatus;
    @ColumnInfo
    private String status;
    @ColumnInfo
    private String comments;
    @ColumnInfo
    private String nextApproverEmployeeId;
    @ColumnInfo
    private String nextApproverEmployeeName;
    @ColumnInfo
    private String nextApproverDesignation;
    @ColumnInfo
    private String createdByEmployeeName;
    @ColumnInfo
    private String createdByEmployeeDesignation;
    @ColumnInfo
    private String contractorName;
    @ColumnInfo
    private String contractorSignatureResult;
    @ColumnInfo
    private String sender;
    @ColumnInfo
    private String workName;
    @ColumnInfo
    private double estimatedAmount;

    public long getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public Long getWinCodeNumber() {
        return winCodeNumber;
    }

    public void setWinCodeNumber(Long winCodeNumber) {
        this.winCodeNumber = winCodeNumber;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContractorSignatureResult() {
        return contractorSignatureResult;
    }

    public void setContractorSignatureResult(String contractorSignatureResult) {
        this.contractorSignatureResult = contractorSignatureResult;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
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

    public String getNextApproverEmployeeName() {
        return nextApproverEmployeeName;
    }

    public void setNextApproverEmployeeName(String nextApproverEmployeeName) {
        this.nextApproverEmployeeName = nextApproverEmployeeName;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getDprStatus() {
        return status;
    }

    public void setDprStatus(String dprStatus) {
        this.status = dprStatus;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getCurrentStatus() {
        return dprStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.dprStatus = currentStatus;
    }

    public String getDelayReasonsName() {
        return delayReasonsName;
    }

    public void setDelayReasonsName(String delayReasonsName) {
        this.delayReasonsName = delayReasonsName;
    }

    public String getDelayReasonsId() {
        return delayReasonsId;
    }

    public void setDelayReasonsId(String delayReasonsId) {
        this.delayReasonsId = delayReasonsId;
    }

    public String getPhysicalStatus() {
        return physicalStatus;
    }

    public void setPhysicalStatus(String physicalStatus) {
        this.physicalStatus = physicalStatus;
    }

    public String getDelayReasons() {
        return delayReasons;
    }

    public void setDelayReasons(String delayReasons) {
        this.delayReasons = delayReasons;
    }

    public List<ImageEntity> getDprImagesEntities() {
        return dprImagesEntities;
    }

    public void setDprImagesEntities(List<ImageEntity> dprImagesEntities) {
        this.dprImagesEntities = dprImagesEntities;
    }

    public List<DPRBOQListEntity> getDprBOQsEntities() {
        return dprBOQsEntities;
    }

    public void setDprBOQsEntities(List<DPRBOQListEntity> dprBOQsEntities) {
        this.dprBOQsEntities = dprBOQsEntities;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public boolean isFromEngineer() {
        return isFromEngineer;
    }

    public void setFromEngineer(boolean fromEngineer) {
        isFromEngineer = fromEngineer;
    }

    public String getDprReferenceNumber() {
        return dprReferenceNumber;
    }

    public void setDprReferenceNumber(String dprReferenceNumber) {
        this.dprReferenceNumber = dprReferenceNumber;
    }

    public String getDprImagesAsString() {
        return dprImagesAsString;
    }

    public void setDprImagesAsString(String dprImagesAsString) {
        this.dprImagesAsString = dprImagesAsString;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getGpsAddress() {
        return gpsAddress;
    }

    public void setGpsAddress(String gpsAddress) {
        this.gpsAddress = gpsAddress;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

    public List<DPRBOQListEntity> getContractorDPRBOQsEntities() {
        return contractorDPRBOQsEntities;
    }

    public void setContractorDPRBOQsEntities(List<DPRBOQListEntity> contractorDPRBOQsEntities) {
        this.contractorDPRBOQsEntities = contractorDPRBOQsEntities;
    }

    public List<String> getDprImages() {
        return dprImages;
    }

    public void setDprImages(List<String> dprImages) {
        this.dprImages = dprImages;
    }

    public String getEngineerEmployeeName() {
        return engineerEmployeeName;
    }

    public void setEngineerEmployeeName(String engineerEmployeeName) {
        this.engineerEmployeeName = engineerEmployeeName;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public List<DPRImageEntity> getImageEntities() {
        return imageEntities;
    }

    public void setImageEntities(List<DPRImageEntity> imageEntities) {
        this.imageEntities = imageEntities;
    }

    @Override
    public String toString() {
        return "DPRFormEntity{" +
                "createdAt=" + createdAt +
                ", workOrderId='" + workOrderId + '\'' +
                ", winCode='" + winCode + '\'' +
                ", gpsAddress='" + gpsAddress + '\'' +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", engineerEmployeeName='" + engineerEmployeeName + '\'' +
                ", signature='" + signature + '\'' +
                ", contractorCode='" + contractorCode + '\'' +
                ", dprImages=" + dprImages +
                ", contractorDPRBOQsEntities=" + contractorDPRBOQsEntities +
                ", dprBOQsEntities=" + dprBOQsEntities +
                ", dprImagesEntities=" + dprImagesEntities +
                ", employeeId='" + employeeId + '\'' +
                ", isFromEngineer=" + isFromEngineer +
                ", dprReferenceNumber='" + dprReferenceNumber + '\'' +
                ", dprImagesAsString='" + dprImagesAsString + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                '}';
    }
}
