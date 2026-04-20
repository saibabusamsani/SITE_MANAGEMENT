package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 11/4/2017.
 */
public class RevertDesignationEntity {

    private String employeeId;

    private String designationName;

    private String designationId;

    private String designationAbbreviation;

    private String employeeName;

    private String employeeDesignationId;

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDesignationName() {
        return designationName;
    }

    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }

    public String getDesignationId() {
        return designationId;
    }

    public void setDesignationId(String designationId) {
        this.designationId = designationId;
    }

    public String getDesignationAbbreviation() {
        return designationAbbreviation;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

    @Override
    public String toString() {
        return "RevertDesignationEntity{" +
                "employeeId='" + employeeId + '\'' +
                ", designationName='" + designationName + '\'' +
                ", designationId='" + designationId + '\'' +
                ", designationAbbreviation='" + designationAbbreviation + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", employeeDesignationId='" + employeeDesignationId + '\'' +
                '}';
    }
}
