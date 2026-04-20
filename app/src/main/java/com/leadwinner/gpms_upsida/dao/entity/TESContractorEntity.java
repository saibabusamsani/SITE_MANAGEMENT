package com.leadwinner.gpms_upsida.dao.entity;

public class TESContractorEntity {

    private String id;
    private String contractorCode;
    private boolean isSelected;
    private boolean isDeleted;
    private boolean isEligible;
    private String contractorName;

    public String getId() {
        return id;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public boolean isEligible() {
        return isEligible;
    }

    public String getContractorName() {
        return contractorName;
    }
}
