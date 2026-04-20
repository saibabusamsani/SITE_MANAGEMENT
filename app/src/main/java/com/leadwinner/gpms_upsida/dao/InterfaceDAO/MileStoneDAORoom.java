package com.leadwinner.gpms_upsida.dao.InterfaceDAO;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;

import java.util.List;

@Dao
public interface MileStoneDAORoom {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMilestones(List<MilestoneEntity> milestones);

    @Update
    void updateMilestones(List<MilestoneEntity> milestones);

    @Query("SELECT * FROM milestone WHERE milestoneNumber = :milestoneNumber")
    MilestoneEntity getMilestoneByNumber(String milestoneNumber);

    @Query("SELECT COUNT(*) FROM milestone WHERE milestoneNumber = :milestoneNumber")
    int milestoneExists(String milestoneNumber);

    @Query("UPDATE milestone SET isInspectionCompleted = 1 WHERE milestoneNumber = :milestoneNumber")
    void updateInitialMilestoneInspectionStatus(int milestoneNumber);

    @Query("SELECT * FROM milestone WHERE winCode = :winCode ORDER BY startDate DESC")
    List<MilestoneEntity> loadMilestonesByWorkOrderId(String winCode);

    @Query("SELECT * FROM milestone WHERE winCode = :winCode AND milestoneNumber = :milestoneNumber LIMIT 1")
    MilestoneEntity loadSingleMilestone(String winCode, String milestoneNumber);

    @Query("SELECT * FROM milestone WHERE winCode = :workId AND milestoneType != :milestoneInitiationType")
    List<MilestoneEntity> loadMilestonesForBOQMapping(String workId, int milestoneInitiationType);

    @Query("SELECT AVG(progressPercentage) FROM milestone WHERE stageId = :stageId AND winCode = :winCode")
    Double avgOfMilestones(int stageId, String winCode);

    @Query("DELETE FROM milestone WHERE winCode = :workId")
    void deleteMilestone(String workId);

    @Query("DELETE FROM milestone")
    void deleteAllMilestones();

    @Query("SELECT winCode FROM milestone WHERE milestoneId = :milestoneId LIMIT 1")
    String getWorkId(String milestoneId);
    @Query("SELECT stageId FROM milestone WHERE winCode = :winCode")
    List<Integer> getStageIds(String winCode);

    @Query("UPDATE milestone SET progressPercentage = :progressPercentage, isInspectionCompleted = :isInspectionCompleted WHERE milestoneId = :milestoneId")
    void updateStatus(float progressPercentage, boolean isInspectionCompleted, String milestoneId);

}

