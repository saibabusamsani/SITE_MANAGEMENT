package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 12/09/2016.
 */
public class DetailedEstimationProvisionsEntity implements Serializable {

    private String id;

    private String provisionName;

    private float percentage;

    private double provisionAmount;

    public String getProvisionName() {
        return provisionName;
    }

    public float getPercentage() {
        return percentage;
    }

    public double getProvisionAmount() {
        return provisionAmount;
    }

    @Override
    public String toString() {
        return "DetailedEstimationProvisionsEntity{" +
                "id='" + id + '\'' +
                ", provisionName='" + provisionName + '\'' +
                ", percentage=" + percentage +
                ", provisionAmount=" + provisionAmount +
                '}';
    }
}
