package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "mileStonesReadStatus")
public class MileStonesReadStatusRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long id;

    private String mainMileStoneId;
    private Integer readStatus;
    private String workOrderId;
    private String mileStoneId;
    private String employeeId;
    private Integer readStatusSent;

    // Getters and setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMainMileStoneId() {
        return mainMileStoneId;
    }

    public void setMainMileStoneId(String mainMileStoneId) {
        this.mainMileStoneId = mainMileStoneId;
    }

    public Integer getReadStatus() {
        return readStatus;
    }

    public void setReadStatus(Integer readStatus) {
        this.readStatus = readStatus;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }

    public String getMileStoneId() {
        return mileStoneId;
    }

    public void setMileStoneId(String mileStoneId) {
        this.mileStoneId = mileStoneId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getReadStatusSent() {
        return readStatusSent;
    }

    public void setReadStatusSent(Integer readStatusSent) {
        this.readStatusSent = readStatusSent;
    }
}

