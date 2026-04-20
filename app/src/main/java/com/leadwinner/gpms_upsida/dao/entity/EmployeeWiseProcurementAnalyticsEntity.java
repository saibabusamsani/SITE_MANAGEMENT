package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeWiseProcurementAnalyticsEntity implements Serializable {

    private String id;

    private String winCode;

    private String ward;

    private String workName;

    private boolean isWorkOrderGenerated;

    private double estimatedContractValue;

    private String adminSanctionNumber;

    private String technicalSanctionNumber;

    private String modeOfExecution;

    private String contractorName;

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

    public boolean isWorkOrderGenerated() {
        return isWorkOrderGenerated;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public String getContractorName() {
        return contractorName;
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
        return "EmployeeWiseProcurementAnalyticsEntity{" +
                "id='" + id + '\'' +
                ", winCode='" + winCode + '\'' +
                ", ward='" + ward + '\'' +
                ", workName='" + workName + '\'' +
                ", isWorkOrderGenerated=" + isWorkOrderGenerated +
                ", estimatedContractValue=" + estimatedContractValue +
                ", adminSanctionNumber='" + adminSanctionNumber + '\'' +
                ", technicalSanctionNumber='" + technicalSanctionNumber + '\'' +
                ", modeOfExecution='" + modeOfExecution + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", previousEmployeeFirstName='" + previousEmployeeFirstName + '\'' +
                ", previousEmployeeLastName='" + previousEmployeeLastName + '\'' +
                ", previousEmployeeDesignation='" + previousEmployeeDesignation + '\'' +
                ", districtId='" + districtId + '\'' +
                ", mandalId='" + mandalId + '\'' +
                ", villageId='" + villageId + '\'' +
                '}';
    }
}
