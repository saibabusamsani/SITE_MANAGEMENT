package com.leadwinner.gpms_upsida.dao.entity;

public class SpillOverAnalysisListEntity {
    private String ulbCode;

    public double getPaoPendingAmount() {
        return paoPendingAmount;
    }

    public void setPaoPendingAmount(double paoPendingAmount) {
        this.paoPendingAmount = paoPendingAmount;
    }

    private double paoPendingAmount;
    private double previousFinancialYearPaidAmount;
    private double spillOverCurrentFinancialYear;
    private double currentFinancialYearPaidAmount;
    private String clientName;
    private int clientCode;
    private double estimatedContractValue;
    private String name;
    private int count;

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public double getPreviousFinancialYearPaidAmount() {
        return previousFinancialYearPaidAmount;
    }

    public void setPreviousFinancialYearPaidAmount(double previousFinancialYearPaidAmount) {
        this.previousFinancialYearPaidAmount = previousFinancialYearPaidAmount;
    }

    public double getSpillOverCurrentFinancialYear() {
        return spillOverCurrentFinancialYear;
    }

    public void setSpillOverCurrentFinancialYear(double spillOverCurrentFinancialYear) {
        this.spillOverCurrentFinancialYear = spillOverCurrentFinancialYear;
    }

    public double getCurrentFinancialYearPaidAmount() {
        return currentFinancialYearPaidAmount;
    }

    public void setCurrentFinancialYearPaidAmount(double currentFinancialYearPaidAmount) {
        this.currentFinancialYearPaidAmount = currentFinancialYearPaidAmount;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public int getClientCode() {
        return clientCode;
    }

    public void setClientCode(int clientCode) {
        this.clientCode = clientCode;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return
                "SpillOverAnalysisListEntity{" +
                        "ulbCode = '" + ulbCode + '\'' +
                        ",previousFinancialYearPaidAmount = '" + previousFinancialYearPaidAmount + '\'' +
                        ",spillOverCurrentFinancialYear = '" + spillOverCurrentFinancialYear + '\'' +
                        ",currentFinancialYearPaidAmount = '" + currentFinancialYearPaidAmount + '\'' +
                        ",clientName = '" + clientName + '\'' +
                        ",clientCode = '" + clientCode + '\'' +
                        ",estimatedContractValue = '" + estimatedContractValue + '\'' +
                        ",name = '" + name + '\'' +
                        ",count = '" + count + '\'' +
                        "}";
    }
}
