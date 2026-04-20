package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Srinivasv on 9/16/2016.
 */
public class DetailsEstimationsCommentsEntity implements Serializable {

    private String comment;

    private String detailEstimatesId;

    private String itemRefNumber;

    private String employeeName;

    private String employeeDesignation;

    public void setDetailEstimatesId(String detailEstimatesId) {
        this.detailEstimatesId = detailEstimatesId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }


    public void setItemRefNumber(String itemRefNumber) {
        this.itemRefNumber = itemRefNumber;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setEmployeeDesignation(String employeeDesignation) {
        this.employeeDesignation = employeeDesignation;
    }

    @Override
    public String toString() {
        return "DetailsEstimationsCommentsEntity{" +
                "comment='" + comment + '\'' +
                ", detailEstimatesId='" + detailEstimatesId + '\'' +
                ", itemRefNumber='" + itemRefNumber + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", employeeDesignation='" + employeeDesignation + '\'' +
                '}';
    }
}


