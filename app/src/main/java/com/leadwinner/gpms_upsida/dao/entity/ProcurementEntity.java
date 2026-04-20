package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * The type Procurement entity.
 */
public class ProcurementEntity implements Serializable {

    private String contractorMobileNumber;

    private String id;

    private long adminSanctionDate;

    private String technicalSanctionBy;

    private String adminSanctionBy;

    private String adminSanctionNumber;

    private String technicalSanctionNumber;

    private String workName;

	public String getFileNumber() {
		return fileNumber;
	}

	public void setFileNumber(String fileNumber) {
		this.fileNumber = fileNumber;
	}

	private String fileNumber;

    private long technicalSanctionDate;

	public String getNextApproverEmployeeId() {
		return nextApproverEmployeeId;
	}

	public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
		this.nextApproverEmployeeId = nextApproverEmployeeId;
	}

	private String nextApproverEmployeeId;

    private String modeOfAllotment;
    private int modeOfAllotmentType;
    private String contractorCode;
    private String contractorName;
    private String ulbName;
    private String tenderNumber;
    private float tenderPercentage;
    private double emdAmount;

    public double getAdvCharges() {
        return advCharges;
    }

    private double advCharges;
    private double corpusFund;
    private double asdAmount;

	public double getCorpusFund() {
		return corpusFund;
	}

	public void setCorpusFund(double corpusFund) {
		this.corpusFund = corpusFund;
	}

	public double getAsdAmount() {
		return asdAmount;
	}

	public void setAsdAmount(double asdAmount) {
		this.asdAmount = asdAmount;
	}

	public double getPeriod() {
		return period;
	}

	public void setPeriod(double period) {
		this.period = period;
	}

	private double period;

    public String getBillTypeName() {
        return billTypeName;
    }

    private String billTypeName;
    private String nitNumber;
    private long nitDate;
    private String emd1DDNumber;
    private String emd1Branch;
    private long emd1Date;
    private double emd1Amount;
    private double performanceGuranteeAmount;
    private double newEMDAmount;
    private double bankGuranteeAmount;
    private double emdPercentage;
    private String currentApproverName;
    private String nextApproverName;
    private String currentApproverDesignation;
    private String nextApproverDesignation;
    private boolean isSentForTechnicalEvalutionApproval;
    private boolean isTechnicalEvalutionStageCompleted;
    private boolean isSentForFinancialBidApproval;
    private boolean isFinancialBidStageCompleted;
    private boolean isEmd;
    private String status;
    private String noteFile;
    private long createdAt;
    private double agreementAmount;
    private double estimatedAmount;
    private boolean isRecalledForTender;
    private String nextApproverToGenerateProcurement;
    private boolean isEmdExemption;
    private double tenderContractValue;
    private int typeOfCover;
	private int defectLiabilityPeriod;
	private int contractPeriod;

	public int getDefectLiabilityPeriod() {
		return defectLiabilityPeriod;
	}

	public int getContractPeriod() {
		return contractPeriod;
	}


	/**
	 * Is preliminary estimate boolean.
	 *
	 * @return the boolean
	 */
	public boolean isPreliminaryEstimate() {
        return isPreliminaryEstimate;
    }

	/**
	 * Sets preliminary estimate.
	 *
	 * @param preliminaryEstimate the preliminary estimate
	 */
	public void setPreliminaryEstimate(boolean preliminaryEstimate) {
        isPreliminaryEstimate = preliminaryEstimate;
    }

    private boolean isPreliminaryEstimate;
    private boolean hasRecallHistory;
    private String emd1DDScannedCopy;

	/**
	 * Gets mode of allotment type.
	 *
	 * @return the mode of allotment type
	 */
	public int getModeOfAllotmentType() {
        return modeOfAllotmentType;
    }

	/**
	 * Sets mode of allotment type.
	 *
	 * @param modeOfAllotmentType the mode of allotment type
	 */
	public void setModeOfAllotmentType(int modeOfAllotmentType) {
        this.modeOfAllotmentType = modeOfAllotmentType;
    }

	/**
	 * Gets emd percentage.
	 *
	 * @return the emd percentage
	 */
	public double getEmdPercentage() {
        return emdPercentage;
    }

	/**
	 * Sets emd percentage.
	 *
	 * @param emdPercentage the emd percentage
	 */
	public void setEmdPercentage(double emdPercentage) {
        this.emdPercentage = emdPercentage;
    }

	/**
	 * Gets bank gurantee amount.
	 *
	 * @return the bank gurantee amount
	 */
	public double getBankGuranteeAmount() {
        return bankGuranteeAmount;
    }

	/**
	 * Sets bank gurantee amount.
	 *
	 * @param bankGuranteeAmount the bank gurantee amount
	 */
	public void setBankGuranteeAmount(double bankGuranteeAmount) {
        this.bankGuranteeAmount = bankGuranteeAmount;
    }

	/**
	 * Gets new emd amount.
	 *
	 * @return the new emd amount
	 */
	public double getNewEMDAmount() {
        return newEMDAmount;
    }

	/**
	 * Sets new emd amount.
	 *
	 * @param newEMDAmount the new emd amount
	 */
	public void setNewEMDAmount(double newEMDAmount) {
        this.newEMDAmount = newEMDAmount;
    }

	/**
	 * Gets performance gurantee amount.
	 *
	 * @return the performance gurantee amount
	 */
	public double getPerformanceGuranteeAmount() {
        return performanceGuranteeAmount;
    }

	/**
	 * Sets performance gurantee amount.
	 *
	 * @param performanceGuranteeAmount the performance gurantee amount
	 */
	public void setPerformanceGuranteeAmount(double performanceGuranteeAmount) {
        this.performanceGuranteeAmount = performanceGuranteeAmount;
    }

	/**
	 * Is emd boolean.
	 *
	 * @return the boolean
	 */
	public boolean isEmd() {
        return isEmd;
    }

	/**
	 * Sets emd.
	 *
	 * @param emd the emd
	 */
	public void setEmd(boolean emd) {
        isEmd = emd;
    }

	/**
	 * Gets estimated amount.
	 *
	 * @return the estimated amount
	 */
	public double getEstimatedAmount() {
        return estimatedAmount;
    }

	/**
	 * Gets contractor mobile number.
	 *
	 * @return the contractor mobile number
	 */
	public String getContractorMobileNumber() {
        return contractorMobileNumber;
    }

	/**
	 * Gets status.
	 *
	 * @return the status
	 */
	public String getStatus() {
        return status;
    }

	/**
	 * Gets note file.
	 *
	 * @return the note file
	 */
	public String getNoteFile() {
        return noteFile;
    }

	/**
	 * Gets work name.
	 *
	 * @return the work name
	 */
	public String getWorkName() {
        return workName;
    }

	/**
	 * Gets contractor code.
	 *
	 * @return the contractor code
	 */
	public String getContractorCode() {
        return contractorCode;
    }

	/**
	 * Gets contractor name.
	 *
	 * @return the contractor name
	 */
	public String getContractorName() {
        return contractorName;
    }

	/**
	 * Gets mode of allotment.
	 *
	 * @return the mode of allotment
	 */
	public String getModeOfAllotment() {
        return modeOfAllotment;
    }

	/**
	 * Gets ulb name.
	 *
	 * @return the ulb name
	 */
	public String getUlbName() {
        return ulbName;
    }

	/**
	 * Gets tender number.
	 *
	 * @return the tender number
	 */
	public String getTenderNumber() {
        return tenderNumber;
    }

	/**
	 * Gets tender percentage.
	 *
	 * @return the tender percentage
	 */
	public float getTenderPercentage() {
        return tenderPercentage;
    }

	/**
	 * Gets emd amount.
	 *
	 * @return the emd amount
	 */
	public double getEmdAmount() {
        return emdAmount;
    }

	/**
	 * Gets nit number.
	 *
	 * @return the nit number
	 */
	public String getNitNumber() {
        return nitNumber;
    }

	/**
	 * Gets nit date.
	 *
	 * @return the nit date
	 */
	public long getNitDate() {
        return nitDate;
    }

	/**
	 * Gets emd 1 dd number.
	 *
	 * @return the emd 1 dd number
	 */
	public String getEmd1DDNumber() {
        return emd1DDNumber;
    }

	/**
	 * Gets emd 1 branch.
	 *
	 * @return the emd 1 branch
	 */
	public String getEmd1Branch() {
        return emd1Branch;
    }

	/**
	 * Gets emd 1 date.
	 *
	 * @return the emd 1 date
	 */
	public long getEmd1Date() {
        return emd1Date;
    }

	/**
	 * Gets current approver name.
	 *
	 * @return the current approver name
	 */
	public String getCurrentApproverName() {
        return currentApproverName;
    }

	/**
	 * Gets next approver name.
	 *
	 * @return the next approver name
	 */
	public String getNextApproverName() {
        return nextApproverName;
    }

	/**
	 * Is sent for technical evalution approval boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSentForTechnicalEvalutionApproval() {
        return isSentForTechnicalEvalutionApproval;
    }

	/**
	 * Is technical evalution stage completed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isTechnicalEvalutionStageCompleted() {
        return isTechnicalEvalutionStageCompleted;
    }

	/**
	 * Is sent for financial bid approval boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSentForFinancialBidApproval() {
        return isSentForFinancialBidApproval;
    }

	/**
	 * Is financial bid stage completed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isFinancialBidStageCompleted() {
        return isFinancialBidStageCompleted;
    }

	/**
	 * Gets current approver designation.
	 *
	 * @return the current approver designation
	 */
	public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

	/**
	 * Gets next approver designation.
	 *
	 * @return the next approver designation
	 */
	public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public long getCreatedAt() {
        return createdAt;
    }

	/**
	 * Gets agreement amount.
	 *
	 * @return the agreement amount
	 */
	public double getAgreementAmount() {
        return agreementAmount;
    }

	/**
	 * Is emd exemption boolean.
	 *
	 * @return the boolean
	 */
	public boolean isEmdExemption() {
        return isEmdExemption;
    }

	/**
	 * Is recalled for tender boolean.
	 *
	 * @return the boolean
	 */
	public boolean isRecalledForTender() {
        return isRecalledForTender;
    }

	/**
	 * Gets next approver to generate procurement.
	 *
	 * @return the next approver to generate procurement
	 */
	public String getNextApproverToGenerateProcurement() {
        return nextApproverToGenerateProcurement;
    }

	/**
	 * Gets tender contract value.
	 *
	 * @return the tender contract value
	 */
	public double getTenderContractValue() {
        return tenderContractValue;
    }

	/**
	 * Gets type of cover.
	 *
	 * @return the type of cover
	 */
	public int getTypeOfCover() {
        return typeOfCover;
    }

	/**
	 * Is has recall history boolean.
	 *
	 * @return the boolean
	 */
	public boolean isHasRecallHistory() {
        return hasRecallHistory;
    }

	/**
	 * Gets emd 1 amount.
	 *
	 * @return the emd 1 amount
	 */
	public double getEmd1Amount() {
        return emd1Amount;
    }

	/**
	 * Gets emd 1 dd scanned copy.
	 *
	 * @return the emd 1 dd scanned copy
	 */
	public String getEmd1DDScannedCopy() {
        return emd1DDScannedCopy;
    }

    @Override
    public String toString() {
        return "ProcurementEntity{" +
                "contractorMobileNumber='" + contractorMobileNumber + '\'' +
                ", id='" + id + '\'' +
                ", adminSanctionDate=" + adminSanctionDate +
                ", technicalSanctionBy='" + technicalSanctionBy + '\'' +
                ", adminSanctionBy='" + adminSanctionBy + '\'' +
                ", adminSanctionNumber='" + adminSanctionNumber + '\'' +
                ", technicalSanctionNumber='" + technicalSanctionNumber + '\'' +
                ", workName='" + workName + '\'' +
                ", technicalSanctionDate=" + technicalSanctionDate +
                ", modeOfAllotment='" + modeOfAllotment + '\'' +
                ", contractorCode='" + contractorCode + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", ulbName='" + ulbName + '\'' +
                ", tenderNumber='" + tenderNumber + '\'' +
                ", tenderPercentage=" + tenderPercentage +
                ", emdAmount=" + emdAmount +
                ", nitNumber='" + nitNumber + '\'' +
                ", nitDate=" + nitDate +
                ", emd1DDNumber='" + emd1DDNumber + '\'' +
                ", emd1Branch='" + emd1Branch + '\'' +
                ", emd1Date=" + emd1Date +
                '}';
    }
}
