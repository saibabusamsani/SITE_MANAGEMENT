package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Srinivasv on 9/10/2016.
 */
public class DetailedEstimationsListEntity implements Serializable {
    private String id;

    private String workName;

    private String winCode;

    private String detailedEstimationNumber;

    private boolean procurementCompleted;

    private String ulbName;

    private String ulbMagnitude;

    private String mainCategory;

    private double estimatedContractValue;

    private String modifiedByDesignation;

    private long modifiedAt;

    private double estimatedAmount;

    private int readStatus;

    private String ward;

    private String locality;

    private String wardId;

    private String districtId;

    private String mandalId;

    private String villageId;

    private String districtName;
    private String mandalName;
    private String villageName;

    private String capitalCityRegion;
    private String capitalCityRegionId;
    private int workLocationType;

    private String employeeName;

    private String modifiedByEmployeeName;

    private boolean isAdminSanctioned;
    private boolean isAdminSanctionedWork;
    private boolean isTechnicalSanctioned;

    public boolean isAdminSanctionedWork() {
        return isAdminSanctionedWork;
    }

    public void setAdminSanctionedWork(boolean adminSanctionedWork) {
        isAdminSanctionedWork = adminSanctionedWork;
    }

    public String getId() {
        return id;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getDetailedEstimationNumber() {
        return detailedEstimationNumber;
    }

    public boolean isProcurementCompleted() {
        return procurementCompleted;
    }

    public String getUlbName() {
        return ulbName;
    }

    public String getUlbMagnitude() {
        return ulbMagnitude;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public String getWard() {
        return ward;
    }

    public String getLocality() {
        return locality;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public String getModifiedByDesignation() {
        return modifiedByDesignation;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public String getModifiedByEmployeeName() {
        return modifiedByEmployeeName;
    }

    public boolean isAdminSanctioned() {
        return isAdminSanctioned;
    }

    public boolean isTechnicalSanctioned() {
        return isTechnicalSanctioned;
    }

    @Override
    public String toString() {
        return "DetailedEstimationsListEntity{" +
                "id='" + id + '\'' +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", detailedEstimationNumber='" + detailedEstimationNumber + '\'' +
                ", procurementCompleted=" + procurementCompleted +
                ", ulbName='" + ulbName + '\'' +
                ", ulbMagnitude='" + ulbMagnitude + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", estimatedContractValue=" + estimatedContractValue +
                ", modifiedByDesignation='" + modifiedByDesignation + '\'' +
                ", modifiedAt=" + modifiedAt +
                ", estimatedAmount=" + estimatedAmount +
                ", readStatus=" + readStatus +
                ", ward='" + ward + '\'' +
                ", locality='" + locality + '\'' +
                ", wardId='" + wardId + '\'' +
                ", districtId='" + districtId + '\'' +
                ", mandalId='" + mandalId + '\'' +
                ", villageId='" + villageId + '\'' +
                ", districtName='" + districtName + '\'' +
                ", mandalName='" + mandalName + '\'' +
                ", villageName='" + villageName + '\'' +
                ", capitalCityRegion='" + capitalCityRegion + '\'' +
                ", capitalCityRegionId='" + capitalCityRegionId + '\'' +
                ", workLocationType=" + workLocationType +
                ", employeeName='" + employeeName + '\'' +
                ", modifiedByEmployeeName='" + modifiedByEmployeeName + '\'' +
                ", isAdminSanctioned=" + isAdminSanctioned +
                ", isTechnicalSanctioned=" + isTechnicalSanctioned +
                '}';
    }
}
