package com.leadwinner.gpms_upsida.dao.entity;

public class UomEntity {

    private int id;
    private double divisionFactor;
    private int numberOfFields;
    private String uomName;
    private boolean hasDiameter;
    private String uomAliasName;

    public double getDivisionFactor() {
        return divisionFactor;
    }

    public void setDivisionFactor(double divisionFactor) {
        this.divisionFactor = divisionFactor;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

}
