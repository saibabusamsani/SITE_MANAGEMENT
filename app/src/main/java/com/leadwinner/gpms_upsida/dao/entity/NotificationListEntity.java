package com.leadwinner.gpms_upsida.dao.entity;

import com.leadwinner.gpms_upsida.utils.Utils;

/**
 * Created by Srinivasv on 1/3/2018.
 */

public class NotificationListEntity {

    private String id;

    private long createdDate;

    private String message;

    private Utils.ReadStatusType type;

    private int readStatus;

    public String getId() {
        return id;
    }

    public long getCreatedDate() {
        return createdDate;
    }

    public Utils.ReadStatusType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public int getReadStatus() {
        return readStatus;
    }

    @Override
    public String toString() {
        return "NotificationListEntity{" +
                "id='" + id + '\'' +
                ", createdDate=" + createdDate +
                ", message='" + message + '\'' +
                ", type='" + type + '\'' +
                ", readStatus=" + readStatus +
                '}';
    }
}
