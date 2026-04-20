package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialBOQMeasurementEntity;

import java.util.List;

@Dao
public interface PartialBOQMeasurementDAONewRoom {
    @Insert
    void insertMeasurement(PartialBOQMeasurementEntity entity);

    @Query("DELETE FROM partialBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId")
    void deleteMeasurementsByBoqMeasurementId(String mbookRecordingId);

    @Query("SELECT boqMeasurementId FROM partialBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId")
    List<String> getBoqMeasurementIdsByMbookRecordingId(String mbookRecordingId);

    @Query("SELECT * FROM partialBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId ORDER BY serialNo ASC")
    List<PartialBOQMeasurementEntity> getBOQMeasurementsByMbookRecordingId(String mbookRecordingId);


    @Query("SELECT * FROM partialBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId AND boqMeasurementId = :boqMeasurementId")
    PartialBOQMeasurementEntity getBOQMeasurementById(String mbookRecordingId, String boqMeasurementId);

    @Query("DELETE FROM partialBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId AND boqMeasurementId = :boqMeasurementId")
    void deleteBOQMeasurementById(String mbookRecordingId, String boqMeasurementId);

    @Query("DELETE FROM partialBOQMeasurement")
    void deleteAllBOQMeasurements();
}
