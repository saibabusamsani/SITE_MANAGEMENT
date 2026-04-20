package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 9/1/2017.
 */
public class DPRApproveEntity {

    private String dprId;

    private String signature;

    private long createdAt;

    private String gpsAddress;

    private String gpsLocation;

    private String dprReferenceNumber;

    private String winCode;

    private List<DPRcontractorBOQsEntities> contractorDPRBOQsEntities;

    private List<ImageEntity> contractorDPRImagesHistoryEntities;

    public void setDprId(String dprId) {
        this.dprId = dprId;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public void setGpsAddress(String gpsAddress) {
        this.gpsAddress = gpsAddress;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public void setContractorDPRBOQsEntities(List<DPRcontractorBOQsEntities> contractorDPRBOQsEntities) {
        this.contractorDPRBOQsEntities = contractorDPRBOQsEntities;
    }

    public List<ImageEntity> getContractorDPRImagesHistoryEntities() {
        return contractorDPRImagesHistoryEntities;
    }

    public void setContractorDPRImagesHistoryEntities(List<ImageEntity> contractorDPRImagesHistoryEntities) {
        this.contractorDPRImagesHistoryEntities = contractorDPRImagesHistoryEntities;
    }

    public String getDprReferenceNumber() {
        return dprReferenceNumber;
    }

    public void setDprReferenceNumber(String dprReferenceNumber) {
        this.dprReferenceNumber = dprReferenceNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    @Override
    public String toString() {
        return "DPRApproveEntity{" +
                "dprId='" + dprId + '\'' +
                ", signature='" + signature + '\'' +
                ", createdAt=" + createdAt +
                ", gpsAddress='" + gpsAddress + '\'' +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", dprReferenceNumber='" + dprReferenceNumber + '\'' +
                ", winCode='" + winCode + '\'' +
                ", contractorDPRBOQsEntities=" + contractorDPRBOQsEntities +
                ", contractorDPRImagesHistoryEntities=" + contractorDPRImagesHistoryEntities +
                '}';
    }
}
