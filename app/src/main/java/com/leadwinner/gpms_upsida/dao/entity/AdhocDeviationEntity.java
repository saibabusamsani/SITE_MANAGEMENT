package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "adhocDeviation")
public class AdhocDeviationEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String deviationId;

    private String measurementId;

    private long createdAt;

    private String gpsLocation;

    private float numbers;

    private float length;

    private float breadth;

    private float height;

    private String description;

    private int measurementsOrder;

    private float deviationQuantity;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDeviationId() {
        return deviationId;
    }

    public void setDeviationId(String deviationId) {
        this.deviationId = deviationId;
    }

    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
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

    public float getDeviationQuantity() {
        return deviationQuantity;
    }

    public void setDeviationQuantity(float deviationQuantity) {
        this.deviationQuantity = deviationQuantity;
    }

}
