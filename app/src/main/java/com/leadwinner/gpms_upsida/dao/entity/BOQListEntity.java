package com.leadwinner.gpms_upsida.dao.entity;


import java.io.Serializable;

/**
 * Created by Srinivasv on 8/16/2017.
 */
public class BOQListEntity implements Serializable {

    private float approvedRate;

    private double executedQuantity;

    private double progressPercentage;

    private String workOrderStatus;

    private boolean isNewBOQ;

    private int units;

    private String id;

    private String aliasName;

    private int serialNo;

    private String itemDescription;

    private double approvedQuantity;

    private String uomName;

    private String boqItemNumber;

    private double approvedAmount;

    private double executedAmount;

    private String workOrderId;

    private boolean isSOR;

    private int uomId;

    private String milestoneId;     //For linking milestones and boqs

    public boolean isSOR() {
        return isSOR;
    }

    public void setSOR(boolean SOR) {
        isSOR = SOR;
    }

    public int getUomId() {
        return uomId;
    }

    public void setUomId(int uomId) {
        this.uomId = uomId;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public float getApprovedRate() {
        return approvedRate;
    }

    public void setApprovedRate(float approvedRate) {
        this.approvedRate = approvedRate;
    }

    public double getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(double executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    public double getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(double progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public String getWorkOrderStatus() {
        return workOrderStatus;
    }

    public void setWorkOrderStatus(String workOrderStatus) {
        this.workOrderStatus = workOrderStatus;
    }

    public boolean isNewBOQ() {
        return isNewBOQ;
    }

    public void setNewBOQ(boolean newBOQ) {
        isNewBOQ = newBOQ;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAliasName() {
        return aliasName;
    }

    public void setAliasName(String aliasName) {
        this.aliasName = aliasName;
    }

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public double getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(double approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    @Override
    public String toString() {
        return "BOQListEntity{" +
                "approvedRate=" + approvedRate +
                ", executedQuantity=" + executedQuantity +
                ", progressPercentage=" + progressPercentage +
                ", workOrderStatus='" + workOrderStatus + '\'' +
                ", isNewBOQ=" + isNewBOQ +
                ", units=" + units +
                ", id='" + id + '\'' +
                ", aliasName='" + aliasName + '\'' +
                ", serialNo=" + serialNo +
                ", itemDescription='" + itemDescription + '\'' +
                ", approvedQuantity=" + approvedQuantity +
                ", uomName='" + uomName + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", approvedAmount=" + approvedAmount +
                ", executedAmount=" + executedAmount +
                ", workOrderId='" + workOrderId + '\'' +
                ", isSOR=" + isSOR +
                ", uomId=" + uomId +
                ", milestoneId='" + milestoneId + '\'' +
                '}';
    }
}
