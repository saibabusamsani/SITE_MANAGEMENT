package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.MeasurementRoomEntity;

import java.util.List;
@Dao
public interface MeasurementDAONewRoom {
    @Insert
    void insertAll(List<MeasurementRoomEntity> measurements);

    @Insert
    void insert(MeasurementRoomEntity measurement);

    @Query("DELETE FROM measurement WHERE measurementId = :boqMeasurementId")
    void deleteMeasurementsByMeasurementId(String boqMeasurementId);

    @Query("SELECT * FROM measurement WHERE boqMeasurementId = :measurementId")
    List<MeasurementRoomEntity> loadMeasurementsByBoqMeasurementId(String measurementId);

    @Query("DELETE FROM measurement")
    void deleteAll();
}
