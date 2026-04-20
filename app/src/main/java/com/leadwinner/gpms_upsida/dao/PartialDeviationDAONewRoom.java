package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialDeviationEntity;

import java.util.List;

@Dao
public interface PartialDeviationDAONewRoom {

    @Insert
    void insertDeviations(List<PartialDeviationEntity> deviations);
    @Query("DELETE FROM partialDeviation WHERE measurementId = :measurementId")
    void deleteDeviationsByMeasurementId(String measurementId);

    @Query("DELETE FROM partialDeviation WHERE measurementId IN (:measurementIds)")
    void deleteDeviationsByMeasurementIds(List<String> measurementIds);

    @Query("DELETE FROM partialDeviation")
    void deleteAllDeviations();

    @Query("SELECT * FROM partialDeviation WHERE measurementId = :measurementId")
    List<PartialDeviationEntity> loadDeviationsByMeasurementId(String measurementId);
}
