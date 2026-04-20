package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 20/01/2017.
 */
public class WorksAndMBookInfoAnalyticsEntity implements Serializable {

    private String id;

    private String workName;

    private String winCode;

    private String ward;

    private String typeOfWork;

    private String workStatus;

    private String locality;

    private String status;

    private double estimatedContractValue;

    private float executedQuantity;

    private float progressPercentage;

    private int totalMbookRecordings;

    private int submitted;

    private int verified;

    private int approved;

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

    public String getWorkName() {
        return workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getWard() {
        return ward;
    }

    public String getTypeOfWork() {
        return typeOfWork;
    }

    public String getWorkStatus() {
        return workStatus;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public int getSubmitted() {
        return submitted;
    }

    public int getVerified() {
        return verified;
    }

    public int getApproved() {
        return approved;
    }


    public String getStatus() {
        return status;
    }

    public String getLocality() {
        return locality;
    }

    public float getProgressPercentage() {
        return progressPercentage;
    }

    @Override
    public String toString() {
        return "WorksAndMBookInfoAnalyticsEntity{" +
                "id='" + id + '\'' +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", ward='" + ward + '\'' +
                ", typeOfWork='" + typeOfWork + '\'' +
                ", workStatus='" + workStatus + '\'' +
                ", locality='" + locality + '\'' +
                ", status=" + status +
                ", estimatedContractValue=" + estimatedContractValue +
                ", executedQuantity=" + executedQuantity +
                ", progressPercentage=" + progressPercentage +
                ", totalMbookRecordings=" + totalMbookRecordings +
                ", submitted=" + submitted +
                ", verified=" + verified +
                ", approved=" + approved +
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
