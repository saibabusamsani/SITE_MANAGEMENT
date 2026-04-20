package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class LocationImagesDetailsEntity {

    @Embedded
    private InceptionLocationEntity inceptionLocationEntity;

    @Relation(parentColumn = "id",entityColumn = "imageId",entity = Images.class)
    public List<Images> images;

    public InceptionLocationEntity getInceptionLocationEntity() {
        return inceptionLocationEntity;
    }

    public void setInceptionLocationEntity(InceptionLocationEntity inceptionLocationEntity) {
        this.inceptionLocationEntity = inceptionLocationEntity;
    }

    public List<Images> getImages() {
        return images;
    }

    public void setImages(List<Images> images) {
        this.images = images;
    }
}
