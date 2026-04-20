package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class MileStoneBOQEntity {

    private List<String> boqItemNumber;

    private String milestoneNumber;

    private String winCode;

    public List<String> getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(List<String> boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    @Override
    public String toString() {
        return "MileStoneBOQEntity{" +
                "boqItemNumber='" + boqItemNumber + '\'' +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", winCode='" + winCode + '\'' +
                '}';
    }
}
