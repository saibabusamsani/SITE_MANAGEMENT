package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 6/09/2016.
 */
public class DetailedEstimationDetailsEntity implements Serializable {
    private String id;

    private String itemDescription;

    private double approvedRate;

    private double approvedQuantity;

    private double approvedAmount;

    private int units;

    private String uomName;

    public String getTypeOfItem() {
        return typeOfItem;
    }

    private String typeOfItem;

    private int uomId;

    private List<DetailedEstimationItemsEntity> detailedEstimateItemsEntities;

    public String getDescription() {
        return itemDescription;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public double getApprovedQuantity() {
        return approvedQuantity;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public int getUnits() {
        return units;
    }

    public String getUomName() {
        return uomName;
    }

    public List<DetailedEstimationItemsEntity> getDetailedEstimateItemsEntities() {
        return detailedEstimateItemsEntities;
    }

    public int getUomId() {
        return uomId;
    }

    @Override
    public String toString() {
        return "DetailedEstimationDetailsEntity{" +
                "id='" + id + '\'' +
                ", description='" + itemDescription + '\'' +
                ", approvedRate=" + approvedRate +
                ", approvedQuantity=" + approvedQuantity +
                ", approvedAmount=" + approvedAmount +
                ", units=" + units +
                ", uomName='" + uomName + '\'' +
                ", uomId=" + uomId +
                ", detailedEstimateItemsEntities=" + detailedEstimateItemsEntities +
                '}';
    }
}
