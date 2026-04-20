package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 24/03/2017.
 */
public class NewBOQResponseEntity implements Serializable {

    private String id;

    private String boqItemNumber;

    private String referenceNumber;

    public String getId() {
        return id;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    @Override
    public String toString() {
        return "NewBOQResponseEntity{" +
                "id='" + id + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                '}';
    }
}
