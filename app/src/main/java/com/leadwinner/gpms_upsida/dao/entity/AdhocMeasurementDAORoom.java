package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AdhocMeasurementDAORoom {
    @Insert
    void insertMeasurement(AdhocMeasurementEntity entity);
    @Query("SELECT * FROM adhocMeasurement WHERE boqMeasurementId = :boqMeasurementId")
    List<AdhocMeasurementEntity> loadMeasurementsByBoqMeasurementId(String boqMeasurementId);

    @Query("DELETE FROM adhocMeasurement")
    void deleteAllMeasurements();
}

