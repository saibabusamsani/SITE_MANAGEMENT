package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocBOQMeasurementRoomEntity;

import java.util.List;

@Dao
public interface PartialAdhocBOQMeasurementRoomDAO {

    @Insert
    void insert(PartialAdhocBOQMeasurementRoomEntity measurement);

    @Insert
    void insertAll(List<PartialAdhocBOQMeasurementRoomEntity> measurements);

    @Query("SELECT * FROM partialAdhocBOQMeasurement WHERE mbookRecordingId = :mbookRecordingId")
    List<PartialAdhocBOQMeasurementRoomEntity> loadMeasurementsByRecordingId(String mbookRecordingId);
}
