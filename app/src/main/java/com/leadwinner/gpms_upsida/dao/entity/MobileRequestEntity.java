package com.leadwinner.gpms_upsida.dao.entity;

import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Map;

/**
 * The type Mobile request entity.
 */
public class MobileRequestEntity {
    //
    private String employeeDesignationId;  // employee id will replaced to designation id according to selected designation
    private int designationId;
    private String deviceId;

	public String getRecordId() {
		return recordId;
	}

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

	private String recordId;

	public String getWorkStage() {
		return workStage;
	}

	public void setWorkStage(String workStage) {
		this.workStage = workStage;
	}

	private String workStage;
    private boolean isSuperAdmin;
    private boolean isAdmin;
    private int permissionId;
    private int ulbGradeId;
    private int specialType;
    private List<String> employeeDesignationIds;
    private String baseEmployeeId;  // this is master employee id
    private String data;
    private String udAsnNumber;
    private String udAsnId;
    private String pdfEncoded;


	public String getUdAsnId() {
		return udAsnId;
	}

	public void setUdAsnId(String udAsnId) {
		this.udAsnId = udAsnId;
	}

	public String getDeviceId() {
		return deviceId;
	}

	private String ulbCode;
    private boolean requiredOtherDetails;

	public boolean isRequired() {
		return isRequired;
	}

	public void setRequired(boolean required) {
		isRequired = required;
	}

	private boolean isRequired;

	public boolean isETLWork() {
		return isETLWork;
	}

	public void setETLWork(boolean ETLWork) {
		isETLWork = ETLWork;
	}

	private boolean isETLWork;
	public void setSenderSearchValue(String senderSearchValue) {
		this.sender = senderSearchValue;
	}

	public void setReceiverSearchValue(String receiverSearchValue) {
		this.receiver = receiverSearchValue;
	}

	private String sender;

	public String getSenderSearchValue() {
		return sender;
	}

	public String getPdfEncoded() {
		return pdfEncoded;
	}

	public void setPdfEncoded(String pdfEncoded) {
		this.pdfEncoded = pdfEncoded;
	}

	public String getReceiverSearchValue() {
		return receiver;
	}

	private String receiver;

	public boolean isFilterApplied() {
		return isFilterApplied;
	}

	public void setFilterApplied(boolean filterApplied) {
		isFilterApplied = filterApplied;
	}

	public boolean isFilterApplied;

	/**
	 * Gets sanction type.
	 *
	 * @return the sanction type
	 */
	public String getSanctionType() {
        return sanctionType;
    }

    private String sanctionType;
    private String employeeId;  // this is master employee id
    private String employeeName;
    private String designationName;
    // For detailed estimate pagination
    private int pageSize;
    private int offset;
    private boolean isLastPage;
    private String wardName;
    private String scheme;
    private String workOrderStatus;
    private String mainCategory;
    private String milestoneAbbrevationLabel;
    private String eoatAbbrevationLabel;
    private String regId;
    private Integer clientCode;
    //For ASN
    private String status;

	public String getFilterStatus() {
		return filterStatus;
	}

	public void setFilterStatus(String filterStatus) {
		this.filterStatus = filterStatus;
	}

	private String filterStatus;
    private String approvalFlowObj;
    private String udWorkStatus;
    private boolean isForView;
    private String username;
    private String password;
    private String otp;
    private double esimatedAmount;
    private boolean isForAdminSanctionViewPage;
    private int type;
    private String typeOfItem;
    private String token;
    private String newBoqAbbrevation;
    private String winCodeAbbrevation;
    private List<String> mainCategories;
    private List<String> workStatuses;
    private boolean forWatchList;
    private String wardCode;
    private String localityName;
    private String localityCode;
    private boolean superAdmin;
    private boolean admin;
    private Long fromDate;
    private Long toDate;
    private String budget;
    private String stage;
    private String ward;
    private int areaId;
    private int statusType;
    // for test check
    private String engineerSignature;
    private List<String> allMBReferenceNumbers;
    private String contractorSignature;
    private String winCode;
    private Utils.ReadStatusType readStatusType;
    //For History
    private String workFlowType;
    //for mb history view
    private long createdAt;
    //for documents
    private String folderId;
    //for DPR List
    private boolean isForApproval;


    // For detailed estimate pagination
    private String mbReferenceNumber;
    private boolean isForAdminSanction;
    private boolean isLoaGenerated;

	public String getSearchValue() {
		return searchValue;
	}

	private String searchValue;
    private String dwgFileName1;
    private String dwgFileName2;
    private String fileName;
    private int version1;
    private int version2;
    private String comments;
    private String contractorCode;
    private String nextApproverId;
    //for contractor analytics in tes
    private int subType;
    private String referenceNumber;
    private String notificationModuleLabelName;

    private int loaTemplateId;

	private List<String> inspectionImages;

	private List<Map<String,Object>> inspectionDocuments;

	private String inspectorSignature;

	private String inspectionString;

	private String fileExtension;
	private String videoFile;
	private String residentSignature;
	private String auditString;
	private List<String> images;

	public String getReceiver() {
		return receiver;
	}

	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	public String getFileExtension() {
		return fileExtension;
	}

	public void setFileExtension(String fileExtension) {
		this.fileExtension = fileExtension;
	}

	public List<String> getInspectionImages() {
		return inspectionImages;
	}

	public void setInspectionImages(List<String> inspectionImages) {
		this.inspectionImages = inspectionImages;
	}

	public List<Map<String,Object>> getInspectionDocuments() {
		return inspectionDocuments;
	}

	public void setInspectionDocuments(List<Map<String,Object>> inspectionDocuments) {
		this.inspectionDocuments = inspectionDocuments;
	}

	public String getInspectorSignature() {
		return inspectorSignature;
	}

	public void setInspectorSignature(String inspectorSignature) {
		this.inspectorSignature = inspectorSignature;
	}

	public String getInspectionString() {
		return inspectionString;
	}

	public void setInspectionString(String inspectionString) {
		this.inspectionString = inspectionString;
	}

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

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * Gets type of item.
	 *
	 * @return the type of item
	 */

	public String getTypeOfItem() {
        return typeOfItem;
    }

	/**
	 * Sets type of item.
	 *
	 * @param typeOfItem the type of item
	 */
	public void setTypeOfItem(String typeOfItem) {
        this.typeOfItem = typeOfItem;
    }

	/**
	 * Gets milestone abbrevation label.
	 *
	 * @return the milestone abbrevation label
	 */
	public String getMilestoneAbbrevationLabel() {
        return milestoneAbbrevationLabel;
    }

	/**
	 * Sets milestone abbrevation label.
	 *
	 * @param milestoneAbbrevationLabel the milestone abbrevation label
	 */
	public void setMilestoneAbbrevationLabel(String milestoneAbbrevationLabel) {
        this.milestoneAbbrevationLabel = milestoneAbbrevationLabel;
    }

	/**
	 * Gets eoat abbrevation label.
	 *
	 * @return the eoat abbrevation label
	 */
	public String getEoatAbbrevationLabel() {
        return eoatAbbrevationLabel;
    }

	/**
	 * Sets eoat abbrevation label.
	 *
	 * @param eoatAbbrevationLabel the eoat abbrevation label
	 */
	public void setEoatAbbrevationLabel(String eoatAbbrevationLabel) {
        this.eoatAbbrevationLabel = eoatAbbrevationLabel;
    }

	/**
	 * Sets reg id.
	 *
	 * @param regId the reg id
	 */
	public void setRegId(String regId) {
        this.regId = regId;
    }

	/**
	 * Gets ud work status.
	 *
	 * @return the ud work status
	 */
	public String getUdWorkStatus() {
        return udWorkStatus;
    }

	/**
	 * Sets ud work status.
	 *
	 * @param udWorkStatus the ud work status
	 */
	public void setUdWorkStatus(String udWorkStatus) {
        this.udWorkStatus = udWorkStatus;
    }

	/**
	 * Gets approval flow obj.
	 *
	 * @return the approval flow obj
	 */
	public String getApprovalFlowObj() {
        return approvalFlowObj;
    }

	/**
	 * Sets approval flow obj.
	 *
	 * @param approvalFlowObj the approval flow obj
	 */
	public void setApprovalFlowObj(String approvalFlowObj) {
        this.approvalFlowObj = approvalFlowObj;
    }

	/**
	 * Gets client code.
	 *
	 * @return the client code
	 */
	public Integer getClientCode() {
        return clientCode;
    }

	/**
	 * Sets client code.
	 *
	 * @param clientCode the client code
	 */
	public void setClientCode(Integer clientCode) {
        this.clientCode = clientCode;
    }

	/**
	 * Is for view boolean.
	 *
	 * @return the boolean
	 */
	public boolean isForView() {
        return isForView;
    }

	/**
	 * Sets for view.
	 *
	 * @param forView the for view
	 */
	public void setForView(boolean forView) {
        isForView = forView;
    }

	/**
	 * Gets username.
	 *
	 * @return the username
	 */
	public String getUsername() {
        return username;
    }

	/**
	 * Sets username.
	 *
	 * @param username the username
	 */
	public void setUsername(String username) {
        this.username = username;
    }

	/**
	 * Gets password.
	 *
	 * @return the password
	 */
	public String getPassword() {
        return password;
    }

	/**
	 * Sets password.
	 *
	 * @param password the password
	 */
	public void setPassword(String password) {
        this.password = password;
    }

	/**
	 * Gets token.
	 *
	 * @return the token
	 */
	public String getToken() {
        return token;

    }

	/**
	 * Sets token.
	 *
	 * @param token the token
	 */
	public void setToken(String token) {
        this.token = token;
    }

	/**
	 * Gets new boq abbrevation.
	 *
	 * @return the new boq abbrevation
	 */
	public String getNewBoqAbbrevation() {
        return newBoqAbbrevation;
    }

	/**
	 * Sets new boq abbrevation.
	 *
	 * @param newBoqAbbrevation the new boq abbrevation
	 */
	public void setNewBoqAbbrevation(String newBoqAbbrevation) {
        this.newBoqAbbrevation = newBoqAbbrevation;
    }

	/**
	 * Gets win code abbrevation.
	 *
	 * @return the win code abbrevation
	 */
	public String getWinCodeAbbrevation() {
        return winCodeAbbrevation;
    }

	/**
	 * Sets win code abbrevation.
	 *
	 * @param winCodeAbbrevation the win code abbrevation
	 */
	public void setWinCodeAbbrevation(String winCodeAbbrevation) {
        this.winCodeAbbrevation = winCodeAbbrevation;
    }

	/**
	 * Gets main categories.
	 *
	 * @return the main categories
	 */
	public List<String> getMainCategories() {
        return mainCategories;
    }

	/**
	 * Sets main categories.
	 *
	 * @param mainCategories the main categories
	 */
	public void setMainCategories(List<String> mainCategories) {
        this.mainCategories = mainCategories;
    }

	/**
	 * Gets work statuses.
	 *
	 * @return the work statuses
	 */
	public List<String> getWorkStatuses() {
        return workStatuses;
    }

	/**
	 * Sets work statuses.
	 *
	 * @param workStatuses the work statuses
	 */
	public void setWorkStatuses(List<String> workStatuses) {
        this.workStatuses = workStatuses;
    }

	/**
	 * Is for watch list boolean.
	 *
	 * @return the boolean
	 */
	public boolean isForWatchList() {
        return forWatchList;
    }

	/**
	 * Sets for watch list.
	 *
	 * @param forWatchList the for watch list
	 */
	public void setForWatchList(boolean forWatchList) {
        this.forWatchList = forWatchList;
    }

	/**
	 * Gets ward code.
	 *
	 * @return the ward code
	 */
	public String getWardCode() {
        return wardCode;
    }

	/**
	 * Sets ward code.
	 *
	 * @param wardCode the ward code
	 */
	public void setWardCode(String wardCode) {
        this.wardCode = wardCode;
    }

	/**
	 * Gets locality name.
	 *
	 * @return the locality name
	 */
	public String getLocalityName() {
        return localityName;
    }

	/**
	 * Sets locality name.
	 *
	 * @param localityName the locality name
	 */
	public void setLocalityName(String localityName) {
        this.localityName = localityName;
    }

	/**
	 * Gets locality code.
	 *
	 * @return the locality code
	 */
	public String getLocalityCode() {
        return localityCode;
    }

	/**
	 * Sets locality code.
	 *
	 * @param localityCode the locality code
	 */
	public void setLocalityCode(String localityCode) {
        this.localityCode = localityCode;
    }

	/**
	 * Gets from date.
	 *
	 * @return the from date
	 */
	public Long getFromDate() {
        return fromDate;
    }

	/**
	 * Sets from date.
	 *
	 * @param fromDate the from date
	 */
	public void setFromDate(Long fromDate) {
        this.fromDate = fromDate;
    }

	/**
	 * Gets to date.
	 *
	 * @return the to date
	 */
	public Long getToDate() {
        return toDate;
    }

	/**
	 * Sets to date.
	 *
	 * @param toDate the to date
	 */
	public void setToDate(Long toDate) {
        this.toDate = toDate;
    }

	/**
	 * Gets budget.
	 *
	 * @return the budget
	 */
	public String getBudget() {
        return budget;
    }

	/**
	 * Sets budget.
	 *
	 * @param budget the budget
	 */
	public void setBudget(String budget) {
        this.budget = budget;
    }

	/**
	 * Gets stage.
	 *
	 * @return the stage
	 */
	public String getStage() {
        return stage;
    }

	/**
	 * Sets stage.
	 *
	 * @param stage the stage
	 */
	public void setStage(String stage) {
        this.stage = stage;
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
	 * Sets ward.
	 *
	 * @param ward the ward
	 */
	public void setWard(String ward) {
        this.ward = ward;
    }

	/**
	 * Gets area id.
	 *
	 * @return the area id
	 */
	public int getAreaId() {
        return areaId;
    }

	/**
	 * Sets area id.
	 *
	 * @param areaId the area id
	 */
	public void setAreaId(int areaId) {
        this.areaId = areaId;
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
	 * Gets notification module label name.
	 *
	 * @return the notification module label name
	 */
	public String getNotificationModuleLabelName() {
        return notificationModuleLabelName;
    }

	/**
	 * Sets notification module label name.
	 *
	 * @param notificationModuleLabelName the notification module label name
	 */
	public void setNotificationModuleLabelName(String notificationModuleLabelName) {
        this.notificationModuleLabelName = notificationModuleLabelName;
    }

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	public int getType() {
        return type;
    }

	/**
	 * Sets type.
	 *
	 * @param type the type
	 */
	public void setType(int type) {
        this.type = type;
    }

	/**
	 * Gets employee designation id.
	 *
	 * @return the employee designation id
	 */
	public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

	/**
	 * Sets employee designation id.
	 *
	 * @param employeeDesignationId the employee designation id
	 */
	public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

	/**
	 * Sets read status type.
	 *
	 * @param readStatusType the read status type
	 */
	public void setReadStatusType(Utils.ReadStatusType readStatusType) {
        this.readStatusType = readStatusType;
    }

	/**
	 * Sets device id.
	 *
	 * @param deviceId the device id
	 */
	public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

	/**
	 * Sets is super admin.
	 *
	 * @param isSuperAdmin the is super admin
	 */
	public void setIsSuperAdmin(boolean isSuperAdmin) {
        this.isSuperAdmin = isSuperAdmin;
    }

	/**
	 * Sets is admin.
	 *
	 * @param isAdmin the is admin
	 */
	public void setIsAdmin(boolean isAdmin) {
        this.isAdmin = isAdmin;
    }

	/**
	 * Sets permission id.
	 *
	 * @param permissionId the permission id
	 */
	public void setPermissionId(int permissionId) {
        this.permissionId = permissionId;
    }

	/**
	 * Sets employee designation ids.
	 *
	 * @param employeeDesignationIds the employee designation ids
	 */
	public void setEmployeeDesignationIds(List<String> employeeDesignationIds) {
        this.employeeDesignationIds = employeeDesignationIds;
    }

	/**
	 * Sets base employee id.
	 *
	 * @param baseEmployeeId the base employee id
	 */
	public void setBaseEmployeeId(String baseEmployeeId) {
        this.baseEmployeeId = baseEmployeeId;
    }

	/**
	 * Gets designation id.
	 *
	 * @return the designation id
	 */
	public int getDesignationId() {
        return designationId;
    }

	/**
	 * Sets designation id.
	 *
	 * @param designationId the designation id
	 */
	public void setDesignationId(int designationId) {
        this.designationId = designationId;
    }

	/**
	 * Is super admin boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSuperAdmin() {
        return isSuperAdmin;
    }

	/**
	 * Sets super admin.
	 *
	 * @param superAdmin the super admin
	 */
	public void setSuperAdmin(boolean superAdmin) {
        this.superAdmin = superAdmin;
    }

	/**
	 * Is admin boolean.
	 *
	 * @return the boolean
	 */
	public boolean isAdmin() {
        return isAdmin;
    }

	/**
	 * Sets admin.
	 *
	 * @param admin the admin
	 */
	public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

	/**
	 * Gets ulb grade id.
	 *
	 * @return the ulb grade id
	 */
	public int getUlbGradeId() {
        return ulbGradeId;
    }

	/**
	 * Sets ulb grade id.
	 *
	 * @param ulbGradeId the ulb grade id
	 */
	public void setUlbGradeId(int ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

	/**
	 * Gets special type.
	 *
	 * @return the special type
	 */
	public int getSpecialType() {
        return specialType;
    }

	/**
	 * Sets special type.
	 *
	 * @param specialType the special type
	 */
	public void setSpecialType(int specialType) {
        this.specialType = specialType;
    }

	/**
	 * Gets data.
	 *
	 * @return the data
	 */
	public String getData() {
        return data;
    }

	/**
	 * Sets data.
	 *
	 * @param data the data
	 */
	public void setData(String data) {
        this.data = data;
    }

	/**
	 * Gets ulb code.
	 *
	 * @return the ulb code
	 */
	public String getUlbCode() {
        return ulbCode;
    }

	/**
	 * Sets ulb code.
	 *
	 * @param ulbCode the ulb code
	 */
	public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

	/**
	 * Sets page size.
	 *
	 * @param pageSize the page size
	 */
	public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

	/**
	 * Sets offset.
	 *
	 * @param offset the offset
	 */
	public void setOffset(int offset) {
        this.offset = offset;
    }

	/**
	 * Sets last page.
	 *
	 * @param lastPage the last page
	 */
	public void setLastPage(boolean lastPage) {
        isLastPage = lastPage;
    }

	/**
	 * Sets required other details.
	 *
	 * @param requiredOtherDetails the required other details
	 */
	public void setRequiredOtherDetails(boolean requiredOtherDetails) {
        this.requiredOtherDetails = requiredOtherDetails;
    }

	/**
	 * Sets sanction type.
	 *
	 * @param sanctionType the sanction type
	 */
	public void setSanctionType(String sanctionType) {
        this.sanctionType = sanctionType;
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
	 * Gets otp.
	 *
	 * @return the otp
	 */
	public String getOtp() {
        return otp;
    }

	/**
	 * Sets otp.
	 *
	 * @param otp the otp
	 */
	public void setOtp(String otp) {
        this.otp = otp;
    }

	/**
	 * Sets esimated amount.
	 *
	 * @param esimatedAmount the esimated amount
	 */
	public void setEsimatedAmount(double esimatedAmount) {
        this.esimatedAmount = esimatedAmount;
    }

	/**
	 * Sets for admin sanction view page.
	 *
	 * @param forAdminSanctionViewPage the for admin sanction view page
	 */
	public void setForAdminSanctionViewPage(boolean forAdminSanctionViewPage) {
        isForAdminSanctionViewPage = forAdminSanctionViewPage;
    }

	/**
	 * Sets status type.
	 *
	 * @param statusType the status type
	 */
	public void setStatusType(int statusType) {
        this.statusType = statusType;
    }

	/**
	 * Sets work flow type.
	 *
	 * @param workFlowType the work flow type
	 */
	public void setWorkFlowType(String workFlowType) {
        this.workFlowType = workFlowType;
    }

	/**
	 * Gets employee id.
	 *
	 * @return the employee id
	 */
	public String getEmployeeId() {
        return employeeId;
    }

	/**
	 * Sets employee id.
	 *
	 * @param employeeId the employee id
	 */
	public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }


	/**
	 * Sets engineer signature.
	 *
	 * @param engineerSignature the engineer signature
	 */
	public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

	/**
	 * Sets all mb reference numbers.
	 *
	 * @param allMBReferenceNumbers the all mb reference numbers
	 */
	public void setAllMBReferenceNumbers(List<String> allMBReferenceNumbers) {
        this.allMBReferenceNumbers = allMBReferenceNumbers;
    }

	/**
	 * Sets contractor signature.
	 *
	 * @param contractorSignature the contractor signature
	 */
	public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

	/**
	 * Sets created at.
	 *
	 * @param cratedAt the crated at
	 */
	public void setCreatedAt(long cratedAt) {
        this.createdAt = cratedAt;
    }

	/**
	 * Sets folder id.
	 *
	 * @param folderId the folder id
	 */
	public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

	/**
	 * Sets for approval.
	 *
	 * @param forApproval the for approval
	 */
	public void setForApproval(boolean forApproval) {
        isForApproval = forApproval;
    }

	/**
	 * Sets employee name.
	 *
	 * @param employeeName the employee name
	 */
	public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

	/**
	 * Sets designation name.
	 *
	 * @param designationName the designation name
	 */
	public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }

	/**
	 * Sets mb reference numbers.
	 *
	 * @param mbReferenceNumbers the mb reference numbers
	 */
	public void setMbReferenceNumbers(String mbReferenceNumbers) {
        this.mbReferenceNumber = mbReferenceNumbers;
    }

	/**
	 * Is for admin sanction boolean.
	 *
	 * @return the boolean
	 */
	public boolean isForAdminSanction() {
        return isForAdminSanction;
    }

	/**
	 * Sets for admin sanction.
	 *
	 * @param forAdminSanction the for admin sanction
	 */
	public void setForAdminSanction(boolean forAdminSanction) {
        isForAdminSanction = forAdminSanction;
    }

	/**
	 * Is loa generated boolean.
	 *
	 * @return the boolean
	 */
	public boolean isLoaGenerated() {
        return isLoaGenerated;
    }

	/**
	 * Sets loa generated.
	 *
	 * @param loaGenerated the loa generated
	 */
	public void setLoaGenerated(boolean loaGenerated) {
        isLoaGenerated = loaGenerated;
    }

	/**
	 * Sets ward name.
	 *
	 * @param wardName the ward name
	 */
	public void setWardName(String wardName) {
        this.wardName = wardName;
    }

	/**
	 * Sets scheme.
	 *
	 * @param scheme the scheme
	 */
	public void setScheme(String scheme) {
        this.scheme = scheme;
    }

	/**
	 * Sets work order status.
	 *
	 * @param workOrderStatus the work order status
	 */
	public void setWorkOrderStatus(String workOrderStatus) {
        this.workOrderStatus = workOrderStatus;
    }

	/**
	 * Sets main category.
	 *
	 * @param mainCategory the main category
	 */
	public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

	/**
	 * Sets search value.
	 *
	 * @param searchValue the search value
	 */
	public void setSearchValue(String searchValue) {
        this.searchValue = searchValue;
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
	 * Sets win code.
	 *
	 * @param winCode the win code
	 */
	public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

	/**
	 * Sets dwg file name 1.
	 *
	 * @param dwgFileName1 the dwg file name 1
	 */
	public void setDwgFileName1(String dwgFileName1) {
        this.dwgFileName1 = dwgFileName1;
    }

	/**
	 * Sets dwg file name 2.
	 *
	 * @param dwgFileName2 the dwg file name 2
	 */
	public void setDwgFileName2(String dwgFileName2) {
        this.dwgFileName2 = dwgFileName2;
    }

	/**
	 * Sets version 1.
	 *
	 * @param version1 the version 1
	 */
	public void setVersion1(int version1) {
        this.version1 = version1;
    }

	/**
	 * Sets version 2.
	 *
	 * @param version2 the version 2
	 */
	public void setVersion2(int version2) {
        this.version2 = version2;
    }

	/**
	 * Sets contractor code.
	 *
	 * @param contractorCode the contractor code
	 */
	public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

	/**
	 * Sets sub type.
	 *
	 * @param subType the sub type
	 */
	public void setSubType(int subType) {
        this.subType = subType;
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
	 * Sets next approver id.
	 *
	 * @param nextApproverId the next approver id
	 */
	public void setNextApproverId(String nextApproverId) {
        this.nextApproverId = nextApproverId;
    }

	public String getUdAsnNumber() {
		return udAsnNumber;
	}

	public void setUdAsnNumber(String udAsnNumber) {
		this.udAsnNumber = udAsnNumber;
	}

	public String getVideoFile() {
		return videoFile;
	}

	public void setVideoFile(String videoFile) {
		this.videoFile = videoFile;
	}

	public String getResidentSignature() {
		return residentSignature;
	}

	public void setResidentSignature(String residentSignature) {
		this.residentSignature = residentSignature;
	}

	public String getAuditString() {
		return auditString;
	}

	public void setAuditString(String auditString) {
		this.auditString = auditString;
	}

	public List<String> getImages() {
		return images;
	}

	public void setImages(List<String> images) {
		this.images = images;
	}

	@Override
    public String toString() {
        return "MobileRequestEntity{" +
                "employeeDesignationId:'" + employeeDesignationId + '\'' +
                ", designationId:" + designationId +
                ", deviceId:'" + deviceId + '\'' +
                ", filterStatus:'" + filterStatus + '\'' +
                ", isSuperAdmin:" + isSuperAdmin +
                ", isAdmin:" + isAdmin +
                ", permissionId:" + permissionId +
                ", ulbGradeId:" + ulbGradeId +
                ", specialType:" + specialType +
                ", employeeDesignationIds:" + employeeDesignationIds +
                ", baseEmployeeId:'" + baseEmployeeId + '\'' +
                ", data:'" + data + '\'' +
                ", ulbCode:'" + ulbCode + '\'' +
                ", requiredOtherDetails:" + requiredOtherDetails +
                ", sanctionType:'" + sanctionType + '\'' +
                ", employeeId:'" + employeeId + '\'' +
                ", employeeName:'" + employeeName + '\'' +
                ", designationName:'" + designationName + '\'' +
                ", pageSize:" + pageSize +
                ", offset:" + offset +
                ", isLastPage:" + isLastPage +
                ", wardName:'" + wardName + '\'' +
                ", scheme:'" + scheme + '\'' +
                ", workOrderStatus:'" + workOrderStatus + '\'' +
                ", mainCategory:'" + mainCategory + '\'' +
                ", status:'" + status + '\'' +
                ", otp:'" + otp + '\'' +
                ", esimatedAmount:" + esimatedAmount +
                ", isForAdminSanctionViewPage:" + isForAdminSanctionViewPage +
                ", type:" + type +
                ", statusType:" + statusType +
                ", engineerSignature:'" + engineerSignature + '\'' +
                ", allMBReferenceNumbers:" + allMBReferenceNumbers +
                ", contractorSignature:'" + contractorSignature + '\'' +
                ", winCode:'" + winCode + '\'' +
                ", readStatusType:" + readStatusType +
                ", workFlowType:'" + workFlowType + '\'' +
                ", createdAt:" + createdAt +
                ", folderId:'" + folderId + '\'' +
                ", isForApproval:" + isForApproval +
                ", mbReferenceNumber:'" + mbReferenceNumber + '\'' +
                ", isForAdminSanction:" + isForAdminSanction +
                ", isLoaGenerated:" + isLoaGenerated +
                ", searchValue:" + searchValue + '\'' +
                ", dwgFileName1:'" + dwgFileName1 + '\'' +
                ", dwgFileName2:'" + dwgFileName2 + '\'' +
                ", version1:" + version1 +
                ", version2:" + version2 +
                '}';
    }


}
