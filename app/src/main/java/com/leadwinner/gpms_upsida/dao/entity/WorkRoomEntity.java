package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "work")
public class WorkRoomEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long id;

    @ColumnInfo(name = "workId")
    private String workId;

    @ColumnInfo(name = "ulbId")
    private String ulbId;

    @ColumnInfo(name = "createdAt")
    private long createdAt;

    @ColumnInfo(name = "workOrderNumber")
    private String workOrderNumber;

    @ColumnInfo(name = "workIdentificationNumber")
    private String workIdentificationNumber;

    @ColumnInfo(name = "contractorCode")
    private String contractorCode;

    @ColumnInfo(name = "agreementDate")
    private long agreementDate;

    @ColumnInfo(name = "agreementAmount")
    private double agreementAmount;

    @ColumnInfo(name = "securityDeposit")
    private double securityDeposit;

    @ColumnInfo(name = "tenderPercentage")
    private double tenderPercentage;

    @ColumnInfo(name = "contractPeriod")
    private int contractPeriod;

    @ColumnInfo(name = "defectLiabilityPeriod")
    private double defectLiabilityPeriod;

    @ColumnInfo(name = "engineerInChargeFirstName")
    private String engineerInChargeFirstName;

    @ColumnInfo(name = "engineerInChargeLastName")
    private String engineerInChargeLastName;

    @ColumnInfo(name = "engineerInChargeDesignation")
    private String engineerInChargeDesignation;

    @ColumnInfo(name = "statusId")
    private int statusId;

    @ColumnInfo(name = "statusName")
    private String statusName;

    @ColumnInfo(name = "wardCode")
    private String wardCode;

    @ColumnInfo(name = "cancellationReason")
    private String cancellationReason;

    @ColumnInfo(name = "cancellationRemarks")
    private String cancellationRemarks;

    @ColumnInfo(name = "emd2")
    private double emd2;

    @ColumnInfo(name = "contractPeriodInString")
    private String contractPeriodInString;

    @ColumnInfo(name = "asdAmount")
    private double asdAmount;

    @ColumnInfo(name = "emd1Amount")
    private double emd1Amount;

    @ColumnInfo(name = "lineEstimateNumber")
    private String lineEstimateNumber;

    @ColumnInfo(name = "department")
    private String department;

    @ColumnInfo(name = "subject")
    private String subject;

    @ColumnInfo(name = "ward")
    private String ward;

    @ColumnInfo(name = "locality")
    private String locality;

    @ColumnInfo(name = "natureOfWork")
    private String natureOfWork;

    @ColumnInfo(name = "workType")
    private String workType;

    @ColumnInfo(name = "workTypeId")
    private String workTypeId;

    @ColumnInfo(name = "modeOfAllotment")
    private String modeOfAllotment;

    @ColumnInfo(name = "latitude")
    private double latitude;

    @ColumnInfo(name = "longitude")
    private double longitude;

    @ColumnInfo(name = "addedToWatchlist")
    private int addedToWatchlist;

    @ColumnInfo(name = "mbookCreated")
    private int mbookCreated;

    @ColumnInfo(name = "adminSanctionNumber")
    private String adminSanctionNumber;

    @ColumnInfo(name = "adminSanctionDate")
    private long adminSanctionDate;

    @ColumnInfo(name = "adminSanctionBy")
    private String adminSanctionBy;

    @ColumnInfo(name = "technicalSanctionNumber")
    private String technicalSanctionNumber;

    @ColumnInfo(name = "technicalSanctionDate")
    private long technicalSanctionDate;

    @ColumnInfo(name = "technicalSanctionBy")
    private String technicalSanctionBy;

    @ColumnInfo(name = "workProgressPercentage")
    private double workProgressPercentage;

    @ColumnInfo(name = "initialInspectionCompleted")
    private int initialInspectionCompleted;

    @ColumnInfo(name = "agreementNumber")
    private String agreementNumber;

    @ColumnInfo(name = "estimatedContractValue")
    private double estimatedContractValue;

    @ColumnInfo(name = "inMBookHierarchy")
    private int inMBookHierarchy;

    @ColumnInfo(name = "mainCategory")
    private String mainCategory;

    @ColumnInfo(name = "mainCategoryId")
    private String mainCategoryId;

    @ColumnInfo(name = "estimateAmount")
    private double estimateAmount;

    @ColumnInfo(name = "areFortNightsCreated")
    private int areFortNightsCreated;

    @ColumnInfo(name = "isActive")
    private int isActive;

    @ColumnInfo(name = "isRetendered")
    private int isRetendered;

    @ColumnInfo(name = "isFinalBillGenerated")
    private int isFinalBillGenerated;

    @ColumnInfo(name = "recommendedBy")
    private String recommendedBy;

    @ColumnInfo(name = "parentWinCode")
    private String parentWinCode;

    @ColumnInfo(name = "parentWorkName")
    private String parentWorkName;

    @ColumnInfo(name = "skipAgreement")
    private int skipAgreement;

    @ColumnInfo(name = "isMigratedFromTransitional")
    private int isMigratedFromTransitional;

    @ColumnInfo(name = "migrationStage")
    private String migrationStage;

    @ColumnInfo(name = "areas")
    private String areas;

    @ColumnInfo(name = "functionariesData")
    private String functionariesData;

    @ColumnInfo(name = "adminSanctionAmount")
    private double adminSanctionAmount;

    @ColumnInfo(name = "technicalSanctionAmount")
    private double technicalSanctionAmount;

    @ColumnInfo(name = "scheme")
    private String scheme;

    @ColumnInfo(name = "subScheme")
    private String subScheme;

    @ColumnInfo(name = "startDate")
    private long startDate;

    @ColumnInfo(name = "endDate")
    private long endDate;

    @ColumnInfo(name = "contractorName")
    private String contractorName;

    @ColumnInfo(name = "fileNumber")
    private String fileNumber;

    @ColumnInfo(name = "billType")
    private String billType;

    @ColumnInfo(name = "udAsnDate")
    private long udAsnDate;

    @ColumnInfo(name = "udAsnFile")
    private String udAsnFile;

    @ColumnInfo(name = "yearOfSanction")
    private String yearOfSanction;

    @ColumnInfo(name = "udAsnAmount")
    private double udAsnAmount;

    @ColumnInfo(name = "udAsnNumber")
    private String udAsnNumber;

    @ColumnInfo(name = "udAsnDescription")
    private String udAsnDescription;

    @ColumnInfo(name = "performanceGuranteeAmount")
    private double performanceGuranteeAmount;

    @ColumnInfo(name = "bankGuranteeAmount")
    private double bankGuranteeAmount;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getWorkId() {
        return workId;
    }

    public void setWorkId(String workId) {
        this.workId = workId;
    }

    public String getUlbId() {
        return ulbId;
    }

    public void setUlbId(String ulbId) {
        this.ulbId = ulbId;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getWorkOrderNumber() {
        return workOrderNumber;
    }

    public void setWorkOrderNumber(String workOrderNumber) {
        this.workOrderNumber = workOrderNumber;
    }

    public String getWorkIdentificationNumber() {
        return workIdentificationNumber;
    }

    public void setWorkIdentificationNumber(String workIdentificationNumber) {
        this.workIdentificationNumber = workIdentificationNumber;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

    public long getAgreementDate() {
        return agreementDate;
    }

    public void setAgreementDate(long agreementDate) {
        this.agreementDate = agreementDate;
    }

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public double getSecurityDeposit() {
        return securityDeposit;
    }

    public void setSecurityDeposit(double securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public double getTenderPercentage() {
        return tenderPercentage;
    }

    public void setTenderPercentage(double tenderPercentage) {
        this.tenderPercentage = tenderPercentage;
    }

    public int getContractPeriod() {
        return contractPeriod;
    }

    public void setContractPeriod(int contractPeriod) {
        this.contractPeriod = contractPeriod;
    }

    public double getDefectLiabilityPeriod() {
        return defectLiabilityPeriod;
    }

    public void setDefectLiabilityPeriod(double defectLiabilityPeriod) {
        this.defectLiabilityPeriod = defectLiabilityPeriod;
    }

    public String getEngineerInChargeFirstName() {
        return engineerInChargeFirstName;
    }

    public void setEngineerInChargeFirstName(String engineerInChargeFirstName) {
        this.engineerInChargeFirstName = engineerInChargeFirstName;
    }

    public String getEngineerInChargeLastName() {
        return engineerInChargeLastName;
    }

    public void setEngineerInChargeLastName(String engineerInChargeLastName) {
        this.engineerInChargeLastName = engineerInChargeLastName;
    }

    public String getEngineerInChargeDesignation() {
        return engineerInChargeDesignation;
    }

    public void setEngineerInChargeDesignation(String engineerInChargeDesignation) {
        this.engineerInChargeDesignation = engineerInChargeDesignation;
    }

    public int getStatusId() {
        return statusId;
    }

    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getWardCode() {
        return wardCode;
    }

    public void setWardCode(String wardCode) {
        this.wardCode = wardCode;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }

    public String getCancellationRemarks() {
        return cancellationRemarks;
    }

    public void setCancellationRemarks(String cancellationRemarks) {
        this.cancellationRemarks = cancellationRemarks;
    }

    public double getEmd2() {
        return emd2;
    }

    public void setEmd2(double emd2) {
        this.emd2 = emd2;
    }

    public String getContractPeriodInString() {
        return contractPeriodInString;
    }

    public void setContractPeriodInString(String contractPeriodInString) {
        this.contractPeriodInString = contractPeriodInString;
    }

    public double getAsdAmount() {
        return asdAmount;
    }

    public void setAsdAmount(double asdAmount) {
        this.asdAmount = asdAmount;
    }

    public double getEmd1Amount() {
        return emd1Amount;
    }

    public void setEmd1Amount(double emd1Amount) {
        this.emd1Amount = emd1Amount;
    }

    public String getLineEstimateNumber() {
        return lineEstimateNumber;
    }

    public void setLineEstimateNumber(String lineEstimateNumber) {
        this.lineEstimateNumber = lineEstimateNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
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

    public String getNatureOfWork() {
        return natureOfWork;
    }

    public void setNatureOfWork(String natureOfWork) {
        this.natureOfWork = natureOfWork;
    }

    public String getWorkType() {
        return workType;
    }

    public void setWorkType(String workType) {
        this.workType = workType;
    }

    public String getWorkTypeId() {
        return workTypeId;
    }

    public void setWorkTypeId(String workTypeId) {
        this.workTypeId = workTypeId;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public int getAddedToWatchlist() {
        return addedToWatchlist;
    }

    public void setAddedToWatchlist(int addedToWatchlist) {
        this.addedToWatchlist = addedToWatchlist;
    }

    public int getMbookCreated() {
        return mbookCreated;
    }

    public void setMbookCreated(int mbookCreated) {
        this.mbookCreated = mbookCreated;
    }

    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    public void setAdminSanctionNumber(String adminSanctionNumber) {
        this.adminSanctionNumber = adminSanctionNumber;
    }

    public long getAdminSanctionDate() {
        return adminSanctionDate;
    }

    public void setAdminSanctionDate(long adminSanctionDate) {
        this.adminSanctionDate = adminSanctionDate;
    }

    public String getAdminSanctionBy() {
        return adminSanctionBy;
    }

    public void setAdminSanctionBy(String adminSanctionBy) {
        this.adminSanctionBy = adminSanctionBy;
    }

    public String getTechnicalSanctionNumber() {
        return technicalSanctionNumber;
    }

    public void setTechnicalSanctionNumber(String technicalSanctionNumber) {
        this.technicalSanctionNumber = technicalSanctionNumber;
    }

    public long getTechnicalSanctionDate() {
        return technicalSanctionDate;
    }

    public void setTechnicalSanctionDate(long technicalSanctionDate) {
        this.technicalSanctionDate = technicalSanctionDate;
    }

    public String getTechnicalSanctionBy() {
        return technicalSanctionBy;
    }

    public void setTechnicalSanctionBy(String technicalSanctionBy) {
        this.technicalSanctionBy = technicalSanctionBy;
    }

    public double getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    public void setWorkProgressPercentage(double workProgressPercentage) {
        this.workProgressPercentage = workProgressPercentage;
    }

    public int getInitialInspectionCompleted() {
        return initialInspectionCompleted;
    }

    public void setInitialInspectionCompleted(int initialInspectionCompleted) {
        this.initialInspectionCompleted = initialInspectionCompleted;
    }

    public String getAgreementNumber() {
        return agreementNumber;
    }

    public void setAgreementNumber(String agreementNumber) {
        this.agreementNumber = agreementNumber;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public int getInMBookHierarchy() {
        return inMBookHierarchy;
    }

    public void setInMBookHierarchy(int inMBookHierarchy) {
        this.inMBookHierarchy = inMBookHierarchy;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getMainCategoryId() {
        return mainCategoryId;
    }

    public void setMainCategoryId(String mainCategoryId) {
        this.mainCategoryId = mainCategoryId;
    }

    public double getEstimateAmount() {
        return estimateAmount;
    }

    public void setEstimateAmount(double estimateAmount) {
        this.estimateAmount = estimateAmount;
    }

    public int getAreFortNightsCreated() {
        return areFortNightsCreated;
    }

    public void setAreFortNightsCreated(int areFortNightsCreated) {
        this.areFortNightsCreated = areFortNightsCreated;
    }

    public int getIsActive() {
        return isActive;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }

    public int getIsRetendered() {
        return isRetendered;
    }

    public void setIsRetendered(int isRetendered) {
        this.isRetendered = isRetendered;
    }

    public int getIsFinalBillGenerated() {
        return isFinalBillGenerated;
    }

    public void setIsFinalBillGenerated(int isFinalBillGenerated) {
        this.isFinalBillGenerated = isFinalBillGenerated;
    }

    public String getRecommendedBy() {
        return recommendedBy;
    }

    public void setRecommendedBy(String recommendedBy) {
        this.recommendedBy = recommendedBy;
    }

    public String getParentWinCode() {
        return parentWinCode;
    }

    public void setParentWinCode(String parentWinCode) {
        this.parentWinCode = parentWinCode;
    }

    public String getParentWorkName() {
        return parentWorkName;
    }

    public void setParentWorkName(String parentWorkName) {
        this.parentWorkName = parentWorkName;
    }

    public int getSkipAgreement() {
        return skipAgreement;
    }

    public void setSkipAgreement(int skipAgreement) {
        this.skipAgreement = skipAgreement;
    }

    public int getIsMigratedFromTransitional() {
        return isMigratedFromTransitional;
    }

    public void setIsMigratedFromTransitional(int isMigratedFromTransitional) {
        this.isMigratedFromTransitional = isMigratedFromTransitional;
    }

    public String getMigrationStage() {
        return migrationStage;
    }

    public void setMigrationStage(String migrationStage) {
        this.migrationStage = migrationStage;
    }

    public String getAreas() {
        return areas;
    }

    public void setAreas(String areas) {
        this.areas = areas;
    }

    public String getFunctionariesData() {
        return functionariesData;
    }

    public void setFunctionariesData(String functionariesData) {
        this.functionariesData = functionariesData;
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

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getSubScheme() {
        return subScheme;
    }

    public void setSubScheme(String subScheme) {
        this.subScheme = subScheme;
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

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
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

    public String getUdAsnDescription() {
        return udAsnDescription;
    }

    public void setUdAsnDescription(String udAsnDescription) {
        this.udAsnDescription = udAsnDescription;
    }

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
}
