package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "modeOfAllotment")
public class ModeOfAllotmentRoomEntity {

    // _id as the primary key, auto-generated
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long id;

    // 'name' column, TEXT type
    @ColumnInfo(name = "name")
    private String name;

    // 'id' column, INTEGER type
    @ColumnInfo(name = "id")
    private int allotmentId;

    // 'type' column, INTEGER type
    @ColumnInfo(name = "type")
    private int type;

    // Getters and Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAllotmentId() {
        return allotmentId;
    }

    public void setAllotmentId(int allotmentId) {
        this.allotmentId = allotmentId;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
