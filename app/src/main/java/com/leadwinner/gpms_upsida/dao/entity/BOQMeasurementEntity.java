package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class BOQMeasurementEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    private String boqMeasurementId;

    private String boqId;// value is setting for boqItemNumber

    private String boqName;
    //for adhoc works
    private int units;
    private float measuredQuantity;
    private float deviationsAddition;
    private float deductionQuantity; //daviationDeduction changed to deductionQuantity
    private List<MeasurementEntity> mbRecordingBOQMeasurements; //measurementsList changed to mbRecordingBOQMeasurements
    private double checkedPercentage;
    private float approvedQuantity;
    //for check measurement
    private String boqItemNumber;
    private String shortName;
    private boolean isNewBOQ;
    private int uomId;
    private String uomName;
    private String boqItemDescription;
    private int isMeasured;
    private int serialNo;
    private String referenceNumber;     //For unapproved boqs
    private String adhocUOMName;
    private String milestoneNumber;
    private double tempExecutedQuantity;

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(float executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    private float executedQuantity;

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public double getCheckedPercentage() {
        return checkedPercentage;
    }

    public void setCheckedPercentage(double checkedPercentage) {
        this.checkedPercentage = checkedPercentage;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(float approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public void setId() {
        this.id = null;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBoqMeasurementId() {
        return boqMeasurementId;
    }

    public void setBoqMeasurementId(String boqMeasurementId) {
        this.boqMeasurementId = boqMeasurementId;
    }

    public String getBoqId() {
        return boqItemNumber;
    }

    public void setBoqId(String boqId) {
        this.boqItemNumber = boqId;
    }

    public String getBoqName() {
        return boqName;
    }

    public void setBoqName(String boqName) {
        this.boqName = boqName;
    }

    public float getMeasuredQuantity() {
        return measuredQuantity;
    }

    public void setMeasuredQuantity(float measuredQuantity) {
        this.measuredQuantity = measuredQuantity;
    }

    public float getDeviationsAddition() {
        return deviationsAddition;
    }

    public void setDeviationsAddition(float deviationsAddition) {
        this.deviationsAddition = deviationsAddition;
    }

    public float getDeviationsDeduction() {
        return deductionQuantity;
    }

    public void setDeviationsDeduction(float deviationsDeduction) {
        this.deductionQuantity = deviationsDeduction;
    }

    public List<MeasurementEntity> getMeasurementsList() {
        return mbRecordingBOQMeasurements;
    }

    public void setMeasurementsList(List<MeasurementEntity> measurementsList) {
        this.mbRecordingBOQMeasurements = measurementsList;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public String getAliasName() {
        return shortName;
    }

    public void setAliasName(String aliasName) {
        this.shortName = aliasName;
    }

    public boolean isNewBOQ() {
        return isNewBOQ;
    }

    public void setIsNewBOQ(boolean isNewBOQ) {
        this.isNewBOQ = isNewBOQ;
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

    public String getBoqItemDescription() {
        return boqItemDescription;
    }

    public void setBoqItemDescription(String boqItemDescription) {
        this.boqItemDescription = boqItemDescription;
    }

    public int getIsMeasured() {
        return isMeasured;
    }

    public void setIsMeasured(int isMeasured) {
        this.isMeasured = isMeasured;
    }

    public long getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getAdhocUOMName() {
        return adhocUOMName;
    }

    public void setAdhocUOMName(String adhocUOMName) {
        this.adhocUOMName = adhocUOMName;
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

    @Override
    public String toString() {
        return "BOQMeasurementEntity{" +
                "id='" + id + '\'' +
                ", boqMeasurementId='" + boqMeasurementId + '\'' +
                ", boqId='" + boqId + '\'' +
                ", boqName='" + boqName + '\'' +
                ", measuredQuantity=" + measuredQuantity +
                ", deviationsAddition=" + deviationsAddition +
                ", deductionQuantity=" + deductionQuantity +
                ", mbRecordingBOQMeasurements=" + mbRecordingBOQMeasurements +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", shortName='" + shortName + '\'' +
                ", isNewBOQ=" + isNewBOQ +
                ", uomId=" + uomId +
                ", uomName='" + uomName + '\'' +
                ", boqItemDescription='" + boqItemDescription + '\'' +
                ", isMeasured=" + isMeasured +
                ", serialNo=" + serialNo +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", adhocUOMName='" + adhocUOMName + '\'' +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", tempExecutedQuantity=" + tempExecutedQuantity +
                '}';
    }
}
