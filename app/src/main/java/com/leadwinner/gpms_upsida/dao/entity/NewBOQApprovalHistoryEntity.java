package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 25/11/2016.
 */
public class NewBOQApprovalHistoryEntity implements Serializable {
    private String id;

    private String status;

    private String modifiedFrom;

    private String comments;

    private long createdAt;

    private String employeeName;

    private String designation;

    public String getStatus() {
        return status;
    }

    public String getModifiedFrom() {
        return modifiedFrom;
    }

    public String getComments() {
        return comments;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public String toString() {
        return "NewBOQApprovalHistoryEntity{" +
                "id='" + id + '\'' +
                ", status='" + status + '\'' +
                ", modifiedFrom='" + modifiedFrom + '\'' +
                ", comments='" + comments + '\'' +
                ", createdAt=" + createdAt +
                ", employeeName='" + employeeName + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }
}
