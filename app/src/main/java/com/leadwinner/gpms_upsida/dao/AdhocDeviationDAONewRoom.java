package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.AdhocDeviationEntity;

import java.util.List;

@Dao
public interface AdhocDeviationDAONewRoom {

    @Insert
    void insertDeviation(List<AdhocDeviationEntity> entity);

    @Insert
    void insertDeviations(List<AdhocDeviationEntity> entities);

    @Query("DELETE FROM adhocDeviation WHERE measurementId = :measurementId")
    void deleteDeviationsByMeasurementId(String measurementId);

    @Query("DELETE FROM adhocDeviation")
    void deleteAllDeviations();

    @Query("SELECT * FROM adhocDeviation WHERE measurementId = :measurementId")
    List<AdhocDeviationEntity> loadDeviationsByMeasurementId(String measurementId);

}
