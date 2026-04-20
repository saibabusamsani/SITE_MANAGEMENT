package com.leadwinner.gpms_upsida.dao;

import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.Relation;

import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;

import java.util.List;
@Entity
public class DPREntityHelper  {
    @Embedded
    private DPRFormEntity dprFormEntity;

    @Relation(parentColumn = "winCodeNumber", entityColumn = "dprId", entity = DPRImageEntity.class)
    private List<DPRImageEntity> imageEntities;

    public DPRFormEntity getDprFormEntity() {
        return dprFormEntity;
    }

    public void setDprFormEntity(DPRFormEntity dprFormEntity) {
        this.dprFormEntity = dprFormEntity;
    }

    public List<DPRImageEntity> getImageEntities() {
        return imageEntities;
    }

    public void setImageEntities(List<DPRImageEntity> imageEntities) {
        this.imageEntities = imageEntities;
    }
}
