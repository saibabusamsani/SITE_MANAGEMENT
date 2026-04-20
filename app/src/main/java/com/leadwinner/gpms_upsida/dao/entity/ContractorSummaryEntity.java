package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 31/03/2018.
 */

public class ContractorSummaryEntity {
    private int mbRecordingsCount, dprRecordingsCount, qcInspectionsRecordingsCount;

    private double totalApprovedAmount, totalExecutedAmount, paidAmount, finalAmount, outstandingAmount;

    public int getMbRecordingsCount() {
        return mbRecordingsCount;
    }

    public int getDprRecordingsCount() {
        return dprRecordingsCount;
    }

    public int getQcInspectionsRecordingsCount() {
        return qcInspectionsRecordingsCount;
    }

    public double getTotalApprovedAmount() {
        return totalApprovedAmount;
    }

    public double getTotalExecutedAmount() {
        return totalExecutedAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public double getOutstandingAmount() {
        return outstandingAmount;
    }

    @Override
    public String toString() {
        return "ContractorSummaryEntity{" +
                "mbRecordingsCount=" + mbRecordingsCount +
                ", dprRecordingsCount=" + dprRecordingsCount +
                ", qcInspectionsRecordingsCount=" + qcInspectionsRecordingsCount +
                ", totalApprovedAmount=" + totalApprovedAmount +
                ", totalExecutedAmount=" + totalExecutedAmount +
                ", paidAmount=" + paidAmount +
                ", finalAmount=" + finalAmount +
                ", outstandingAmount=" + outstandingAmount +
                '}';
    }
}
