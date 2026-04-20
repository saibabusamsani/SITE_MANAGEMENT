package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeWiseEstimationsAnalyticsEntity implements Serializable {
    private String id;

    private String winCode;

    private String ward;

    private String budgetHeadDescription;

    private String location;

    private String description;

    private String budgetHeadName;

    private String workName;

    private boolean isDEInDrafts;

    private boolean isDetailedEstimateGenerated;

    private boolean isProcurementCompleted;

    private boolean isWorkOrderGenerated;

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


    public String getWinCode() {
        return winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public boolean isDetailedEstimateGenerated() {
        return isDetailedEstimateGenerated;
    }

    public boolean isProcurementCompleted() {
        return isProcurementCompleted;
    }

    public boolean isWorkOrderGenerated() {
        return isWorkOrderGenerated;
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
        return "EmployeeWiseEstimationsAnalyticsEntity{" +
                "id='" + id + '\'' +
                ", winCode='" + winCode + '\'' +
                ", ward='" + ward + '\'' +
                ", budgetHeadDescription='" + budgetHeadDescription + '\'' +
                ", location='" + location + '\'' +
                ", description='" + description + '\'' +
                ", budgetHeadName='" + budgetHeadName + '\'' +
                ", workName='" + workName + '\'' +
                ", isDEInDrafts=" + isDEInDrafts +
                ", isDetailedEstimateGenerated=" + isDetailedEstimateGenerated +
                ", isProcurementCompleted=" + isProcurementCompleted +
                ", isWorkOrderGenerated=" + isWorkOrderGenerated +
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
