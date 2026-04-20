package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.QCInspectionChecklistEntity;

import java.util.List;

@Dao
public interface QCInspectionChecklistDAORoom {

    @Insert
    void saveInspectionChecklist(QCInspectionChecklistEntity checklists);

    @Query("SELECT * FROM qcInspectionChecklist WHERE inspectionId = :inspectionId")
    List<QCInspectionChecklistEntity> loadInspectionChecklist(String inspectionId);
}
