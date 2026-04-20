package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 12/07/2016.
 */
public class MilestoneAnalyticsEntity implements Serializable {
    private String milestoneName;

    private float progressPercentage;

    public String getMilestoneName() {
        return milestoneName;
    }

    public float getProgressPercentage() {
        return progressPercentage;
    }

    @Override
    public String toString() {
        return "MilestoneAnalyticsEntity{" +
                "milestoneName='" + milestoneName + '\'' +
                ", progressPercentage=" + progressPercentage +
                '}';
    }
}
