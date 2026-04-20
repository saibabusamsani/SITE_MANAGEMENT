package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/23/2017.
 */
public class EmployeNamesListEntity {

    private String designation;

    private String employeeId;

    private String lastName;

    private String firstName;

    private String designationId;

    private String employeeName;

    private DesignationEntity designationsEntity;

    private String employeeDesignationId;

    public EmployeNamesListEntity(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getDesignationId() {
        return designationId;
    }

    public void setDesignationId(String designationId) {
        this.designationId = designationId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public DesignationEntity getDesignationsEntity() {
        return designationsEntity;
    }

    public void setDesignationsEntity(DesignationEntity designationsEntity) {
        this.designationsEntity = designationsEntity;
    }

    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

    @Override
    public String toString() {
        return "EmployeNamesListEntity{" +
                "designation='" + designation + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", designationId='" + designationId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", designationsEntity=" + designationsEntity +
                ", employeeDesignationId='" + employeeDesignationId + '\'' +
                '}';
    }
}
