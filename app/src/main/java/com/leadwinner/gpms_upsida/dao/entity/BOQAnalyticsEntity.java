package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 10/06/2016.
 */
public class BOQAnalyticsEntity implements Serializable {
    private String boqItemNumber;

    private String shortName;

    private float approvedQuantity;

    private float executedQuantity;

    private String uomName;

    public String getShortName() {
        return shortName;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public String getUomName() {
        return uomName;
    }

    @Override
    public String toString() {
        return "BOQAnalyticsEntity{" +
                "boqItemNumber='" + boqItemNumber + '\'' +
                ", shortName='" + shortName + '\'' +
                ", approvedQuantity=" + approvedQuantity +
                ", executedQuantity=" + executedQuantity +
                ", uomName='" + uomName + '\'' +
                '}';
    }
}
