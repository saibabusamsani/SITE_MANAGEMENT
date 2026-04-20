package com.leadwinner.gpms_upsida.dao.entity;

public class SASchemesEntity {

    private String schemeCode;

    private String scheme;

    private int totalWorks;

    private double totalEstimatedCost;

    private double totalExpenditureCost;

    private double expenditurePercentage;

    public String getSchemeCode() {
        return schemeCode;
    }

    public String getScheme() {
        return scheme;
    }

    public int getTotalWorks() {
        return totalWorks;
    }

    public double getTotalEstimatedCost() {
        return totalEstimatedCost;
    }

    public double getTotalExpenditureCost() {
        return totalExpenditureCost;
    }

    public double getExpenditurePercentage() {
        return expenditurePercentage;
    }

    @Override
    public String toString() {
        return "SASchemesEntity{" +
                "schemeCode='" + schemeCode + '\'' +
                ", scheme='" + scheme + '\'' +
                ", totalWorks=" + totalWorks +
                ", totalEstimatedCost=" + totalEstimatedCost +
                ", totalExpenditureCost=" + totalExpenditureCost +
                ", expenditurePercentage=" + expenditurePercentage +
                '}';
    }
}
