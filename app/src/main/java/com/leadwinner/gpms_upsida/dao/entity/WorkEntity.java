package com.leadwinner.gpms_upsida.dao.entity;

import com.google.gson.JsonObject;

import java.util.List;

/**
 * The type Work entity.
 */
public class WorkEntity {
	//Work Order Details
	private String id;
//In getter setter value of id is replaced by winCode

	private long createdAt;

	private String workOrderNumber;

	private String description;

	public String getUdAsnDescription() {
		return description;
	}

	public void setUdAsnDescription(String udAsnDescription) {
		this.description = udAsnDescription;
	}

	public String getWorkGroupName() {
		return workGroupName;
	}

	public void setWorkGroupName(String workGroupName) {
		this.workGroupName = workGroupName;
	}

	private String workGroupName;

	private String winCode;

	public String getFileNumber() {
		return fileNumber;
	}

	public void setFileNumber(String fileNumber) {
		this.fileNumber = fileNumber;
	}

	private String fileNumber;

	private String contractorCode;

	private ContractorEntity contractor;        //For View purpose

	private ContractorEntity contractorEntity;        //For Archive View purpose

	public ClientEntity getUdAsnEntity() {
		return udAsnEntity;
	}

	public void setUdAsnEntity(ClientEntity udAsnEntity) {
		this.udAsnEntity = udAsnEntity;
	}

	private ClientEntity udAsnEntity;        //For Archive View purpose

	private JsonObject masterWorkOrderTemplateEntity;
	private int totalNoOfWorks;
	private long udAsnDate;
	private String udAsnFile;
	private String yearOfSanction;
	private double udAsnAmount;
	private double performanceGuranteeAmount;

	public double getPerformanceGuranteeAmount() {
		return performanceGuranteeAmount;
	}

	public void setPerformanceGuranteeAmount(double performanceGuranteeAmount) {
		this.performanceGuranteeAmount = performanceGuranteeAmount;
	}

	public double getBankGuranteeAmount() {
		return bankGuranteeAmount;
	}

	public void setBankGuranteeAmount(double bankGuranteeAmount) {
		this.bankGuranteeAmount = bankGuranteeAmount;
	}

	private double bankGuranteeAmount;

	public int getTotalNoOfWorks() {
		return totalNoOfWorks;
	}

	public void setTotalNoOfWorks(int totalNoOfWorks) {
		this.totalNoOfWorks = totalNoOfWorks;
	}

	public long getUdAsnDate() {
		return udAsnDate;
	}

	public void setUdAsnDate(long udAsnDate) {
		this.udAsnDate = udAsnDate;
	}

	public String getUdAsnFile() {
		return udAsnFile;
	}

	public void setUdAsnFile(String udAsnFile) {
		this.udAsnFile = udAsnFile;
	}

	public String getYearOfSanction() {
		return yearOfSanction;
	}

	public void setYearOfSanction(String yearOfSanction) {
		this.yearOfSanction = yearOfSanction;
	}

	public double getUdAsnAmount() {
		return udAsnAmount;
	}

	public void setUdAsnAmount(double udAsnAmount) {
		this.udAsnAmount = udAsnAmount;
	}

	public String getUdAsnNumber() {
		return udAsnNumber;
	}

	public void setUdAsnNumber(String udAsnNumber) {
		this.udAsnNumber = udAsnNumber;
	}

	private String udAsnNumber;

	private long agreementDate;



	public String getBillType() {
		return billType;
	}

	public void setBillType(String billType) {
		this.billType = billType;
	}

	private String billType;

	private double agreementAmount;

	private float tenderPercentage;

	private int contractPeriod;

	private float defectLiabilityPeriod;

	private String engineerInChargeFirstName;
	private String workOrderDateComment;
	private String workOrderSignature;
	private int woTemplateId;
	private long workOrderDate;

	public String getWorkOrderDateComment() {
		return workOrderDateComment;
	}

	public String getWorkOrderSignature() {
		return workOrderSignature;
	}

	public int getWoTemplateId() {
		return woTemplateId;
	}

	public long getWorkOrderDate() {
		return workOrderDate;
	}

	public String getWorkOrderDescription() {
		return workOrderDescription;
	}

	private String workOrderDescription;
	/**
	 * Gets contractor name.
	 *
	 * @return the contractor name
	 */
	public String getContractorName() {
		return contractorName;
	}

	/**
	 * Sets contractor name.
	 *
	 * @param contractorName the contractor name
	 */
	public void setContractorName(String contractorName) {
		this.contractorName = contractorName;
	}

	private String contractorName;

	private String engineerInChargeLastName;

	private String engineerInChargeDesignation;

	// statusId is changed as status
	private String status;

	private String statusName;


	private String cancellationRemarks;

	private float emd2;

	private String contractPeriodInString;
	private JsonObject areas;
	//Line Estimate Details
	private String lineEstimateNumber;
	private String department;

	//Work Details
//   private List<WorkDetailsEntity> workDetails;
	// subject changed as workName
	private String workName;
	private String ward;
	private String wardCode;
	private String locality;
	private String natureOfWork;
	private String mainCategory;
	private String mainCategoryId;
	private List<String> typeOfWorks;
	private String workTypeId;
	private String modeOfAllotment;
	private double latitude;
	private double longitude;
	private double estimatedContractValue;      //detailed est info
	private double estimatedAmount;
	private boolean addedToWatchlist;
	private boolean isMbookCreated;
	private List<String> functionaries;
	//Administration Details
	private String adminSanctionNumber;
	private long adminSanctionDate;
	private String adminSanctionBy;
	private String technicalSanctionNumber;
	private long technicalSanctionDate;
	private String technicalSanctionBy;
	private float workProgressPercentage;
	private boolean initialInspectionCompleted;
	private String agreementNumber;
	private boolean inMBookHierarchy;
	private String ulbId;
	private boolean areFortNightsCreated;
	private boolean isRetenderedWork;
	private boolean isLatestRetenderedWork; // isActive = false then restrict all mbrecording
	private double securityDeposit;
	private double emdAmount;
	private double asdAmount;
	private double emd1Amount;
	private boolean isFinalBillGenerated;
	private String recommendedBy;
	private List<FunctionariesEntity> functionariesData;
	private long loaDate;
	private String loaNumber;
	private String loaDateComment;
	private long tenderDate;
	private long startDate;
	private long endDate;
	private String budget;
	private String fund;
	private String scheme;
	private String subScheme;
	private double adminSanctionAmount;
	private double technicalSanctionAmount;
	private boolean skipAgreement;
	private String parentWinCode;
	private String parentWorkName;
	private boolean migratedFromTransitional;
	private String migrationStage;
	private List<InceptionLocationEntity> locations;

	/**
	 * Gets areas.
	 *
	 * @return the areas
	 */
	public JsonObject getAreas() {
		return areas;
	}

	/**
	 * Sets areas.
	 *
	 * @param areas the areas
	 */
	public void setAreas(JsonObject areas) {
		this.areas = areas;
	}

	/**
	 * Gets admin sanction amount.
	 *
	 * @return the admin sanction amount
	 */
	public double getAdminSanctionAmount() {
		return adminSanctionAmount;
	}

	/**
	 * Sets admin sanction amount.
	 *
	 * @param adminSanctionAmount the admin sanction amount
	 */
	public void setAdminSanctionAmount(double adminSanctionAmount) {
		this.adminSanctionAmount = adminSanctionAmount;
	}

	/**
	 * Gets technical sanction amount.
	 *
	 * @return the technical sanction amount
	 */
	public double getTechnicalSanctionAmount() {
		return technicalSanctionAmount;
	}

	/**
	 * Sets technical sanction amount.
	 *
	 * @param technicalSanctionAmount the technical sanction amount
	 */
	public void setTechnicalSanctionAmount(double technicalSanctionAmount) {
		this.technicalSanctionAmount = technicalSanctionAmount;
	}

	/**
	 * Is skip agreement boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSkipAgreement() {
		return skipAgreement;
	}

	/**
	 * Sets skip agreement.
	 *
	 * @param skipAgreement the skip agreement
	 */
	public void setSkipAgreement(boolean skipAgreement) {
		this.skipAgreement = skipAgreement;
	}

	/**
	 * Gets parent win code.
	 *
	 * @return the parent win code
	 */
	public String getParentWinCode() {
		return parentWinCode;
	}

	/**
	 * Sets parent win code.
	 *
	 * @param parentWinCode the parent win code
	 */
	public void setParentWinCode(String parentWinCode) {
		this.parentWinCode = parentWinCode;
	}

	/**
	 * Gets parent work name.
	 *
	 * @return the parent work name
	 */
	public String getParentWorkName() {
		return parentWorkName;
	}

	/**
	 * Sets parent work name.
	 *
	 * @param parentWorkName the parent work name
	 */
	public void setParentWorkName(String parentWorkName) {
		this.parentWorkName = parentWorkName;
	}

	/**
	 * Is migrated from transitional boolean.
	 *
	 * @return the boolean
	 */
	public boolean isMigratedFromTransitional() {
		return migratedFromTransitional;
	}

	/**
	 * Sets migrated from transitional.
	 *
	 * @param migratedFromTransitional the migrated from transitional
	 */
	public void setMigratedFromTransitional(boolean migratedFromTransitional) {
		this.migratedFromTransitional = migratedFromTransitional;
	}

	/**
	 * Gets migration stage.
	 *
	 * @return the migration stage
	 */
	public String getMigrationStage() {
		return migrationStage;
	}

	/**
	 * Gets contractor entity.
	 *
	 * @return the contractor entity
	 */
	public ContractorEntity getContractorEntity() {
		return contractorEntity;
	}

	/**
	 * Sets contractor entity.
	 *
	 * @param contractorEntity the contractor entity
	 */
	public void setContractorEntity(ContractorEntity contractorEntity) {
		this.contractorEntity = contractorEntity;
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
	 * Sets emd amount.
	 *
	 * @param emdAmount the emd amount
	 */
	public void setEmdAmount(double emdAmount) {
		this.emdAmount = emdAmount;
	}

	/**
	 * Gets ulb id.
	 *
	 * @return the ulb id
	 */
	public String getUlbId() {
		return ulbId;
	}

	/**
	 * Gets id.
	 *
	 * @return the id
	 */
	public String getId() {
		return winCode;
	}

	/**
	 * Sets id.
	 *
	 * @param id the id
	 */
	public void setId(String id) {
		this.winCode = id;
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
	 * Sets created at.
	 *
	 * @param createdAt the created at
	 */
	public void setCreatedAt(long createdAt) {
		this.createdAt = createdAt;
	}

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
	 * Gets work progress percentage.
	 *
	 * @return the work progress percentage
	 */
	public float getWorkProgressPercentage() {
		return workProgressPercentage;
	}

	/**
	 * Sets work progress percentage.
	 *
	 * @param workProgressPercentage the work progress percentage
	 */
	public void setWorkProgressPercentage(float workProgressPercentage) {
		this.workProgressPercentage = workProgressPercentage;
	}

	/**
	 * Gets contractor id.
	 *
	 * @return the contractor id
	 */
	public String getContractorId() {
		return contractorCode;
	}

	/**
	 * Sets contractor id.
	 *
	 * @param contractorCode the contractor code
	 */
	public void setContractorId(String contractorCode) {
		this.contractorCode = contractorCode;
	}

	/**
	 * Gets contractor.
	 *
	 * @return the contractor
	 */
	public ContractorEntity getContractor() {
		return contractor;
	}

	/**
	 * Sets contractor.
	 *
	 * @param contractor the contractor
	 */
	public void setContractor(ContractorEntity contractor) {
		this.contractor = contractor;
	}

	/**
	 * Gets agreement date.
	 *
	 * @return the agreement date
	 */
	public long getAgreementDate() {
		return agreementDate;
	}

	/**
	 * Sets agreement date.
	 *
	 * @param agreementDate the agreement date
	 */
	public void setAgreementDate(long agreementDate) {
		this.agreementDate = agreementDate;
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
	 * Sets agreement amount.
	 *
	 * @param agreementAmount the agreement amount
	 */
	public void setAgreementAmount(double agreementAmount) {
		this.agreementAmount = agreementAmount;
	}

	/**
	 * Gets security deposit.
	 *
	 * @return the security deposit
	 */
	public double getSecurityDeposit() {
		return securityDeposit;
	}

	/**
	 * Sets security deposit.
	 *
	 * @param securityDeposit the security deposit
	 */
	public void setSecurityDeposit(double securityDeposit) {
		this.securityDeposit = securityDeposit;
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
	 * Sets tender percentage.
	 *
	 * @param tenderPercentage the tender percentage
	 */
	public void setTenderPercentage(float tenderPercentage) {
		this.tenderPercentage = tenderPercentage;
	}

	/**
	 * Gets contract period.
	 *
	 * @return the contract period
	 */
	public int getContractPeriod() {
		return contractPeriod;
	}

	/**
	 * Sets contract period.
	 *
	 * @param contractPeriod the contract period
	 */
	public void setContractPeriod(int contractPeriod) {
		this.contractPeriod = contractPeriod;
	}

	/**
	 * Gets defect liability period.
	 *
	 * @return the defect liability period
	 */
	public float getDefectLiabilityPeriod() {
		return defectLiabilityPeriod;
	}

	/**
	 * Sets defect liability period.
	 *
	 * @param defectLiabilityPeriod the defect liability period
	 */
	public void setDefectLiabilityPeriod(float defectLiabilityPeriod) {
		this.defectLiabilityPeriod = defectLiabilityPeriod;
	}

	/**
	 * Gets engineer in charge first name.
	 *
	 * @return the engineer in charge first name
	 */
	public String getEngineerInChargeFirstName() {
		return engineerInChargeFirstName;
	}

	/**
	 * Sets engineer in charge first name.
	 *
	 * @param engineerInChargeFirstName the engineer in charge first name
	 */
	public void setEngineerInChargeFirstName(String engineerInChargeFirstName) {
		this.engineerInChargeFirstName = engineerInChargeFirstName;
	}

	/**
	 * Gets engineer in charge last name.
	 *
	 * @return the engineer in charge last name
	 */
	public String getEngineerInChargeLastName() {
		return engineerInChargeLastName;
	}

	/**
	 * Sets engineer in charge last name.
	 *
	 * @param engineerInChargeLastName the engineer in charge last name
	 */
	public void setEngineerInChargeLastName(String engineerInChargeLastName) {
		this.engineerInChargeLastName = engineerInChargeLastName;
	}

	/**
	 * Gets engineer in charge designation.
	 *
	 * @return the engineer in charge designation
	 */
	public String getEngineerInChargeDesignation() {
		return engineerInChargeDesignation;
	}

	/**
	 * Sets engineer in charge designation.
	 *
	 * @param engineerInChargeDesignation the engineer in charge designation
	 */
	public void setEngineerInChargeDesignation(String engineerInChargeDesignation) {
		this.engineerInChargeDesignation = engineerInChargeDesignation;
	}

	/**
	 * Gets status id.
	 *
	 * @return the status id
	 */
	public String getStatusId() {
		return status;
	}

	/**
	 * Gets status name.
	 *
	 * @return the status name
	 */
	public String getStatusName() {
		return statusName;
	}

	/**
	 * Sets status name.
	 *
	 * @param statusName the status name
	 */
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	/**
	 * Gets cancellation remarks.
	 *
	 * @return the cancellation remarks
	 */
	public String getCancellationRemarks() {
		return cancellationRemarks;
	}

	/**
	 * Sets cancellation remarks.
	 *
	 * @param cancellationRemarks the cancellation remarks
	 */
	public void setCancellationRemarks(String cancellationRemarks) {
		this.cancellationRemarks = cancellationRemarks;
	}

	/**
	 * Gets emd 2.
	 *
	 * @return the emd 2
	 */
	public float getEmd2() {
		return emd2;
	}

	/**
	 * Sets emd 2.
	 *
	 * @param emd2 the emd 2
	 */
	public void setEmd2(float emd2) {
		this.emd2 = emd2;
	}

	/**
	 * Gets contract period in string.
	 *
	 * @return the contract period in string
	 */
	public String getContractPeriodInString() {
		return contractPeriodInString;
	}

	/**
	 * Sets contract period in string.
	 *
	 * @param contractPeriodInString the contract period in string
	 */
	public void setContractPeriodInString(String contractPeriodInString) {
		this.contractPeriodInString = contractPeriodInString;
	}

	/**
	 * Gets asd amount.
	 *
	 * @return the asd amount
	 */
	public double getAsdAmount() {
		return asdAmount;
	}

	/**
	 * Sets asd amount.
	 *
	 * @param asdAmount the asd amount
	 */
	public void setAsdAmount(float asdAmount) {
		this.asdAmount = asdAmount;
	}

	/**
	 * Gets line estimate number.
	 *
	 * @return the line estimate number
	 */
	public String getLineEstimateNumber() {
		return lineEstimateNumber;
	}

	/**
	 * Sets line estimate number.
	 *
	 * @param lineEstimateNumber the line estimate number
	 */
	public void setLineEstimateNumber(String lineEstimateNumber) {
		this.lineEstimateNumber = lineEstimateNumber;
	}

	/**
	 * Gets department.
	 *
	 * @return the department
	 */
	public String getDepartment() {
		return department;
	}

	/**
	 * Sets department.
	 *
	 * @param department the department
	 */
	public void setDepartment(String department) {
		this.department = department;
	}

	/**
	 * Gets subject.
	 *
	 * @return the subject
	 */
	public String getSubject() {
		return workName;
	}

	/**
	 * Sets subject.
	 *
	 * @param subject the subject
	 */
	public void setSubject(String subject) {
		this.workName = subject;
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
	 * Gets locality.
	 *
	 * @return the locality
	 */
	public String getLocality() {
		return locality;
	}

	/**
	 * Sets locality.
	 *
	 * @param locality the locality
	 */
	public void setLocality(String locality) {
		this.locality = locality;
	}

	/**
	 * Gets nature of work.
	 *
	 * @return the nature of work
	 */
	public String getNatureOfWork() {
		return natureOfWork;
	}

	/**
	 * Sets nature of work.
	 *
	 * @param natureOfWork the nature of work
	 */
	public void setNatureOfWork(String natureOfWork) {
		this.natureOfWork = natureOfWork;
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
	 * Sets main category.
	 *
	 * @param mainCategory the main category
	 */
	public void setMainCategory(String mainCategory) {
		this.mainCategory = mainCategory;
	}

	/**
	 * Gets main category id.
	 *
	 * @return the main category id
	 */
	public String getMainCategoryId() {
		return mainCategoryId;
	}

	/**
	 * Gets work type.
	 *
	 * @return the work type
	 */
	public List<String> getWorkType() {
		return typeOfWorks;
	}

	/**
	 * Sets work type.
	 *
	 * @param workType the work type
	 */
	public void setWorkType(List<String> workType) {
		this.typeOfWorks = workType;
	}

	/**
	 * Gets work type id.
	 *
	 * @return the work type id
	 */
	public String getWorkTypeId() {
		return workTypeId;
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
	 * Sets mode of allotment.
	 *
	 * @param modeOfAllotment the mode of allotment
	 */
	public void setModeOfAllotment(String modeOfAllotment) {
		this.modeOfAllotment = modeOfAllotment;
	}

	/**
	 * Gets latitude.
	 *
	 * @return the latitude
	 */
	public double getLatitude() {
		return latitude;
	}

	/**
	 * Sets latitude.
	 *
	 * @param latitude the latitude
	 */
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	/**
	 * Gets longitude.
	 *
	 * @return the longitude
	 */
	public double getLongitude() {
		return longitude;
	}

	/**
	 * Sets longitude.
	 *
	 * @param longitude the longitude
	 */
	public void setLongitude(double longitude) {
		this.longitude = longitude;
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
	 * Sets estimated contract value.
	 *
	 * @param estimatedContractValue the estimated contract value
	 */
	public void setEstimatedContractValue(double estimatedContractValue) {
		this.estimatedContractValue = estimatedContractValue;
	}

	/**
	 * Gets estimate amount.
	 *
	 * @return the estimate amount
	 */
	public double getEstimateAmount() {
		return estimatedAmount;
	}

	/**
	 * Sets estimate amount.
	 *
	 * @param estimateAmount the estimate amount
	 */
	public void setEstimateAmount(double estimateAmount) {
		this.estimatedAmount = estimateAmount;
	}

	/**
	 * Is added to watchlist boolean.
	 *
	 * @return the boolean
	 */
	public boolean isAddedToWatchlist() {
		return addedToWatchlist;
	}

	/**
	 * Sets added to watchlist.
	 *
	 * @param addedToWatchlist the added to watchlist
	 */
	public void setAddedToWatchlist(boolean addedToWatchlist) {
		this.addedToWatchlist = addedToWatchlist;
	}

	/**
	 * Is mbook created boolean.
	 *
	 * @return the boolean
	 */
	public boolean isMbookCreated() {
		return isMbookCreated;
	}

	/**
	 * Sets mbook created.
	 *
	 * @param mbookCreated the mbook created
	 */
	public void setMbookCreated(boolean mbookCreated) {
		this.isMbookCreated = mbookCreated;
	}

	/**
	 * Gets functionaries.
	 *
	 * @return the functionaries
	 */
	public List<String> getFunctionaries() {
		return functionaries;
	}

	/**
	 * Sets functionaries.
	 *
	 * @param functionaries the functionaries
	 */
	public void setFunctionaries(List<String> functionaries) {
		this.functionaries = functionaries;
	}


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
	 * Gets admin sanction date.
	 *
	 * @return the admin sanction date
	 */
	public long getAdminSanctionDate() {
		return adminSanctionDate;
	}

	/**
	 * Sets admin sanction date.
	 *
	 * @param adminSanctionDate the admin sanction date
	 */
	public void setAdminSanctionDate(long adminSanctionDate) {
		this.adminSanctionDate = adminSanctionDate;
	}

	/**
	 * Gets admin sanction by.
	 *
	 * @return the admin sanction by
	 */
	public String getAdminSanctionBy() {
		return adminSanctionBy;
	}

	/**
	 * Sets admin sanction by.
	 *
	 * @param adminSanctionBy the admin sanction by
	 */
	public void setAdminSanctionBy(String adminSanctionBy) {
		this.adminSanctionBy = adminSanctionBy;
	}

	/**
	 * Gets technical sanction number.
	 *
	 * @return the technical sanction number
	 */
	public String getTechnicalSanctionNumber() {
		return technicalSanctionNumber;
	}

	/**
	 * Sets technical sanction number.
	 *
	 * @param technicalSanctionNumber the technical sanction number
	 */
	public void setTechnicalSanctionNumber(String technicalSanctionNumber) {
		this.technicalSanctionNumber = technicalSanctionNumber;
	}

	/**
	 * Gets technical sanction date.
	 *
	 * @return the technical sanction date
	 */
	public long getTechnicalSanctionDate() {
		return technicalSanctionDate;
	}

	/**
	 * Sets technical sanction date.
	 *
	 * @param technicalSanctionDate the technical sanction date
	 */
	public void setTechnicalSanctionDate(long technicalSanctionDate) {
		this.technicalSanctionDate = technicalSanctionDate;
	}

	/**
	 * Gets technical sanction by.
	 *
	 * @return the technical sanction by
	 */
	public String getTechnicalSanctionBy() {
		return technicalSanctionBy;
	}

	/**
	 * Sets technical sanction by.
	 *
	 * @param technicalSanctionBy the technical sanction by
	 */
	public void setTechnicalSanctionBy(String technicalSanctionBy) {
		this.technicalSanctionBy = technicalSanctionBy;
	}

	/**
	 * Is initial inspection completed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isInitialInspectionCompleted() {
		return initialInspectionCompleted;
	}

	/**
	 * Sets initial inspection completed.
	 *
	 * @param initialInspectionCompleted the initial inspection completed
	 */
	public void setInitialInspectionCompleted(boolean initialInspectionCompleted) {
		this.initialInspectionCompleted = initialInspectionCompleted;
	}

	/**
	 * Gets agreement number.
	 *
	 * @return the agreement number
	 */
	public String getAgreementNumber() {
		return agreementNumber;
	}

	/**
	 * Sets agreement number.
	 *
	 * @param agreementNumber the agreement number
	 */
	public void setAgreementNumber(String agreementNumber) {
		this.agreementNumber = agreementNumber;
	}

	/**
	 * Is in m book hierarchy boolean.
	 *
	 * @return the boolean
	 */
	public boolean isInMBookHierarchy() {
		return inMBookHierarchy;
	}

	/**
	 * Sets in m book hierarchy.
	 *
	 * @param inMBookHierarchy the in m book hierarchy
	 */
	public void setInMBookHierarchy(boolean inMBookHierarchy) {
		this.inMBookHierarchy = inMBookHierarchy;
	}

	/**
	 * Is are fort nights created boolean.
	 *
	 * @return the boolean
	 */
	public boolean isAreFortNightsCreated() {
		return areFortNightsCreated;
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
	 * Gets functionaries data.
	 *
	 * @return the functionaries data
	 */
	public List<FunctionariesEntity> getFunctionariesData() {
		return functionariesData;
	}

	/**
	 * Sets functionaries data.
	 *
	 * @param functionariesData the functionaries data
	 */
	public void setFunctionariesData(List<FunctionariesEntity> functionariesData) {
		this.functionariesData = functionariesData;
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
	 * Sets emd 1 amount.
	 *
	 * @param emd1Amount the emd 1 amount
	 */
	public void setEmd1Amount(double emd1Amount) {
		this.emd1Amount = emd1Amount;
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
	 * Sets retendered work.
	 *
	 * @param retenderedWork the retendered work
	 */
	public void setRetenderedWork(boolean retenderedWork) {
		isRetenderedWork = retenderedWork;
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
	 * Sets latest retendered work.
	 *
	 * @param latestRetenderedWork the latest retendered work
	 */
	public void setLatestRetenderedWork(boolean latestRetenderedWork) {
		isLatestRetenderedWork = latestRetenderedWork;
	}

	/**
	 * Is final bill generated boolean.
	 *
	 * @return the boolean
	 */
	public boolean isFinalBillGenerated() {
		return isFinalBillGenerated;
	}

	/**
	 * Sets final bill generated.
	 *
	 * @param finalBillGenerated the final bill generated
	 */
	public void setFinalBillGenerated(boolean finalBillGenerated) {
		isFinalBillGenerated = finalBillGenerated;
	}

	/**
	 * Gets recommended by.
	 *
	 * @return the recommended by
	 */
	public String getRecommendedBy() {
		return recommendedBy;
	}

	/**
	 * Sets recommended by.
	 *
	 * @param recommendedBy the recommended by
	 */
	public void setRecommendedBy(String recommendedBy) {
		this.recommendedBy = recommendedBy;
	}

	/**
	 * Gets loa date.
	 *
	 * @return the loa date
	 */
	public long getLoaDate() {
		return loaDate;
	}

	/**
	 * Sets loa date.
	 *
	 * @param loaDate the loa date
	 */
	public void setLoaDate(long loaDate) {
		this.loaDate = loaDate;
	}

	/**
	 * Gets loa number.
	 *
	 * @return the loa number
	 */
	public String getLoaNumber() {
		return loaNumber;
	}

	/**
	 * Sets loa number.
	 *
	 * @param loaNumber the loa number
	 */
	public void setLoaNumber(String loaNumber) {
		this.loaNumber = loaNumber;
	}

	/**
	 * Gets loa date comment.
	 *
	 * @return the loa date comment
	 */
	public String getLoaDateComment() {
		return loaDateComment;
	}

	/**
	 * Sets loa date comment.
	 *
	 * @param loaDateComment the loa date comment
	 */
	public void setLoaDateComment(String loaDateComment) {
		this.loaDateComment = loaDateComment;
	}

	/**
	 * Gets tender date.
	 *
	 * @return the tender date
	 */
	public long getTenderDate() {
		return tenderDate;
	}

	/**
	 * Sets tender date.
	 *
	 * @param tenderDate the tender date
	 */
	public void setTenderDate(long tenderDate) {
		this.tenderDate = tenderDate;
	}

	/**
	 * Gets start date.
	 *
	 * @return the start date
	 */
	public long getStartDate() {
		return startDate;
	}

	/**
	 * Sets start date.
	 *
	 * @param startDate the start date
	 */
	public void setStartDate(long startDate) {
		this.startDate = startDate;
	}

	/**
	 * Gets end date.
	 *
	 * @return the end date
	 */
	public long getEndDate() {
		return endDate;
	}

	/**
	 * Sets end date.
	 *
	 * @param endDate the end date
	 */
	public void setEndDate(long endDate) {
		this.endDate = endDate;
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
	 * Gets fund.
	 *
	 * @return the fund
	 */
	public String getFund() {
		return fund;
	}

	/**
	 * Sets fund.
	 *
	 * @param fund the fund
	 */
	public void setFund(String fund) {
		this.fund = fund;
	}

	/**
	 * Gets scheme.
	 *
	 * @return the scheme
	 */
	public String getScheme() {
		return scheme;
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
	 * Gets sub scheme.
	 *
	 * @return the sub scheme
	 */
	public String getSubScheme() {
		return subScheme;
	}

	/**
	 * Sets sub scheme.
	 *
	 * @param subScheme the sub scheme
	 */
	public void setSubScheme(String subScheme) {
		this.subScheme = subScheme;
	}

	public JsonObject getMasterWorkOrderTemplateEntity() {
		return masterWorkOrderTemplateEntity;
	}

	public void setMasterWorkOrderTemplateEntity(JsonObject masterWorkOrderTemplateEntity) {
		this.masterWorkOrderTemplateEntity = masterWorkOrderTemplateEntity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "WorkEntity{" +
				"id='" + id + '\'' +
				", createdAt=" + createdAt +
				", workOrderNumber='" + workOrderNumber + '\'' +
				", winCode='" + winCode + '\'' +
				", contractorCode='" + contractorCode + '\'' +
				", contractor=" + contractor +
				", contractorEntity=" + contractorEntity +
				", agreementDate=" + agreementDate +
				", agreementAmount=" + agreementAmount +
				", tenderPercentage=" + tenderPercentage +
				", contractPeriod=" + contractPeriod +
				", defectLiabilityPeriod=" + defectLiabilityPeriod +
				", engineerInChargeFirstName='" + engineerInChargeFirstName + '\'' +
				", engineerInChargeLastName='" + engineerInChargeLastName + '\'' +
				", engineerInChargeDesignation='" + engineerInChargeDesignation + '\'' +
				", status='" + status + '\'' +
				", statusName='" + statusName + '\'' +
				", cancellationRemarks='" + cancellationRemarks + '\'' +
				", emd2=" + emd2 +
				", contractPeriodInString='" + contractPeriodInString + '\'' +
				", lineEstimateNumber='" + lineEstimateNumber + '\'' +
				", department='" + department + '\'' +
				", workName='" + workName + '\'' +
				", ward='" + ward + '\'' +
				", wardCode='" + wardCode + '\'' +
				", locality='" + locality + '\'' +
				", natureOfWork='" + natureOfWork + '\'' +
				", mainCategory='" + mainCategory + '\'' +
				", mainCategoryId='" + mainCategoryId + '\'' +
				", typeOfWork='" + typeOfWorks + '\'' +
				", workTypeId='" + workTypeId + '\'' +
				", modeOfAllotment='" + modeOfAllotment + '\'' +
				", latitude=" + latitude +
				", longitude=" + longitude +
				", estimatedContractValue=" + estimatedContractValue +
				", estimatedAmount=" + estimatedAmount +
				", addedToWatchlist=" + addedToWatchlist +
				", isMbookCreated=" + isMbookCreated +
				", functionaries=" + functionaries +
				", adminSanctionNumber='" + adminSanctionNumber + '\'' +
				", adminSanctionDate=" + adminSanctionDate +
				", adminSanctionBy='" + adminSanctionBy + '\'' +
				", technicalSanctionNumber='" + technicalSanctionNumber + '\'' +
				", technicalSanctionDate=" + technicalSanctionDate +
				", technicalSanctionBy='" + technicalSanctionBy + '\'' +
				", workProgressPercentage=" + workProgressPercentage +
				", initialInspectionCompleted=" + initialInspectionCompleted +
				", agreementNumber='" + agreementNumber + '\'' +
				", inMBookHierarchy=" + inMBookHierarchy +
				", ulbId='" + ulbId + '\'' +
				", areFortNightsCreated=" + areFortNightsCreated +
				", isRetenderedWork=" + isRetenderedWork +
				", isLatestRetenderedWork=" + isLatestRetenderedWork +
				", securityDeposit=" + securityDeposit +
				", emdAmount=" + emdAmount +
				", asdAmount=" + asdAmount +
				", emd1Amount=" + emd1Amount +
				", isFinalBillGenerated=" + isFinalBillGenerated +
				", recommendedBy='" + recommendedBy + '\'' +
				", functionariesData=" + functionariesData +
				", loaDate=" + loaDate +
				", loaNumber='" + loaNumber + '\'' +
				", loaDateComment='" + loaDateComment + '\'' +
				", tenderDate=" + tenderDate +
				", startDate=" + startDate +
				", endDate=" + endDate +
				", budget='" + budget + '\'' +
				", fund='" + fund + '\'' +
				", locations=" + locations +
				'}';
	}
}
