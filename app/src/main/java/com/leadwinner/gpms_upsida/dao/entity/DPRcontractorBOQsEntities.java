package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/1/2017.
 */
public class DPRcontractorBOQsEntities {

    private String id;

    private String boqItemNumber;

    private boolean boqStatus;

    private String dprReferenceNumber;

    private float executedQuantity;


    private String comments;


    public void setId(String id) {
        this.id = id;
    }

    public void setBoqId(String boqId) {
        this.boqItemNumber = boqId;
    }

    public void setBoqStatus(boolean boqStatus) {
        this.boqStatus = boqStatus;
    }

    public void setDprReferenceNumber(String dprReferenceNumber) {
        this.dprReferenceNumber = dprReferenceNumber;
    }

    public void setExecutedQuantity(float executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "DPRcontractorBOQsEntities{" +
                "id='" + id + '\'' +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", boqStatus=" + boqStatus +
                ", dprReferenceNumber='" + dprReferenceNumber + '\'' +
                ", executedQuantity=" + executedQuantity +
                ", comments='" + comments + '\'' +
                '}';
    }
}
