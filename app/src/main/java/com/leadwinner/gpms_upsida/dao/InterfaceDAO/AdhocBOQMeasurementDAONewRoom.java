package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.AdhocBOQMeasurementEntity;

import java.util.List;

@Dao
public interface AdhocBOQMeasurementDAONewRoom {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveBOQMeasurement(AdhocBOQMeasurementEntity adhocBOQMeasurementEntity);

    @Query("SELECT * FROM adhocBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId")
    List<AdhocBOQMeasurementEntity> loadBOQMeasurements(String mbookRecordingId);

    @Query("DELETE FROM adhocBOQMeasurement")
    void deleteAllBOQMeasurements();

}
