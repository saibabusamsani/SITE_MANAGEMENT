package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/23/2017.
 */
public class WorkFlowStatusEntity {

    private String lastName;//todo remove

    private String firstName;//todo remove

    private long date;

    private String abbreviation;

    private String status;

    private int designationId;

    private String employeeName;

    private String employeedDesignationId;

    public String getStatus() {
        return status;
    }


    public int getDesignationId() {
        return designationId;
    }


    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public long getDate() {
        return date;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeedDesignationId() {
        return employeedDesignationId;
    }

    @Override
    public String toString() {
        return "WorkFlowStatusEntity{" +
                "lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", date=" + date +
                ", abbreviation='" + abbreviation + '\'' +
                ", status='" + status + '\'' +
                ", designationId='" + designationId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", employeedDesignationId='" + employeedDesignationId + '\'' +
                '}';
    }
}
