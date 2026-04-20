package com.leadwinner.gpms_upsida.dao.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "WorkAreas")
public class AreaEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;

    @ColumnInfo(name = "work_id")
    private String workId;

    @ColumnInfo(name = "area_key")
    private String areaKey;

    @ColumnInfo(name = "area_value")
    private String areaValue;

    // Getter and Setter for workId

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getWorkId() {
        return workId;
    }

    public void setWorkId(String workId) {
        this.workId = workId;
    }

    // Getter and Setter for areaKey
    public String getAreaKey() {
        return areaKey;
    }

    public void setAreaKey(String areaKey) {
        this.areaKey = areaKey;
    }

    // Getter and Setter for areaValue
    public String getAreaValue() {
        return areaValue;
    }

    public void setAreaValue(String areaValue) {
        this.areaValue = areaValue;
    }


    @NonNull
    @Override
    public String toString() {
        return "WorkAreasEntity{" +
                "workId=" + workId +
                ", areaKey='" + areaKey + '\'' +
                ", areaValue='" + areaValue + '\'' +
                '}';
    }
}

