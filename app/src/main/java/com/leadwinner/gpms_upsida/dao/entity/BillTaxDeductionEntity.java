package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class BillTaxDeductionEntity implements Serializable {

    private String taxOrDeduction;

    private float percentage;

    private double amount;
    private double sumOfAdditions;
    private boolean isAddition;
    private boolean isWithHeldTax;

    public void setTaxOrDeduction(String taxOrDeduction) {
        this.taxOrDeduction = taxOrDeduction;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setAddition(boolean addition) {
        isAddition = addition;
    }

    public boolean isWithHeldTax() {
        return isWithHeldTax;
    }

    public void setWithHeldTax(boolean withHeldTax) {
        isWithHeldTax = withHeldTax;
    }

    public double getSumOfAdditions() {
        return sumOfAdditions;
    }

    public void setSumOfAdditions(double sumOfAdditions) {
        this.sumOfAdditions = sumOfAdditions;
    }

    public boolean isAddition() {
        return isAddition;
    }

    public String getTaxOrDeduction() {
        return taxOrDeduction;
    }

    public float getPercentage() {
        return percentage;
    }

    public double getAmount() {
        return amount;
    }

}
