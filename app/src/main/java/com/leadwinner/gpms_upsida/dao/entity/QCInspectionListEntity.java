package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 12/28/2017.
 */
public class QCInspectionListEntity {

    private String id;

    private String emplyoeeName;


    private String qcReferenceNumber;// inspectionNumber is changed to qcReferenceNumber

    private String testType;

    private int status;

    private double createdAt;

    private String name;

    private String designation;

    private String remarks;

    private int readStatus;

    private String winCode;

    private String nextApproverEmployeeName;

    private String nextApproverDesignationName;

    private String currentApproverEmployeeName;

    private String currentApproverDesignationName;
    private String currentApproverEmployeeId;
    private String currentStatus;
    private String fileNumber;
    private String nextApproverEmployee;
    private String nextApproverDesignation;
    private String sender;
    private String receiver;
    private String senderDesignation;
    private String receiverDesignation;
    private String currentApproverName;

    private String currentApproverDesignation;


    public String getNextApproverEmployeeName() {
        return nextApproverEmployeeName;
    }

    public void setNextApproverEmployeeName(String nextApproverEmployeeName) {
        this.nextApproverEmployeeName = nextApproverEmployeeName;
    }

    public String getNextApproverDesignationName() {
        return nextApproverDesignationName;
    }

    public void setNextApproverDesignationName(String nextApproverDesignationName) {
        this.nextApproverDesignationName = nextApproverDesignationName;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }

    public String getCurrentApproverDesignationName() {
        return currentApproverDesignationName;
    }

    public void setCurrentApproverDesignationName(String currentApproverDesignationName) {
        this.currentApproverDesignationName = currentApproverDesignationName;
    }

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getId() {
        return id;
    }

    public String getReferenceNumber() {
        return qcReferenceNumber;
    }

    public String getTestType() {
        return testType;
    }

    public double getCreatedAt() {
        return createdAt;
    }

    public String getName() {
        return name;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public int getStatus() {
        return status;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getNextApproverEmployee() {
        return nextApproverEmployee;
    }

    public void setNextApproverEmployee(String nextApproverEmployee) {
        this.nextApproverEmployee = nextApproverEmployee;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getSenderDesignation() {
        return senderDesignation;
    }

    public void setSenderDesignation(String senderDesignation) {
        this.senderDesignation = senderDesignation;
    }

    public String getReceiverDesignation() {
        return receiverDesignation;
    }

    public void setReceiverDesignation(String receiverDesignation) {
        this.receiverDesignation = receiverDesignation;
    }

    public String getCurrentApproverName() {
        return currentApproverName;
    }

    public void setCurrentApproverName(String currentApproverName) {
        this.currentApproverName = currentApproverName;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return "QCInspectionListEntity{" +
                "id='" + id + '\'' +
                ", emplyoeeName='" + emplyoeeName + '\'' +
                ", qcReferenceNumber='" + qcReferenceNumber + '\'' +
                ", testType='" + testType + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", name='" + name + '\'' +
                ", designation='" + designation + '\'' +
                ", remarks='" + remarks + '\'' +
                ", readStatus=" + readStatus +
                '}';
    }
}
