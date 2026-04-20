package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by sravan on 11/16/2017.
 */

public class ForNightlyReportsDateEntity {

    private long fromDate;

    private long toDate;

    private float targetQty;


    public double getFromDate() {
        return fromDate;
    }

    public double getToDate() {
        return toDate;
    }

    public float getTargetQty() {
        return targetQty;
    }

    @Override
    public String toString() {
        return "ForNightlyReportsDateEntity{" +
                "fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", targetQty=" + targetQty +
                '}';
    }
}
