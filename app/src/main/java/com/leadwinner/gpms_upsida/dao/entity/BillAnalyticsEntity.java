package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 4/08/2016.
 */
public class BillAnalyticsEntity implements Serializable {
    private float paidAmount;
    private float outstandingAmount;

    public float getPaidAmount() {
        return paidAmount;
    }

    public float getOutstandingAmount() {
        return outstandingAmount;
    }

    @Override
    public String toString() {
        return "BillAnalyticsEntity{" +
                "paidAmount=" + paidAmount +
                ", outstandingAmount=" + outstandingAmount +
                '}';
    }
}
