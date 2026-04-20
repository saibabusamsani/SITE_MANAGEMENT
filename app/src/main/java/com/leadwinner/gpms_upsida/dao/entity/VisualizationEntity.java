package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class VisualizationEntity {
    private String workStatus;
    private String gpsLocation;
    private String gpsAddress;
    private List<String> workType;
    private String mainCategory;
    private String winCode;
    private String workName;

    public String getGpsAddress() {
        return gpsAddress;
    }

    public void setGpsAddress(String gpsAddress) {
        this.gpsAddress = gpsAddress;
    }

    public String getWorkStatus() {
        return workStatus;
    }

    public void setWorkStatus(String workStatus) {
        this.workStatus = workStatus;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public List<String> getWorkType() {
        return workType;
    }

    public void setWorkType(List<String> workType) {
        this.workType = workType;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    @Override
    public String toString() {
        return
                "VisualizationEntity{" +
                        "workStatus = '" + workStatus + '\'' +
                        ",gpsLocation = '" + gpsLocation + '\'' +
                        ",workType = '" + workType + '\'' +
                        ",mainCategory = '" + mainCategory + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",workName = '" + workName + '\'' +
                        "}";
    }
}