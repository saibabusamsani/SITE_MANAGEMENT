package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeWiseWorkOrderAnalyticsEntity implements Serializable {
    private String id;

    private String winCode;

    private String ward;

    private float estimatedAmount;

    private String location;

    private String workName;

    private float estimatedContractValue;

    private String contractorName;

    private String workOrderStatus;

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


    public String getId() {
        return id;
    }

    public String getWinCode() {
        return winCode;
    }

    public float getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getWorkName() {
        return workName;
    }

    public float getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public String getWorkOrderStatus() {
        return workOrderStatus;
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
        return "EmployeeWiseWorkOrderAnalyticsEntity{" +
                "id='" + id + '\'' +
                ", winCode='" + winCode + '\'' +
                ", ward='" + ward + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", location='" + location + '\'' +
                ", workName='" + workName + '\'' +
                ", estimatedContractValue=" + estimatedContractValue +
                ", contractorName='" + contractorName + '\'' +
                ", workOrderStatus='" + workOrderStatus + '\'' +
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
