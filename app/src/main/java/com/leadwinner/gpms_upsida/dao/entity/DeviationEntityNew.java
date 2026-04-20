package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class DeviationEntityNew implements Serializable {

    private int id;

    private static final long serialVersionUID = 1L;

    private String measurementId;

    private String deviationId;

    private long createdAt;

    private String gpsLocation;

    private float numbers;

    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
    }

    public float getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(float coefficient) {
        this.coefficient = coefficient;
    }

    private float coefficient;

    private float length;

    private float width;

    private float height;

    private float deviationQuantity;

    private String description;

    private int measurementsOrder;

    private String lexpression;

    private String wexpression;

    private String hexpression;

    private String cexpression;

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

    private String nexpression;

    /**
     * colorCoding,isNewRecord and colorCodingReferenceNumber  properties are added
     */
    private String colorCoding;

    private String colorCodingReferenceNumber;

    private boolean isNewRecord;

    private float count;

    private float diameter;

    public String getDeviationId() {
        return deviationId;
    }

    public void setDeviationId(String deviationId) {
        this.deviationId = deviationId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public float getDeviationQuantity() {
        return deviationQuantity;
    }

    public void setDeviationQuantity(float deviationQuantity) {
        this.deviationQuantity = deviationQuantity;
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

    public String getColorCoding() {
        return colorCoding;
    }

    public void setColorCoding(String colorCoding) {
        this.colorCoding = colorCoding;
    }

    public String getColorCodingReferenceNumber() {
        return colorCodingReferenceNumber;
    }

    public void setColorCodingReferenceNumber(String colorCodingReferenceNumber) {
        this.colorCodingReferenceNumber = colorCodingReferenceNumber;
    }

    public boolean isNewRecord() {
        return isNewRecord;
    }

    public void setIsNewRecord(boolean isNewRecord) {
        this.isNewRecord = isNewRecord;
    }

    public float getCount() {
        return count;
    }

    public void setCount(float count) {
        this.count = count;
    }

    public float getDiameter() {
        return diameter;
    }

    public void setDiameter(float diameter) {
        this.diameter = diameter;
    }

    @Override
    public String toString() {
        return "DeviationEntityNew{" +
                "deviationId='" + deviationId + '\'' +
                ", id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", numbers=" + numbers +
                ", length=" + length +
                ", width=" + width +
                ", height=" + height +
                ", deviationQuantity=" + deviationQuantity +
                ", description='" + description + '\'' +
                ", measurementsOrder=" + measurementsOrder +
                ", colorCoding='" + colorCoding + '\'' +
                ", colorCodingReferenceNumber='" + colorCodingReferenceNumber + '\'' +
                ", isNewRecord=" + isNewRecord +
                '}';
    }
}
