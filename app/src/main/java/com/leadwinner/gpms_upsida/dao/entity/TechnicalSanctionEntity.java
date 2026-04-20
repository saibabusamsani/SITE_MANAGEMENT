package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/24/2017.
 */
public class TechnicalSanctionEntity {

    private String detailedEstimateId;

    private String winCode;

    private String nextApproverEmployeeId;

    private String comments;

    private String currentStatus;

    private String signature;

    private String technicalSanctionNumber;

    private String technicalSanctionAmount;

    private long technicalSanctionDate;

    private boolean isTechnicalSanctioned;

    private String ulbId;

    private String specialType;

    private String ulbGradeId;

    private String technicalSanctionBy;

    private String nextApproverToGenerateProcurement;

    public String getDetailedEstimateId() {
        return detailedEstimateId;
    }

    public void setDetailedEstimateId(String detailedEstimateId) {
        this.detailedEstimateId = detailedEstimateId;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getNextApproverId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverEmployeeId = nextApproverId;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public void setTechnicalSanctionNumber(String technicalSanctionNumber) {
        this.technicalSanctionNumber = technicalSanctionNumber;
    }

    public String getTechnicalSanctionAmount() {
        return technicalSanctionAmount;
    }

    public void setTechnicalSanctionAmount(String technicalSanctionAmount) {
        this.technicalSanctionAmount = technicalSanctionAmount;
    }

    public long getTechnicalSanctionDate() {
        return technicalSanctionDate;
    }

    public void setTechnicalSanctionDate(long technicalSanctionDate) {
        this.technicalSanctionDate = technicalSanctionDate;
    }

    public boolean isTechnicalSanctioned() {
        return isTechnicalSanctioned;
    }

    public void setTechnicalSanctioned(boolean technicalSanctioned) {
        isTechnicalSanctioned = technicalSanctioned;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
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

    public String getTechnicalSanctionBy() {
        return technicalSanctionBy;
    }

    public void setTechnicalSanctionBy(String technicalSanctionBy) {
        this.technicalSanctionBy = technicalSanctionBy;
    }

    public String getNextApproverToGenerateProcurement() {
        return nextApproverToGenerateProcurement;
    }

    public void setNextApproverToGenerateProcurement(String nextApproverToGenerateProcurement) {
        this.nextApproverToGenerateProcurement = nextApproverToGenerateProcurement;
    }

    @Override
    public String toString() {
        return "TechnicalSanctionEntity{" +
                "detailedEstimateId='" + detailedEstimateId + '\'' +
                ", winCode='" + winCode + '\'' +
                ", nextApproverEmployeeId='" + nextApproverEmployeeId + '\'' +
                ", comments='" + comments + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", signature='" + signature + '\'' +
                ", technicalSanctionNumber='" + technicalSanctionNumber + '\'' +
                ", technicalSanctionAmount='" + technicalSanctionAmount + '\'' +
                ", technicalSanctionDate=" + technicalSanctionDate +
                ", isTechnicalSanctioned=" + isTechnicalSanctioned +
                ", ulbId='" + ulbId + '\'' +
                ", specialType='" + specialType + '\'' +
                ", ulbGradeId='" + ulbGradeId + '\'' +
                ", technicalSanctionBy='" + technicalSanctionBy + '\'' +
                ", nextApproverToGenerateProcurement='" + nextApproverToGenerateProcurement + '\'' +
                '}';
    }
}
