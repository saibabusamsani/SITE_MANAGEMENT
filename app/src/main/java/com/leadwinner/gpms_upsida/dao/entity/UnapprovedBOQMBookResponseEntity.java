package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 25/03/2017.
 */
public class UnapprovedBOQMBookResponseEntity implements Serializable {

    private String boqItemNumber;

    private boolean status;

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "UnapprovedBOQMBookResponseEntity{" +
                "boqItemNumber='" + boqItemNumber + '\'' +
                ", status=" + status +
                '}';
    }
}
