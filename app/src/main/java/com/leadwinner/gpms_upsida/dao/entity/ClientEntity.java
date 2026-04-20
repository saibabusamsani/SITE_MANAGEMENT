package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "clients")
public class ClientEntity {
    @PrimaryKey(autoGenerate = true)
    private int clientCode;
    private String clientName;
    private String abbreviation;
    private String udAsnId;
    private String udAsnNumber;
    private String description;

    private long udAsnDate;

    private String yearOfSanction;

    private double udAsnAmount;

    private String udAsnDescription;

    private int totalNoOfWorks;

    private String udAsnFile;
    private double allocatedAmount;
    private String fundCode;
    private String fund;
    private String budgetCode;
    private String budget;
    private String id;

    public ClientEntity(int clientCode, String clientName, String abbreviation) {
        this.clientCode = clientCode;
        this.clientName = clientName;
        this.abbreviation = abbreviation;
    }

    public double getAllocatedAmount() {
        return allocatedAmount;
    }

    public void setAllocatedAmount(double allocatedAmount) {
        this.allocatedAmount = allocatedAmount;
    }

    public String getFundCode() {
        return fundCode;
    }

    public void setFundCode(String fundCode) {
        this.fundCode = fundCode;
    }

    public String getFund() {
        return fund;
    }

    public void setFund(String fund) {
        this.fund = fund;
    }

    public String getBudgetCode() {
        return budgetCode;
    }

    public void setBudgetCode(String budgetCode) {
        this.budgetCode = budgetCode;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getUdAsnFile() {
        return udAsnFile;
    }

    public void setUdAsnFile(String udAsnFile) {
        this.udAsnFile = udAsnFile;
    }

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

    public String getUdAsnDescription() {
        return udAsnDescription;
    }

    public void setUdAsnDescription(String udAsnDescription) {
        this.udAsnDescription = udAsnDescription;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUdAsnNumber() {
        return udAsnNumber;
    }

    public void setUdAsnNumber(String udAsnNumber) {
        this.udAsnNumber = udAsnNumber;
    }

    public String getUdAsnId() {
        return udAsnId;
    }

    public void setUdAsnId(String udAsnId) {
        this.udAsnId = udAsnId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getClientCode() {
        return clientCode;
    }

    public void setClientCode(int clientCode) {
        this.clientCode = clientCode;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    @Override
    public String toString() {
        return "ClientEntity{" +
                "clientCode='" + clientCode + '\'' +
                ", clientName='" + clientName + '\'' +
                ", abbreviation='" + abbreviation + '\'' +
                '}';
    }
}
