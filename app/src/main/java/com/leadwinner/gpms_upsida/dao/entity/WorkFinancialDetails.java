package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Chandana Dara on 1/20/2017.
 */
public class WorkFinancialDetails {

    private double paidAmount;

    private double balanceAmount;

    private double estimatedAmount;

    private String winCode;

    private String workName;

    private String ward;

    private String workId;

    private String districtId;

    private String mandalId;

    private String villageId;

    private String districtName;
    private String mandalName;
    private String villageName;

    private String capitalCityRegion;
    private String capitalCityRegionId;
    private int workLocationType;


    public double getPaidAmount() {
        return paidAmount;
    }

    public double getBalanceAmount() {
        return balanceAmount;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWorkId() {
        return workId;
    }

    public String getDistrictName() {
        return districtName;
    }

    public String getMandalName() {
        return mandalName;
    }

    public String getVillageName() {
        return villageName;
    }

    public String getCapitalCityRegion() {
        return capitalCityRegion;
    }

    public int getWorkLocationType() {
        return workLocationType;
    }

    public String getWard() {
        return ward;
    }

    @Override
    public String toString() {
        return "WorkFinancialDetails{" +
                "paidAmount=" + paidAmount +
                ", balanceAmount=" + balanceAmount +
                ", estimatedAmount=" + estimatedAmount +
                ", winCode='" + winCode + '\'' +
                ", workName='" + workName + '\'' +
                ", ward='" + ward + '\'' +
                ", workId='" + workId + '\'' +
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
