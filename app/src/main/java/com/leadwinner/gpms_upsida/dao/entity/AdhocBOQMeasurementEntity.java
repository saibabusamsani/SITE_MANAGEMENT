package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

@Entity(tableName = "adhocBOQMeasurement")
public class AdhocBOQMeasurementEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;

    private String boqMeasurementId;

    private String boqId;// value is setting for boqItemNumber

    private String boqName;
    private String mbookRecordingId;
    //for adhoc works
    private int units;
    private float measuredQuantity;
    private float deviationsAddition;
    private float deductionQuantity;
    private int uomId;
    private String uomName;

    private float deviationsDeduction;

    @Ignore
    private List<MeasurementEntity> MeasurementsList;

    public List<MeasurementEntity> getMeasurementsList() {
        return MeasurementsList;
    }

    public void setMeasurementsList(List<MeasurementEntity> measurementsList) {
        MeasurementsList = measurementsList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBoqMeasurementId() {
        return boqMeasurementId;
    }

    public void setBoqMeasurementId(String boqMeasurementId) {
        this.boqMeasurementId = boqMeasurementId;
    }

    public String getBoqId() {
        return boqId;
    }

    public void setBoqId(String boqId) {
        this.boqId = boqId;
    }

    public String getBoqName() {
        return boqName;
    }

    public void setBoqName(String boqName) {
        this.boqName = boqName;
    }

    public String getMbookRecordingId() {
        return mbookRecordingId;
    }

    public void setMbookRecordingId(String mbookRecordingId) {
        this.mbookRecordingId = mbookRecordingId;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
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

    public float getDeductionQuantity() {
        return deductionQuantity;
    }

    public void setDeductionQuantity(float deductionQuantity) {
        this.deductionQuantity = deductionQuantity;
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

    public float getDeviationsDeduction() {
        return deviationsDeduction;
    }

    public void setDeviationsDeduction(float deviationsDeduction) {
        this.deviationsDeduction = deviationsDeduction;
    }
}
