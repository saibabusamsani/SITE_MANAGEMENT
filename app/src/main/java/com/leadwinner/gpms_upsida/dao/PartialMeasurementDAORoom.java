package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.PartialMeasurementEntity;

import java.util.List;

@Dao
public interface PartialMeasurementDAORoom {

    @Insert
    void insertMeasurements(List<PartialMeasurementEntity> measurementList);

    @Update
    void updateMeasurement(PartialMeasurementEntity measurement);

    @Query("SELECT * FROM partialMeasurement WHERE boqMeasurementId = :boqMeasurementId")
    List<PartialMeasurementEntity> loadMeasurements(String boqMeasurementId);

    @Query("DELETE FROM partialMeasurement WHERE boqMeasurementId = :boqMeasurementId")
    void deleteMeasurementsByBoqMeasurementId(String boqMeasurementId);

    @Query("DELETE FROM partialMeasurement")
    void deleteAllPartialMeasurements();

    @Query("SELECT measurementId FROM partialMeasurement WHERE boqMeasurementId = :boqMeasurementId")
    List<String> getMeasurementIdsByBoqMeasurementId(String boqMeasurementId);

    @Query("SELECT measurementId FROM partialMeasurement WHERE boqMeasurementId IN (:boqMeasurementsIdList)")
    List<String> getMeasurementIdsByBoqIds(List<String> boqMeasurementsIdList);

    @Query("DELETE FROM partialMeasurement WHERE boqMeasurementId IN (:boqMeasurementsIdList)")
    void deleteMeasurementsByBoqIds(List<String> boqMeasurementsIdList);
}
