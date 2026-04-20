package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

@Entity(indices = {@Index(value = {"winCode","referenceNumber"}, unique = true)})
public class WorkInceptionEntity implements Serializable {
    @ColumnInfo
    @PrimaryKey(autoGenerate = true)
    private Long id;
    @ColumnInfo
    private long createdAt;
    @ColumnInfo
    private long workModifiedAt;
    @ColumnInfo
    private String gpsLocation;
    @ColumnInfo
    private boolean isInceptionApproved;
    @ColumnInfo
    private boolean isInceptionInDraft;
    @ColumnInfo
    private String subject;
    @ColumnInfo
    private String workName;
    @ColumnInfo
    private String mainCategoryId;
    @ColumnInfo
    private String mainCategory;
    @ColumnInfo
    private String mainCategoryName;
    @ColumnInfo
    private String designation;
    @ColumnInfo
    private String firstName;
    @ColumnInfo
    private String lastName;
    @ColumnInfo
    private String ulbName;
    @Ignore
    private List<InceptionLocationEntity> locations;
    @ColumnInfo
    private String description;
    @ColumnInfo
    private String engineerSignature;
    @ColumnInfo
    private String ulbId;
    @ColumnInfo
    private String employeeName;
    @ColumnInfo
    private String winCode;
    @ColumnInfo
    private String schemeCode;
    @ColumnInfo
    private String nextApproverDesignation;
    @ColumnInfo
    private String currentApproverDesignation;
    @ColumnInfo
    private String currentStatus;
    @ColumnInfo
    private String currentApproverEmployeeName;
    @ColumnInfo
    private String currentApproverEmployeeId;
    @ColumnInfo
    private String nextApproverEmployee;
    @ColumnInfo
    private String referenceNumber;
    @ColumnInfo
    private String employeeId;
    @ColumnInfo
    private String name;
    @ColumnInfo
    private Integer clientCode;
    @ColumnInfo
    private String clientName;
    @ColumnInfo
    private String nextApproverEmployeeId;
    @ColumnInfo
    private String comments;
    @ColumnInfo
    private boolean isEdited;
    @ColumnInfo
    private boolean isFromInceptionPage;
    @ColumnInfo
    private String scheme;
    @ColumnInfo
    private String fileNumber;
    @ColumnInfo
    private boolean isFromInception;
    @ColumnInfo
    private int syncStatus;
    @ColumnInfo
    private boolean submitStatus;


    public boolean isSubmitStatus() {
        return submitStatus;
    }

    public void setSubmitStatus(boolean submitStatus) {
        this.submitStatus = submitStatus;
    }

    public void setFromInception(boolean fromInception) {
        isFromInception = fromInception;
    }

    public int getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(int syncStatus) {
        this.syncStatus = syncStatus;
    }

    public long getWorkModifiedAt() {
        return workModifiedAt;
    }

    public void setWorkModifiedAt(long workModifiedAt) {
        this.workModifiedAt = workModifiedAt;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public String getNextApproverEmployee() {
        return nextApproverEmployee;
    }

    public void setNextApproverEmployee(String nextApproverEmployee) {
        this.nextApproverEmployee = nextApproverEmployee;
    }

    public boolean isFromInception() {
        return isFromInception;
    }

    public String getSchemeCode() {
        return schemeCode;
    }

    public void setSchemeCode(String schemeCode) {
        this.schemeCode = schemeCode;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public boolean isInceptionApproved() {
        return isInceptionApproved;
    }

    public void setInceptionApproved(boolean inceptionApproved) {
        isInceptionApproved = inceptionApproved;
    }

    public boolean isInceptionInDraft() {
        return isInceptionInDraft;
    }

    public void setInceptionInDraft(boolean inceptionInDraft) {
        isInceptionInDraft = inceptionInDraft;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public boolean isEdited() {
        return isEdited;
    }

    public void setEdited(boolean edited) {
        isEdited = edited;
    }

    public boolean isFromInceptionPage() {
        return isFromInceptionPage;
    }

    public void setFromInceptionPage(boolean fromInceptionPage) {
        isFromInceptionPage = fromInceptionPage;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getMainCategoryName() {
        return mainCategoryName;
    }

    public void setMainCategoryName(String mainCategoryName) {
        this.mainCategoryName = mainCategoryName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<InceptionLocationEntity> getLocations() {
        return locations;
    }

    public void setLocations(List<InceptionLocationEntity> locations) {
        this.locations = locations;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getMainCategoryId() {
        return mainCategoryId;
    }

    public void setMainCategoryId(String mainCategoryId) {
        this.mainCategoryId = mainCategoryId;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getClientCode() {
        return clientCode;
    }

    public void setClientCode(Integer clientCode) {
        this.clientCode = clientCode;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    @Override
    public String toString() {
        return "WorkInceptionEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", subject='" + subject + '\'' +
                ", workName='" + workName + '\'' +
                ", mainCategoryId='" + mainCategoryId + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", mainCategoryName='" + mainCategoryName + '\'' +
                ", designation='" + designation + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", locations=" + locations +
                ", description='" + description + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", ulbId='" + ulbId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}