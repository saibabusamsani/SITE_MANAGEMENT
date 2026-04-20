package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "qcChecklist")
public class QCChecklistRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "checkListId")
    private String checkListId;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "typeOfWorkId")
    private String typeOfWorkId;

    @ColumnInfo(name = "typeOfWorks")
    private String typeOfWorks;

    // Getters and Setters

    public long getId() {
        return _id;
    }

    public void setId(long _id) {
        this._id = _id;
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

    public String getTypeOfWorkId() {
        return typeOfWorkId;
    }

    public void setTypeOfWorkId(String typeOfWorkId) {
        this.typeOfWorkId = typeOfWorkId;
    }

    public String getTypeOfWorks() {
        return typeOfWorks;
    }

    public void setTypeOfWorks(String typeOfWorks) {
        this.typeOfWorks = typeOfWorks;
    }
}

