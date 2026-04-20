package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 26/08/2016.
 */
public class PendingRecordEntity implements Serializable {

    private String winCode;

    private String mbReferenceNumber;

    private String employeeName;

    private String designationName;

    private String pendingTime;

    private String workName;

    private String currentStatus;

    private int readStatus;

    public int getReadStatus() {
        return readStatus;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getMbReferenceNumber() {
        return mbReferenceNumber;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignationName() {
        return designationName;
    }

    public String getPendingTime() {
        return pendingTime;
    }

    public String getWorkName() {
        return workName;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    @Override
    public String toString() {
        return "PendingRecordEntity{" +
                "winCode='" + winCode + '\'' +
                ", mbReferenceNumber='" + mbReferenceNumber + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", pendingTime='" + pendingTime + '\'' +
                ", workName='" + workName + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", readStatus=" + readStatus +
                '}';
    }
}
