package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;

import androidx.room.Entity;

import java.io.Serializable;

/**
 * Created by office999 on 21/04/2016.
 */
@Entity(tableName = "milestoneInspectionChecklist")
public class ChecklistEntity implements Serializable {

    private String milestoneId;
    private String checkListId;
    private String name;
    private int status;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ChecklistEntity{" +
                "checkListId='" + checkListId + '\'' +
                ", name='" + name + '\'' +
                ", status=" + status +
                '}';
    }
}
