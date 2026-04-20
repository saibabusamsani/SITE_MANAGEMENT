package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class DelayReasonListEntity {
    @ColumnInfo
    @PrimaryKey(autoGenerate = true)
    private long id;
    @ColumnInfo
    private String delayReasonsId;
    @ColumnInfo
    private String delayReasonsName;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDelayReasonsId() {
        return delayReasonsId;
    }

    public void setDelayReasonsId(String delayReasonsId) {
        this.delayReasonsId = delayReasonsId;
    }

    public String getDelayReasonsName() {
        return delayReasonsName;
    }

    public void setDelayReasonsName(String delayReasonsName) {
        this.delayReasonsName = delayReasonsName;
    }
}
