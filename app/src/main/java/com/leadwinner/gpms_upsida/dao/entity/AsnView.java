package com.leadwinner.gpms_upsida.dao.entity;

public class AsnView {

    private int totalNoOfWorks;

    private String currentStatus;

    private long udAsnDate;

    private String udAsnFile;

    private String winCode;

    private String description;

    private String workGroupName;

    private String workName;

    private String yearOfSanction;

    private double udAsnAmount;

    private double estimatedAmount;

    private String udAsnNumber;

    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getTotalNoOfWorks() {
        return totalNoOfWorks;
    }

    public void setTotalNoOfWorks(int totalNoOfWorks) {
        this.totalNoOfWorks = totalNoOfWorks;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public long getUdAsnDate() {
        return udAsnDate;
    }

    public void setUdAsnDate(long udAsnDate) {
        this.udAsnDate = udAsnDate;
    }

    public String getUdAsnFile() {
        return udAsnFile;
    }

    public void setUdAsnFile(String udAsnFile) {
        this.udAsnFile = udAsnFile;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWorkGroupName() {
        return workGroupName;
    }

    public void setWorkGroupName(String workGroupName) {
        this.workGroupName = workGroupName;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getYearOfSanction() {
        return yearOfSanction;
    }

    public void setYearOfSanction(String yearOfSanction) {
        this.yearOfSanction = yearOfSanction;
    }

    public double getUdAsnAmount() {
        return udAsnAmount;
    }

    public void setUdAsnAmount(double udAsnAmount) {
        this.udAsnAmount = udAsnAmount;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public String getUdAsnNumber() {
        return udAsnNumber;
    }

    public void setUdAsnNumber(String udAsnNumber) {
        this.udAsnNumber = udAsnNumber;
    }

    @Override
    public String toString() {
        return
                "AsnView{" +
                        "totalNoOfWorks = '" + totalNoOfWorks + '\'' +
                        ",currentStatus = '" + currentStatus + '\'' +
                        ",udAsnDate = '" + udAsnDate + '\'' +
                        ",udAsnFile = '" + udAsnFile + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",description = '" + description + '\'' +
                        ",workGroupName = '" + workGroupName + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",yearOfSanction = '" + yearOfSanction + '\'' +
                        ",udAsnAmount = '" + udAsnAmount + '\'' +
                        ",estimatedAmount = '" + estimatedAmount + '\'' +
                        ",udAsnNumber = '" + udAsnNumber + '\'' +
                        "}";
    }
}