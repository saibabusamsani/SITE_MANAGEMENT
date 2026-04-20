package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Srinivasv on 1/12/2018.
 */

public class MbookHierarchyEntity implements Serializable {

    private String winCode;

    private String employeeDesignationId;
    private int hierarchyLevel;
    private String mbookReferenceNumber;
    private int hierarchyOrder;

    public int getHierarchyLevel() {
        return hierarchyLevel;
    }

    public void setHierarchyLevel(int hierarchyLevel) {
        this.hierarchyLevel = hierarchyLevel;
    }

    public int getHierarchyOrder() {
        return hierarchyOrder;
    }

    public void setHierarchyOrder(int hierarchyOrder) {
        this.hierarchyOrder = hierarchyOrder;
    }

    public String getMbookReferenceNumber() {
        return mbookReferenceNumber;
    }

    public void setMbookReferenceNumber(String mbookReferenceNumber) {
        this.mbookReferenceNumber = mbookReferenceNumber;
    }

    public String getWorkOrderId() {
        return winCode;
    }

    public void setWorkOrderId(String workOrderId) {
        this.winCode = workOrderId;
    }

    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

    public String getWinCode() {
        return winCode;
    }

    @Override
    public String toString() {
        return "MbookHierarchyEntity{" +
                "winCode='" + winCode + '\'' +
                ", employeeDesignationId='" + employeeDesignationId + '\'' +
                '}';
    }
}
