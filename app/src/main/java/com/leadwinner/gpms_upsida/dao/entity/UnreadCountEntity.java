package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Administrator on 12/22/2017.
 */

public class UnreadCountEntity {

    private int milestonesUnreadCount;

    private int mbookHistoryUnreadCount;

    private int newBoqUnreadCount;

    private int qcInspectionUnreadCount;

    private int dprsUnreadCount;

    private int contractorMBRecordingsUnreadCount;

    private int visualAuditUnreadCount;

    private int gcmUnreadCount;

    private int pendingRecordsUnreadCount;

    private int messagesUnreadCount;

    private int hindranceRegisterUnreadCount;


    public int getMessagesUnreadCount() {
        return messagesUnreadCount;
    }

    public int getPendingRecordsUnreadCount() {
        return pendingRecordsUnreadCount;
    }

    public int getNewBoqUnreadCount() {
        return newBoqUnreadCount;
    }

    public int getQcInspectionUnreadCount() {
        return qcInspectionUnreadCount;
    }

    public int getDprsUnreadCount() {
        return dprsUnreadCount;
    }

    public int getContractorMBRecordingsUnreadCount() {
        return contractorMBRecordingsUnreadCount;
    }

    public int getVisualAuditUnreadCount() {
        return visualAuditUnreadCount;
    }

    public int getGcmUnreadCount() {
        return gcmUnreadCount;
    }

    public int getMilestonesUnreadCount() {
        return milestonesUnreadCount;
    }

    public int getHindranceRegisterUnreadCount() {
        return hindranceRegisterUnreadCount;
    }

    @Override
    public String toString() {
        return "UnreadCountEntity{" +
                "milestonesUnreadCount=" + milestonesUnreadCount +
                ", mbookHistoryUnreadCount=" + mbookHistoryUnreadCount +
                ", newBoqUnreadCount=" + newBoqUnreadCount +
                ", qcInspectionUnreadCount=" + qcInspectionUnreadCount +
                ", dprsUnreadCount=" + dprsUnreadCount +
                ", contractorMBRecordingsUnreadCount=" + contractorMBRecordingsUnreadCount +
                ", visualAuditUnreadCount=" + visualAuditUnreadCount +
                ", gcmUnreadCount=" + gcmUnreadCount +
                ", pendingRecordsUnreadCount=" + pendingRecordsUnreadCount +
                ", messagesUnreadCount=" + messagesUnreadCount +
                ", hindranceRegisterUnreadCount=" + hindranceRegisterUnreadCount +
                '}';
    }
}
