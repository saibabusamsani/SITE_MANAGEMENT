package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 7/04/2018.
 */

public class SANeedAttentionEntity {

    private int retenderCount;
    private int eoatCount;
    private int notStarted;
    private int intialized;
    private int inProgress;
    private int workOrderIssued;
    private int pendingMilestonesCount;
    private int completed;

    public int getCompleted() {
        return completed;
    }

    public void setCompleted(int completed) {
        this.completed = completed;
    }

    public int getRetenderCount() {
        return retenderCount;
    }

    public int getEoatCount() {
        return eoatCount;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getIntialized() {
        return intialized;
    }

    public int getInProgress() {
        return inProgress;
    }

    public int getWorkOrderIssued() {
        return workOrderIssued;
    }

    public int getPendingMilestonesCount() {
        return pendingMilestonesCount;
    }

    @Override
    public String toString() {
        return "SANeedAttentionEntity{" +
                "retenderCount=" + retenderCount +
                ", eoatCount=" + eoatCount +
                ", notStarted=" + notStarted +
                ", intialized=" + intialized +
                ", inProgress=" + inProgress +
                ", workOrderIssued=" + workOrderIssued +
                ", pendingMilestonesCount=" + pendingMilestonesCount +
                '}';
    }
}
