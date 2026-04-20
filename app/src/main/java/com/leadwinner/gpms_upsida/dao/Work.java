package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class Work implements BaseColumns {

    public static final String TABLE_NAME = "work";

    public static final String WORK_ID = "workId";      //work order id

    public static final String CREATED_AT = "createdAt";

    public static final String WORK_ORDER_NUMBER = "workOrderNumber";

    public static final String WORK_IDENTIFICATION_NUMBER = "workIdentificationNumber";

    public static final String CONTRACTOR_ID = "contractorCode";

    public static final String CONTRACTOR_NAME = "contractorName";

    public static final String AGREEMENT_DATE = "agreementDate";

    public static final String AGREEMENT_AMOUNT = "agreementAmount";

    public static final String SECURITY_DEPOSIT = "securityDeposit";

    public static final String TENDER_PERCENTAGE = "tenderPercentage";

    public static final String CONTRACT_PERIOD = "contractPeriod";

    public static final String DEFECT_LIABILITY_PERIOD = "defectLiabilityPeriod";

    public static final String ENGINEER_IN_CHARGE_FIRST_NAME = "engineerInChargeFirstName";

    public static final String ENGINEER_IN_CHARGE_LAST_NAME = "engineerInChargeLastName";

    public static final String ENGINEER_IN_CHARGE_DESIGNATION = "engineerInChargeDesignation";

    public static final String STATUS_ID = "statusId";

    public static final String STATUS_NAME = "statusName";

    public static final String CANCELLATION_REASON = "cancellationReason";

    public static final String CANCELLATION_REMARKS = "cancellationRemarks";

    public static final String EMD2 = "emd2";

    public static final String CONTRACT_PERIOD_IN_STRING = "contractPeriodInString";

    public static final String ASD_AMOUNT = "asdAmount";

    public static final String EMD1_AMOUNT="emd1Amount";

    public static final String LINE_ESTIMATE_NUMBER = "lineEstimateNumber";

    public static final String DEPARTMENT = "department";

    public static final String SUBJECT = "subject";

    public static final String WARD = "ward";

    public static final String WARD_CODE = "wardCode";

    public static final String LOCALITY = "locality";

    public static final String NATURE_OF_WORK = "natureOfWork";

    public static final String MAIN_CATEGORY = "mainCategory";

    public static final String MAIN_CATEGORY_ID = "mainCategoryId";

    public static final String WORK_TYPE = "workType";

    public static final String WORK_TYPE_ID = "workTypeId";

    public static final String MODE_OF_ALLOTMENT = "modeOfAllotment";

    public static final String LATITUDE = "latitude";

    public static final String LONGITUDE = "longitude";

    public static final String ESTIMATED_CONTRACT_VALUE = "estimatedContractValue";

    public static final String ESTIMATE_AMOUNT = "estimateAmount";

    public static final String ADDED_TO_WATCHLIST = "addedToWatchlist";

    public static final String MBOOK_CREATED = "mbookCreated";

    public static final String ADMIN_SANCTION_NUMBER = "adminSanctionNumber";
    public static final String ADMIN_SANCTION_AMOUNT = "adminSanctionAmount";

    public static final String ADMIN_SANCTION_DATE = "adminSanctionDate";

    public static final String ADMIN_SANCTION_BY = "adminSanctionBy";

    public static final String TECHNICAL_SANCTION_NUMBER = "technicalSanctionNumber";
    public static final String TECHNICAL_SANCTION_AMOUNT = "technicalSanctionAmount";

    public static final String TECHNICAL_SANCTION_DATE = "technicalSanctionDate";

    public static final String TECHNICAL_SANCTION_BY = "technicalSanctionBy";

    public static final String WORK_PROGRESS_PERCENTAGE = "workProgressPercentage";

    public static final String INITIAL_INSPECTION_COMPLETED = "initialInspectionCompleted";

    public static final String AGREEMENT_NUMBER = "agreementNumber";

    public static final String IN_MBOOK_HIERARCHY = "inMBookHierarchy";

    public static final String ULB_ID = "ulbId";

    public static final String ARE_FORTNIGHTS_CREATED ="areFortNightsCreated";

    public static final String IS_ACTIVE = "isActive";

    public static final String IS_RETENDERED = "isRetendered";

    public static final String IS_FINAL_BILL_GENERATED = "isFinalBillGenerated";

    public static final String RECOMMENDED_BY = "recommendedBy";

    public static final String IS_MIGRATED_FROM_TRANSITIONAL = "isMigratedFromTransitional";

    public static final String MIGRATION_STAGE = "migrationStage";

    public static final String PARENT_WINCODE = "parentWinCode";

    public static final String PARENT_WORK_NAME = "parentWorkName";

    public static final String IS_SKIP_AGREEMENT = "skipAgreement";

    public static final String AREAS = "areas";

    public static final String FUNCTIONARIES_DATA = "functionariesData";

    public static final String SCHEME = "scheme";

    public static final String SUB_SCHEME = "subScheme";

    public static final String START_DATE = "startDate";

    public static final String END_DATE = "endDate";

    public static final String FILE_NUMBER = "fileNumber";
    public static final String TOTAL_NO_OF_WORKS = "totalNoOfWorks";
    public static final String UDASN_DATE = "udAsnDate";
    public static final String UDASN_FILE = "udAsnFile";
    public static final String YEAROFSANCTION = "yearOfSanction";
    public static final String UDASN_AMOUNT = "udAsnAmount";
    public static final String UDASN_NUMBER = "udAsnNumber";
    public static final String UDASN_DESCRIPTION = "udAsnDescription";

    public static final String PAYMENT_TYPE = "paymentType";

    public static final String BILL_TYPE = "billType";
    public static final String PERFORMANCE_GURANTEE_AMOUNT = "performanceGuranteeAmount";
    public static final String BANK_GURANTEE_AMOUNT = "bankGuranteeAmount";

}