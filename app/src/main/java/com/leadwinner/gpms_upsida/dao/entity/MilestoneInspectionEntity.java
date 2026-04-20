package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class MilestoneInspectionEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;

    private long createdAt;



    private String employeeId;

    private String milestoneNumber;// milestoneId is changed to milestoneNumber

    private long inspectionTime;

    private String createdBy;

    private int workProgressPercentage;

    private String itemsDescription;

    private String defectsDescription;

    private String actionToBeTaken;

    private List<String> progressImages; //progressImagesFileNames changed to progressImages

    private List<String> defectsImageFileNames;

    private List<String> itemsImageFileNames;

    private List<ChecklistEntity> mileStonesInspectionsCheckListEntities;

    private String engineerSignature;

    private String contractorSignature;

    private String gpsLocation;

    private String referenceNumber;

    private String status;

    private boolean isTransitRecord;

    private String winCode;

    private String mileStoneName;

    private String contractorCode;

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getMilestoneId() {
        return milestoneNumber;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneNumber = milestoneId;
    }

    public long getInspectionTime() {
        return inspectionTime;
    }

    public void setInspectionTime(long inspectionTime) {
        this.inspectionTime = inspectionTime;
    }

    public int getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    public void setWorkProgressPercentage(int workProgressPercentage) {
        this.workProgressPercentage = workProgressPercentage;
    }

    public String getItemsDescription() {
        return itemsDescription;
    }

    public void setItemsDescription(String itemsDescription) {
        this.itemsDescription = itemsDescription;
    }

    public String getDefectsDescription() {
        return defectsDescription;
    }

    public void setDefectsDescription(String defectsDescription) {
        this.defectsDescription = defectsDescription;
    }

    public String getActionToBeTaken() {
        return actionToBeTaken;
    }

    public void setActionToBeTaken(String actionToBeTaken) {
        this.actionToBeTaken = actionToBeTaken;
    }

    public List<String> getProgressImageFileNames() {
        return progressImages;
    }

    public void setProgressImageFileNames(List<String> progressImageFileNames) {
        this.progressImages = progressImageFileNames;
    }

    public List<String> getDefectsImageFileNames() {
        return defectsImageFileNames;
    }

    public void setDefectsImageFileNames(List<String> defectsImageFileNames) {
        this.defectsImageFileNames = defectsImageFileNames;
    }

    public List<String> getItemsImageFileNames() {
        return itemsImageFileNames;
    }

    public void setItemsImageFileNames(List<String> itemsImageFileNames) {
        this.itemsImageFileNames = itemsImageFileNames;
    }

    public List<ChecklistEntity> getMileStonesInspectionsCheckListEntities() {
        return mileStonesInspectionsCheckListEntities;
    }

    public void setMileStonesInspectionsCheckListEntities(List<ChecklistEntity> mileStonesInspectionsCheckListEntities) {
        this.mileStonesInspectionsCheckListEntities = mileStonesInspectionsCheckListEntities;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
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

    public String getStatusId() {
        return status;
    }

    public void setStatusId(String statusId) {
        this.status = statusId;
    }

    public void setTransitRecord() {
        isTransitRecord = true;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getMileStoneName() {
        return mileStoneName;
    }

    public void setMileStoneName(String mileStoneName) {
        this.mileStoneName = mileStoneName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

    @Override
    public String toString() {
        return "MilestoneInspectionEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", employeeId='" + employeeId + '\'' +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", inspectionTime=" + inspectionTime +
                ", createdBy='" + createdBy + '\'' +
                ", workProgressPercentage=" + workProgressPercentage +
                ", itemsDescription='" + itemsDescription + '\'' +
                ", defectsDescription='" + defectsDescription + '\'' +
                ", actionToBeTaken='" + actionToBeTaken + '\'' +
                ", progressImages=" + progressImages +
                ", defectsImageFileNames=" + defectsImageFileNames +
                ", itemsImageFileNames=" + itemsImageFileNames +
                ", mileStonesInspectionsCheckListEntities=" + mileStonesInspectionsCheckListEntities +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", status='" + status + '\'' +
                ", isTransitRecord=" + isTransitRecord +
                ", winCode='" + winCode + '\'' +
                ", mileStoneName='" + mileStoneName + '\'' +
                ", contractorCode='" + contractorCode + '\'' +
                '}';
    }
}