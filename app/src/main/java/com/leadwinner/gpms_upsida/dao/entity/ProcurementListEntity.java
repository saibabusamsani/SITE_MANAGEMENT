package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.HashMap;

/**
 * The type Procurement list entity.
 */
public class ProcurementListEntity implements Serializable {

	/**
	 * The Areas.
	 */
	HashMap<String, String> areas;
    private String id;
    private String workName;
    private String ulbName;
    private String mainCategory;
    private int readStatus;
    private String winCode;
	public long getWorkModifiedAt() {
		return workModifiedAt;
	}

	public void setWorkModifiedAt(long workModifiedAt) {
		this.workModifiedAt = workModifiedAt;
	}

	private long workModifiedAt;
	public String getFileNumber() {
		return fileNumber;
	}

	public void setFileNumber(String fileNumber) {
		this.fileNumber = fileNumber;
	}

	private String fileNumber;
    private String ward;
    private String locality;
    private String modeOfAllotment;

	public String getModeOfAllotmentType() {
		return modeOfAllotmentType;
	}

	public void setModeOfAllotmentType(String modeOfAllotmentType) {
		this.modeOfAllotmentType = modeOfAllotmentType;
	}

	private String modeOfAllotmentType;
    private String contractorName;
    private boolean isLatestRetenderedWork;
    private boolean isRetenderedWork;
    private double estimatedAmount;
    private double estimatedContractValue;
    private double tenderContractValue;
    private float tenderPercentage;
    private String mobileNumber;
    private String nextApproverName;
    private String nextApproverDesignation;
    private String currentApproverName;
    private String currentApproverDesignation;
    private boolean isLOAApproved;
    private boolean isTechnicalEvalutionStageCompleted;
    private boolean isSentForTechnicalEvalutionApproval;
    private boolean isSentForFinancialBidApproval;
    private boolean isRecalledForTender;
    private boolean isFinancialBidStageCompleted;
    private boolean isSelected;
    private int loaTemplateId;

	private String currentStatus;
	private String currentApproverEmployeeName;
	private String currentApproverEmployeeId;

	public String getNextApproverDesignation() {
		return nextApproverDesignation;
	}

	public void setNextApproverDesignation(String nextApproverDesignation) {
		this.nextApproverDesignation = nextApproverDesignation;
	}

	public String getCurrentApproverDesignation() {
		return currentApproverDesignation;
	}

	public void setCurrentApproverDesignation(String currentApproverDesignation) {
		this.currentApproverDesignation = currentApproverDesignation;
	}

	public String getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}

	public String getCurrentApproverEmployeeName() {
		return currentApproverEmployeeName;
	}

	public void setCurrentApproverEmployeeName(String currentApproverEmployeeName) {
		this.currentApproverEmployeeName = currentApproverEmployeeName;
	}

	public String getCurrentApproverEmployeeId() {
		return currentApproverEmployeeId;
	}

	public void setCurrentApproverEmployeeId(String currentApproverEmployeeId) {
		this.currentApproverEmployeeId = currentApproverEmployeeId;
	}

	public String getNextApproverEmployee() {
		return nextApproverEmployee;
	}

	public void setNextApproverEmployee(String nextApproverEmployee) {
		this.nextApproverEmployee = nextApproverEmployee;
	}

	private String nextApproverEmployee;

	public String getNextApproverEmployeeId() {
		return nextApproverEmployeeId;
	}

	public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
		this.nextApproverEmployeeId = nextApproverEmployeeId;
	}

	private String nextApproverEmployeeId;
	/**
	 * Gets wo template id.
	 *
	 * @return the wo template id
	 */
	public int getWoTemplateId() {
        return woTemplateId;
    }

	/**
	 * Sets wo template id.
	 *
	 * @param woTemplateId the wo template id
	 */
	public void setWoTemplateId(int woTemplateId) {
        this.woTemplateId = woTemplateId;
    }

    private int woTemplateId;

	/**
	 * Gets areas.
	 *
	 * @return the areas
	 */
	public HashMap<String, String> getAreas() {
        return areas;
    }

	/**
	 * Sets areas.
	 *
	 * @param areas the areas
	 */
	public void setAreas(HashMap<String, String> areas) {
        this.areas = areas;
    }

	/**
	 * Is loa approved boolean.
	 *
	 * @return the boolean
	 */
	public boolean isLOAApproved() {
        return isLOAApproved;
    }

	/**
	 * Sets loa approved.
	 *
	 * @param LOAApproved the loa approved
	 */
	public void setLOAApproved(boolean LOAApproved) {
        isLOAApproved = LOAApproved;
    }

	/**
	 * Gets id.
	 *
	 * @return the id
	 */
	public String getId() {
        return id;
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
	 * Gets main category.
	 *
	 * @return the main category
	 */
	public String getMainCategory() {
        return mainCategory;
    }

	/**
	 * Gets read status.
	 *
	 * @return the read status
	 */
	public int getReadStatus() {
        return readStatus;
    }

	/**
	 * Gets win code.
	 *
	 * @return the win code
	 */
	public String getWinCode() {
        return winCode;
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
	 * Gets ward.
	 *
	 * @return the ward
	 */
	public String getWard() {
        return ward;
    }

	/**
	 * Gets locality.
	 *
	 * @return the locality
	 */
	public String getLocality() {
        return locality;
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
	 * Is latest retendered work boolean.
	 *
	 * @return the boolean
	 */
	public boolean isLatestRetenderedWork() {
        return isLatestRetenderedWork;
    }

	/**
	 * Is retendered work boolean.
	 *
	 * @return the boolean
	 */
	public boolean isRetenderedWork() {
        return isRetenderedWork;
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
	 * Gets estimated amount.
	 *
	 * @return the estimated amount
	 */
	public double getEstimatedAmount() {
        return estimatedAmount;
    }

	/**
	 * Gets estimated contract value.
	 *
	 * @return the estimated contract value
	 */
	public double getEstimatedContractValue() {
        return estimatedContractValue;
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
	 * Gets tender percentage.
	 *
	 * @return the tender percentage
	 */
	public float getTenderPercentage() {
        return tenderPercentage;
    }

	/**
	 * Gets mobile number.
	 *
	 * @return the mobile number
	 */
	public String getMobileNumber() {
        return mobileNumber;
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
	 * Is sent for technical evalution approval boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSentForTechnicalEvalutionApproval() {
        return isSentForTechnicalEvalutionApproval;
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
	 * Is recalled for tender boolean.
	 *
	 * @return the boolean
	 */
	public boolean isRecalledForTender() {
        return isRecalledForTender;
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
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSelected() {
        return isSelected;
    }

	/**
	 * Gets loa template id.
	 *
	 * @return the loa template id
	 */
	public int getLoaTemplateId() {
        return loaTemplateId;
    }

	/**
	 * Sets loa template id.
	 *
	 * @param loaTemplateId the loa template id
	 */
	public void setLoaTemplateId(int loaTemplateId) {
        this.loaTemplateId = loaTemplateId;
    }
}
