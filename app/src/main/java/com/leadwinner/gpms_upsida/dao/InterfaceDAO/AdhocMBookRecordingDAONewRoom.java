package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;

import java.util.List;

@Dao
public interface AdhocMBookRecordingDAONewRoom {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertBOQMeasurement(AdhocMBookRecordingEntity adhocMBookRecordingEntity);

    @Query("SELECT * FROM mbookRecording  WHERE syncStatus = :syncStatus")
    List<MbookRecordingRoomEntity> loadAllMBookRecordings(int syncStatus);

    @Query("DELETE FROM mbookRecording")
    void deleteAllMBookRecordings();

    @Query("SELECT * FROM adhocMBookRecording  WHERE syncStatus = :syncStatus AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<AdhocMBookRecordingEntity> filteredMBookRecordings(int syncStatus, String employeeId);

    @Query("UPDATE adhocMBookRecording SET syncStatus = :syncStatus WHERE referenceNumber = :referenceNumber")
    void updateSyncStatus(String referenceNumber, int syncStatus);

}
