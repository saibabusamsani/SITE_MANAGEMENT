package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 6/09/2016.
 */
public class DetailedEstimationItemsEntity implements Serializable {
    private String id;

    private String itemName;

    public String getTypeOfItem() {
        return typeOfItem;
    }

    public void setTypeOfItem(String typeOfItem) {
        this.typeOfItem = typeOfItem;
    }

    private String typeOfItem;

    private int count = 1;

    private float numbers = 1;

    private float length = 1;

    private float width = 1;

    private float height = 1;

    private double quantity;

    private boolean isDeduction;

    private String itemRefNumber;

    public String getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public int getCount() {
        return count;
    }

    public float getNumbers() {
        return numbers;
    }

    public float getLength() {
        return length;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public double getQuantity() {
        return quantity;
    }

    public boolean isDeduction() {
        return isDeduction;
    }


    public String getItemRefNumber() {
        return itemRefNumber;
    }

    @Override
    public String toString() {
        return "DetailedEstimationItemsEntity{" +
                "id='" + id + '\'' +
                ", itemName='" + itemName + '\'' +
                ", count=" + count +
                ", numbers=" + numbers +
                ", length=" + length +
                ", width=" + width +
                ", height=" + height +
                ", quantity=" + quantity +
                ", isDeduction=" + isDeduction +
                ", itemRefNumber='" + itemRefNumber + '\'' +
                '}';
    }
}
