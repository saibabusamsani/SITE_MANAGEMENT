package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "milestoneInspectionChecklist")
public class MilestoneInspectionChecklistEntity implements Serializable {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @PrimaryKey
    private int id;
    @ColumnInfo(name = "milestoneId")
    private String milestoneId;

    @ColumnInfo(name = "checkListId")
    private String checkListId;

    @ColumnInfo(name = "checkListName")
    private String checkListName;

    @ColumnInfo(name = "checkListStatus")
    private int checkListStatus;

    // Getters and Setters


    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getCheckListId() {
        return checkListId;
    }

    public void setCheckListId(String checkListId) {
        this.checkListId = checkListId;
    }

    public String getCheckListName() {
        return checkListName;
    }

    public void setCheckListName(String checkListName) {
        this.checkListName = checkListName;
    }

    public int getCheckListStatus() {
        return checkListStatus;
    }

    public void setCheckListStatus(int checkListStatus) {
        this.checkListStatus = checkListStatus;
    }
}
