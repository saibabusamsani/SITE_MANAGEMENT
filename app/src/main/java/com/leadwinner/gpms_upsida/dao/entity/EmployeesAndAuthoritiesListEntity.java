package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 10/7/2017.
 */
public class EmployeesAndAuthoritiesListEntity {

    private List<EmployeNamesListEntity> employeesList;

    private List<String> authorities;

    private List<DesignationEntity> designations;

    public List<EmployeNamesListEntity> getEmployeesList() {
        return employeesList;
    }

    public List<String> getAuthorities() {
        return authorities;
    }

    public List<DesignationEntity> getDesignations() {
        return designations;
    }

    @Override
    public String toString() {
        return "EmployeesAndAuthoritiesListEntity{" +
                "employeesList=" + employeesList +
                ", authorities=" + authorities +
                ", designations=" + designations +
                '}';
    }
}
