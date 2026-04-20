package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeWiseDetailedEstAnalyticsEntity implements Serializable {
    private String id;

    private float estimatedAmount;

    private String winCode;

    private String ward;

    private boolean isDraft;

    private String location;

    private long workOrderCreatedAt;

    private String workName;

    private boolean isProcurementCompleted;

    private boolean isWorkOrderGenerated;

    private float estimatedContractValue;

    private String previousEmployeeFirstName;

    private String previousEmployeeLastName;

    private String previousEmployeeDesignation;

    private String districtId;

    private String mandalId;

    private String villageId;

    private String districtName;
    private String mandalName;
    private String villageName;

    private String capitalCityRegion;
    private String capitalCityRegionId;
    private int workLocationType;


    public float getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public boolean isProcurementCompleted() {
        return isProcurementCompleted;
    }

    public boolean isWorkOrderGenerated() {
        return isWorkOrderGenerated;
    }

    public float getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public String getPreviousEmployeeFirstName() {
        return previousEmployeeFirstName;
    }

    public String getPreviousEmployeeLastName() {
        return previousEmployeeLastName;
    }

    public String getPreviousEmployeeDesignation() {
        return previousEmployeeDesignation;
    }

    @Override
    public String toString() {
        return "EmployeeWiseDetailedEstAnalyticsEntity{" +
                "id='" + id + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", winCode='" + winCode + '\'' +
                ", ward='" + ward + '\'' +
                ", isDraft=" + isDraft +
                ", location='" + location + '\'' +
                ", workOrderCreatedAt=" + workOrderCreatedAt +
                ", workName='" + workName + '\'' +
                ", isProcurementCompleted=" + isProcurementCompleted +
                ", isWorkOrderGenerated=" + isWorkOrderGenerated +
                ", estimatedContractValue=" + estimatedContractValue +
                ", previousEmployeeFirstName='" + previousEmployeeFirstName + '\'' +
                ", previousEmployeeLastName='" + previousEmployeeLastName + '\'' +
                ", previousEmployeeDesignation='" + previousEmployeeDesignation + '\'' +
                ", districtId='" + districtId + '\'' +
                ", mandalId='" + mandalId + '\'' +
                ", villageId='" + villageId + '\'' +
                ", districtName='" + districtName + '\'' +
                ", mandalName='" + mandalName + '\'' +
                ", villageName='" + villageName + '\'' +
                ", capitalCityRegion='" + capitalCityRegion + '\'' +
                ", capitalCityRegionId='" + capitalCityRegionId + '\'' +
                ", workLocationType=" + workLocationType +
                '}';
    }
}
