package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 7/04/2016.
 */
public class MilestoneStatusHistoryEntity implements Serializable {

    private String id;

    private long createdAt;

    private String gpsLocation;

    private String mileStoneId;

    private String mileStoneName;       // for view

    private long inspectionTime;

    private int workProgressPercentage;

    private String itemsDescription;

    private String defectsDescription;

    private String actionToBeTaken;

    private List<String> progressImages;

    private List<String> defectsImageFileNames;

    private List<String> itemsImageFileNames;

    private List<ChecklistEntity> mileStonesInspectionsCheckListEntities;

    private String contractorName;

    private String engineerName;

    private String engineerDesignation;

    private String engineerSignature;

    private String contractorSignature;

    private String referenceNumber;

    //for initial milestone purpose
    private String statusId;

    private String status;

    private int milestoneType;

    public String getStatus() {
        return status;
    }

    public long getInspectionTime() {
        return inspectionTime;
    }

    public int getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    public String getItemsDescription() {
        return itemsDescription;
    }

    public String getDefectsDescription() {
        return defectsDescription;
    }

    public String getActionToBeTaken() {
        return actionToBeTaken;
    }

    public List<String> getProgressImages() {
        return progressImages;
    }

    public List<String> getDefectsImageFileNames() {
        return defectsImageFileNames;
    }

    public List<String> getItemsImageFileNames() {
        return itemsImageFileNames;
    }

    public List<ChecklistEntity> getMileStonesInspectionsCheckListEntities() {
        return mileStonesInspectionsCheckListEntities;
    }

    public String getContractorName() {
        return contractorName;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public String getEngineerDesignation() {
        return engineerDesignation;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public String getStatusId() {
        return statusId;
    }

    public int getMilestoneType() {
        return milestoneType;
    }

    @Override
    public String toString() {
        return "MilestoneStatusHistoryEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", mileStoneId='" + mileStoneId + '\'' +
                ", mileStoneName='" + mileStoneName + '\'' +
                ", inspectionTime=" + inspectionTime +
                ", workProgressPercentage=" + workProgressPercentage +
                ", itemsDescription='" + itemsDescription + '\'' +
                ", defectsDescription='" + defectsDescription + '\'' +
                ", actionToBeTaken='" + actionToBeTaken + '\'' +
                ", progressImages=" + progressImages +
                ", defectsImageFileNames=" + defectsImageFileNames +
                ", itemsImageFileNames=" + itemsImageFileNames +
                ", mileStonesInspectionsCheckListEntities=" + mileStonesInspectionsCheckListEntities +
                ", contractorName='" + contractorName + '\'' +
                ", engineerName='" + engineerName + '\'' +
                ", engineerDesignation='" + engineerDesignation + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", statusId='" + statusId + '\'' +
                ", milestoneType=" + milestoneType +
                '}';
    }
}
