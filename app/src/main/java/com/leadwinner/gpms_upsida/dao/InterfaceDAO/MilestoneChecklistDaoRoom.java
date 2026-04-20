package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.MilestoneChecklist;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneChecklistEntity;

import java.util.List;

@Dao
public interface MilestoneChecklistDaoRoom {
    @Insert
    void insertMilestoneChecklist(MilestoneChecklistEntity milestoneChecklist);

    @Insert
    void insertMilestoneChecklists(List<MilestoneChecklistEntity> milestoneChecklists);

    @Update
    void updateMilestoneChecklist(MilestoneChecklistEntity milestoneChecklist);

    @Query("DELETE FROM milestoneChecklist WHERE milestoneId = :milestoneId")
    void deleteMilestoneChecklistByMilestoneId(String milestoneId);

    @Query("DELETE FROM milestoneChecklist")
    void deleteAllMilestoneChecklists();

    @Query("SELECT * FROM milestoneChecklist")
    List<MilestoneChecklistEntity> getAllMilestoneChecklists();

    @Query("SELECT * FROM milestoneChecklist WHERE milestoneId = :milestoneId")
    List<MilestoneChecklistEntity> getChecklistsByMilestoneId(String milestoneId);
}
