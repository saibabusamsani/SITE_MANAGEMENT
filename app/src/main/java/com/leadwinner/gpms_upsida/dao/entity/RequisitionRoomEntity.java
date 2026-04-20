package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "requisition")
public class RequisitionRoomEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;

    @ColumnInfo(name = "ulbCode")
    private String ulbCode;

    @ColumnInfo(name = "requisitionDate")
    private long requisitionDate;

    @ColumnInfo(name = "memoNumber")
    private String memoNumber;

    @ColumnInfo(name = "clientName")
    private String clientName;

    @ColumnInfo(name = "ulbName")
    private String ulbName;

    @ColumnInfo(name = "winCode")
    private String winCode;

    @ColumnInfo(name = "workName")
    private String workName;

    @ColumnInfo(name = "isInceptionCreated")
    private int isInceptionCreated;

    @ColumnInfo(name = "mainCategory")
    private String mainCategory;

    @ColumnInfo(name = "scheme")
    private String scheme;

    @ColumnInfo(name = "schemeCode")
    private String schemeCode;

    @ColumnInfo(name = "fileNumber")
    private String fileNumber;

    @ColumnInfo(name = "requisitionDescription")
    private String requisitionDescription;

    @ColumnInfo(name = "typeOfWorks")
    private String typeOfWorks;

    @ColumnInfo(name = "department")
    private String department;

    @ColumnInfo(name = "recommendedBy")
    private String recommendedBy;

    @ColumnInfo(name = "natureOfWork")
    private String natureOfWork;

    @ColumnInfo(name = "ward")
    private String ward;

    @ColumnInfo(name = "areas")
    private String areas;

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public long getRequisitionDate() {
        return requisitionDate;
    }

    public void setRequisitionDate(long requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public String getMemoNumber() {
        return memoNumber;
    }

    public void setMemoNumber(String memoNumber) {
        this.memoNumber = memoNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public int getIsInceptionCreated() {
        return isInceptionCreated;
    }

    public void setIsInceptionCreated(int isInceptionCreated) {
        this.isInceptionCreated = isInceptionCreated;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getSchemeCode() {
        return schemeCode;
    }

    public void setSchemeCode(String schemeCode) {
        this.schemeCode = schemeCode;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getRequisitionDescription() {
        return requisitionDescription;
    }

    public void setRequisitionDescription(String requisitionDescription) {
        this.requisitionDescription = requisitionDescription;
    }

    public String getTypeOfWorks() {
        return typeOfWorks;
    }

    public void setTypeOfWorks(String typeOfWorks) {
        this.typeOfWorks = typeOfWorks;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRecommendedBy() {
        return recommendedBy;
    }

    public void setRecommendedBy(String recommendedBy) {
        this.recommendedBy = recommendedBy;
    }

    public String getNatureOfWork() {
        return natureOfWork;
    }

    public void setNatureOfWork(String natureOfWork) {
        this.natureOfWork = natureOfWork;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getAreas() {
        return areas;
    }

    public void setAreas(String areas) {
        this.areas = areas;
    }
}
