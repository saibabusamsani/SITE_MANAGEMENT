package com.leadwinner.gpms_upsida.dao.entity;


import static androidx.room.ForeignKey.RESTRICT;

import android.graphics.Bitmap;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.android.gms.maps.model.LatLng;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 11/04/2017.
 */
@Entity
public class InceptionLocationEntity implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo
    @ForeignKey(parentColumns = "id", childColumns = "inceptionParentId", entity = WorkInceptionEntity.class, onDelete = RESTRICT, onUpdate = RESTRICT, deferred = true)
    private Long inceptionParentId;
    @ColumnInfo
    private long createdAt;
    @Ignore
    private LatLng latLng;
    @ColumnInfo
    private String gpsLocation;
    @ColumnInfo
    private int sequence;

    public float getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(float accuracy) {
        this.accuracy = accuracy;
    }

    @ColumnInfo
    private float accuracy;
    @Ignore
    private List<ImageEntity> fieldImages;
    @ColumnInfo
    private String imageIdentificationReferenceNumber;
    @ColumnInfo
    private List<String> imageFileNames;        //For visualization
    @ColumnInfo
    private String gpsAddress;      //For visualization
    @ColumnInfo
    private String winCode;
    @ColumnInfo
    private String referenceNumber;
    @ColumnInfo
    private List<String> imageName;
    @Ignore
    private List<Images> images;
    @Ignore
    private List<Bitmap> bitmaps;

    public List<Bitmap> getBitmaps() {
        return bitmaps;
    }

    public List<String> getImageName() {
        return imageName;
    }

    public void setImageName(List<String> imageName) {
        this.imageName = imageName;
    }

    public void setBitmaps(List<Bitmap> bitmaps) {
        this.bitmaps = bitmaps;
    }

    public List<Images> getImages() {
        return images;
    }

    public void setImages(List<Images> images) {
        this.images = images;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Long getInceptionParentId() {
        return inceptionParentId;
    }

    public void setInceptionParentId(Long inceptionParentId) {
        this.inceptionParentId = inceptionParentId;
    }

    public void setGpsAddress(String gpsAddress) {
        this.gpsAddress = gpsAddress;
    }

    public int getId() {
        return id;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public LatLng getLatLng() {
        return latLng;
    }

    public void setLatLng(LatLng latLng) {
        this.latLng = latLng;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }


    public List<ImageEntity> getFieldImages() {
        return fieldImages;
    }

    public void setFieldImages(List<ImageEntity> fieldImages) {
        this.fieldImages = fieldImages;
    }

    public String getImageIdentificationReferenceNumber() {
        return imageIdentificationReferenceNumber;
    }

    public void setImageIdentificationReferenceNumber(String imageIdentificationReferenceNumber) {
        this.imageIdentificationReferenceNumber = imageIdentificationReferenceNumber;
    }

    public List<String> getImageFileNames() {
        return imageFileNames;
    }

    public void setImageFileNames(List<String> imageFileNames) {
        this.imageFileNames = imageFileNames;
    }

    public String getGpsAddress() {
        return gpsAddress;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }
}
