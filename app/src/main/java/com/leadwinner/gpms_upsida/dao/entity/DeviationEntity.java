package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class DeviationEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;

    private long createdAt;

    private String gpsLocation;

    private int deviationType;

    private float quantity;

    private String description;

    private int deviationsOrder;

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public int getDeviationType() {
        return deviationType;
    }

    public void setDeviationType(int deviationType) {
        this.deviationType = deviationType;
    }

    public float getQuantity() {
        return quantity;
    }

    public void setQuantity(float quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDeviationsOrder(int deviationsOrder) {
        this.deviationsOrder = deviationsOrder;
    }

    @Override
    public String toString() {
        return "DeviationEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", deviationType=" + deviationType +
                ", quantity=" + quantity +
                ", description='" + description + '\'' +
                ", deviationsOrder=" + deviationsOrder +
                '}';
    }
}
