package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/24/2017.
 */
public class AdminSanctionToBeCheckedEntity {

    private String detailedEstimateId;

    private String nextApproverEmployeeId;

    private String comments;

    private String currentStatus;

    private String signature;

    private String ulbId;

    private String specialType;

    private String ulbGradeId;

    private String winCode;
    private String modeOfAllotment;
    private int modeOfAllotmentId;
    private int modeOfAllotmentType;

    public String getDetailedEstimateId() {
        return detailedEstimateId;
    }

    public void setDetailedEstimateId(String detailedEstimateId) {
        this.detailedEstimateId = detailedEstimateId;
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

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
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

    @Override
    public String toString() {
        return "AdminSanctionToBeCheckedEntity{" +
                "detailedEstimateId='" + detailedEstimateId + '\'' +
                ", nextApproverEmployeeId='" + nextApproverEmployeeId + '\'' +
                ", comments='" + comments + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", signature='" + signature + '\'' +
                ", ulbId='" + ulbId + '\'' +
                ", specialType='" + specialType + '\'' +
                ", ulbGradeId='" + ulbGradeId + '\'' +
                ", winCode='" + winCode + '\'' +
                ", modeOfAllotment='" + modeOfAllotment + '\'' +
                '}';
    }
}
