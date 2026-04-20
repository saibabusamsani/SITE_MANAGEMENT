package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 17/03/2017.
 */
@Entity(tableName = "qcInspection")
public class QCInspectionEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;

    private String name;

    private String testType;

    // pass = 1 , fail = 0
    private int status;

    private long createdAt;

    private long inspectedAt;

    private String createdBy;

    private String gpsLocation;

    private String employeeId;

    private String referenceNumber;

    private String winCode;

    private String workOrderId;

    private String chainageNumber;
    private String frequencyTest;


    public String getFrequencyTest() {
        return frequencyTest;
    }

    public void setFrequencyTest(String frequencyTest) {
        this.frequencyTest = frequencyTest;
    }

    public String getChainageNumber() {
        return chainageNumber;
    }

    public void setChainageNumber(String chainageNumber) {
        this.chainageNumber = chainageNumber;
    }
    @Ignore
    private List<QCChecklistEntity> inspectionChecklistStatusEntities;

    private String remarks;
    @Ignore
    private List<ImageEntity> inspectionImagesEntities;

    @Ignore
    private List<QCInspectionDocumentEntity> inspectionDocuments;

    private String fileExtension;

    private String inspectorSignature;

    private String contractorSignature;
    private String currentApproverEmployeeId;
    private String nextApproverEmployeeId;
    private String currentStatus;
    private String comments;

    private int syncStatus;

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
    }

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTestType() {
        return testType;
    }

    public void setTestType(String testType) {
        this.testType = testType;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getInspectedAt() {
        return inspectedAt;
    }

    public void setInspectedAt(long inspectedAt) {
        this.inspectedAt = inspectedAt;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public List<QCChecklistEntity> getInspectionChecklistStatusEntities() {
        return inspectionChecklistStatusEntities;
    }

    public void setInspectionChecklistStatusEntities(List<QCChecklistEntity> inspectionChecklistStatusEntities) {
        this.inspectionChecklistStatusEntities = inspectionChecklistStatusEntities;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public List<ImageEntity> getInspectionImagesEntities() {
        return inspectionImagesEntities;
    }

    public void setInspectionImagesEntities(List<ImageEntity> inspectionImagesEntities) {
        this.inspectionImagesEntities = inspectionImagesEntities;
    }

    public List<QCInspectionDocumentEntity> getInspectionDocuments() {
        return inspectionDocuments;
    }

    public void setInspectionDocuments(List<QCInspectionDocumentEntity> inspectionDocuments) {
        this.inspectionDocuments = inspectionDocuments;
    }

    public String getInspectorSignature() {
        return inspectorSignature;
    }

    public void setInspectorSignature(String inspectorSignature) {
        this.inspectorSignature = inspectorSignature;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {
        return "QCInspectionEntity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", testType='" + testType + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", inspectedAt=" + inspectedAt +
                ", createdBy='" + createdBy + '\'' +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", winCode='" + winCode + '\'' +
                ", inspectionChecklistStatusEntities=" + inspectionChecklistStatusEntities +
                ", remarks='" + remarks + '\'' +
                ", inspectionImagesEntities=" + inspectionImagesEntities +
                ", inspectionDocuments=" + inspectionDocuments +
                ", inspectorSignature='" + inspectorSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                '}';
    }
}
