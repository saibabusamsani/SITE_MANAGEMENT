package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "measurement")
public class MeasurementRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "measurementId")
    private String measurementId;

    @ColumnInfo(name = "boqMeasurementId")
    private String boqMeasurementId;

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

    @ColumnInfo(name = "measurementsQuantity")
    private double measurementsQuantity;

    @ColumnInfo(name = "colorCodeRefNumber")
    private String colorCodeRefNumber;

    @ColumnInfo(name = "colorCoding")
    private String colorCoding;

    @ColumnInfo(name = "isNewRecord")
    private int isNewRecord = 0; // Default value of 0

    @ColumnInfo(name = "diameter")
    private String diameter;

    @ColumnInfo(name = "count")
    private String count;

    @ColumnInfo(name = "isCheckedForPercentage")
    private int isCheckedForPercentage = 0; // Default value of 0

    @ColumnInfo(name = "lexpression")
    private String lexpression;

    @ColumnInfo(name = "wexpression")
    private String wexpression;

    @ColumnInfo(name = "hexpression")
    private String hexpression;

    @ColumnInfo(name = "cexpression")
    private String cexpression;

    @ColumnInfo(name = "nexpression")
    private String nexpression;

    @ColumnInfo(name = "coefficient")
    private double coefficient;

    @ColumnInfo(name = "isDeviation")
    private int isDeviation;

    // Getters and Setters

    public long getId() {
        return _id;
    }

    public void setId(long _id) {
        this._id = _id;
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

    public double getMeasurementsQuantity() {
        return measurementsQuantity;
    }

    public void setMeasurementsQuantity(double measurementsQuantity) {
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

    public double getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(double coefficient) {
        this.coefficient = coefficient;
    }

    public int getIsDeviation() {
        return isDeviation;
    }

    public void setIsDeviation(int isDeviation) {
        this.isDeviation = isDeviation;
    }
}
