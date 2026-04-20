package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.MileStonesReadStatusRoomEntity;

import java.util.List;

@Dao
public interface MilestoneReadStatusDAORoom {

    @Insert
    void insertOrUpdate(List<MileStonesReadStatusRoomEntity> mileStonesReadStatusEntities);

    @Update
    void updateMileStonesReadStatus(MileStonesReadStatusRoomEntity mileStonesReadStatusEntity);

    @Insert
    void insertMileStonesReadStatus(MileStonesReadStatusRoomEntity mileStonesReadStatusEntity);

    @Query("SELECT * FROM mileStonesReadStatus WHERE mainMileStoneId = :id")
    MileStonesReadStatusRoomEntity getMileStonesReadStatusById(String id);

    @Query("SELECT * FROM mileStonesReadStatus WHERE mainMileStoneId = :id AND employeeId = :employeeId LIMIT 1")
    MileStonesReadStatusRoomEntity getMileStonesReadStatusByIdAndEmployee(String id, String employeeId);

    @Query("SELECT COUNT(*) FROM mileStonesReadStatus WHERE employeeId = :employeeId AND workOrderId = :workId AND readStatus = :readStatus")
    Integer getUnreadCount(String employeeId, String workId, int readStatus);

    @Query("SELECT mileStoneId FROM mileStonesReadStatus WHERE employeeId = :employeeId AND workOrderId = :workId AND readStatus = :readStatus")
    List<String> getUnreadMilestoneIds(String employeeId, String workId, int readStatus);

    @Query("SELECT * FROM mileStonesReadStatus WHERE employeeId = :employeeId AND mileStoneId = :milestoneId LIMIT 1")
    MileStonesReadStatusRoomEntity getMilestoneReadStatusByEmployeeAndMilestone(String employeeId, String milestoneId);

    @Query("UPDATE mileStonesReadStatus SET readStatus = :readStatus WHERE employeeId = :employeeId AND mileStoneId = :mileStoneId")
    void updateMileStonesReadStatusByEmployeeIdAndMileStoneId(int readStatus, String employeeId, String mileStoneId);

    @Query("UPDATE mileStonesReadStatus SET readStatusSent = :readStatusSent WHERE mainMileStoneId = :mainMileStoneId")
    void updateMileStonesReadStatusByMainMileStoneId(String mainMileStoneId, int readStatusSent);

    @Query("DELETE FROM mileStonesReadStatus")
    void deleteAll();

    @Query("DELETE FROM mileStonesReadStatus WHERE workOrderId = :workOrderId")
    void deleteByWorkOrderId(String workOrderId);

    @Query("SELECT mainMileStoneId FROM mileStonesReadStatus WHERE readStatus = :readStatus AND readStatusSent = :readStatusSent")
    List<String> getMainMileStoneIdList(int readStatus, int readStatusSent);

}
