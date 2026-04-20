package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMeasurementRoomEntity;

import java.util.List;

@Dao
public interface PartialAdhocMeasurementRoomDAO {
    @Insert
    void insert(PartialAdhocMeasurementRoomEntity measurement);

    @Insert
    void insertAll(List<PartialAdhocMeasurementRoomEntity> measurements);

    @Query("SELECT * FROM partialAdhocMeasurement WHERE boqMeasurementId = :boqMeasurementId")
    List<PartialAdhocMeasurementRoomEntity> getMeasurementsByBoqMeasurementId(String boqMeasurementId);

    @Query("DELETE FROM partialAdhocMeasurement WHERE boqMeasurementId = :boqMeasurementId")
    void deleteMeasurementsByBoqMeasurementId(String boqMeasurementId);


}
