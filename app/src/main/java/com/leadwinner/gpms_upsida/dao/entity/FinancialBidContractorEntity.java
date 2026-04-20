package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

public class FinancialBidContractorEntity implements Serializable {

    private String id;

    private String contractorName;

    private String contractorCode;

    private double estimatedAmount;

    private double estimatedContractValue;

    private double tenderContractValue;

    private float tenderPercentage;

    private String mobileNumber;

    private String contractorMobileNumber;

    private boolean isTechnicalEvalutionStageCompleted;
    private boolean isSentForTechnicalEvalutionApproval;
    private boolean isSentForFinancialBidApproval;
    private boolean isRecalledForTender;

    private boolean isSelected;

    private boolean isDeleted;

    private String recommendedBy;

    public String getId() {
        return id;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

    public String getContractorName() {
        return contractorName;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public boolean isTechnicalEvalutionStageCompleted() {
        return isTechnicalEvalutionStageCompleted;
    }

    public boolean isSentForTechnicalEvalutionApproval() {
        return isSentForTechnicalEvalutionApproval;
    }

    public boolean isSentForFinancialBidApproval() {
        return isSentForFinancialBidApproval;
    }

    public boolean isRecalledForTender() {
        return isRecalledForTender;
    }

    public double getTenderContractValue() {
        return tenderContractValue;
    }

    public float getTenderPercentage() {
        return tenderPercentage;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getContractorMobileNumber() {
        return contractorMobileNumber;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public String getRecommendedBy() {
        return recommendedBy;
    }

    public void setRecommendedBy(String recommendedBy) {
        this.recommendedBy = recommendedBy;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
