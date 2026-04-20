package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * The type Approval flow submission entity.
 */
public class ApprovalFlowSubmissionEntity {
    private String winCode;
    private String boqItemNumber;
    private String referenceNumber;
    private String currentStatus;
    private String nextApproverEmployeeId;
    private String nextApproverEmployeeName;
	private Long workOrderDate;
	private String workOrderSignature;
	private String workOrderFileName;

	/**
	 * Gets work order date.
	 *
	 * @return the work order date
	 */
	public Long getWorkOrderDate() {
		return workOrderDate;
	}

	/**
	 * Sets work order date.
	 *
	 * @param workOrderDate the work order date
	 */
	public void setWorkOrderDate(Long workOrderDate) {
		this.workOrderDate = workOrderDate;
	}

	/**
	 * Gets work order signature.
	 *
	 * @return the work order signature
	 */
	public String getWorkOrderSignature() {
		return workOrderSignature;
	}

	/**
	 * Sets work order signature.
	 *
	 * @param workOrderSignature the work order signature
	 */
	public void setWorkOrderSignature(String workOrderSignature) {
		this.workOrderSignature = workOrderSignature;
	}

	/**
	 * Gets work order file name.
	 *
	 * @return the work order file name
	 */
	public String getWorkOrderFileName() {
		return workOrderFileName;
	}

	/**
	 * Sets work order file name.
	 *
	 * @param workOrderFileName the work order file name
	 */
	public void setWorkOrderFileName(String workOrderFileName) {
		this.workOrderFileName = workOrderFileName;
	}

	/**
	 * Gets work order description.
	 *
	 * @return the work order description
	 */
	public String getWorkOrderDescription() {
		return workOrderDescription;
	}

	/**
	 * Sets work order description.
	 *
	 * @param workOrderDescription the work order description
	 */
	public void setWorkOrderDescription(String workOrderDescription) {
		this.workOrderDescription = workOrderDescription;
	}

	private String workOrderDescription;

	/**
	 * Is has otp boolean.
	 *
	 * @return the boolean
	 */
	public boolean isHasOTP() {
        return hasOTP;
    }

	/**
	 * Sets has otp.
	 *
	 * @param hasOTP the has otp
	 */
	public void setHasOTP(boolean hasOTP) {
        this.hasOTP = hasOTP;
    }

    private boolean hasOTP;

	/**
	 * Gets sanction type.
	 *
	 * @return the sanction type
	 */
	public int getSanctionType() {
        return sanctionType;
    }

	/**
	 * Sets sanction type.
	 *
	 * @param sanctionType the sanction type
	 */
	public void setSanctionType(int sanctionType) {
        this.sanctionType = sanctionType;
    }

    private int sanctionType;

	/**
	 * Gets watsndto.
	 *
	 * @return the watsndto
	 */
	public IWATSNEntity getiWATSNDTO() {
        return iWATSNDTO;
    }

	/**
	 * Sets watsndto.
	 *
	 * @param iWATSNDTO the watsndto
	 */
	public void setiWATSNDTO(IWATSNEntity iWATSNDTO) {
        this.iWATSNDTO = iWATSNDTO;
    }

    private IWATSNEntity iWATSNDTO;

	/**
	 * Gets next approver employee name.
	 *
	 * @return the next approver employee name
	 */
	public String getNextApproverEmployeeName() {
        return nextApproverEmployeeName;
    }

	/**
	 * Sets next approver employee name.
	 *
	 * @param nextApproverEmployeeName the next approver employee name
	 */
	public void setNextApproverEmployeeName(String nextApproverEmployeeName) {
        this.nextApproverEmployeeName = nextApproverEmployeeName;
    }

	/**
	 * Gets next approver employee designantion.
	 *
	 * @return the next approver employee designantion
	 */
	public String getNextApproverEmployeeDesignantion() {
        return nextApproverEmployeeDesignantion;
    }

	/**
	 * Sets next approver employee designantion.
	 *
	 * @param nextApproverEmployeeDesignantion the next approver employee designantion
	 */
	public void setNextApproverEmployeeDesignantion(String nextApproverEmployeeDesignantion) {
        this.nextApproverEmployeeDesignantion = nextApproverEmployeeDesignantion;
    }

    private String nextApproverEmployeeDesignantion;
    private String comments;
    private String status;
    private String type;
    private String signature;
    private int loaTemplateId;

	/**
	 * Gets work order number.
	 *
	 * @return the work order number
	 */
	public String getWorkOrderNumber() {
		return workOrderNumber;
	}

	/**
	 * Sets work order number.
	 *
	 * @param workOrderNumber the work order number
	 */
	public void setWorkOrderNumber(String workOrderNumber) {
		this.workOrderNumber = workOrderNumber;
	}

	private String workOrderNumber;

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
	 * Is for edit boolean.
	 *
	 * @return the boolean
	 */
	public boolean isForEdit() {
        return isForEdit;
    }

	/**
	 * Sets for edit.
	 *
	 * @param forEdit the for edit
	 */
	public void setForEdit(boolean forEdit) {
        isForEdit = forEdit;
    }

    private boolean isForEdit;

	/**
	 * Gets data.
	 *
	 * @return the data
	 */
	public List<FinancialBidContractorEntity> getData() {
        return data;
    }

	/**
	 * Sets data.
	 *
	 * @param data the data
	 */
	public void setData(List<FinancialBidContractorEntity> data) {
        this.data = data;
    }

    private List<FinancialBidContractorEntity> data;

	/**
	 * Gets admin sanction number.
	 *
	 * @return the admin sanction number
	 */
	public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

	/**
	 * Sets admin sanction number.
	 *
	 * @param adminSanctionNumber the admin sanction number
	 */
	public void setAdminSanctionNumber(String adminSanctionNumber) {
        this.adminSanctionNumber = adminSanctionNumber;
    }

	/**
	 * Gets admin sanction amount.
	 *
	 * @return the admin sanction amount
	 */
	public String getAdminSanctionAmount() {
        return adminSanctionAmount;
    }

	/**
	 * Sets admin sanction amount.
	 *
	 * @param adminSanctionAmount the admin sanction amount
	 */
	public void setAdminSanctionAmount(String adminSanctionAmount) {
        this.adminSanctionAmount = adminSanctionAmount;
    }

    private String adminSanctionNumber;
    private String adminSanctionAmount;


	/**
	 * Gets win code.
	 *
	 * @return the win code
	 */
	public String getWinCode() {
        return winCode;
    }

	/**
	 * Sets win code.
	 *
	 * @param winCode the win code
	 */
	public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

	/**
	 * Gets next approver employee id.
	 *
	 * @return the next approver employee id
	 */
	public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

	/**
	 * Sets next approver employee id.
	 *
	 * @param nextApproverEmployeeId the next approver employee id
	 */
	public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

	/**
	 * Gets comments.
	 *
	 * @return the comments
	 */
	public String getComments() {
        return comments;
    }

	/**
	 * Sets comments.
	 *
	 * @param comments the comments
	 */
	public void setComments(String comments) {
        this.comments = comments;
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
	 * Sets status.
	 *
	 * @param status the status
	 */
	public void setStatus(String status) {
        this.status = status;
    }

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	public String getType() {
        return type;
    }

	/**
	 * Sets type.
	 *
	 * @param type the type
	 */
	public void setType(String type) {
        this.type = type;
    }

	/**
	 * Gets current status.
	 *
	 * @return the current status
	 */
	public String getCurrentStatus() {
        return currentStatus;
    }

	/**
	 * Sets current status.
	 *
	 * @param currentStatus the current status
	 */
	public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

	/**
	 * Gets boq item number.
	 *
	 * @return the boq item number
	 */
	public String getBoqItemNumber() {
        return boqItemNumber;
    }

	/**
	 * Sets boq item number.
	 *
	 * @param boqItemNumber the boq item number
	 */
	public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

	/**
	 * Gets reference number.
	 *
	 * @return the reference number
	 */
	public String getReferenceNumber() {
        return referenceNumber;
    }

	/**
	 * Sets reference number.
	 *
	 * @param referenceNumber the reference number
	 */
	public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

	/**
	 * Gets signature.
	 *
	 * @return the signature
	 */
	public String getSignature() {
        return signature;
    }

	/**
	 * Sets signature.
	 *
	 * @param signature the signature
	 */
	public void setSignature(String signature) {
        this.signature = signature;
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
