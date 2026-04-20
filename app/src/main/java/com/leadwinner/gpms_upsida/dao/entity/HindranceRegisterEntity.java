package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class HindranceRegisterEntity {

    private String hindrenceReferenceNumber;

    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String natureOfHindrance;

    private long dateOfOccurence;

    private long dateOfClearance;

    private int overlappingPeriod;

    private int readStatus;
    // For Extension
    private int numberOfDaysContractorApplied;

    private int numberOfDaysEngineersRecommended;

    private String remarks;

    private String contractorSignature;

    private String engineerSignature;

    private String employeeName;

    private String contractorName;

    private String designationName;
    private String workName;
    private List<String> images;
    private String gpsLocation;
    private String gpsAddress;

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getHindrenceReferenceNumber() {
        return hindrenceReferenceNumber;
    }

    public void setHindrenceReferenceNumber(String hindrenceReferenceNumber) {
        this.hindrenceReferenceNumber = hindrenceReferenceNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getNatureOfHindrance() {
        return natureOfHindrance;
    }

    public void setNatureOfHindrance(String natureOfHindrance) {
        this.natureOfHindrance = natureOfHindrance;
    }

    public long getDateOfOccurence() {
        return dateOfOccurence;
    }

    public void setDateOfOccurence(long dateOfOccurence) {
        this.dateOfOccurence = dateOfOccurence;
    }

    public long getDateOfClearance() {
        return dateOfClearance;
    }

    public void setDateOfClearance(long dateOfClearance) {
        this.dateOfClearance = dateOfClearance;
    }

    public int getOverlappingPeriod() {
        return overlappingPeriod;
    }

    public void setOverlappingPeriod(int overlappingPeriod) {
        this.overlappingPeriod = overlappingPeriod;
    }

    public int getNumberOfDaysContractorApplied() {
        return numberOfDaysContractorApplied;
    }

    public void setNumberOfDaysContractorApplied(int numberOfDaysContractorApplied) {
        this.numberOfDaysContractorApplied = numberOfDaysContractorApplied;
    }

    public int getNumberOfDaysEngineersRecommended() {
        return numberOfDaysEngineersRecommended;
    }

    public void setNumberOfDaysEngineersRecommended(int numberOfDaysEngineersRecommended) {
        this.numberOfDaysEngineersRecommended = numberOfDaysEngineersRecommended;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getContractorName() {
        return contractorName;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public String getDesignationName() {
        return designationName;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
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

    public void setGpsAddress(String gpsAddress) {
        this.gpsAddress = gpsAddress;
    }

    @Override
    public String toString() {
        return "HindranceRegisterEntity{" +
                "hindrenceReferenceNumber='" + hindrenceReferenceNumber + '\'' +
                ", winCode='" + winCode + '\'' +
                ", natureOfHindrance='" + natureOfHindrance + '\'' +
                ", dateOfOccurence=" + dateOfOccurence +
                ", dateOfClearance=" + dateOfClearance +
                ", overlappingPeriod=" + overlappingPeriod +
                ", readStatus=" + readStatus +
                ", numberOfDaysContractorApplied=" + numberOfDaysContractorApplied +
                ", numberOfDaysEngineersRecommended=" + numberOfDaysEngineersRecommended +
                ", remarks='" + remarks + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", images=" + images +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", gpsAddress='" + gpsAddress + '\'' +
                '}';
    }
}
