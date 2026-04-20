package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 29/11/2017.
 */
public class ULBAnalyticsEmployeeEntity implements Serializable {

    private List<EmployeeWorkStatusAnalyticsEntity> employeeWorkStatus;


    public List<EmployeeWorkStatusAnalyticsEntity> getEmployeeWorkStatus() {
        return employeeWorkStatus;
    }

    @Override
    public String toString() {
        return "ULBAnalyticsEmployeeEntity{" +
                "employeeWorkStatus=" + employeeWorkStatus +
                '}';
    }
}
