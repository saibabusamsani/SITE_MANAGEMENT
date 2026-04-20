package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;

import java.util.List;

@Dao
public interface MBookRecordingRoomDAONew {

    @Insert
    void saveMBookRecording(MbookRecordingRoomEntity mbookRecordingRoomEntity);

    @Update
    void updateMBookRecording(MbookRecordingRoomEntity mbookRecordingRoomEntity);

    // Query for fetching the reference number by MB Reference Number and Employee ID
    @Query("SELECT referenceNumber FROM mbookRecording " +
            "WHERE mbReferenceNumber = :mbReferenceNumber AND employeeId = :employeeId LIMIT 1")
    String getReferenceNumber(String mbReferenceNumber, String employeeId);

    // Query to get all records
    @Query("SELECT * FROM mbookRecording")
    List<MbookRecordingRoomEntity> getAllRecords();

    @Query("SELECT * FROM mbookRecording WHERE syncStatus = :syncStatus")
    List<MbookRecordingRoomEntity> getRecordsBySyncStatus(int syncStatus);

    @Query("SELECT referenceNumber FROM mbookRecording WHERE mbReferenceNumber = :mbReferenceNumber LIMIT 1")
    String getReferenceNumberByMbReferenceNumber(String mbReferenceNumber);

    // Delete all records
    @Query("DELETE FROM mbookRecording")
    void deleteAllRecords();

    @Query("UPDATE mbookRecording SET readStatusSent = :readStatusSent WHERE mbReferenceNumber = :mbReferenceNumber")
    void updateReadStatusSent(String mbReferenceNumber, int readStatusSent);

    @Query("SELECT * FROM mbookRecording WHERE draftMbReferenceNumber = :mbReferenceNumber LIMIT 1")
    MbookRecordingRoomEntity getRecordByDraftMbReferenceNumber(String mbReferenceNumber);

    // Update method to change is_checkmeasure_draft and clear draft_mb_reference_number
    @Query("UPDATE mbookRecording SET isCheckMeasurement = :isCheckMeasureDraft, draftMbReferenceNumber = NULL WHERE draftMbReferenceNumber = :mbReferenceNumber")
    void updateCheckMeasureDraftStatus(String mbReferenceNumber, int isCheckMeasureDraft);

    // Update the draft_mb_reference_number based on mb_reference_number
    @Query("UPDATE mbookRecording SET draftMbReferenceNumber = :draftRefNumber WHERE mbReferenceNumber = :mbReferenceNumber")
    void updateDraftMbReferenceNumber(String mbReferenceNumber, String draftRefNumber);

    @Query("UPDATE mbookRecording SET isCheckMeasurement = :checkMeasureDraft WHERE mbReferenceNumber = :mbReferenceNumber")
    void updateFlagForCheckM(String mbReferenceNumber, int checkMeasureDraft);

    @Query("SELECT * FROM mbookRecording WHERE syncStatus = :syncStatus")
    List<MbookRecordingRoomEntity> getMBookRecordingsBySyncStatus(int syncStatus);

    @Query("DELETE FROM mbookRecording WHERE referenceNumber = :referenceNumber")
    void deleteBOQMeasurement(String referenceNumber);

    @Query("SELECT * FROM mbookRecording WHERE referenceNumber = :referenceNumber")
    List<MbookRecordingRoomEntity> getRecordByDraftReferenceNumber(String referenceNumber);

    @Query("DELETE FROM mbookRecording WHERE mbReferenceNumber = :mbReferenceNumber")
    void deleteBOQMeasurementByMBReference(String mbReferenceNumber);

    @Query("SELECT * FROM mbookRecording WHERE syncStatus = :syncStatus AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<MbookRecordingRoomEntity> getRecordsForDBUtils(int syncStatus, String employeeId);

    @Query("SELECT COUNT(*) FROM mbookRecording WHERE syncStatus =:syncPending AND employeeId=:employeeId AND readStatus=:inboxUnread AND winCode = :winCode")
    Long getUnreadCount(int syncPending, String employeeId, int inboxUnread, String winCode);

    @Query("DELETE FROM mbookRecording WHERE winCode = :winCode AND syncStatus = :syncStatus")
    void deleteByWinCode(String winCode, int syncStatus);

    @Query("UPDATE mbookRecording SET syncStatus = :syncStatus WHERE referenceNumber = :referenceNumber")
    void updateSyncStatus(String referenceNumber, int syncStatus);

    @Query("SELECT mbReferenceNumber FROM mbookRecording WHERE readStatus = :readStatus AND employeeId = :employeeId AND readStatusSent = :readStatusSent")
    List<String> getMBReferenceNumber(int readStatus, int readStatusSent, String employeeId);

    @Query("SELECT referenceNumber FROM mbookRecording WHERE syncStatus = :syncStatus")
    List<String> getReferenceNumberList(int syncStatus);

    @Query("DELETE FROM mbookRecording WHERE syncStatus = :syncStatus AND createdAt <= :createdAt")
    void deleteOldRecords(int syncStatus, long createdAt);
}
