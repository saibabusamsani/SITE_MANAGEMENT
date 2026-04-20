package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 19/06/2017.
 */
public class DetailedEstimationApprovalEntity implements Serializable {

    private String detailedEstimateId;

    private String status;

    private String nextApproverId;

    private String comments;

    private String signature;

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    @Override
    public String toString() {
        return "DetailedEstimationApprovalEntity{" +
                "detailedEstimateId='" + detailedEstimateId + '\'' +
                ", status='" + status + '\'' +
                ", nextApproverId='" + nextApproverId + '\'' +
                ", comments='" + comments + '\'' +
                ", signature='" + signature + '\'' +
                '}';
    }
}
