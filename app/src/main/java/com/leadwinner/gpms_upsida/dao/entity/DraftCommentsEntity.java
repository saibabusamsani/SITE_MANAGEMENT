package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Created by Lopamudra on 8/05/2018.
 */

@Entity(tableName = "draftComments")
public class DraftCommentsEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String comment;

    private String mbReferenceNumber;


    private String measurementId;

    private String createdBy;
    private String  employeeName;
    private String   designationName;

    private long createdAt;

    private String mbRecordBOQMeasurementId;

    private String replay;

    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getMbReferenceNumber() {
        return mbReferenceNumber;
    }

    public void setMbReferenceNumber(String mbReferenceNumber) {
        this.mbReferenceNumber = mbReferenceNumber;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getMbRecordBOQMeasurementId() {
        return mbRecordBOQMeasurementId;
    }

    public void setMbRecordBOQMeasurementId(String mbRecordBOQMeasurementId) {
        this.mbRecordBOQMeasurementId = mbRecordBOQMeasurementId;
    }

    public String getReplay() {
        return replay;
    }

    public void setReplay(String replay) {
        this.replay = replay;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignationName() {
        return designationName;
    }

    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }

    @Override
    public String toString() {
        return "DraftCommentsEntity{" +
                "comment='" + comment + '\'' +
                ", mbReferenceNumber='" + mbReferenceNumber + '\'' +
                ", id='" + id + '\'' +
                ", measurementId='" + measurementId + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", createdAt=" + createdAt +
                ", mbRecordBOQMeasurementId='" + mbRecordBOQMeasurementId + '\'' +
                ", replay='" + replay + '\'' +
                '}';
    }
}
