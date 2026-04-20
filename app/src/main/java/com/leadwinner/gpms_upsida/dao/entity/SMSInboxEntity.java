package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 25/08/2016.
 */
public class SMSInboxEntity implements Serializable {

    private String id;

    private String message;

    private String winCode;

    private String employeeName;

    private String workName;

    private long deliveredAt;

    private String designationName;

    private long createdDate;

    private int readStatus;

    public String getWinCode() {
        return winCode;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getWorkName() {
        return workName;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public long getCreatedDate() {
        return createdDate;
    }

    public String getId() {
        return id;
    }

    public long getDeliveredAt() {
        return deliveredAt;
    }

    public String getMessage() {
        return message;
    }


    public String getDesignationName() {
        return designationName;
    }

    @Override
    public String toString() {
        return "SMSInboxEntity{" +
                "id='" + id + '\'' +
                ", message='" + message + '\'' +
                ", winCode='" + winCode + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", workName='" + workName + '\'' +
                ", deliveredAt=" + deliveredAt +
                ", designationName='" + designationName + '\'' +
                ", readStatus=" + readStatus +
                '}';
    }
}
