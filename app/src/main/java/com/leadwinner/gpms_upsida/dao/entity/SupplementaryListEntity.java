package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class SupplementaryListEntity implements Serializable
{
    private String nextApproverEmployeeName;
    private String currentApproverDesignationName;
    private String currentStatus;
    private String createdBy;
    private String currentApproverEmployeeName;
    private String winCode;
    private String nextApproverEmployeeDesignationName;
    private String workName;
    private String substitutionReferenceNumber;
    private long modifiedAt;

    public String getNextApproverEmployeeName() {
        return nextApproverEmployeeName;
    }

    public void setNextApproverEmployeeName(String nextApproverEmployeeName) {
        this.nextApproverEmployeeName = nextApproverEmployeeName;
    }

    public String getCurrentApproverDesignationName() {
        return currentApproverDesignationName;
    }

    public void setCurrentApproverDesignationName(String currentApproverDesignationName) {
        this.currentApproverDesignationName = currentApproverDesignationName;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getNextApproverEmployeeDesignationName() {
        return nextApproverEmployeeDesignationName;
    }

    public void setNextApproverEmployeeDesignationName(String nextApproverEmployeeDesignationName) {
        this.nextApproverEmployeeDesignationName = nextApproverEmployeeDesignationName;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getSubstitutionReferenceNumber() {
        return substitutionReferenceNumber;
    }

    public void setSubstitutionReferenceNumber(String substitutionReferenceNumber) {
        this.substitutionReferenceNumber = substitutionReferenceNumber;
    }

    public Long getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(Long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }
}
