package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
@Entity(tableName = "milestoneInspectionImages")
public class MilestoneInspectionImagesEntity implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "milestoneId")
    private String milestoneId;

    @ColumnInfo(name = "imageFileName")
    private String imageFileName;

    @ColumnInfo(name = "imageType")
    private int imageType;

    // Getters and Setters

    public long getId() {
        return _id;
    }

    public void setId(long _id) {
        this._id = _id;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public void setImageFileName(String imageFileName) {
        this.imageFileName = imageFileName;
    }

    public int getImageType() {
        return imageType;
    }

    public void setImageType(int imageType) {
        this.imageType = imageType;
    }
}
