package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class SetupSyncRequestEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    private long syncTime;

    private long inboxSyncTime;

    public long getSyncTime() {
        return syncTime;
    }

    public void setSyncTime(long syncTime) {
        this.syncTime = syncTime;
    }

    public void setInboxSyncTime(long inboxSyncTime) {
        this.inboxSyncTime = inboxSyncTime;
    }

    @Override
    public String toString() {
        return "SetupSyncRequestEntity{" +
                "syncTime=" + syncTime +
                ", inboxSyncTime=" + inboxSyncTime +
                '}';
    }
}
