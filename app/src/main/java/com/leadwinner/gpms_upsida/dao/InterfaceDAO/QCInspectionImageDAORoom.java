package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.QCInspectionImageEntity;

import java.util.List;

@Dao
public interface QCInspectionImageDAORoom {
    @Insert
    void saveQCInspectionImage(QCInspectionImageEntity qcInspectionImageEntity);

    @Query("SELECT * FROM qcInspectionImage WHERE inspectionId = :referenceNumber")
    List<QCInspectionImageEntity> loadQCInspectionImage(String referenceNumber);
}
