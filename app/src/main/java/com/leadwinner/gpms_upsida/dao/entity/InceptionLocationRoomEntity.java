package com.leadwinner.gpms_upsida.dao.entity;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "inceptionLocations")
public class InceptionLocationRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String referenceNumber;

    private String imageIdentificationReferenceNumber;

    private String accuracy;

    private int sequence;

    private long createdAt;

    private String gpsLocation;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getImageIdentificationReferenceNumber() {
        return imageIdentificationReferenceNumber;
    }

    public void setImageIdentificationReferenceNumber(String imageIdentificationReferenceNumber) {
        this.imageIdentificationReferenceNumber = imageIdentificationReferenceNumber;
    }

    public String getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(String accuracy) {
        this.accuracy = accuracy;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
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
}


