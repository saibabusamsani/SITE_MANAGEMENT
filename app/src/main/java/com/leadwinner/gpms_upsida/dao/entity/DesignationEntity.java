package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/23/2017.
 */
public class DesignationEntity {

    private String id;

    private String name;

    private String departmentId;

    private String department;

    private String abbreviation;

    private int hierarchyOrder;

    private String employeeName;
    private String employeeDesignationId;
    private String designation;
    private int type;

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

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "DesignationEntity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", department='" + department + '\'' +
                ", abbreviation='" + abbreviation + '\'' +
                ", hierarchyOrder=" + hierarchyOrder +
                '}';
    }
}
