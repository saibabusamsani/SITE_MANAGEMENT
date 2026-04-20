package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "partialAdhocDeviation")
public class PartialAdhocDeviationRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "deviationId")
    private String deviationId;

    @ColumnInfo(name = "measurementId")
    private String measurementId;

    @ColumnInfo(name = "createdAt")
    private long createdAt;

    @ColumnInfo(name = "gpsLocation")
    private String gpsLocation;

    @ColumnInfo(name = "numbers")
    private double numbers;

    @ColumnInfo(name = "length")
    private double length;

    @ColumnInfo(name = "breadth")
    private double breadth;

    @ColumnInfo(name = "height")
    private double height;

    @ColumnInfo(name = "description")
    private String description;

    @ColumnInfo(name = "measurementsOrder")
    private int measurementsOrder;

    @ColumnInfo(name = "deviationQuantity")
    private double deviationQuantity;

    // Getters and Setters

    public long getId() {
        return _id;
    }

    public void setId(long _id) {
        this._id = _id;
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

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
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

    public double getDeviationQuantity() {
        return deviationQuantity;
    }

    public void setDeviationQuantity(double deviationQuantity) {
        this.deviationQuantity = deviationQuantity;
    }
}
