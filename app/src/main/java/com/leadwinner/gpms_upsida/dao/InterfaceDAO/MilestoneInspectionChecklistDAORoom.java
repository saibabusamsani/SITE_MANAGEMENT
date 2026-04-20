package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionChecklistEntity;

import java.util.List;

@Dao
public interface MilestoneInspectionChecklistDAORoom {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveMilestoneInspectionChecklist(MilestoneInspectionChecklistEntity milestoneInspectionChecklistEntity);

    @Query("SELECT * FROM milestoneInspectionChecklist WHERE milestoneId = :milestoneId")
    List<MilestoneInspectionChecklistEntity> loadMilestoneInspectionChecklist(String milestoneId);

    @Query("DELETE FROM milestoneInspectionChecklist")
    void deleteAllMilestoneInspectionChecklists();

}
