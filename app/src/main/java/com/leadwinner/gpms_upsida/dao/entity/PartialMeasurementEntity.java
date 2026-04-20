package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "partialMeasurement")
public class PartialMeasurementEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int _id;

    private String measurementId;
    private String id;
    private String boqMeasurementId;
    private long createdAt;
    private String gpsLocation;
    private float numbers;
    private float length;
    private float breadth;
    private float height;
    private String description;
    private int measurementsOrder;
    private float measurementsQuantity;
    private String colorCodeRefNumber;
    private String colorCoding;
    private int isNewRecord; // 0 or 1
    private int hasComments; // 0 or 1
    private String diameter;
    private String count;
    private int isCheckedForPercentage; // 0 or 1
    private String lexpression;
    private String wexpression;
    private String hexpression;
    private String cexpression;
    private String nexpression;
    private float coefficient;
    private int isDeviation; // 0 or 1

    // Getters and Setters

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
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

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public float getNumbers() {
        return numbers;
    }

    public void setNumbers(float numbers) {
        this.numbers = numbers;
    }

    public float getLength() {
        return length;
    }

    public void setLength(float length) {
        this.length = length;
    }

    public float getBreadth() {
        return breadth;
    }

    public void setBreadth(float breadth) {
        this.breadth = breadth;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMeasurementsOrder() {
        return measurementsOrder;
    }

    public void setMeasurementsOrder(int measurementsOrder) {
        this.measurementsOrder = measurementsOrder;
    }

    public float getMeasurementsQuantity() {
        return measurementsQuantity;
    }

    public void setMeasurementsQuantity(float measurementsQuantity) {
        this.measurementsQuantity = measurementsQuantity;
    }

    public String getColorCodeRefNumber() {
        return colorCodeRefNumber;
    }

    public void setColorCodeRefNumber(String colorCodeRefNumber) {
        this.colorCodeRefNumber = colorCodeRefNumber;
    }

    public String getColorCoding() {
        return colorCoding;
    }

    public void setColorCoding(String colorCoding) {
        this.colorCoding = colorCoding;
    }

    public int getIsNewRecord() {
        return isNewRecord;
    }

    public void setIsNewRecord(int isNewRecord) {
        this.isNewRecord = isNewRecord;
    }

    public int getHasComments() {
        return hasComments;
    }

    public void setHasComments(int hasComments) {
        this.hasComments = hasComments;
    }

    public String getDiameter() {
        return diameter;
    }

    public void setDiameter(String diameter) {
        this.diameter = diameter;
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public int getIsCheckedForPercentage() {
        return isCheckedForPercentage;
    }

    public void setIsCheckedForPercentage(int isCheckedForPercentage) {
        this.isCheckedForPercentage = isCheckedForPercentage;
    }

    public String getLexpression() {
        return lexpression;
    }

    public void setLexpression(String lexpression) {
        this.lexpression = lexpression;
    }

    public String getWexpression() {
        return wexpression;
    }

    public void setWexpression(String wexpression) {
        this.wexpression = wexpression;
    }

    public String getHexpression() {
        return hexpression;
    }

    public void setHexpression(String hexpression) {
        this.hexpression = hexpression;
    }

    public String getCexpression() {
        return cexpression;
    }

    public void setCexpression(String cexpression) {
        this.cexpression = cexpression;
    }

    public String getNexpression() {
        return nexpression;
    }

    public void setNexpression(String nexpression) {
        this.nexpression = nexpression;
    }

    public float getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(float coefficient) {
        this.coefficient = coefficient;
    }

    public int getIsDeviation() {
        return isDeviation;
    }

    public void setIsDeviation(int isDeviation) {
        this.isDeviation = isDeviation;
    }

}
