package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "workStage")
public class WorkStageEntity {

    @PrimaryKey(autoGenerate = true)
    private int _id;  // Room will auto-generate this ID value, it corresponds to "_id"
    private int id;
    // This is the "id" column in the database
    private String mainCategory;  // This is the "mainCategory" column in the database
    private int stageorder;  // This is the "stageorder" column in the database
    private String stageName;  // This is the "stageName" column in the database

    // Getters and Setters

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

