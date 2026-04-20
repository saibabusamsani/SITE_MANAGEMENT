package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "milestoneChecklist")
public class MilestoneChecklistEntity {

    @PrimaryKey(autoGenerate = true)
    private int id; // Unique ID for each row

    private int milestoneId; // Corresponds to MILESTONE_ID
    private int checkListId; // Corresponds to CHECKLIST_ID

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(int milestoneId) {
        this.milestoneId = milestoneId;
    }

    public int getCheckListId() {
        return checkListId;
    }

    public void setCheckListId(int checkListId) {
        this.checkListId = checkListId;
    }
}
