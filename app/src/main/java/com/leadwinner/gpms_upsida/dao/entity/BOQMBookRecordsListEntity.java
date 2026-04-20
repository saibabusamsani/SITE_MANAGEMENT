package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 6/03/2017.
 */
public class BOQMBookRecordsListEntity implements Serializable {

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    private String boqItemNumber;

    private String itemDescription;

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    @Override
    public String toString() {
        return "BOQMBookRecordsListEntity{" +
                "boqItemNumber='" + boqItemNumber + '\'' +
                ", itemDescription='" + itemDescription + '\'' +
                '}';
    }
}
