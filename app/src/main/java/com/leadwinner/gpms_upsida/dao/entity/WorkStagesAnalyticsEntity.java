package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 20/01/2017.
 */
public class WorkStagesAnalyticsEntity implements Serializable {

    private int estimations;

    private int detailEstimations;

    private int procurements;

    private int workOrders;

    private int inceptions;

    private int loa;

    private int requisitions;

    private int asn;

    private int tsn;

    public int getEstimations() {
        return estimations;
    }

    public int getDetailEstimations() {
        return detailEstimations;
    }

    public int getProcurements() {
        return procurements;
    }

    public int getWorkOrders() {
        return workOrders;
    }

    public int getInceptions() {
        return inceptions;
    }

    public int getLoa() {
        return loa;
    }

    public int getRequisitions() {
        return requisitions;
    }

    public int getAsn() {
        return asn;
    }

    public int getTsn() {
        return tsn;
    }

    @Override
    public String toString() {
        return "WorkStagesAnalyticsEntity{" +
                "estimations=" + estimations +
                ", detailEstimations=" + detailEstimations +
                ", procurements=" + procurements +
                ", workOrders=" + workOrders +
                '}';
    }
}
