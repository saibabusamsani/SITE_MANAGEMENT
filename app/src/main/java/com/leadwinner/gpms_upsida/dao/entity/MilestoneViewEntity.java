package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Administrator on 9/2/2017.
 */

public class MilestoneViewEntity {

    private String id;

    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    private String milestoneName;

    private String description;

    private String progressPercentage;

    private long startDate;

    private long endDate;

    private String milestoneStatus;

    private boolean isInspectionCompleted;

    private List<BOQEntity> boqEntities;

    public String getDescription() {
        return description;
    }

    public String getProgressPercentage() {
        return progressPercentage;
    }

    public long getStartDate() {
        return startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public String getMilestoneStatus() {
        return milestoneStatus;
    }

    public List<BOQEntity> getBoqEntities() {
        return boqEntities;
    }

    @Override
    public String toString() {
        return "MilestoneViewEntity{" +
                "id='" + id + '\'' +
                ", milestoneName='" + milestoneName + '\'' +
                ", description='" + description + '\'' +
                ", progressPercentage='" + progressPercentage + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", milestoneStatus='" + milestoneStatus + '\'' +
                ", isInspectionCompleted=" + isInspectionCompleted +
                ", boqEntities=" + boqEntities +
                '}';
    }
}
