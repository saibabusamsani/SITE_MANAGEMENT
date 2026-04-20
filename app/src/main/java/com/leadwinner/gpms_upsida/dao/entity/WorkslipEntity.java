package com.leadwinner.gpms_upsida.dao.entity;

public class WorkslipEntity {

    private double allocatedQty;

    private double approvedExcessQty;

    private double approvedRate;

    private double excessQty;

    private double remainingExcessQty;
    private double sumOfAdditions;
    private int units;
    private String billNumber;
    private String boqItemNumber;
    private String itemDescription;
    private String workSlipReferenceNumber;

    public double getSumOfAdditions() {
        return sumOfAdditions;
    }

    public void setSumOfAdditions(double sumOfAdditions) {
        this.sumOfAdditions = sumOfAdditions;
    }

    public double getAllocatedQty() {
        return allocatedQty;
    }

    public double getApprovedExcessQty() {
        return approvedExcessQty;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public double getExcessQty() {
        return excessQty;
    }

    public double getRemainingExcessQty() {
        return remainingExcessQty;
    }

    public int getUnits() {
        return units;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public String getWorkSlipReferenceNumber() {
        return workSlipReferenceNumber;
    }
}
