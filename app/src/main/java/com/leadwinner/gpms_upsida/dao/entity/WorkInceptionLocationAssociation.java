package com.leadwinner.gpms_upsida.dao.entity;


import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class WorkInceptionLocationAssociation {

    @Embedded
    WorkInceptionEntity workInceptionEntity;
    @Relation(
            parentColumn = "id",
            entityColumn = "inceptionParentId",
            entity = InceptionLocationEntity.class)
    public List<LocationImagesDetailsEntity> inceptionLocationEntities;


    public WorkInceptionEntity getWorkInceptionEntity() {
        return workInceptionEntity;
    }

    public void setWorkInceptionEntity(WorkInceptionEntity workInceptionEntity) {
        this.workInceptionEntity = workInceptionEntity;
    }

    public List<LocationImagesDetailsEntity> getInceptionLocationEntities() {
        return inceptionLocationEntities;
    }

    public void setInceptionLocationEntities(List<LocationImagesDetailsEntity> inceptionLocationEntities) {
        this.inceptionLocationEntities = inceptionLocationEntities;
    }
}
