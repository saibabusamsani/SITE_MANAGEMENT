package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "milestoneBOQs")
public class MilestoneBoqQuantityEntity {

    @PrimaryKey(autoGenerate = true)
    private int id; // Auto-generated primary key

    @ColumnInfo(name = "milestoneNumber")
    private String milestoneNumber;

    @ColumnInfo(name = "milestoneName")
    private String milestoneName;

    @ColumnInfo(name = "winCode")
    private String winCode;

    @ColumnInfo(name = "boqItemNumber")
    private String boqItemNumber;

    @ColumnInfo(name = "milestoneBOQApprovedQuantity")
    private float approvedQuantity;

    @ColumnInfo(name = "etlExecutedQty")
    private float etlExecutedQty;

    @ColumnInfo(name = "executedQuantity")
    private float executedQuantity;

    // Getters and Setters for all fields

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(float approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public float getEtlExecutedQty() {
        return etlExecutedQty;
    }

    public void setEtlExecutedQty(float etlExecutedQty) {
        this.etlExecutedQty = etlExecutedQty;
    }

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(float executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    @Override
    public String toString() {
        return "MilestoneBoqQuantityEntity{" +
                "id=" + id +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", milestoneName='" + milestoneName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", approvedQuantity=" + approvedQuantity +
                ", etlExecutedQty=" + etlExecutedQty +
                ", executedQuantity=" + executedQuantity +
                '}';
    }
}
