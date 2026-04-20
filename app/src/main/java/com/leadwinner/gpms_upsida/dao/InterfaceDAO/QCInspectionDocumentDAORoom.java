package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;

import java.util.List;

@Dao
public interface QCInspectionDocumentDAORoom {
    @Insert
    void saveInspectionDocument(QCInspectionDocumentEntity documentEntity);

    @Query("SELECT * FROM qcInspectionDocument WHERE inspectionId = :inspectionId")
    List<QCInspectionDocumentEntity> loadInspectionDocument(String inspectionId);
}
