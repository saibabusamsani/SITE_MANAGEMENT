package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "work_stages")
public class StageEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String mainCategory;
    private int stageorder;
    private String stageName;

    public double getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(double progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    private double progressPercentage;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public int getStageorder() {
        return stageorder;
    }

    public void setStageorder(int stageorder) {
        this.stageorder = stageorder;
    }

    public String getStageName() {
        return stageName;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }
}
