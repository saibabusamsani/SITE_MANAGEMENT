package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 19/01/2017.
 */
public class EmployeeWorkStatusAnalyticsEntity implements Serializable {

    private String employeeId;

    private String employeeName;

    private String designationName;

    private int estimationsCount;

    private int detailedEstimationsCount;

    private int procurementsCount;

    private int inProgress;

    private int initalized;

    private int notStarted;

    private int onHold;

    private int completed;

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignationName() {
        return designationName;
    }

    public int getEstimationsCount() {
        return estimationsCount;
    }

    public int getDetailedEstimationsCount() {
        return detailedEstimationsCount;
    }

    public int getProcurementsCount() {
        return procurementsCount;
    }

    public int getInProgress() {
        return inProgress;
    }

    public int getInitalized() {
        return initalized;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getOnHold() {
        return onHold;
    }

    public int getCompleted() {
        return completed;
    }

    @Override
    public String toString() {
        return "EmployeeWorkStatusAnalyticsEntity{" +
                "employeeId='" + employeeId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", estimationsCount=" + estimationsCount +
                ", detailedEstimationsCount=" + detailedEstimationsCount +
                ", procurementsCount=" + procurementsCount +
                ", inProgress=" + inProgress +
                ", initalized=" + initalized +
                ", notStarted=" + notStarted +
                ", onHold=" + onHold +
                ", completed=" + completed +
                '}';
    }
}
