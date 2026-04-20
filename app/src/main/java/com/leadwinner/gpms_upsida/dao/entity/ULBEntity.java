package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
@Entity(tableName = "ulbEmpDesignation")
public class ULBEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;

    private String ulbId;  //remove

    private int specialType;

    private String employeeDesignationId;

    private String empUlbDesignationId;

    private String employeeId;

    private int designationId;

    private int hasAERole;

    private String designationName;

    private String designationAcronym;

    private String ulbCode;

    private String ulbName;

    private int ulbGradeId;

    private String ulbMagnitude;

    private String ulbGradeName;

    private String districtName;

    private int noOfWorksInProgress;

    private int totalWorks;

    private boolean activeStatus;

    private long fromDate;

    private long toDate;

    private String latitude;

    private String longitude;

    private double percentage;

    private int numberOfWards;

    private int numberOfWorks;

    private String boundaryLatLng;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getEmpUlbDesignationId() {
        return empUlbDesignationId;
    }

    public void setEmpUlbDesignationId(String empUlbDesignationId) {
        this.empUlbDesignationId = empUlbDesignationId;
    }

    public int getHasAERole() {
        return hasAERole;
    }

    public void setHasAERole(int hasAERole) {
        this.hasAERole = hasAERole;
    }

    public void setNumberOfWorks(int numberOfWorks) {
        this.numberOfWorks = numberOfWorks;
    }

    public void setNumberOfWards(int numberOfWards) {
        this.numberOfWards = numberOfWards;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumberOfWards() {
        return numberOfWards;
    }

    public int getNumberOfWorks() {
        return numberOfWorks;
    }

    public int getId() {
        return id;
    }

    public void setId(String id) {
        this.id = Integer.parseInt(id);
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public int getNoOfWorksInProgress() {
        return noOfWorksInProgress;
    }

    public void setNoOfWorksInProgress(int noOfWorksInProgress) {
        this.noOfWorksInProgress = noOfWorksInProgress;
    }

    public int getTotalWorks() {
        return totalWorks;
    }

    public void setTotalWorks(int totalWorks) {
        this.totalWorks = totalWorks;
    }

    public int getUlbGradeId() {
        return ulbGradeId;
    }

    public void setUlbGradeId(int ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

    public int getSpecialType() {
        return specialType;
    }

    public void setSpecialType(int specialType) {
        this.specialType = specialType;
    }

    public String getUlbMagnitude() {
        return ulbMagnitude;
    }

    public void setUlbMagnitude(String ulbMagnitude) {
        this.ulbMagnitude = ulbMagnitude;
    }

    public String getDesignationName() {
        return designationName;
    }

    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }

    public String getDesignationAcronym() {
        return designationAcronym;
    }

    public void setDesignationAcronym(String designationAcronym) {
        this.designationAcronym = designationAcronym;
    }

    public boolean isActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(boolean activeStatus) {
        this.activeStatus = activeStatus;
    }

    public long getFromDate() {
        return fromDate;
    }

    public void setFromDate(long fromDate) {
        this.fromDate = fromDate;
    }

    public long getToDate() {
        return toDate;
    }

    public void setToDate(long toDate) {
        this.toDate = toDate;
    }


    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public int getDesignationId() {
        return designationId;
    }

    public void setDesignationId(int designationId) {
        this.designationId = designationId;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getUlbGradeName() {
        return ulbGradeName;
    }

    public void setUlbGradeName(String ulbGradeName) {
        this.ulbGradeName = ulbGradeName;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public String getBoundaryLatLng() {
        return boundaryLatLng;
    }

    public void setBoundaryLatLng(String boundaryLatLng) {
        this.boundaryLatLng = boundaryLatLng;
    }

    @Override
    public String toString() {
        return "ULBEntity{" +
                "id='" + id + '\'' +
                ", ulbId='" + ulbId + '\'' +
                ", specialType=" + specialType +
                ", employeeDesignationId='" + employeeDesignationId + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", designationId=" + designationId +
                ", designationName='" + designationName + '\'' +
                ", designationAcronym='" + designationAcronym + '\'' +
                ", ulbCode='" + ulbCode + '\'' +
                ", ulbName='" + ulbName + '\'' +
                ", ulbGradeId=" + ulbGradeId +
                ", ulbMagnitude='" + ulbMagnitude + '\'' +
                ", ulbGradeName='" + ulbGradeName + '\'' +
                ", districtName='" + districtName + '\'' +
                ", noOfWorksInProgress=" + noOfWorksInProgress +
                ", totalWorks=" + totalWorks +
                ", activeStatus=" + activeStatus +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", latitude='" + latitude + '\'' +
                ", longitude='" + longitude + '\'' +
                ", percentage=" + percentage +
                ", numberOfWards=" + numberOfWards +
                ", numberOfWorks=" + numberOfWorks +
                '}';
    }
}
