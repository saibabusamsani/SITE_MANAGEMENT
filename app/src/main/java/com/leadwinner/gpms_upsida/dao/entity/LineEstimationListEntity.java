package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 15/07/2016.
 */
public class LineEstimationListEntity implements Serializable {

    private String id;

    public long getWorkModifiedAt() {
        return workModifiedAt;
    }

    public void setWorkModifiedAt(long workModifiedAt) {
        this.workModifiedAt = workModifiedAt;
    }

    private long workModifiedAt;

    private String ulbMagnitude;

    private String ulbCode;

    private String districtName;

    private String ulbName;

    private String mainCategory;

    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String locality;

    private int readStatus;

    private String ward;

    private String wardCode;

    private String workName;

    private double drawingCreatedAt;

    private long estimationCreatedAt;

    private String employeeName;
    private String designation;
    private boolean isEstimationApproved;

    private String nextApproverDesignation;
    private String currentApproverDesignation;
    private String currentStatus;
    private String currentApproverEmployeeName;
    private String currentApproverEmployeeId;

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public String getNextApproverEmployee() {
        return nextApproverEmployee;
    }

    public void setNextApproverEmployee(String nextApproverEmployee) {
        this.nextApproverEmployee = nextApproverEmployee;
    }

    private String nextApproverEmployee;

    public long getEstimationCreatedAt() {
        return estimationCreatedAt;
    }

    public void setEstimationCreatedAt(long estimationCreatedAt) {
        this.estimationCreatedAt = estimationCreatedAt;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignationName() {
        return designation;
    }

    public void setDesignationName(String designationName) {
        this.designation = designationName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUlbMagnitude() {
        return ulbMagnitude;
    }

    public void setUlbMagnitude(String ulbMagnitude) {
        this.ulbMagnitude = ulbMagnitude;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getWardCode() {
        return wardCode;
    }

    public void setWardCode(String wardCode) {
        this.wardCode = wardCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public double getDrawingCreatedAt() {
        return drawingCreatedAt;
    }

    public void setDrawingCreatedAt(double drawingCreatedAt) {
        this.drawingCreatedAt = drawingCreatedAt;
    }

    public boolean isEstimationApproved() {
        return isEstimationApproved;
    }

    public void setEstimationApproved(boolean estimationApproved) {
        isEstimationApproved = estimationApproved;
    }

    @Override
    public String toString() {
        return "LineEstimationListEntity{" +
                "id='" + id + '\'' +
                ", ulbMagnitude='" + ulbMagnitude + '\'' +
                ", ulbCode='" + ulbCode + '\'' +
                ", districtName='" + districtName + '\'' +
                ", ulbName='" + ulbName + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", winCode='" + winCode + '\'' +
                ", locality='" + locality + '\'' +
                ", readStatus=" + readStatus +
                ", ward='" + ward + '\'' +
                ", wardCode='" + wardCode + '\'' +
                ", workName='" + workName + '\'' +
                ", drawingCreatedAt=" + drawingCreatedAt +
                '}';
    }
}
