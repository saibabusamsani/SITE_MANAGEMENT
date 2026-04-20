package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Administrator on 9/25/2017.
 */

public class AuthorityDetailsEntity {

    private String winCode;

    private String preambleNumber;

    private String preambleDepartment;

    private String preambleGist;

    private String preambleStatus;

    private String meetingType;

    private long meetingDate;

    private String preambleDocument;

//	private Long meetingTime;

    private String meetingNumber;

    private String meetingPlace;


    private boolean isPreambleRecord;

    private String resolutionGist;

    private double resolutionAmount;

    private String resolutionComments;

    private String resolutionStatus;

    private String resolutionDocument;

    private String resolutionDepartment;

    private String meetingMinutesDocument;

    private Integer authorityStatus;

    private String nextApproverEmployeeId;

    private String resolutionSignature;

    private String ulbId;

    private String specialType;

    private String ulbGradeId;

    private String authorityName;

    private String modeOfAllotment;

    public String getResolutionSignature() {
        return resolutionSignature;
    }

    public void setResolutionSignature(String resolutionSignature) {
        this.resolutionSignature = resolutionSignature;
    }

    public void setDetailedEstimateId(String detailedEstimateId) {
        this.winCode = detailedEstimateId;
    }

    public String getPreambleNumber() {
        return preambleNumber;
    }

    public void setPreambleNumber(String preambleNumber) {
        this.preambleNumber = preambleNumber;
    }

    public String getPreambleDepartment() {
        return preambleDepartment;
    }

    public void setPreambleDepartment(String preambleDepartment) {
        this.preambleDepartment = preambleDepartment;
    }

    public String getPreambleGist() {
        return preambleGist;
    }

    public void setPreambleGist(String preambleGist) {
        this.preambleGist = preambleGist;
    }

    public String getPreambleStatus() {
        return preambleStatus;
    }

    public void setPreambleStatus(String preambleStatus) {
        this.preambleStatus = preambleStatus;
    }

    public String getMeetingType() {
        return meetingType;
    }

    public void setMeetingType(String meetingType) {
        this.meetingType = meetingType;
    }

    public long getMeetingDate() {
        return meetingDate;
    }

    public void setMeetingDate(long meetingDate) {
        this.meetingDate = meetingDate;
    }

    public String getPreambleDocument() {
        return preambleDocument;
    }

    public void setPreambleDocument(String preambleDocument) {
        this.preambleDocument = preambleDocument;
    }

    public String getMeetingNumber() {
        return meetingNumber;
    }

    public void setMeetingNumber(String meetingNumber) {
        this.meetingNumber = meetingNumber;
    }

    public String getMeetingPlace() {
        return meetingPlace;
    }

    public void setMeetingPlace(String meetingPlace) {
        this.meetingPlace = meetingPlace;
    }

    public String getResolutionGist() {
        return resolutionGist;
    }

    public void setResolutionGist(String resolutionGist) {
        this.resolutionGist = resolutionGist;
    }

    public double getResolutionAmount() {
        return resolutionAmount;
    }

    public void setResolutionAmount(double resolutionAmount) {
        this.resolutionAmount = resolutionAmount;
    }

    public String getResolutionComments() {
        return resolutionComments;
    }

    public void setResolutionComments(String resolutionComments) {
        this.resolutionComments = resolutionComments;
    }

    public String getResolutionStatus() {
        return resolutionStatus;
    }

    public void setResolutionStatus(String resolutionStatus) {
        this.resolutionStatus = resolutionStatus;
    }

    public String getResolutionDocument() {
        return resolutionDocument;
    }

    public void setResolutionDocument(String resolutionDocument) {
        this.resolutionDocument = resolutionDocument;
    }

    public String getResolutionDepartment() {
        return resolutionDepartment;
    }

    public void setResolutionDepartment(String resolutionDepartment) {
        this.resolutionDepartment = resolutionDepartment;
    }

    public String getMeetingMinutesDocument() {
        return meetingMinutesDocument;
    }

    public void setMeetingMinutesDocument(String meetingMinutesDocument) {
        this.meetingMinutesDocument = meetingMinutesDocument;
    }

    public Integer getAuthorityStatus() {
        return authorityStatus;
    }

    public void setAuthorityStatus(Integer authorityStatus) {
        this.authorityStatus = authorityStatus;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverEmployeeId = nextApproverId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public void setSpecialType(String specialType) {
        this.specialType = specialType;
    }

    public void setUlbGradeId(String ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public void setAuthorityName(String authorityName) {
        this.authorityName = authorityName;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    @Override
    public String toString() {
        return "AuthorityDetailsEntity{" +
                "winCode='" + winCode + '\'' +
                ", preambleNumber='" + preambleNumber + '\'' +
                ", preambleDepartment='" + preambleDepartment + '\'' +
                ", preambleGist='" + preambleGist + '\'' +
                ", preambleStatus='" + preambleStatus + '\'' +
                ", meetingType='" + meetingType + '\'' +
                ", meetingDate=" + meetingDate +
                ", preambleDocument='" + preambleDocument + '\'' +
                ", meetingNumber='" + meetingNumber + '\'' +
                ", meetingPlace='" + meetingPlace + '\'' +
                ", isPreambleRecord=" + isPreambleRecord +
                ", resolutionGist='" + resolutionGist + '\'' +
                ", resolutionAmount=" + resolutionAmount +
                ", resolutionComments='" + resolutionComments + '\'' +
                ", resolutionStatus='" + resolutionStatus + '\'' +
                ", resolutionDocument='" + resolutionDocument + '\'' +
                ", resolutionDepartment='" + resolutionDepartment + '\'' +
                ", meetingMinutesDocument='" + meetingMinutesDocument + '\'' +
                ", authorityStatus=" + authorityStatus +
                ", nextApproverEmployeeId='" + nextApproverEmployeeId + '\'' +
                ", resolutionSignature='" + resolutionSignature + '\'' +
                ", ulbId='" + ulbId + '\'' +
                ", specialType='" + specialType + '\'' +
                ", ulbGradeId='" + ulbGradeId + '\'' +
                ", authorityName='" + authorityName + '\'' +
                '}';
    }
}
