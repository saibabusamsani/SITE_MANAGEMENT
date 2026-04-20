package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class BillsEntity implements Serializable {


    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;
    private String status;
    private String workName;
    private String natureOfWork;
    private String mainCategory;
    private String typeOfWork;
    private String adminSanctionNumber;
    private String adminSanctionBy;
    private String technicalSanctionNumber;
    private String technicalSanctionBy;
    public double getPriceAdjAmnt() {
        return priceAdjAmnt;
    }

    public void setPriceAdjAmnt(double priceAdjAmnt) {
        this.priceAdjAmnt = priceAdjAmnt;
    }

    private double priceAdjAmnt;
    private String contractorName;
    private String budget;
    private String departmentGSTNumber;
    private String periodOfMeasurement;

    public String getPeriodOfMeasurement() {
        return periodOfMeasurement;
    }

    public void setPeriodOfMeasurement(String periodOfMeasurement) {
        this.periodOfMeasurement = periodOfMeasurement;
    }

    public String getPhysicalBillNumber() {
        return physicalBillNumber;
    }

    public void setPhysicalBillNumber(String physicalBillNumber) {
        this.physicalBillNumber = physicalBillNumber;
    }

    private String physicalBillNumber;
    private long agreementDate;
    private long technicalSanctionDate;
    private long adminSanctionDate;
    private long createdAt;
    private long endDate;
    private long startDate;
    private double agreementAmount;
    private double estimatedContractValue;
    private double estimatedAmount;
    private double technicalSanctionAmount;
    private double finalAmountWithHeld;
    private double adminSanctionAmount;
    private List<String> qcInspectionUploadedFiles;
    private String contractorApplicationForm;
    private List<WithHeldTaxEntity> withHeldTaxes;
    private String billNumber;
    private String mbPageNumber;
    private String mbNumber;
    private long mbDate;
    private long billDate;
    private int billType;
    private float tenderPercentage;
    private String contractorGstNumber;
    private String companyGstNumber;
    private int typeOfQuotation;
    private String royaltyFile;
    private List<BillDetailsEntity> billAndAbstractMBEntities;
    private List<BillTaxDeductionEntity> billTaxOrDeductionEntities;
    private double sumOfAdditions;
    private String agreementNumber;
    private String scheme;

    public double getFinalAmountWithHeld() {
        return finalAmountWithHeld;
    }

    public void setFinalAmountWithHeld(double finalAmountWithHeld) {
        this.finalAmountWithHeld = finalAmountWithHeld;
    }

    public String getCfmsToken() {
        return cfmsToken;
    }

    public List<WithHeldTaxEntity> getWithHeldtaxesList() {
        return withHeldTaxes;
    }

    public void setWithHeldtaxesList(List<WithHeldTaxEntity> withHeldTaxes) {
        this.withHeldTaxes = withHeldTaxes;
    }

    public long getCfmsDate() {
        return cfmsDate;
    }

    private String cfmsToken;
    private long cfmsDate;
    public String getSchemeCode() {
        return schemeCode;
    }

    public void setSchemeCode(String schemeCode) {
        this.schemeCode = schemeCode;
    }

    private String schemeCode;
    private String workOrderNumber;
    private long workOrderDate;
    private long actualWorkCompletionDate;

    public long getActualWorkCompletionDate() {
        return actualWorkCompletionDate;
    }

    public void setActualWorkCompletionDate(long actualWorkCompletionDate) {
        this.actualWorkCompletionDate = actualWorkCompletionDate;
    }

    public long getHandingOverDate() {
        return handingOverDate;
    }

    public void setHandingOverDate(long handingOverDate) {
        this.handingOverDate = handingOverDate;
    }

    private long handingOverDate;
    private double paidAmount;

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    private double finalAmount;

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public long getWorkOrderDate() {
        return workOrderDate;
    }

    public void setWorkOrderDate(long workOrderDate) {
        this.workOrderDate = workOrderDate;
    }

    public String getWorkOrderNumber() {
        return workOrderNumber;
    }

    public void setWorkOrderNumber(String workOrderNumber) {
        this.workOrderNumber = workOrderNumber;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getAgreementNumber() {
        return agreementNumber;
    }

    public void setAgreementNumber(String agreementNumber) {
        this.agreementNumber = agreementNumber;
    }

    public String getDepartmentGSTNumber() {
        return departmentGSTNumber;
    }

    public void setDepartmentGSTNumber(String departmentGSTNumber) {
        this.departmentGSTNumber = departmentGSTNumber;
    }

    public int getTypeOfQuotation() {
        return typeOfQuotation;
    }

    public void setTypeOfQuotation(int typeOfQuotation) {
        this.typeOfQuotation = typeOfQuotation;
    }

    public String getRoyaltyFile() {
        return royaltyFile;
    }

    public void setRoyaltyFile(String royaltyFile) {
        this.royaltyFile = royaltyFile;
    }

    public String getContractorGstNumber() {
        return contractorGstNumber;
    }

    public void setContractorGstNumber(String contractorGstNumber) {
        this.contractorGstNumber = contractorGstNumber;
    }

    public String getCompanyGstNumber() {
        return companyGstNumber;
    }

    public void setCompanyGstNumber(String companyGstNumber) {
        this.companyGstNumber = companyGstNumber;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public String getMbPageNumber() {
        return mbPageNumber;
    }

    public double getSumOfAdditions() {
        return sumOfAdditions;
    }

    public void setSumOfAdditions(double sumOfAdditions) {
        this.sumOfAdditions = sumOfAdditions;
    }

    public String getMbNumber() {
        return mbNumber;
    }

    public long getMbDate() {
        return mbDate;
    }

    public long getBillDate() {
        return billDate;
    }

    public int getBillType() {
        return billType;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getStatus() {
        return status;
    }

    public String getWorkName() {
        return workName;
    }

    public String getNatureOfWork() {
        return natureOfWork;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public String getTypeOfWork() {
        return typeOfWork;
    }

    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public String getAdminSanctionBy() {
        return adminSanctionBy;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public String getTechnicalSanctionBy() {
        return technicalSanctionBy;
    }

    public String getContractorName() {
        return contractorName;
    }

    public String getBudget() {
        return budget;
    }

    public long getAgreementDate() {
        return agreementDate;
    }

    public long getTechnicalSanctionDate() {
        return technicalSanctionDate;
    }

    public long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public long getEndDate() {
        return endDate;
    }

    public long getStartDate() {
        return startDate;
    }

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public double getTechnicalSanctionAmount() {
        return technicalSanctionAmount;
    }

    public double getAdminSanctionAmount() {
        return adminSanctionAmount;
    }

    public List<String> getQcInspectionUploadedFiles() {
        return qcInspectionUploadedFiles;
    }

    public String getContractorApplicationForm() {
        return contractorApplicationForm;
    }

    public List<BillDetailsEntity> getBillAndAbstractMBEntities() {
        return billAndAbstractMBEntities;
    }

    public List<BillTaxDeductionEntity> getBillTaxOrDeductionEntities() {
        return billTaxOrDeductionEntities;
    }

    public float getTenderPercentage() {
        return tenderPercentage;
    }
}
