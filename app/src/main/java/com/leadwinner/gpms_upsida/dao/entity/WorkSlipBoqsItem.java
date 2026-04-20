package com.leadwinner.gpms_upsida.dao.entity;

public class WorkSlipBoqsItem {
    private double executedQuantity;
    private String workSlipReferenceNumber;
    private boolean isNewBOQ;
    private double excessPercentage;
    private int units;
    private double executedAmount;
    private double approvedRate;
    private boolean isChecked;
    private double excessAmount;
    private double approvedQuantity;
    private String boqItemNumber;
    private double approvedExcessQty;
    private double remainingExcessQty;
    private double excessQty;
    private String uomName;
    private String itemDescription;
    private double approvedAmount;
    private String shortName;
    private boolean isApproved;

    public double getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(double executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    public String getWorkSlipReferenceNumber() {
        return workSlipReferenceNumber;
    }

    public void setWorkSlipReferenceNumber(String workSlipReferenceNumber) {
        this.workSlipReferenceNumber = workSlipReferenceNumber;
    }

    public boolean isIsNewBOQ() {
        return isNewBOQ;
    }

    public void setIsNewBOQ(boolean isNewBOQ) {
        this.isNewBOQ = isNewBOQ;
    }

    public double getExcessPercentage() {
        return excessPercentage;
    }

    public void setExcessPercentage(double excessPercentage) {
        this.excessPercentage = excessPercentage;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public void setApprovedRate(double approvedRate) {
        this.approvedRate = approvedRate;
    }

    public boolean isIsChecked() {
        return isChecked;
    }

    public void setIsChecked(boolean isChecked) {
        this.isChecked = isChecked;
    }

    public double getExcessAmount() {
        return excessAmount;
    }

    public void setExcessAmount(double excessAmount) {
        this.excessAmount = excessAmount;
    }

    public double getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(double approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public double getApprovedExcessQty() {
        return approvedExcessQty;
    }

    public void setApprovedExcessQty(double approvedExcessQty) {
        this.approvedExcessQty = approvedExcessQty;
    }

    public double getRemainingExcessQty() {
        return remainingExcessQty;
    }

    public void setRemainingExcessQty(double remainingExcessQty) {
        this.remainingExcessQty = remainingExcessQty;
    }

    public double getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(double excessQty) {
        this.excessQty = excessQty;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public boolean isIsApproved() {
        return isApproved;
    }

    public void setIsApproved(boolean isApproved) {
        this.isApproved = isApproved;
    }

    @Override
    public String toString() {
        return
                "WorkSlipBoqsItem{" +
                        "executedQuantity = '" + executedQuantity + '\'' +
                        ",workSlipReferenceNumber = '" + workSlipReferenceNumber + '\'' +
                        ",isNewBOQ = '" + isNewBOQ + '\'' +
                        ",excessPercentage = '" + excessPercentage + '\'' +
                        ",units = '" + units + '\'' +
                        ",executedAmount = '" + executedAmount + '\'' +
                        ",approvedRate = '" + approvedRate + '\'' +
                        ",isChecked = '" + isChecked + '\'' +
                        ",excessAmount = '" + excessAmount + '\'' +
                        ",approvedQuantity = '" + approvedQuantity + '\'' +
                        ",boqItemNumber = '" + boqItemNumber + '\'' +
                        ",approvedExcessQty = '" + approvedExcessQty + '\'' +
                        ",remainingExcessQty = '" + remainingExcessQty + '\'' +
                        ",excessQty = '" + excessQty + '\'' +
                        ",uomName = '" + uomName + '\'' +
                        ",itemDescription = '" + itemDescription + '\'' +
                        ",approvedAmount = '" + approvedAmount + '\'' +
                        ",shortName = '" + shortName + '\'' +
                        ",isApproved = '" + isApproved + '\'' +
                        "}";
    }
}
