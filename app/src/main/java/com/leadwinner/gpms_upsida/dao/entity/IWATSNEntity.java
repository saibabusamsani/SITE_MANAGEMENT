package com.leadwinner.gpms_upsida.dao.entity;

public class IWATSNEntity {
    private String adminSanctionNumber;

    private Double adminSanctionAmount;

    private Long adminSanctionDate;

    private Double technicalSanctionAmount;

    private Long technicalSanctionDate;
    private double plinthArea;

    public double getPlinthArea() {
        return plinthArea;
    }

    public void setPlinthArea(double plinthArea) {
        this.plinthArea = plinthArea;
    }

    public String getCssr() {
        return cssr;
    }

    public void setCssr(String cssr) {
        this.cssr = cssr;
    }

    private String cssr;
    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public void setAdminSanctionNumber(String adminSanctionNumber) {
        this.adminSanctionNumber = adminSanctionNumber;
    }

    public Double getAdminSanctionAmount() {
        return adminSanctionAmount;
    }

    public void setAdminSanctionAmount(Double adminSanctionAmount) {
        this.adminSanctionAmount = adminSanctionAmount;
    }

    public Long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public void setAdminSanctionDate(Long adminSanctionDate) {
        this.adminSanctionDate = adminSanctionDate;
    }

    public Double getTechnicalSanctionAmount() {
        return technicalSanctionAmount;
    }

    public void setTechnicalSanctionAmount(Double technicalSanctionAmount) {
        this.technicalSanctionAmount = technicalSanctionAmount;
    }

    public Long getTechnicalSanctionDate() {
        return technicalSanctionDate;
    }

    public void setTechnicalSanctionDate(Long technicalSanctionDate) {
        this.technicalSanctionDate = technicalSanctionDate;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public void setTechnicalSanctionNumber(String technicalSanctionNumber) {
        this.technicalSanctionNumber = technicalSanctionNumber;
    }

    private String technicalSanctionNumber;
}
