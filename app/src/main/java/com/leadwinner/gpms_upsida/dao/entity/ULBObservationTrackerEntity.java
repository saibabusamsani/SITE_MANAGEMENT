package com.leadwinner.gpms_upsida.dao.entity;

import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.Serializable;

/**
 * Created by Lopamudra on 5/06/2018.
 */

public class ULBObservationTrackerEntity implements Serializable {

    private final String typeName;
    Utils.Stages stage;
    private String noOfWorks;
    private String workName;
    private String fileNumber;
    private String winCode;
    private String detailedEstimationNumber;
    private boolean isAdminSanctionedWork;
    private boolean procurementCompleted;
    private String mainCategory;
    private String wokrOrderStatus;
    private String billNumber;
    private String billStatus;
    private String workSlipReferenceNumber;
    private String currentStatus;
    private String status;
    private String ulbName;
    private String ulbMagnitude;
    private String ward;
    private String locality;
    private long modifiedAt;
    private long createdAt;
    private long estimationCreatedAt;
    private long detailedEstimateCreatedAt;
    private long adminSanctionDate;
    private long technicalSanctionDate;
    private long procurementCreatedAt;
    private long requisitionDate;
    private long billDate;
    private long workOrderCreatedAt;
    private double estimatedAmount;
    private double estimatedContractValue;
    private double adminSanctionAmount;
    private double technicalSanctionAmount;
    private double finalAmount;
    private double paidAmount;
    private double outstandingAmount;
    private double agreementAmount;
    private double tenderPercentage;
    private String name;
    private String employeeName;
    private String modifiedByEmployeeName;
    private String currentApproverName;
    private String technicalSanctionBy;
    private String adminSanctionBy;
    private String designation;
    private String currentApproverDesignation;
    private String modifiedByDesignation;
    private String designationName;
    private String createdEmployeeName;
    private String createdEmployeeDesignation;
    private String submittedByEmployee;
    private String submittedByDesignation;
    private String contractorName;
    private String modeOfAllotment;
    private String nextApproverEmployee;
    private String nextApproverDesignation;
    private String memoNumber;
    private String sender;
    private String receiver;
    private String senderDesignation;
    private String receiverDesignation;
    private String adminSanctionNumber;
    private String technicalSanctionNumber;
    private String contractorMobileNumber;
    private int type;
    private boolean isMigratedFromTransitional;
    private String nextApproverName;

    public ULBObservationTrackerEntity(String typeName, String noOfWorks, Utils.Stages stage) {
        this.typeName = typeName;
        this.noOfWorks = noOfWorks;
        this.stage = stage;
    }

    public String getTypeName() {
        return typeName;
    }

    public Utils.Stages getStage() {
        return stage;
    }

    public void setStage(Utils.Stages stage) {
        this.stage = stage;
    }

    public String getNoOfWorks() {
        return noOfWorks;
    }

    public void setNoOfWorks(String noOfWorks) {
        this.noOfWorks = noOfWorks;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getDetailedEstimationNumber() {
        return detailedEstimationNumber;
    }

    public void setDetailedEstimationNumber(String detailedEstimationNumber) {
        this.detailedEstimationNumber = detailedEstimationNumber;
    }

    public boolean isAdminSanctionedWork() {
        return isAdminSanctionedWork;
    }

    public void setAdminSanctionedWork(boolean adminSanctionedWork) {
        isAdminSanctionedWork = adminSanctionedWork;
    }

    public boolean isProcurementCompleted() {
        return procurementCompleted;
    }

    public void setProcurementCompleted(boolean procurementCompleted) {
        this.procurementCompleted = procurementCompleted;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getWokrOrderStatus() {
        return wokrOrderStatus;
    }

    public void setWokrOrderStatus(String wokrOrderStatus) {
        this.wokrOrderStatus = wokrOrderStatus;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public String getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public String getWorkSlipReferenceNumber() {
        return workSlipReferenceNumber;
    }

    public void setWorkSlipReferenceNumber(String workSlipReferenceNumber) {
        this.workSlipReferenceNumber = workSlipReferenceNumber;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getUlbMagnitude() {
        return ulbMagnitude;
    }

    public void setUlbMagnitude(String ulbMagnitude) {
        this.ulbMagnitude = ulbMagnitude;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public long getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(long modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getEstimationCreatedAt() {
        return estimationCreatedAt;
    }

    public void setEstimationCreatedAt(long estimationCreatedAt) {
        this.estimationCreatedAt = estimationCreatedAt;
    }

    public long getDetailedEstimateCreatedAt() {
        return detailedEstimateCreatedAt;
    }

    public void setDetailedEstimateCreatedAt(long detailedEstimateCreatedAt) {
        this.detailedEstimateCreatedAt = detailedEstimateCreatedAt;
    }

    public long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public void setAdminSanctionDate(long adminSanctionDate) {
        this.adminSanctionDate = adminSanctionDate;
    }

    public long getTechnicalSanctionDate() {
        return technicalSanctionDate;
    }

    public void setTechnicalSanctionDate(long technicalSanctionDate) {
        this.technicalSanctionDate = technicalSanctionDate;
    }

    public long getProcurementCreatedAt() {
        return procurementCreatedAt;
    }

    public void setProcurementCreatedAt(long procurementCreatedAt) {
        this.procurementCreatedAt = procurementCreatedAt;
    }

    public long getRequisitionDate() {
        return requisitionDate;
    }

    public void setRequisitionDate(long requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public long getBillDate() {
        return billDate;
    }

    public void setBillDate(long billDate) {
        this.billDate = billDate;
    }

    public long getWorkOrderCreatedAt() {
        return workOrderCreatedAt;
    }

    public void setWorkOrderCreatedAt(long workOrderCreatedAt) {
        this.workOrderCreatedAt = workOrderCreatedAt;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public double getAdminSanctionAmount() {
        return adminSanctionAmount;
    }

    public void setAdminSanctionAmount(double adminSanctionAmount) {
        this.adminSanctionAmount = adminSanctionAmount;
    }

    public double getTechnicalSanctionAmount() {
        return technicalSanctionAmount;
    }

    public void setTechnicalSanctionAmount(double technicalSanctionAmount) {
        this.technicalSanctionAmount = technicalSanctionAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public double getOutstandingAmount() {
        return outstandingAmount;
    }

    public void setOutstandingAmount(double outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getModifiedByEmployeeName() {
        return modifiedByEmployeeName;
    }

    public void setModifiedByEmployeeName(String modifiedByEmployeeName) {
        this.modifiedByEmployeeName = modifiedByEmployeeName;
    }

    public String getCurrentApproverName() {
        return currentApproverName;
    }

    public void setCurrentApproverName(String currentApproverName) {
        this.currentApproverName = currentApproverName;
    }

    public String getTechnicalSanctionBy() {
        return technicalSanctionBy;
    }

    public void setTechnicalSanctionBy(String technicalSanctionBy) {
        this.technicalSanctionBy = technicalSanctionBy;
    }

    public String getAdminSanctionBy() {
        return adminSanctionBy;
    }

    public void setAdminSanctionBy(String adminSanctionBy) {
        this.adminSanctionBy = adminSanctionBy;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public void setCurrentApproverDesignation(String currentApproverDesignation) {
        this.currentApproverDesignation = currentApproverDesignation;
    }

    public String getModifiedByDesignation() {
        return modifiedByDesignation;
    }

    public void setModifiedByDesignation(String modifiedByDesignation) {
        this.modifiedByDesignation = modifiedByDesignation;
    }

    public String getDesignationName() {
        return designationName;
    }

    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }

    public String getCreatedEmployeeName() {
        return createdEmployeeName;
    }

    public void setCreatedEmployeeName(String createdEmployeeName) {
        this.createdEmployeeName = createdEmployeeName;
    }

    public String getCreatedEmployeeDesignation() {
        return createdEmployeeDesignation;
    }

    public void setCreatedEmployeeDesignation(String createdEmployeeDesignation) {
        this.createdEmployeeDesignation = createdEmployeeDesignation;
    }

    public String getSubmittedByEmployee() {
        return submittedByEmployee;
    }

    public void setSubmittedByEmployee(String submittedByEmployee) {
        this.submittedByEmployee = submittedByEmployee;
    }

    public String getSubmittedByDesignation() {
        return submittedByDesignation;
    }

    public void setSubmittedByDesignation(String submittedByDesignation) {
        this.submittedByDesignation = submittedByDesignation;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    public String getNextApproverEmployee() {
        return nextApproverEmployee;
    }

    public void setNextApproverEmployee(String nextApproverEmployee) {
        this.nextApproverEmployee = nextApproverEmployee;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public String getMemoNumber() {
        return memoNumber;
    }

    public void setMemoNumber(String memoNumber) {
        this.memoNumber = memoNumber;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getSenderDesignation() {
        return senderDesignation;
    }

    public void setSenderDesignation(String senderDesignation) {
        this.senderDesignation = senderDesignation;
    }

    public String getReceiverDesignation() {
        return receiverDesignation;
    }

    public void setReceiverDesignation(String receiverDesignation) {
        this.receiverDesignation = receiverDesignation;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public boolean isMigratedFromTransitional() {
        return isMigratedFromTransitional;
    }

    public void setMigratedFromTransitional(boolean migratedFromTransitional) {
        isMigratedFromTransitional = migratedFromTransitional;
    }

    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public void setAdminSanctionNumber(String adminSanctionNumber) {
        this.adminSanctionNumber = adminSanctionNumber;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public void setTechnicalSanctionNumber(String technicalSanctionNumber) {
        this.technicalSanctionNumber = technicalSanctionNumber;
    }

    public String getContractorMobileNumber() {
        return contractorMobileNumber;
    }

    public void setContractorMobileNumber(String contractorMobileNumber) {
        this.contractorMobileNumber = contractorMobileNumber;
    }

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public double getTenderPercentage() {
        return tenderPercentage;
    }

    public void setTenderPercentage(double tenderPercentage) {
        this.tenderPercentage = tenderPercentage;
    }

    public String getNextApproverName() {
        return nextApproverName;
    }

    public void setNextApproverName(String nextApproverName) {
        this.nextApproverName = nextApproverName;
    }
}
