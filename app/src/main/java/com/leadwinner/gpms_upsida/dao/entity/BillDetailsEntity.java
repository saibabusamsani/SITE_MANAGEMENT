package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;


public class BillDetailsEntity implements Serializable {

    private String aliasName;

    private int serialNumber;

    private String boqItemNumber;

    private String shortName;

    private String itemDescription;

    private boolean isNewBOQ;

    private boolean isSOR;

    private int uomId;

    private String uomName;

    private float approvedQuantity;

    private double approvedRate;

    private int units;

    private String comments;

    private String newBOQApprovalStatus;

    private String workName;

    private String winCode;

    private double approvedAmount;

    private long newBOQCreatedAt;

    private String gpsLocation;

    private String referenceNumber;

    public long getActualWorkCompletionDate() {
        return actualWorkCompletionDate;
    }

    public void setActualWorkCompletionDate(long actualWorkCompletionDate) {
        this.actualWorkCompletionDate = actualWorkCompletionDate;
    }

    public long getHandingOverDate() {
        return handingOverDate;
    }

    public void setHandingOverDate(long handingOverDate) {
        this.handingOverDate = handingOverDate;
    }

    private long actualWorkCompletionDate;

    private long handingOverDate;

    private String newBOQCreatedBy;
    private double sumOfAdditions;
    private double executedAmount;
    private double billGeneratedAmount;
    private int partRate;
    private double uptoPreviousBillQty;
    private double uptoPreviousBillAmount;
    private double qtyForGeneratedBill;
    private double amountForGeneratedBill;
    private double uptoDateBillAmount;
    private boolean boqlocked;
    private double currentBillQty;
    private double uptoDateBillQty;
    private boolean deleted;
    private double currentBillAmount;
    private boolean isBillGenerated;

    public double getUptoDateBillAmount() {
        return uptoDateBillAmount;
    }

    public void setUptoDateBillAmount(double uptoDateBillAmount) {
        this.uptoDateBillAmount = uptoDateBillAmount;
    }

    public boolean isBoqlocked() {
        return boqlocked;
    }

    public void setBoqlocked(boolean boqlocked) {
        this.boqlocked = boqlocked;
    }

    public double getCurrentBillQty() {
        return currentBillQty;
    }

    public void setCurrentBillQty(double currentBillQty) {
        this.currentBillQty = currentBillQty;
    }

    public double getUptoDateBillQty() {
        return uptoDateBillQty;
    }

    public void setUptoDateBillQty(double uptoDateBillQty) {
        this.uptoDateBillQty = uptoDateBillQty;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean isBillGenerated() {
        return isBillGenerated;
    }

    public void setBillGenerated(boolean billGenerated) {
        isBillGenerated = billGenerated;
    }

    public double getCurrentBillAmount() {
        return currentBillAmount;
    }

    public void setCurrentBillAmount(double currentBillAmount) {
        this.currentBillAmount = currentBillAmount;
    }

    public double getSumOfAdditions() {
        return sumOfAdditions;
    }

    public void setSumOfAdditions(double sumOfAdditions) {
        this.sumOfAdditions = sumOfAdditions;
    }

    public double getUptoPreviousBillAmount() {
        return uptoPreviousBillAmount;
    }

    public void setUptoPreviousBillAmount(double uptoPreviousBillAmount) {
        this.uptoPreviousBillAmount = uptoPreviousBillAmount;
    }

    public String getAliasName() {
        return aliasName;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public String getShortName() {
        return shortName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public boolean isNewBOQ() {
        return isNewBOQ;
    }

    public boolean isSOR() {
        return isSOR;
    }

    public int getUomId() {
        return uomId;
    }

    public String getUomName() {
        return uomName;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public int getUnits() {
        return units;
    }

    public String getComments() {
        return comments;
    }

    public String getNewBOQApprovalStatus() {
        return newBOQApprovalStatus;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public long getNewBOQCreatedAt() {
        return newBOQCreatedAt;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public String getNewBOQCreatedBy() {
        return newBOQCreatedBy;
    }

    public double getBillGeneratedAmount() {
        return billGeneratedAmount;
    }

    public double getUptoPreviousBillQty() {
        return uptoPreviousBillQty;
    }

    public void setUptoPreviousBillQty(double uptoPreviousBillQty) {
        this.uptoPreviousBillQty = uptoPreviousBillQty;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public double getQtyForGeneratedBill() {
        return qtyForGeneratedBill;
    }

    public double getAmountForGeneratedBill() {
        return amountForGeneratedBill;
    }

    public int getPartRate() {
        return partRate;
    }

    public void setPartRate(int partRate) {
        this.partRate = partRate;
    }
}
