package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 21/03/2018.
 */

public class EoatEntity implements Serializable {

    private String workName, winCode, otherReasonForExt, comments, contractorName, engineerSignature;
    private int contractPeriod;
    private List<Hindrances> hindrances;
    private long startDate, endDate, loaCreatedAt;
    private String hindrance, message;
    private int extensionPeriod;
    private boolean canSubmitEOAT;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private boolean areAgreementDetailsUpdated;
    private List<DesignationEntity> employees;
    private String nextApproverId;
    private long extendedDate;
    private int penaltyApplicable;
    private double penaltyAmount;
    private double estimatedAmount;
    private String eoatStatus, employeeName;
    private int extensionPeriodApproved;
    private String referenceNumber;
    private boolean isInitiatedByContractor;
    private String nextApproverEmployeeName;
    private String submittedByDesignation, submittedByName;
    private String createdByDesignation;
    private String createdBy;
    private String nextApproverDesignation;
    private List<HindranceRegisterEntity> hindrancesArray;
    private String gpsLocation;
    private double estimatedContractValue;
    private List<String> reasonsArray;
    private List<String> eoatImages;
    private int typeOFEoat;

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    private String nextApproverEmployeeId;

    public int getTypeOfEoat() {
        return typeOFEoat;
    }

    public void setTypeOfEoat(int typeOfEoat) {
        this.typeOFEoat = typeOfEoat;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public boolean isAreAgreementDetailsUpdated() {
        return areAgreementDetailsUpdated;
    }

    public void setAreAgreementDetailsUpdated(boolean areAgreementDetailsUpdated) {
        this.areAgreementDetailsUpdated = areAgreementDetailsUpdated;
    }

    public List<DesignationEntity> getEmployees() {
        return employees;
    }

    public void setEmployees(List<DesignationEntity> employees) {
        this.employees = employees;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public List<HindranceRegisterEntity> getHindranceEntities() {
        return hindranceEntities;
    }

    public void setHindranceEntities(List<HindranceRegisterEntity> hindranceEntities) {
        this.hindranceEntities = hindranceEntities;
    }

    private List<HindranceRegisterEntity> hindranceEntities;
    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getOtherReasonForExt() {
        return otherReasonForExt;
    }

    public void setOtherReasonForExt(String otherReasonForExt) {
        this.otherReasonForExt = otherReasonForExt;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public int getContractPeriod() {
        return contractPeriod;
    }

    public void setContractPeriod(int contractPeriod) {
        this.contractPeriod = contractPeriod;
    }

    public List<Hindrances> getHindrances() {
        return hindrances;
    }

    public void setHindrances(List<Hindrances> hindrances) {
        this.hindrances = hindrances;
    }

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public long getLoaCreatedAt() {
        return loaCreatedAt;
    }

    public void setLoaCreatedAt(long loaCreatedAt) {
        this.loaCreatedAt = loaCreatedAt;
    }

    public String getHindrance() {
        return hindrance;
    }

    public void setHindrance(String hindrance) {
        this.hindrance = hindrance;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getExtenstionPeriod() {
        return extensionPeriod;
    }

    public void setExtenstionPeriod(int extenstionPeriod) {
        this.extensionPeriod = extenstionPeriod;
    }

    public boolean isCanSubmitEOAT() {
        return canSubmitEOAT;
    }

    public void setCanSubmitEOAT(boolean canSubmitEOAT) {
        this.canSubmitEOAT = canSubmitEOAT;
    }

    public String getNextApproverId() {
        return nextApproverId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.nextApproverId = nextApproverId;
    }

    public long getExtendedDate() {
        return extendedDate;
    }

    public void setExtendedDate(long extendedDate) {
        this.extendedDate = extendedDate;
    }

    public int isPenaltyApplicable() {
        return penaltyApplicable;
    }

    public void setPenaltyApplicable(int penaltyApplicable) {
        this.penaltyApplicable = penaltyApplicable;
    }

    public double getPenaltyAmount() {
        return penaltyAmount;
    }

    public void setPenaltyAmount(double penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getEoatStatus() {
        return eoatStatus;
    }

    public void setEoatStatus(String eoatStatus) {
        this.eoatStatus = eoatStatus;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getExtensionPeriodApproved() {
        return extensionPeriodApproved;
    }

    public void setExtensionPeriodApproved(int extensionPeriodApproved) {
        this.extensionPeriodApproved = extensionPeriodApproved;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public boolean isInitiatedByContractor() {
        return isInitiatedByContractor;
    }

    public void setInitiatedByContractor(boolean initiatedByContractor) {
        isInitiatedByContractor = initiatedByContractor;
    }

    public String getNextApproverEmployeeName() {
        return nextApproverEmployeeName;
    }

    public void setNextApproverEmployeeName(String nextApproverEmployeeName) {
        this.nextApproverEmployeeName = nextApproverEmployeeName;
    }

    public String getSubmittedByDesignation() {
        return submittedByDesignation;
    }

    public void setSubmittedByDesignation(String submittedByDesignation) {
        this.submittedByDesignation = submittedByDesignation;
    }

    public String getSubmittedByName() {
        return submittedByName;
    }

    public void setSubmittedByName(String submittedByName) {
        this.submittedByName = submittedByName;
    }

    public String getCreatedByDesignation() {
        return createdByDesignation;
    }

    public void setCreatedByDesignation(String createdByDesignation) {
        this.createdByDesignation = createdByDesignation;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public void setNextApproverDesignation(String nextApproverDesignation) {
        this.nextApproverDesignation = nextApproverDesignation;
    }

    public List<HindranceRegisterEntity> getHindrancesArray() {
        return hindrancesArray;
    }

    public void setHindrancesArray(List<HindranceRegisterEntity> hindrancesArray) {
        this.hindrancesArray = hindrancesArray;
    }

    public List<String> getReasonsArray() {
        return reasonsArray;
    }

    public void setReasonsArray(List<String> reasonsArray) {
        this.reasonsArray = reasonsArray;
    }

    public List<String> getEoatImages() {
        return eoatImages;
    }

    public void setEoatImages(List<String> eoatImages) {
        this.eoatImages = eoatImages;
    }

    @Override
    public String toString() {
        return "EoatEntity{" +
                "workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", otherReasonForExt='" + otherReasonForExt + '\'' +
                ", comments='" + comments + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", contractPeriod=" + contractPeriod +
                ", hindrances=" + hindrances +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", loaCreatedAt=" + loaCreatedAt +
                ", hindrance='" + hindrance + '\'' +
                ", message='" + message + '\'' +
                ", extensionPeriod=" + extensionPeriod +
                ", canSubmitEOAT=" + canSubmitEOAT +
                // ", designations=" + designations +
                ", nextApproverId='" + nextApproverId + '\'' +
                ", extendedDate=" + extendedDate +
                ", isPenaltyApplicable=" + penaltyApplicable +
                ", penaltyAmount=" + penaltyAmount +
                ", eoatStatus='" + eoatStatus + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", extensionPeriodApproved=" + extensionPeriodApproved +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", isInitiatedByContractor=" + isInitiatedByContractor +
                ", nextApproverEmployeeName='" + nextApproverEmployeeName + '\'' +
                ", submittedByDesignation='" + submittedByDesignation + '\'' +
                ", submittedByName='" + submittedByName + '\'' +
                ", createdByDesignation='" + createdByDesignation + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", nextApproverDesignation='" + nextApproverDesignation + '\'' +
                ", hindrancesArray=" + hindrancesArray +
                // ", hindranceEntities=" + hindranceEntities +
                '}';
    }
}
