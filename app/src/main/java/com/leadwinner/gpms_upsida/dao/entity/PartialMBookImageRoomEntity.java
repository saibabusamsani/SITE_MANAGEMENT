package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "partialMBookImages")
public class PartialMBookImageRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "mbookRecordingId")
    private String mbookRecordingId;

    @ColumnInfo(name = "createdAt")
    private long createdAt;

    @ColumnInfo(name = "gpsLocation")
    private String gpsLocation;

    @ColumnInfo(name = "image")
    private String image;

    @ColumnInfo(name = "employeeId")
    private String employeeId;

    // Getters and Setters

    public long getId() {
        return _id;
    }

    public void setId(long _id) {
        this._id = _id;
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

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}

