package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "qcInspectionChecklist")
public class QCInspectionChecklistEntity implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private long _id;

    @ColumnInfo(name = "inspectionId")
    private String inspectionId;

    @ColumnInfo(name = "question")
    private String question;

    @ColumnInfo(name = "status")
    private int status = 0;

    public long get_id() {
        return _id;
    }

    public void set_id(long _id) {
        this._id = _id;
    }

    public String getInspectionId() {
        return inspectionId;
    }

    public void setInspectionId(String inspectionId) {
        this.inspectionId = inspectionId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
