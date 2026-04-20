package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 25/11/2016.
 */
public class BOQApprovalFunctionariesEntity implements Serializable {
    private String employeeDesignationId;

    private String employeeName;

    private String designation;

    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public String toString() {
        return "BOQApprovalFunctionariesEntity{" +
                "employeeDesignationId='" + employeeDesignationId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }
}
