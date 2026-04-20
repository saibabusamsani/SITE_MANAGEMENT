package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "adhocMeasurement")
public class AdhocMeasurementEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id; // Maps to "_id" column

    private String measurementId; // Maps to "measurementId" column
    private String boqMeasurementId; // Maps to "boqMeasurementId" column
    private long createdAt; // Maps to "createdAt" column
    private String gpsLocation; // Maps to "gpsLocation" column
    private double numbers; // Maps to "numbers" column
    private double length; // Maps to "length" column
    private double count; // Maps to "count" column
    private double breadth; // Maps to "breadth" column
    private double diameter; // Maps to "diameter" column
    private double height; // Maps to "height" column
    private String description; // Maps to "description" column
    private int measurementsOrder; // Maps to "measurementsOrder" column
    private double measurementsQuantity; // Maps to "measurementsQuantity" column

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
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

    public double getNumbers() {
        return numbers;
    }

    public void setNumbers(double numbers) {
        this.numbers = numbers;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getCount() {
        return count;
    }

    public void setCount(double count) {
        this.count = count;
    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    public double getDiameter() {
        return diameter;
    }

    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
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

    public double getMeasurementsQuantity() {
        return measurementsQuantity;
    }

    public void setMeasurementsQuantity(double measurementsQuantity) {
        this.measurementsQuantity = measurementsQuantity;
    }
}
