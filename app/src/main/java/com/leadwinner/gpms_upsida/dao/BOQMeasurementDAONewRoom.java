package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.BoqMeasurementRoomEntity;

import java.util.List;
@Dao
public interface BOQMeasurementDAONewRoom {

    @Insert
    void insert(BoqMeasurementRoomEntity boqMeasurement);

    @Insert
    void insertAll(List<BoqMeasurementRoomEntity> boqMeasurements);

    @Update
    void update(BoqMeasurementRoomEntity boqMeasurement);

    @Query("SELECT * FROM boqMeasurement WHERE mbookRecordingId = :mbookRecordingId ORDER BY serialNo ASC")
    List<BoqMeasurementRoomEntity> loadAllByMBookRecordingId(String mbookRecordingId);

    @Query("DELETE FROM boqMeasurement WHERE mbookRecordingId = :mbookRecordingId")
    void deleteByMBookRecordingId(String mbookRecordingId);

    @Query("DELETE FROM boqMeasurement")
    void deleteAll();

    @Query("SELECT COUNT(*) FROM boqMeasurement WHERE mbookRecordingId = :mbookRecordingId AND boqId = :syncOutbox")
    int isSyncedWithServer(String mbookRecordingId, String syncOutbox);

    @Query("UPDATE boqMeasurement SET boqId=:boqId, boqItemNumber=:boqItemNumber WHERE referenceNumber = :referenceNumber")
    void updateNewBOQInfo(String boqId, String boqItemNumber, String referenceNumber);
}
