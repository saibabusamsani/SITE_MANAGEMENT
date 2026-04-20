package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 11/17/2017.
 */
public class FortNightStartEndDateSavingEntity {

    private String id;

    private long startDate;

    private long endDate;

    private List<FortNightTargetQuantitySavingEntity> mileStonesForNightlyEntities;

    public void setId(String id) {
        this.id = id;
    }

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public void setMileStonesForNightlyEntities(List<FortNightTargetQuantitySavingEntity> mileStonesForNightlyEntities) {
        this.mileStonesForNightlyEntities = mileStonesForNightlyEntities;
    }

    @Override
    public String toString() {
        return "FortNightStartEndDateSavingEntity{" +
                "id='" + id + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", mileStonesForNightlyEntities=" + mileStonesForNightlyEntities +
                '}';
    }
}
