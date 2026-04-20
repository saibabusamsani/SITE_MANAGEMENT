package com.leadwinner.gpms_upsida.dao.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "wardroomdata")
public class WardRoomData {
    @ColumnInfo(name ="WardId")
    @PrimaryKey
    @NonNull
    private String wardId;
    @ColumnInfo(name = "Name")
    private String name;

    @ColumnInfo(name = "UlbId")
    private String ulbId;

    public String getWardId() {
        return wardId;
    }

    public void setWardId(String wardId) {
        this.wardId = wardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }
}
