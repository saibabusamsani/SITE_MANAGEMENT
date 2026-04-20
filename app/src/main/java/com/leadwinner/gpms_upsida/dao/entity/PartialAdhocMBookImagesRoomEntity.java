package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "partialAdhocMBookImages")
public class PartialAdhocMBookImagesRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String mbookRecordingId;

    private long createdAt;

    private String gpsLocation;

    private String image;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMbookRecordingId() {
        return mbookRecordingId;
    }

    public void setMbookRecordingId(String mbookRecordingId) {
        this.mbookRecordingId = mbookRecordingId;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
