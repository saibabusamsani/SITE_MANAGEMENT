package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
@Entity(tableName = "partialBOQMeasurement")
public class PartialBOQMeasurementEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int _id;
    private String boqMeasurementId;
    private String id;
    private String mbookRecordingId;
    private String boqId;
    private String boqItemNumber;
    private String aliasName;
    private Integer uomId;
    private String uomName;
    private String boqItemDescription;
    private Float measuredQuantity;
    private Float deviationsAddition;
    private Float deviationsDeduction;
    private Integer isMeasured;
    private Integer serialNo;
    private Integer isNewBOQ;
    private String referenceNumber;
    private String milestoneNumber;
    private Float checkedPercentage;
    private Integer units;
    private Integer approvedQuantity;

    // Getters and Setters

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getBoqMeasurementId() {
        return boqMeasurementId;
    }

    public void setBoqMeasurementId(String boqMeasurementId) {
        this.boqMeasurementId = boqMeasurementId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public Float getMeasuredQuantity() {
        return measuredQuantity;
    }

    public void setMeasuredQuantity(Float measuredQuantity) {
        this.measuredQuantity = measuredQuantity;
    }

    public Float getDeviationsAddition() {
        return deviationsAddition;
    }

    public void setDeviationsAddition(Float deviationsAddition) {
        this.deviationsAddition = deviationsAddition;
    }

    public Float getDeviationsDeduction() {
        return deviationsDeduction;
    }

    public void setDeviationsDeduction(Float deviationsDeduction) {
        this.deviationsDeduction = deviationsDeduction;
    }

    public Integer getIsMeasured() {
        return isMeasured;
    }

    public void setIsMeasured(Integer isMeasured) {
        this.isMeasured = isMeasured;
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

    public Float getCheckedPercentage() {
        return checkedPercentage;
    }

    public void setCheckedPercentage(Float checkedPercentage) {
        this.checkedPercentage = checkedPercentage;
    }

    public Integer getUnits() {
        return units;
    }

    public void setUnits(Integer units) {
        this.units = units;
    }

    public Integer getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(Integer approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }
}
