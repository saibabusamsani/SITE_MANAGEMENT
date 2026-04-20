package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "unapprovedBOQ")
public class UnapprovedRoomBOQ {

    @PrimaryKey(autoGenerate = true)
    private int _id;

    @ColumnInfo(name = "boqId")
    private String boqId;

    @ColumnInfo(name = "employeeId")
    private String employeeId;

    @ColumnInfo(name = "serialNo")
    private int serialNo;

    @ColumnInfo(name = "createdBy")
    private String createdBy;

    @ColumnInfo(name = "workOrderId")
    private String workOrderId;

    @ColumnInfo(name = "boqItemNumber")
    private String boqItemNumber;

    @ColumnInfo(name = "aliasName")
    private String aliasName;

    @ColumnInfo(name = "itemDescription")
    private String itemDescription;

    @ColumnInfo(name = "uomId")
    private int uomId;

    @ColumnInfo(name = "uomName")
    private String uomName;

    @ColumnInfo(name = "approvedQuantity")
    private float approvedQuantity;

    @ColumnInfo(name = "approvedRate")
    private double approvedRate;

    @ColumnInfo(name = "units")
    private int units = 1;  // Default value

    @ColumnInfo(name = "nextApproverId")
    private String nextApproverId;

    @ColumnInfo(name = "approvedAmount")
    private double approvedAmount;

    @ColumnInfo(name = "createdAt")
    private long createdAt;  // Assuming it's a timestamp (long)

    @ColumnInfo(name = "gpsLocation")
    private String gpsLocation;

    @ColumnInfo(name = "referenceNumber")
    private String referenceNumber;

    @ColumnInfo(name = "syncStatus")
    private int syncStatus;

    @ColumnInfo(name = "milestoneId")
    private String milestoneId;

    @ColumnInfo(name = "milestoneNumber")
    private String milestoneNumber;

    @ColumnInfo(name = "comments")
    private String comments;

    // Getters and Setters
    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getBoqId() {
        return boqId;
    }

    public void setBoqId(String boqId) {
        this.boqId = boqId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public String getAliasName() {
        return aliasName;
    }

    public void setAliasName(String aliasName) {
        this.aliasName = aliasName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public int getUomId() {
        return uomId;
    }

    public void setUomId(int uomId) {
        this.uomId = uomId;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(float approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public void setApprovedRate(double approvedRate) {
        this.approvedRate = approvedRate;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public String getNextApproverId() {
        return nextApproverId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverId = nextApproverId;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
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

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}

