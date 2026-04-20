package com.leadwinner.gpms_upsida.dao;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;

import java.util.List;

@Dao
public interface UnreadCountDAORoom {

    @Insert
    void insert(UnreadCountForAllEntity entity);

    @Insert
    void insertAll(List<UnreadCountForAllEntity> entities);

    @Update
    void update(UnreadCountForAllEntity entity);

    @Query("SELECT * FROM unreadCountAll WHERE employeeDesignationId = :designationId")
    UnreadCountForAllEntity getUnreadCount(String designationId);

    @Query("UPDATE unreadCountAll SET unreadEstimatesCount = :count WHERE employeeDesignationId = :designationId")
    void updateUnreadCountEstimates(String designationId, int count);

    @Query("UPDATE unreadCountAll SET toBeGeneratedLOACount = toBeGeneratedLOACount - 1 WHERE employeeDesignationId = :designationId AND toBeGeneratedLOACount > 0")
    void decrementLOACount(String designationId);

    @Query("DELETE FROM unreadCountAll")
    void deleteAll();
}