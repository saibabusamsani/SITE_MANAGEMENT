package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "boqMeasurement")
public class BoqMeasurementRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long id;

    private String boqMeasurementId;
    private String mbookRecordingId;
    private String boqId;
    private String boqItemNumber;
    private String aliasName;
    private Integer uomId;
    private String uomName;
    private String boqItemDescription;
    private double measuredQuantity;
    private double deviationsAddition;
    private double deviationsDeduction;
    private Integer serialNo;
    private Integer isNewBOQ;
    private String referenceNumber;
    private String milestoneNumber;
    private double tempExecutedQuantity;
    private double checkedPercentage;

    // Getters and setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBoqMeasurementId() {
        return boqMeasurementId;
    }

    public void setBoqMeasurementId(String boqMeasurementId) {
        this.boqMeasurementId = boqMeasurementId;
    }

    public String getMbookRecordingId() {
        return mbookRecordingId;
    }

    public void setMbookRecordingId(String mbookRecordingId) {
        this.mbookRecordingId = mbookRecordingId;
    }

    public String getBoqId() {
        return boqId;
    }

    public void setBoqId(String boqId) {
        this.boqId = boqId;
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

    public Integer getUomId() {
        return uomId;
    }

    public void setUomId(Integer uomId) {
        this.uomId = uomId;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getBoqItemDescription() {
        return boqItemDescription;
    }

    public void setBoqItemDescription(String boqItemDescription) {
        this.boqItemDescription = boqItemDescription;
    }

    public double getMeasuredQuantity() {
        return measuredQuantity;
    }

    public void setMeasuredQuantity(double measuredQuantity) {
        this.measuredQuantity = measuredQuantity;
    }

    public double getDeviationsAddition() {
        return deviationsAddition;
    }

    public void setDeviationsAddition(double deviationsAddition) {
        this.deviationsAddition = deviationsAddition;
    }

    public double getDeviationsDeduction() {
        return deviationsDeduction;
    }

    public void setDeviationsDeduction(double deviationsDeduction) {
        this.deviationsDeduction = deviationsDeduction;
    }

    public Integer getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(Integer serialNo) {
        this.serialNo = serialNo;
    }

    public Integer getIsNewBOQ() {
        return isNewBOQ;
    }

    public void setIsNewBOQ(Integer isNewBOQ) {
        this.isNewBOQ = isNewBOQ;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public double getTempExecutedQuantity() {
        return tempExecutedQuantity;
    }

    public void setTempExecutedQuantity(double tempExecutedQuantity) {
        this.tempExecutedQuantity = tempExecutedQuantity;
    }

    public double getCheckedPercentage() {
        return checkedPercentage;
    }

    public void setCheckedPercentage(double checkedPercentage) {
        this.checkedPercentage = checkedPercentage;
    }
}
