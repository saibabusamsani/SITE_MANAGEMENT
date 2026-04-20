package com.leadwinner.gpms_upsida.dao.entity;



import androidx.room.Entity;
import androidx.room.PrimaryKey;

    @Entity(tableName = "partialAdhocMeasurement")
    public class PartialAdhocMeasurementRoomEntity {

        @PrimaryKey(autoGenerate = true)
        private int id;

        private String measurementId;

        private String boqMeasurementId;

        private long createdAt;

        private String gpsLocation;

        private double numbers;

        private double length;

        private double breadth;

        private double height;

        private String description;

        private int measurementsOrder;

        private double measurementsQuantity;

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
    }


