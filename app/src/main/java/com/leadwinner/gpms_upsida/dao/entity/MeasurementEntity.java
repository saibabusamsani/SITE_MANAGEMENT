package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class MeasurementEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;

    private String measurementId;

    public boolean isDeviation() {
        return isDeviation;
    }

    public void setDeviation(boolean deviation) {
        isDeviation = deviation;
    }

    private boolean isDeviation;

    private long createdAt;

    private String gpsLocation;

    private float numbers;

    public float getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(float coefficient) {
        this.coefficient = coefficient;
    }

    private float coefficient;

    private float length;

    private float width;

    public float getDepth() {
        return depth;
    }

    public void setDepth(float depth) {
        this.depth = depth;
    }

    private float depth;
    private boolean isCheckedForPercentage;
    private float height;
    private String description;
    private int measurementsOrder;
    private float measurementsQuantity;
    private String lexpression;

    private String wexpression;

    private String hexpression;

    private String cexpression;

    private String boqMeasurementId;

    public String getBoqMeasurementId() {
        return boqMeasurementId;
    }

    public void setBoqMeasurementId(String boqMeasurementId) {
        this.boqMeasurementId = boqMeasurementId;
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

    private String nexpression;

    private List<DeviationEntityNew> mbRecordingBOQMeasurementDeviations;
    private List<DraftCommentsEntity> measurementCommentsEntities;
    private boolean hasComments;
    /**
     * colorCoding,isNewRecord and colorCodingReferenceNumber  properties are added
     */
    private String colorCoding;
    private String colorCodingReferenceNumber;
    //deviationsEntities is changed to mbRecordingBOQMeasurementDeviations
    private boolean isNewRecord;
    private float count;
    private float diameter;

    public boolean isCheckedForPercentage() {
        return isCheckedForPercentage;
    }

    public void setCheckedForPercentage(boolean checkedForPercentage) {
        isCheckedForPercentage = checkedForPercentage;
    }

    public void setId() {
        this.id = null;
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

    public List<DeviationEntityNew> getDeviationsEntities() {
        return mbRecordingBOQMeasurementDeviations;
    }

    public void setDeviationsEntities(List<DeviationEntityNew> deviationsEntities) {
        this.mbRecordingBOQMeasurementDeviations = deviationsEntities;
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

    public List<DraftCommentsEntity> getMeasurementCommentsEntities() {
        return measurementCommentsEntities;
    }

    public void setMeasurementCommentsEntities(List<DraftCommentsEntity> measurementCommentsEntities) {
        this.measurementCommentsEntities = measurementCommentsEntities;
    }

    public boolean isHasComments() {
        return hasComments;
    }

    public void setHasComments(boolean hasComments) {
        this.hasComments = hasComments;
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
        return "MeasurementEntity{" +
                "id='" + id + '\'' +
                ", measurementId='" + measurementId + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", numbers=" + numbers +
                ", length=" + length +
                ", width=" + width +
                ", height=" + height +
                ", description='" + description + '\'' +
                ", measurementsOrder=" + measurementsOrder +
                ", measurementsQuantity=" + measurementsQuantity +
                ", mbRecordingBOQMeasurementDeviations=" + mbRecordingBOQMeasurementDeviations +
                ", measurementCommentsEntities=" + measurementCommentsEntities +
                ", hasComments=" + hasComments +
                ", colorCoding='" + colorCoding + '\'' +
                ", colorCodingReferenceNumber='" + colorCodingReferenceNumber + '\'' +
                ", isNewRecord=" + isNewRecord +
                '}';
    }
}
