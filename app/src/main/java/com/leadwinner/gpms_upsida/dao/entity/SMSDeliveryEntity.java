package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Srinivasv on 8/29/2016.
 */
public class SMSDeliveryEntity implements Serializable {
    private String id;

    private long deliveredAt;

    private String employeeId;

    private int deliveryStatus;

    // for viewing the functionaries details
    private String employeeName;

    private String designationName;

    private String messageReferenceNumber;

    public long getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(long deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public int getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(int deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignationName() {
        return designationName;
    }

    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }


    public String getMessageReferenceNumber() {
        return messageReferenceNumber;
    }

    public void setMessageReferenceNumber(String messageReferenceNumber) {
        this.messageReferenceNumber = messageReferenceNumber;
    }

    @Override
    public String toString() {
        return "SMSDeliveryEntity{" +
                "id='" + id + '\'' +
                ", deliveredAt=" + deliveredAt +
                ", employeeId='" + employeeId + '\'' +
                ", deliveryStatus=" + deliveryStatus +
                ", employeeName='" + employeeName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", messageReferenceNumber='" + messageReferenceNumber + '\'' +
                '}';
    }
}
