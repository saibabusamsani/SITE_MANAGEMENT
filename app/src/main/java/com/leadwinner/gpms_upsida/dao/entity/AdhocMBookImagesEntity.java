package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "adhocMBookImages")
public class AdhocMBookImagesEntity implements Serializable {


    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    @PrimaryKey(autoGenerate = true)
    private int _id;

    private String mbookRecordingId;

    private long createdAt;

    private String gpsLocation;

    private String image;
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
