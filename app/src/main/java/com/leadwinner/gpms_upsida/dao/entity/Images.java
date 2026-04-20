package com.leadwinner.gpms_upsida.dao.entity;

import static androidx.room.ForeignKey.RESTRICT;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.sql.Blob;

@Entity
public class Images implements Serializable {
    @ColumnInfo
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo
    @ForeignKey(parentColumns = "id",childColumns = "locationId",entity =InceptionLocationEntity.class,
            onDelete = RESTRICT, onUpdate = RESTRICT, deferred = true)
    private Long imageId;
    @ColumnInfo
    private String imageRefrenceNumber;
    @ColumnInfo
    private String imageFileName;
    @ColumnInfo
    private String imageFileNameInStorage;
    @ColumnInfo
    private String referenceNumber;
    @ColumnInfo
    private String winCode;

    public int getId() {
        return id;
    }

    public Long getImageId() {
        return imageId;
    }

    public void setImageId(Long imageId) {
        this.imageId = imageId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageRefrenceNumber() {
        return imageRefrenceNumber;
    }

    public void setImageRefrenceNumber(String imageRefrenceNumber) {
        this.imageRefrenceNumber = imageRefrenceNumber;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public void setImageFileName(String imageFileName) {
        this.imageFileName = imageFileName;
    }

    public String getImageFileNameInStorage() {
        return imageFileNameInStorage;
    }

    public void setImageFileNameInStorage(String imageFileNameInStorage) {
        this.imageFileNameInStorage = imageFileNameInStorage;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }
}
