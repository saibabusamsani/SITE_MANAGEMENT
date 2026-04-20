package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Administrator on 1/11/2018.
 */

public class MileStonesReadStatusEntity {

    private String id;
    private int readStatus;

    private String winCode;

    private String empConId;

    private String recordId;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public void setReadStatus(int readStatus) {
        this.readStatus = readStatus;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getEmpConId() {
        return empConId;
    }

    public void setEmpConId(String empConId) {
        this.empConId = empConId;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    @Override
    public String toString() {
        return "MileStonesReadStatusEntity{" +
                "id='" + id + '\'' +
                ", readStatus=" + readStatus +
                ", winCode='" + winCode + '\'' +
                ", empConId='" + empConId + '\'' +
                ", recordId='" + recordId + '\'' +
                '}';
    }
}
