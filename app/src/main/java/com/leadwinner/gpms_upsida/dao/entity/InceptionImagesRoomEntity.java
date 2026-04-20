package com.leadwinner.gpms_upsida.dao.entity;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "inceptionImages")
public class InceptionImagesRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String imageIdentificationReferenceNumber;

    private String imageFileName;

    private String imageFileNameInStorage;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageIdentificationReferenceNumber() {
        return imageIdentificationReferenceNumber;
    }

    public void setImageIdentificationReferenceNumber(String imageIdentificationReferenceNumber) {
        this.imageIdentificationReferenceNumber = imageIdentificationReferenceNumber;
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
}


