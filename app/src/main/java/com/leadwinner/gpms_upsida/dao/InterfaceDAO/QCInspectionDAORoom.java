package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;

import java.util.List;

@Dao
public interface QCInspectionDAORoom {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveQCInspection(QCInspectionEntity qcInspection);

    @Query("SELECT * FROM qcInspection  WHERE syncStatus = :syncStatus")
    List<QCInspectionEntity> loadAllQCInspections(int syncStatus);


    @Query("SELECT * FROM qcInspection WHERE referenceNumber = :referenceNumber")
    QCInspectionEntity getQCInspectionByReference(String referenceNumber);

    @Query("DELETE FROM qcInspection WHERE referenceNumber = :referenceNumber")
    void deleteQCInspectionByReference(String referenceNumber);

//    @Query("SELECT * FROM qcInspection WHERE syncStatus = :syncStatus")
//    List<QCInspectionEntity> loadInspectionsBySyncStatus(String syncStatus);

    @Query("SELECT * FROM qcInspection  WHERE syncStatus = :syncStatus AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<QCInspectionEntity> filteredQCInspections(int syncStatus, String employeeId);

    @Query("UPDATE qcInspection SET syncStatus = :syncStatus WHERE referenceNumber = :referenceNumber")
    void updateSyncStatus(String referenceNumber, int syncStatus);

}
