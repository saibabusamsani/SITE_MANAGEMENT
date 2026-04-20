package com.leadwinner.gpms_upsida.dao.InterfaceDAO;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.MilestoneBoqQuantityEntity;

import java.util.List;

@Dao
public interface MilestoneBOQDAORoom {
    @Insert
    void insertMilestoneBOQ(MilestoneBoqQuantityEntity milestoneBoqQuantityEntity);

    @Insert
    void insertMilestoneBOQList(List<MilestoneBoqQuantityEntity> milestoneBoqQuantityEntityList);

    @Query("SELECT boqItemNumber FROM milestoneBOQs WHERE milestoneNumber = :milestoneNumber")
    List<String> loadMilestoneBoqs(String milestoneNumber);

    @Query("SELECT * FROM milestoneBOQs WHERE boqItemNumber = :boqItemNumber")
    List<MilestoneBoqQuantityEntity> loadMilestoneListUsingBoqID(String boqItemNumber);

    @Query("SELECT milestoneBoqApprovedQuantity FROM milestoneBOQs WHERE boqItemNumber = :boqItemNumber LIMIT 1")
    Float loadBOQQuantity(String boqItemNumber);

    @Query("SELECT etlExecutedQty FROM milestoneBOQs WHERE boqItemNumber = :boqItemNumber LIMIT 1")
    Float getEtlExecutedQuantity(String boqItemNumber);

    @Query("SELECT executedQuantity FROM milestoneBOQs WHERE boqItemNumber = :boqItemNumber LIMIT 1")
    Float getExecutedQuantity(String boqItemNumber);

    @Query("SELECT milestoneName FROM milestoneBOQs WHERE milestoneNumber = :milestoneNumber LIMIT 1")
    String loadMilestoneName(String milestoneNumber);

    @Query("DELETE FROM milestoneBOQs")
    void deleteAll();

}
