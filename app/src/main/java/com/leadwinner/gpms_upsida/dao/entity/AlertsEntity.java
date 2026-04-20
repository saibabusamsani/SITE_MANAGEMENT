package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * Created by office999 on 21/04/2016.
 */
public class AlertsEntity implements Serializable {

    private String id;

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    private String recordId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public void setSenderFirstName(String senderFirstName) {
        this.senderFirstName = senderFirstName;
    }

    public void setSenderLastName(String senderLastName) {
        this.senderLastName = senderLastName;
    }

    public void setSenderDesignation(String senderDesignation) {
        this.senderDesignation = senderDesignation;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    private Date createdAt;

    private String senderFirstName;

    private String senderLastName;

    private String senderDesignation;

    private String message;

    private String workName;

    private String winCode;

    private int messageType;

    public Date getCreatedAt() {
        return createdAt;
    }

    public String getSenderFirstName() {
        return senderFirstName;
    }

    public String getSenderLastName() {
        return senderLastName;
    }

    public String getSenderDesignation() {
        return senderDesignation;
    }

    public String getMessage() {
        return message;
    }

    public String getWinCode() {
        return winCode;
    }

    public int getMessageType() {
        return messageType;
    }

    @Override
    public String toString() {
        return "AlertsEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", senderFirstName='" + senderFirstName + '\'' +
                ", senderLastName='" + senderLastName + '\'' +
                ", senderDesignation='" + senderDesignation + '\'' +
                ", message='" + message + '\'' +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", messageType=" + messageType +
                '}';
    }
}
