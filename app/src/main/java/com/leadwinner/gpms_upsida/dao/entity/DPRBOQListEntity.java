package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;

/**
 * Created by Administrator on 8/30/2017.
 */
@Entity
public class DPRBOQListEntity {

    private String id;

    private String boqItemNumber;

    private String boqId;

    private float executedQuantity;

    private int uomId;

    private String comments;

    private boolean boqStatus;

    private String uomName;

    private String itemDescription;

    private String aliasName;

    private boolean isNewBOQ;

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getId() {
        return id;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public boolean isBoqStatus() {
        return boqStatus;
    }

    public void setBoqStatus(boolean boqStatus) {
        this.boqStatus = boqStatus;
    }

    public String getBoqId() {
        return boqId;
    }

    public void setBoqId(String boqId) {
        this.boqId = boqId;
    }

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(float executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getUomName() {
        return uomName;
    }

    public String getBoqItemDescription() {
        return itemDescription;
    }

    public String getAliasName() {
        return aliasName;
    }

    public boolean isNewBOQ() {
        return isNewBOQ;
    }

    @Override
    public String toString() {
        return "DPRBOQListEntity{" +
                "id='" + id + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", boqId='" + boqId + '\'' +
                ", executedQuantity=" + executedQuantity +
                ", uomId=" + uomId +
                ", comments='" + comments + '\'' +
                ", boqStatus=" + boqStatus +
                ", uomName='" + uomName + '\'' +
                ", itemDescription='" + itemDescription + '\'' +
                ", aliasName='" + aliasName + '\'' +
                ", isNewBOQ=" + isNewBOQ +
                '}';
    }
}
