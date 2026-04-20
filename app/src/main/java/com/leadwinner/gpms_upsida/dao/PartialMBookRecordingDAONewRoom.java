package com.leadwinner.gpms_upsida.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.PartialMBookRecordingEntity;

import java.util.List;

@Dao
public interface PartialMBookRecordingDAONewRoom {

    // Insert a single MBook recording
    @Insert
    void insertMBookRecording(PartialMBookRecordingEntity mbookRecording);


    // Update a single MBook recording
    @Update
    void updateMBookRecording(PartialMBookRecordingEntity mbookRecording);


    // Delete a single MBook recording by reference number
    @Query("DELETE FROM partialMBookRecording WHERE referenceNumber = :referenceNumber")
    void deleteMBookRecordingByReferenceNumber(String referenceNumber);

    // Delete all MBook recordings
    @Query("DELETE FROM partialMBookRecording")
    void deleteAllMBookRecordings();

    // Fetch a single MBook recording by reference number
    @Query("SELECT * FROM partialMBookRecording WHERE referenceNumber = :referenceNumber")
    PartialMBookRecordingEntity getMBookRecordingByReferenceNumber(String referenceNumber);


    // Update shared status for an MBook recording
    @Query("UPDATE partialMBookRecording SET shared = :sharedStatus WHERE referenceNumber = :referenceNumber AND employeeId = :employeeId")
    void updateSharedStatus(String referenceNumber, String employeeId, int sharedStatus);


    // Fetch all MBook recordings
    @Query("SELECT * FROM partialMBookRecording  WHERE syncStatus = 5")
    List<PartialMBookRecordingEntity> getAllMBookRecordings();


    @Query("SELECT * FROM partialMBookRecording WHERE referenceNumber = :referenceNumber  AND employeeId = :employeeId")
    PartialMBookRecordingEntity getMBookRecordingByReferenceAndEmployee(String referenceNumber, String employeeId);


    @Query("SELECT * FROM partialMBookRecording WHERE mbReferenceNumber = :mbReferenceNumber")
    List<PartialMBookRecordingEntity> getMBookRecordingsByMainReference(String mbReferenceNumber);

    @Query("DELETE FROM partialMBookRecording WHERE mbReferenceNumber = :mbReferenceNumber")
    void deleteMBookRecordingsByMainReference(String mbReferenceNumber);

    @Query("UPDATE partialMBookRecording SET mbReferenceNumber = :mbReferenceNumber WHERE referenceNumber = :referenceNumber")
    void updateMBReferenceNumber(String mbReferenceNumber, String referenceNumber);

    @Query("SELECT referenceNumber FROM partialMBookRecording WHERE mainMbReferenceNumber = :mbReferenceNumber LIMIT 1")
    String getRefNumberByMainMBReferenceNumber(String mbReferenceNumber);

    @Query("SELECT mbReferenceNumber FROM partialMBookRecording WHERE referenceNumber = :referenceNumber LIMIT 1")
    String getMbReferenceNumberByReferenceNumber(String referenceNumber);

    @Query("SELECT * FROM partialMBookRecording  WHERE syncStatus = :syncStatus AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<PartialMBookRecordingEntity> getFilteredMBookRecordings(int syncStatus, String employeeId);

    @Query("DELETE FROM partialMBookRecording WHERE winCode = :winCode")
    void deleteByWinCode(String winCode);

    @Query("UPDATE partialMBookRecording SET syncStatus = :syncStatus, isFirstRequest = :isFirstRequest WHERE referenceNumber = :referenceNumber")
    void updateSyncStatus(String referenceNumber, int syncStatus, int isFirstRequest);
}
