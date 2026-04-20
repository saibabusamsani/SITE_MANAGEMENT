package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "ipwaList")
public class IPWAListRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long id;

    private String workName;
    private String mainCategory;
    private String createdAt;
    private String description;
    private String referenceNumber;
    private String employeeId;
    private String winCode;
    private String inPrincipleWorkApprovalName;
    private String inPrincipleWorkApprovalNumber;
    private long inPrincipleWorkApprovalDate;

    private int isInPrincipleWorkApproved; // 0 by default (will be 0 unless set otherwise)
    private String inPrincipleWorkApprovalComment;
    private String nextApproverEmployeeId;
    private String currentStatus;
    private String currentApproverDesignation;
    private String currentApproverEmployeeName;

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getInPrincipleWorkApprovalName() {
        return inPrincipleWorkApprovalName;
    }

    public void setInPrincipleWorkApprovalName(String inPrincipleWorkApprovalName) {
        this.inPrincipleWorkApprovalName = inPrincipleWorkApprovalName;
    }

    public String getInPrincipleWorkApprovalNumber() {
        return inPrincipleWorkApprovalNumber;
    }

    public void setInPrincipleWorkApprovalNumber(String inPrincipleWorkApprovalNumber) {
        this.inPrincipleWorkApprovalNumber = inPrincipleWorkApprovalNumber;
    }

    public long getInPrincipleWorkApprovalDate() {
        return inPrincipleWorkApprovalDate;
    }

    public void setInPrincipleWorkApprovalDate(long inPrincipleWorkApprovalDate) {
        this.inPrincipleWorkApprovalDate = inPrincipleWorkApprovalDate;
    }

    public int getIsInPrincipleWorkApproved() {
        return isInPrincipleWorkApproved;
    }

    public void setIsInPrincipleWorkApproved(int isInPrincipleWorkApproved) {
        this.isInPrincipleWorkApproved = isInPrincipleWorkApproved;
    }

    public String getInPrincipleWorkApprovalComment() {
        return inPrincipleWorkApprovalComment;
    }

    public void setInPrincipleWorkApprovalComment(String inPrincipleWorkApprovalComment) {
        this.inPrincipleWorkApprovalComment = inPrincipleWorkApprovalComment;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }
}

