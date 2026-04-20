package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionRoomEntity;

import java.util.List;

@Dao
public interface MilestoneInspectionDAORoom {

    @Insert
    void insertMilestoneInspection(MilestoneInspectionRoomEntity milestoneInspectionEntity);

    @Query("SELECT * FROM milestoneInspection WHERE referenceNumber = :referenceNumber")
    MilestoneInspectionRoomEntity getMilestoneInspectionWithDetails(String referenceNumber);

    @Query("SELECT * FROM milestoneInspection WHERE syncStatus = :syncStatus ORDER BY createdAt ASC")
    List<MilestoneInspectionRoomEntity> getMilestoneInspectionsBySyncStatus(int syncStatus);

    @Query("SELECT * FROM milestoneInspection")
    List<MilestoneInspectionRoomEntity> loadAllMilestoneInspections();

    @Query("DELETE FROM milestoneInspection")
    void deleteAllMilestoneInspections();

    @Query("SELECT * FROM milestoneInspection WHERE syncStatus = :status AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<MilestoneInspectionRoomEntity> getFilteredMilestones(int status, String employeeId);

    @Query("UPDATE milestoneInspection SET syncStatus = :syncStatus WHERE referenceNumber = :referenceNumber")
    void updateSyncStatus(String referenceNumber, int syncStatus);

    @Query("SELECT referenceNumber FROM milestoneInspection WHERE syncStatus = :syncStatus")
    List<String> getReferenceNumberList(int syncStatus);

    @Query("DELETE FROM milestoneInspection WHERE syncStatus = :syncStatus AND createdAt <= :createdAt")
    void deleteOldRecords(int syncStatus, long createdAt);
}
