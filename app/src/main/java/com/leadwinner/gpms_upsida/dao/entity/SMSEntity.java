package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 25/08/2016.
 */
public class SMSEntity implements Serializable {

    private String id;

    private String winCode, empConId, employeeName;

    private String message, messageReferenceNumber, createdBy;

    private long createdDate;
    private long deliveredAt;

    private int deliveryStatus;

    private int syncStatus;

    public void setId(String id) {
        this.id = id;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
    }

    private List<SMSDeliveryEntity> employeeMessagesEntities;

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(long createdDate) {
        this.createdDate = createdDate;
    }

    public String getMessageReferenceNumber() {
        return messageReferenceNumber;
    }

    public void setMessageReferenceNumber(String messageReferenceNumber) {
        this.messageReferenceNumber = messageReferenceNumber;
    }

    public String getEmpConId() {
        return empConId;
    }

    public void setEmpConId(String empConId) {
        this.empConId = empConId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public long getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(long deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public int getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(int deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public List<SMSDeliveryEntity> getEmployeeMessagesEntities() {
        return employeeMessagesEntities;
    }

    public void setEmployeeMessagesEntities(List<SMSDeliveryEntity> employeeMessagesEntities) {
        this.employeeMessagesEntities = employeeMessagesEntities;
    }

    @Override
    public String toString() {
        return "SMSEntity{" +
                "id='" + id + '\'' +
                ", winCode='" + winCode + '\'' +
                ", empConId='" + empConId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", message='" + message + '\'' +
                ", messageReferenceNumber='" + messageReferenceNumber + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", createdDate=" + createdDate +
                ", deliveredAt=" + deliveredAt +
                ", deliveryStatus=" + deliveryStatus +
                ", employeeMessagesEntities=" + employeeMessagesEntities +
                '}';
    }
}
