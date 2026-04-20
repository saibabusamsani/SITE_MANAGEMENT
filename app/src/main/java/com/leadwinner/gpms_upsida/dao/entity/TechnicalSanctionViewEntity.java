package com.leadwinner.gpms_upsida.dao.entity;

public class TechnicalSanctionViewEntity {
    private String ulbMagnitude;
    private String currentStatus;
    private long modifiedAt;
    private String currentApproverEmployeeName;
    private double estimatedContractValue;
    private String winCode;
    private String workName;
    private int ulbGradeId;
    private String currentApproverDesignation;
    private String currentApproverEmployeeId;
    private String name;
    private String ulbName;
    private String designation;
    private String nextApproverEmployeeId;
    private double estimatedAmount;
    private Double technicalSanctionAmount;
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

    public Double getTechnicalSanctionAmount() {
        return technicalSanctionAmount;
    }

    public void setTechnicalSanctionAmount(Double technicalSanctionAmount) {
        this.technicalSanctionAmount = technicalSanctionAmount;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public void setTechnicalSanctionNumber(String technicalSanctionNumber) {
        this.technicalSanctionNumber = technicalSanctionNumber;
    }

    private String technicalSanctionNumber;

    public boolean isTechnicalSanctioned() {
        return isTechnicalSanctioned;
    }

    public void setTechnicalSanctioned(boolean technicalSanctioned) {
        isTechnicalSanctioned = technicalSanctioned;
    }

    private boolean isTechnicalSanctioned;
    public boolean isDetailedEstimateUploaded() {
        return areDEFileUpoladed;
    }

    public void setDetailedEstimateUploaded(boolean detailedEstimateUploaded) {
        areDEFileUpoladed = detailedEstimateUploaded;
    }

    private boolean areDEFileUpoladed;

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getUlbMagnitude() {
        return ulbMagnitude;
    }

    public void setUlbMagnitude(String ulbMagnitude) {
        this.ulbMagnitude = ulbMagnitude;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public String getCurrentApproverEmployeeName() {
        return currentApproverEmployeeName;
    }

    public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
        this.currentApproverEmployeeName = currentApproverEmployeeName;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public int getUlbGradeId() {
        return ulbGradeId;
    }

    public void setUlbGradeId(int ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getCurrentApproverEmployeeId() {
        return currentApproverEmployeeId;
    }

    public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
        this.currentApproverEmployeeId = currentApproverEmployeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    @Override
    public String toString() {
        return
                "TechnicalSanctionViewEntity{" +
                        "ulbMagnitude = '" + ulbMagnitude + '\'' +
                        ",currentStatus = '" + currentStatus + '\'' +
                        ",modifiedAt = '" + modifiedAt + '\'' +
                        ",currentApproverEmployeeName = '" + currentApproverEmployeeName + '\'' +
                        ",estimatedContractValue = '" + estimatedContractValue + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",ulbGradeId = '" + ulbGradeId + '\'' +
                        ",currentApproverDesignation = '" + currentApproverDesignation + '\'' +
                        ",currentApproverEmployeeId = '" + currentApproverEmployeeId + '\'' +
                        ",name = '" + name + '\'' +
                        ",ulbName = '" + ulbName + '\'' +
                        ",designation = '" + designation + '\'' +
                        ",estimatedAmount = '" + estimatedAmount + '\'' +
                        "}";
    }
}
