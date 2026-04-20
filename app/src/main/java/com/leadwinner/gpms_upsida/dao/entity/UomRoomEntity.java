package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "uoms")
public class UomRoomEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long id;

    @ColumnInfo(name = "id")
    private int uomId;

    @ColumnInfo(name = "numberOfFields")
    private int numberOfFields;

    @ColumnInfo(name = "hasDiameter")
    private boolean hasDiameter;

    @ColumnInfo(name = "uomName")
    private String uomName;

    @ColumnInfo(name = "uomAliasName")
    private String uomAliasName;

    @ColumnInfo(name = "divisionFactor")
    private double divisionFactor;

    // Getters and Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getUomId() {
        return uomId;
    }

    public void setUomId(int uomId) {
        this.uomId = uomId;
    }

    public int getNumberOfFields() {
        return numberOfFields;
    }

    public void setNumberOfFields(int numberOfFields) {
        this.numberOfFields = numberOfFields;
    }

    public boolean isHasDiameter() {
        return hasDiameter;
    }

    public void setHasDiameter(boolean hasDiameter) {
        this.hasDiameter = hasDiameter;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public String getUomAliasName() {
        return uomAliasName;
    }

    public void setUomAliasName(String uomAliasName) {
        this.uomAliasName = uomAliasName;
    }

    public double getDivisionFactor() {
        return divisionFactor;
    }

    public void setDivisionFactor(double divisionFactor) {
        this.divisionFactor = divisionFactor;
    }
}

