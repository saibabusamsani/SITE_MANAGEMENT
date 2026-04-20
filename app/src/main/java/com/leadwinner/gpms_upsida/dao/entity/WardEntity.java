package com.leadwinner.gpms_upsida.dao.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

/**
 * Created by Chandana Dara on 2/15/2017.
 */

@Entity(tableName = "wardroomdata")
public class WardEntity implements Serializable {
    @ColumnInfo(name ="WardId")
    @PrimaryKey
    @NonNull
    private String wardCode;
    @ColumnInfo(name = "Name")
    private String wardName;
    @ColumnInfo(name = "UlbId")
    private String ulbCode;

    public void setTotalWorks(int totalWorks) {
        this.totalWorks = totalWorks;
    }

    public void setLocalitiesCount(int localitiesCount) {
        this.localitiesCount = localitiesCount;
    }

    public void setNotStarted(int notStarted) {
        this.notStarted = notStarted;
    }

    public void setInprogress(int inprogress) {
        this.inprogress = inprogress;
    }

    public void setIntialized(int intialized) {
        this.intialized = intialized;
    }

    public void setOnhold(int onhold) {
        this.onhold = onhold;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public void setRemainingAmount(double remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    @ColumnInfo
    private int totalWorks;
    @ColumnInfo
    private int localitiesCount;
    @ColumnInfo
    private int notStarted;
    @ColumnInfo
    private int inprogress;
    @ColumnInfo
    private int intialized;
    @ColumnInfo
    private int onhold;
    @ColumnInfo
    private double executedAmount;
    @ColumnInfo
    private double remainingAmount;
    @ColumnInfo
    private double approvedAmount;
    @ColumnInfo
    private float percentage;

    public int getTotalWorks() {
        return totalWorks;
    }

    public int getLocalitiesCount() {
        return localitiesCount;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getInprogress() {
        return inprogress;
    }

    public int getIntialized() {
        return intialized;
    }

    public int getOnhold() {
        return onhold;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public float getPercentage() {
        return percentage;
    }

    public String getWardCode() {
        return wardCode;
    }

    public void setWardCode(String wardCode) {
        this.wardCode = wardCode;
    }

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    @Override
    public String toString() {
        return "WardEntity{" +
                "wardCode='" + wardCode + '\'' +
                ", wardName='" + wardName + '\'' +
                ", ulbCode='" + ulbCode + '\'' +
                '}';
    }
}
