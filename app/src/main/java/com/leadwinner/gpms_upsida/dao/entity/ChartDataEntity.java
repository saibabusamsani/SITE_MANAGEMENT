package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 26/07/2016.
 */
public class ChartDataEntity implements Serializable {

    private String id;
    private String typeName;
    private int noOfWorks;

    public String getId() {
        return id;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getNoOfWorks() {
        return noOfWorks;
    }

    @Override
    public String toString() {
        return "ChartDataEntity{" +
                "id='" + id + '\'' +
                ", typeName='" + typeName + '\'' +
                ", noOfWorks=" + noOfWorks +
                '}';
    }
}
