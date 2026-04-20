package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Srinivasv on 8/19/2017.
 */
public class QCInspectionViewEntity implements Serializable {

    private String id;

    private String name;

    private String testType;

    private int status;

    private long createdAt;

    private long inspectedAt;

    private String gpsLocation;

    private String employeeId;

    private String referenceNumber;

    private String workOrderId;

    private String chainageNumber;

    private String frequencyTest;

    private List<QCChecklistEntity> inspectionChecklistStatusEntities;

    private String remarks;

    private List<String> inspectionImages;

    private List<String> inspectionDocuments;

    private String inspectorSignature;

    private String contractorSignature;

    private String contractorName;

    private String qcReferenceNumber;

    private String inspectorName;

    private String inspectorDesignation;
    private String nextApproverEmployeeId;
    private boolean isQCApproved;

    private double estimatedAmount;

    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String workName;

    public String getChainageNumber() {
        return chainageNumber;
    }

    public void setChainageNumber(String chainageNumber) {
        this.chainageNumber = chainageNumber;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public boolean isQCApproved() {
        return isQCApproved;
    }

    public void setQCApproved(boolean QCApproved) {
        isQCApproved = QCApproved;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getName() {
        return name;
    }

    public String getTestType() {
        return testType;
    }

    public int getStatus() {
        return status;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public List<QCChecklistEntity> getInspectionChecklistStatusEntities() {
        return inspectionChecklistStatusEntities;
    }

    public String getFrequencyTest() {
        return frequencyTest;
    }

    public void setFrequencyTest(String frequencyTest) {
        this.frequencyTest = frequencyTest;
    }

    public String getRemarks() {
        return remarks;
    }

    public List<String> getInspectionDocuments() {
        return inspectionDocuments;
    }

    public String getInspectorSignature() {
        return inspectorSignature;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public String getContractorName() {
        return contractorName;
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public String getInspectorDesignation() {
        return inspectorDesignation;
    }

    public List<String> getInspectionImages() {
        return inspectionImages;
    }


    public String getQcReferenceNumber() {
        return qcReferenceNumber;
    }

    @Override
    public String toString() {
        return "QCInspectionViewEntity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", testType='" + testType + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", inspectedAt=" + inspectedAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", workOrderId='" + workOrderId + '\'' +
                ", inspectionChecklistStatusEntities=" + inspectionChecklistStatusEntities +
                ", remarks='" + remarks + '\'' +
                ", inspectionImages=" + inspectionImages +
                ", inspectionDocuments=" + inspectionDocuments +
                ", inspectorSignature='" + inspectorSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", qcReferenceNumber='" + qcReferenceNumber + '\'' +
                ", inspectorName='" + inspectorName + '\'' +
                ", inspectorDesignation='" + inspectorDesignation + '\'' +
                '}';
    }
}
