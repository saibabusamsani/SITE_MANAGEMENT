package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 22/05/2017.
 */
public class DetailedEstBOQMeasurementEntity implements Serializable {
    private String id;

    private String itemName;

    private float numbers;

    private float count;

    private float length;

    private float width;

    private float height;

    private float quantity;

    public String getItemName() {
        return itemName;
    }

    public float getNumbers() {
        return numbers;
    }

    public float getCount() {
        return count;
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

    public float getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "DetailedEstBOQMeasurementEntity{" +
                "id='" + id + '\'' +
                ", itemName='" + itemName + '\'' +
                ", numbers=" + numbers +
                ", count=" + count +
                ", length=" + length +
                ", width=" + width +
                ", height=" + height +
                ", quantity=" + quantity +
                '}';
    }
}
