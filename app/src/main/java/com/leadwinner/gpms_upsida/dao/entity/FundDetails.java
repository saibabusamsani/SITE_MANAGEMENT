package com.leadwinner.gpms_upsida.dao.entity;

public class FundDetails {

    private double paidAmount;

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    @Override
    public String toString() {
        return
                "FundDetails{" +
                        "paidAmount = '" + paidAmount + '\'' +
                        "}";
    }
}