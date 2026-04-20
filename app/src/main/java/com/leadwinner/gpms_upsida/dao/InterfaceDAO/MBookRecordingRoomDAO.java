package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookRecordingRoomEntity;

import java.util.List;

@Dao
public interface MBookRecordingRoomDAO {

    @Insert
    void insertMBookRecording(PartialAdhocMBookRecordingRoomEntity entity);

    @Query("SELECT * FROM partialAdhocMBookRecording")
    List<PartialAdhocMBookRecordingRoomEntity> loadAllMBookRecordings();

    @Query("SELECT * FROM partialAdhocMBookRecording WHERE referenceNumber = :referenceNumber")
    PartialAdhocMBookRecordingRoomEntity loadSingleMBookRecording(String referenceNumber);

    @Query("DELETE FROM partialAdhocMBookRecording")
    void deleteAllMBookRecordings();

    @Query("SELECT * FROM partialAdhocMBookRecording WHERE syncStatus = :syncStatus AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<PartialAdhocMBookRecordingRoomEntity> getFilteredData(int syncStatus, String employeeId);


}
