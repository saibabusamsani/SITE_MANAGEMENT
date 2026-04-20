package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 15/06/2017.
 */
public class SocialAuditEntity implements Serializable {
    private String id;

    private long createdAt;

    private String gpsLocation;

    private String referenceNumber;

    private String winCode;

    private String residentName;

    private String residentMobileNumber;

    private String residentEmail;

    private List<String> imagesFileNames;

    private String videoFileName;

    private String feedback;

    private String engineerSignature;

    private String residentSignature;

    private EmployeNamesListEntity employeeEntity;

    private String engineerName;

    private String engineerDesignation;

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

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getResidentName() {
        return residentName;
    }

    public void setResidentName(String residentName) {
        this.residentName = residentName;
    }

    public String getResidentMobileNumber() {
        return residentMobileNumber;
    }

    public void setResidentMobileNumber(String residentMobileNumber) {
        this.residentMobileNumber = residentMobileNumber;
    }

    public String getResidentEmail() {
        return residentEmail;
    }

    public void setResidentEmail(String residentEmail) {
        this.residentEmail = residentEmail;
    }

    public List<String> getImagesFileNames() {
        return imagesFileNames;
    }

    public void setImagesFileNames(List<String> imagesFileNames) {
        this.imagesFileNames = imagesFileNames;
    }

    public String getVideoFileName() {
        return videoFileName;
    }

    public void setVideoFileName(String videoFileName) {
        this.videoFileName = videoFileName;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getResidentSignature() {
        return residentSignature;
    }

    public void setResidentSignature(String residentSignature) {
        this.residentSignature = residentSignature;
    }

    public EmployeNamesListEntity getEmployeeEntity() {
        return employeeEntity;
    }

    public void setEmployeeEntity(EmployeNamesListEntity employeeEntity) {
        this.employeeEntity = employeeEntity;
    }

    public String getEngineerDesignation() {
        return engineerDesignation;
    }

    public void setEngineerDesignation(String engineerDesignation) {
        this.engineerDesignation = engineerDesignation;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public void setEngineerName(String engineerName) {
        this.engineerName = engineerName;
    }

    @Override
    public String toString() {
        return "SocialAuditEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", winCode='" + winCode + '\'' +
                ", residentName='" + residentName + '\'' +
                ", residentMobileNumber='" + residentMobileNumber + '\'' +
                ", residentEmail='" + residentEmail + '\'' +
                ", imagesFileNames=" + imagesFileNames +
                ", videoFileName='" + videoFileName + '\'' +
                ", feedback='" + feedback + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", residentSignature='" + residentSignature + '\'' +
                ", employeeEntity=" + employeeEntity +
                ", engineerName='" + engineerName + '\'' +
                ", engineerDesignation='" + engineerDesignation + '\'' +
                '}';
    }
}
