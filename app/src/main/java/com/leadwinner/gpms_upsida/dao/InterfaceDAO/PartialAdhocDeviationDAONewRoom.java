package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocDeviationRoomEntity;

import java.util.List;

@Dao
public interface PartialAdhocDeviationDAONewRoom {
    @Insert
    void insertDeviation(PartialAdhocDeviationRoomEntity deviationEntityNew);

    @Query("SELECT * FROM partialAdhocDeviation WHERE measurementId = :measurementId")
    List<PartialAdhocDeviationRoomEntity> getDeviationsByMeasurementId(String measurementId);

}
