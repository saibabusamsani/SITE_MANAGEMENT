package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 11/17/2017.
 */
public class FortNightTargetQuantitySavingEntity {

    private long fromDate;

    private long toDate;

    private float targetQty;

    public long getFromDate() {
        return fromDate;
    }

    public void setFromDate(long fromDate) {
        this.fromDate = fromDate;
    }

    public long getToDate() {
        return toDate;
    }

    public void setToDate(long toDate) {
        this.toDate = toDate;
    }

    public void setTargetQty(float targetQty) {
        this.targetQty = targetQty;
    }

    @Override
    public String toString() {
        return "FortNightTargetQuantitySavingEntity{" +
                "fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", targetQty=" + targetQty +
                '}';
    }
}
