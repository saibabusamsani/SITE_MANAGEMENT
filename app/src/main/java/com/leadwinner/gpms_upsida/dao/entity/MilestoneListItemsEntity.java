package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by sravan on 11/16/2017.
 */

public class MilestoneListItemsEntity {


    private String boqId;

    private String id;

    private String workOrderId;

    private String milestoneNumber;

    private String milestoneName;

    private String description;

    private String serialNo;

    private String uomName;

    private String boqItemNumber;

    private String approvedQuantity;

    private long startDate;

    private long endDate;

    private List<ForNightlyReportsDateEntity> forNightlyReportsDate;


    public String getId() {
        return id;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public String getMilestoneName() {
        return milestoneName;
    }

    public String getUomName() {
        return uomName;
    }

    public String getApprovedQuantity() {
        return approvedQuantity;
    }

    public long getStartDate() {
        return startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public List<ForNightlyReportsDateEntity> getForNightlyReportsDate() {
        return forNightlyReportsDate;
    }

    @Override
    public String toString() {
        return "MilestoneListItemsEntity{" +
                "boqId='" + boqId + '\'' +
                ", id='" + id + '\'' +
                ", workOrderId='" + workOrderId + '\'' +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", milestoneName='" + milestoneName + '\'' +
                ", description='" + description + '\'' +
                ", serialNo='" + serialNo + '\'' +
                ", uomName='" + uomName + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", approvedQuantity='" + approvedQuantity + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", forNightlyReportsDate=" + forNightlyReportsDate +
                '}';
    }
}
