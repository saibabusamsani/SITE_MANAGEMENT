package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 6/09/2016.
 */
public class DetailedEstimationsEntity implements Serializable {
    private String id;

    private String workName;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String detailedEstimationNumber;

    private double estimatedContractValue;

    private double estimatedAmount;

    private boolean procurementCompleted;

    private String ulbName;

    private String workType;

    private String modifiedByName;

    private String modifiedByDesignation;

    private long detailedEstimateModifiedAt;

    private double lumpSumAmount;

    private String noteDescription;

    private long adminSanctionDate;

    private String technicalSanctionBy;

    private String adminSanctionBy;

    private String adminSanctionNumber;

    private String technicalSanctionNumber;

    private double plinthArea;

    public double getPlinthArea() {
        return plinthArea;
    }

    public String getCssr() {
        return cssr;
    }

    private String cssr;

    private long technicalSanctionDate;

    private List<DetailedEstimationDetailsEntity> detailedEstimationsDetailEntities;

    private List<DetailedEstimationProvisionsEntity> detailedEstimateProvisionsEntities;

    private List<BOQApprovalFunctionariesEntity> functionaries;

    private String nextApproverEmployeeId;

    private double finalEstimatedAmount;

    private double serviceChargeAmount;

    private float serviceChargePercentage;

    private double gstAmount;

    private float gstPercentage;

    private String modifiedByEmployeeName;

    private double adminSanctionAmount;

    private double technicalSanctionAmount;

    private boolean isTechnicalSanctioned;

    public String getId() {
        return id;
    }

    public String getWorkName() {
        return workName;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getModifiedByName() {
        return modifiedByName;
    }

    public String getModifiedByDesignation() {
        return modifiedByDesignation;
    }

    public long getModifiedAt() {
        return detailedEstimateModifiedAt;
    }

    public String getNoteDescription() {
        return noteDescription;
    }

    public List<DetailedEstimationProvisionsEntity> getDetailedEstimateProvisionsEntities() {
        return detailedEstimateProvisionsEntities;
    }


    public long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public String getTechnicalSanctionBy() {
        return technicalSanctionBy;
    }

    public String getAdminSanctionBy() {
        return adminSanctionBy;
    }

    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public long getTechnicalSanctionDate() {
        return technicalSanctionDate;
    }

    public double getAdminSanctionAmount() {
        return adminSanctionAmount;
    }

    public double getTechnicalSanctionAmount() {
        return technicalSanctionAmount;
    }

    public String getModifiedByEmployeeName() {
        return modifiedByEmployeeName;
    }

    public boolean isTechnicalSanctioned() {
        return isTechnicalSanctioned;
    }

    public void setTechnicalSanctioned(boolean technicalSanctioned) {
        isTechnicalSanctioned = technicalSanctioned;
    }

    @Override
    public String toString() {
        return "DetailedEstimationsEntity{" +
                "id='" + id + '\'' +
                ", workName='" + workName + '\'' +
                ", detailedEstimationNumber='" + detailedEstimationNumber + '\'' +
                ", estimatedContractValue=" + estimatedContractValue +
                ", estimatedAmount=" + estimatedAmount +
                ", procurementCompleted=" + procurementCompleted +
                ", ulbName='" + ulbName + '\'' +
                ", workType='" + workType + '\'' +
                ", modifiedByName='" + modifiedByName + '\'' +
                ", modifiedByDesignation='" + modifiedByDesignation + '\'' +
                ", detailedEstimateModifiedAt=" + detailedEstimateModifiedAt +
                ", lumpSumAmount=" + lumpSumAmount +
                ", noteDescription='" + noteDescription + '\'' +
                ", adminSanctionDate=" + adminSanctionDate +
                ", technicalSanctionBy='" + technicalSanctionBy + '\'' +
                ", adminSanctionBy='" + adminSanctionBy + '\'' +
                ", adminSanctionNumber='" + adminSanctionNumber + '\'' +
                ", technicalSanctionNumber='" + technicalSanctionNumber + '\'' +
                ", technicalSanctionDate=" + technicalSanctionDate +
                ", detailedEstimationsDetailEntities=" + detailedEstimationsDetailEntities +
                ", detailedEstimateProvisionsEntities=" + detailedEstimateProvisionsEntities +
                ", functionaries=" + functionaries +
                ", nextApproverEmployeeId='" + nextApproverEmployeeId + '\'' +
                ", finalEstimatedAmount=" + finalEstimatedAmount +
                ", serviceChargeAmount=" + serviceChargeAmount +
                ", serviceChargePercentage=" + serviceChargePercentage +
                ", gstAmount=" + gstAmount +
                ", gstPercentage=" + gstPercentage +
                ", modifiedByEmployeeName='" + modifiedByEmployeeName + '\'' +
                ", adminSanctionAmount=" + adminSanctionAmount +
                ", technicalSanctionAmount=" + technicalSanctionAmount +
                '}';
    }
}
