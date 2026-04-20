package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 12/09/2016.
 */
@Entity
public class ImageEntity implements Serializable {
    @ColumnInfo
    @PrimaryKey
    private int id;
    @ColumnInfo
    private long createdAt;
    @ColumnInfo
    private String gpsLocation;
    @ColumnInfo
    private String gpsAddress;
    @ColumnInfo
    private String image;
    @ColumnInfo
    private String employeeId;
    @ColumnInfo
    private String contractorId;
    @Ignore
    private List<String> imagesList;

    @ColumnInfo
    private int locationId;
    @ColumnInfo
    private Long dprId;

    public Long getDprId() {
        return dprId;
    }

    public void setDprId(Long dprId) {
        this.dprId = dprId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }


    public List<String> getImagesList() {
        return imagesList;
    }

    public void setImagesList(List<String> imagesList) {
        this.imagesList = imagesList;
    }

    public String getGpsAddress() {
        return gpsAddress;
    }

    public void setGpsAddress(String gpsAddress) {
        this.gpsAddress = gpsAddress;
    }

    public String getContractorId() {
        return contractorId;
    }

    public void setContractorId(String contractorId) {
        this.contractorId = contractorId;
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

    @Override
    public String toString() {
        return "ImageEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", gpsAddress='" + gpsAddress + '\'' +
                ", image='" + image + '\'' +
                ", imagesList='" + imagesList + '\'' +
                ", employeeId='" + employeeId + '\'' +
                '}';
    }


}
