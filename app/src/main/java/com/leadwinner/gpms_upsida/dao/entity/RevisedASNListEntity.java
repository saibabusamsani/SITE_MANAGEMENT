package com.leadwinner.gpms_upsida.dao.entity;

public class RevisedASNListEntity {
    private int totalNoOfWorks;
    private long udAsnDate;
    private String udAsnFile;
    private String winCode;
    private String description;
    private double preliminaryEstAmount;
    private String preliminaryDocument;
    private String id;
    private String workName;
    private String yearOfSanction;
    private double udAsnAmount;
    private String udAsnNumber;

    public int getTotalNoOfWorks() {
        return totalNoOfWorks;
    }

    public void setTotalNoOfWorks(int totalNoOfWorks) {
        this.totalNoOfWorks = totalNoOfWorks;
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

    public double getPreliminaryEstAmount() {
        return preliminaryEstAmount;
    }

    public void setPreliminaryEstAmount(double preliminaryEstAmount) {
        this.preliminaryEstAmount = preliminaryEstAmount;
    }

    public String getPreliminaryDocument() {
        return preliminaryDocument;
    }

    public void setPreliminaryDocument(String preliminaryDocument) {
        this.preliminaryDocument = preliminaryDocument;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getUdAsnNumber() {
        return udAsnNumber;
    }

    public void setUdAsnNumber(String udAsnNumber) {
        this.udAsnNumber = udAsnNumber;
    }
}
