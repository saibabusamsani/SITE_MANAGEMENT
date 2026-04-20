package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "boq")
public class BOQRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private int _id;

    @ColumnInfo(name = "boqId")
    private String boqId;

    @ColumnInfo(name = "serialNo")
    private int serialNo;

    @ColumnInfo(name = "workOrderId")
    private String workOrderId;

    @ColumnInfo(name = "boqItemNumber")
    private String boqItemNumber;

    @ColumnInfo(name = "aliasName")
    private String aliasName;

    @ColumnInfo(name = "itemDescription")
    private String itemDescription;

    @ColumnInfo(name = "isSOR")
    private boolean isSOR;  // Assuming it's a flag (0 or 1)

    @ColumnInfo(name = "uomId")
    private int uomId;

    @ColumnInfo(name = "uomName")
    private String uomName;

    @ColumnInfo(name = "approvedQuantity")
    private float approvedQuantity;

    @ColumnInfo(name = "approvedRate")
    private double approvedRate;

    @ColumnInfo(name = "units")
    private int units = 1;  // Default value of 1

    @ColumnInfo(name = "isNewBOQ")
    private boolean isNewBOQ;  // Assuming it's a flag (0 or 1)

    @ColumnInfo(name = "milestoneId")
    private String milestoneId;

    @ColumnInfo(name = "milestoneNumber")
    private String milestoneNumber;

    @ColumnInfo(name = "executedAmount")
    private double executedAmount;

    @ColumnInfo(name = "executedQuantity")
    private float executedQuantity;

    @ColumnInfo(name = "tempExecutedQuantity")
    private float tempExecutedQuantity;

    @ColumnInfo(name = "employeeId")
    private String employeeId;

    // Getters and Setters
    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getBoqId() {
        return boqId;
    }

    public void setBoqId(String boqId) {
        this.boqId = boqId;
    }

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public String getAliasName() {
        return aliasName;
    }

    public void setAliasName(String aliasName) {
        this.aliasName = aliasName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public boolean isSOR() {
        return isSOR;
    }

    public void setIsSOR(boolean isSOR) {
        this.isSOR = isSOR;
    }

    public int getUomId() {
        return uomId;
    }

    public void setUomId(int uomId) {
        this.uomId = uomId;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(float approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public void setApprovedRate(double approvedRate) {
        this.approvedRate = approvedRate;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public boolean isNewBOQ() {
        return isNewBOQ;
    }

    public void setIsNewBOQ(boolean isNewBOQ) {
        this.isNewBOQ = isNewBOQ;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(float executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    public float getTempExecutedQuantity() {
        return tempExecutedQuantity;
    }

    public void setTempExecutedQuantity(float tempExecutedQuantity) {
        this.tempExecutedQuantity = tempExecutedQuantity;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}
