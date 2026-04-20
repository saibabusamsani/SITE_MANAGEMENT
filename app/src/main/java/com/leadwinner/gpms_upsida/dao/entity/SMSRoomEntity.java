package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sms")
public class SMSRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "workOrderId")
    private String workOrderId;

    @ColumnInfo(name = "winCode")
    private String winCode;

    @ColumnInfo(name = "message")
    private String message;

    @ColumnInfo(name = "createdAt")
    private long createdAt;

    @ColumnInfo(name = "messageReferenceNumber")
    private String messageReferenceNumber;

    @ColumnInfo(name = "deliveryStatus")
    private int deliveryStatus = 0;  // Default value of 0

    @ColumnInfo(name = "deliveredAt")
    private Long deliveredAt;

    @ColumnInfo(name = "syncStatus")
    private int syncStatus = 0;  // Default value of 0

    @ColumnInfo(name = "employeeId")
    private String employeeId;

    // Getters and Setters

    public long getId() {
        return _id;
    }

    public void setId(long _id) {
        this._id = _id;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getMessageReferenceNumber() {
        return messageReferenceNumber;
    }

    public void setMessageReferenceNumber(String messageReferenceNumber) {
        this.messageReferenceNumber = messageReferenceNumber;
    }

    public int getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(int deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public Long getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(Long deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}
