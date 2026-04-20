package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeDetailsAnalyticsEntity implements Serializable {

    private List<EmployeeWiseEstimationsAnalyticsEntity> estimationDetails;

    private List<EmployeeWiseDetailedEstAnalyticsEntity> detailedEstimationDetails;

    private List<EmployeeWiseProcurementAnalyticsEntity> procurementDetails;

    private List<EmployeeWiseWorkOrderAnalyticsEntity> workOrderDetails;


    public List<EmployeeWiseEstimationsAnalyticsEntity> getEstimationDetails() {
        return estimationDetails;
    }

    public List<EmployeeWiseDetailedEstAnalyticsEntity> getDetailedEstimationDetails() {
        return detailedEstimationDetails;
    }

    public List<EmployeeWiseProcurementAnalyticsEntity> getProcurementDetails() {
        return procurementDetails;
    }

    public List<EmployeeWiseWorkOrderAnalyticsEntity> getWorkOrderDetails() {
        return workOrderDetails;
    }

    @Override
    public String toString() {
        return "EmployeeDetailsAnalyticsEntity{" +
                "estimationDetails=" + estimationDetails +
                ", detailedEstimationDetails=" + detailedEstimationDetails +
                ", procurementDetails=" + procurementDetails +
                ", workOrderDetails=" + workOrderDetails +
                '}';
    }
}
