DROP TABLE IF EXISTS "ulb";
DROP TABLE IF EXISTS "work";
DROP TABLE IF EXISTS "functionaries";
DROP TABLE IF EXISTS "contractor";
DROP TABLE IF EXISTS "boq";
DROP TABLE IF EXISTS "milestone";
DROP TABLE IF EXISTS "checklist";
DROP TABLE IF EXISTS "milestoneChecklist";
DROP TABLE IF EXISTS "milestoneInspection";
DROP TABLE IF EXISTS "milestoneInspectionImages";
DROP TABLE IF EXISTS "milestoneInspectionChecklist";
DROP TABLE IF EXISTS "sms";
DROP TABLE IF EXISTS "smsDelivery";
DROP TABLE IF EXISTS "mainCategory";

DROP TABLE IF EXISTS "ward";

DROP TABLE IF EXISTS "qcChecklist";
DROP TABLE IF EXISTS "qcInspection";
DROP TABLE IF EXISTS "qcInspectionChecklist";
DROP TABLE IF EXISTS "qcInspectionImage";
DROP TABLE IF EXISTS "qcInspectionDocument";
DROP TABLE IF EXISTS "unapprovedBOQ";

DROP TABLE IF EXISTS "mbookRecording";
DROP TABLE IF EXISTS "mbookImages";
DROP TABLE IF EXISTS "boqMeasurement";
DROP TABLE IF EXISTS "measurement";
DROP TABLE IF EXISTS "deviation";
DROP TABLE IF EXISTS "partialMBookRecording";
DROP TABLE IF EXISTS "partialMBookImages";
DROP TABLE IF EXISTS "partialBOQMeasurement";
DROP TABLE IF EXISTS "partialMeasurement";
DROP TABLE IF EXISTS "partialDeviation";
DROP TABLE IF EXISTS "adhocMBookRecording";
DROP TABLE IF EXISTS "adhocMBookImages";
DROP TABLE IF EXISTS "adhocBOQMeasurement";
DROP TABLE IF EXISTS "adhocMeasurement";
DROP TABLE IF EXISTS "adhocDeviation";
DROP TABLE IF EXISTS "partialAdhocMBookRecording";
DROP TABLE IF EXISTS "partialAdhocBOQMeasurement";
DROP TABLE IF EXISTS "partialAdhocMeasurement";
DROP TABLE IF EXISTS "partialAdhocDeviation";
DROP TABLE IF EXISTS "partialAdhocMBookImages";

DROP TABLE IF EXISTS "workFunctinaries";
DROP TABLE IF EXISTS "mbookHierarcy";
DROP TABLE IF EXISTS "mileStonesReadStatus";
DROP TABLE IF EXISTS "addedToWatchlistDesg";
DROP TABLE IF EXISTS "unreadCountAll";
DROP TABLE IF EXISTS "draftComments";
DROP TABLE IF EXISTS "ulbEmpDesignation";
DROP TABLE IF EXISTS "scheme";
DROP TABLE IF EXISTS "inception";
DROP TABLE IF EXISTS "inceptionLocations";
DROP TABLE IF EXISTS "inceptionImages";
DROP TABLE IF EXISTS "uoms";
DROP TABLE IF EXISTS "ipwaList";

CREATE TABLE "ulb" ( "_id" INTEGER PRIMARY KEY, "ulbId" TEXT,"empUlbDesignationId" TEXT ,"ulbName" TEXT, "circleName" TEXT, "districtName" TEXT, "noOfWorksInProgress" INTEGER, "totalWorks" INTEGER, "ulbGradeId" INTEGER, "specialType" INTEGER, "ulbMagnitude" TEXT,"designationId" TEXT,"designationName" TEXT,"designationAcronym" TEXT,"activeStatus" INTEGER DEFAULT 0 ,"fromDate" INTEGER, "toDate" INTEGER);
CREATE TABLE "work" ( "_id" INTEGER PRIMARY KEY, "workId" TEXT,"ulbId" TEXT, "createdAt" INTEGER, "workOrderNumber" TEXT, "workIdentificationNumber" TEXT, "contractorCode" TEXT, "agreementDate" INTEGER, "agreementAmount" REAL, "securityDeposit" REAL, "tenderPercentage" REAL, "contractPeriod" INTEGER, "defectLiabilityPeriod" REAL, "engineerInChargeFirstName" TEXT, "engineerInChargeLastName" TEXT, "engineerInChargeDesignation" TEXT, "statusId" INTEGER, "statusName" TEXT, "wardCode" TEXT,"cancellationReason" TEXT, "cancellationRemarks" TEXT, "emd2" REAL, "contractPeriodInString" TEXT, "asdAmount" REAL, "emd1Amount" REAL, "lineEstimateNumber" TEXT, "department" TEXT, "subject" TEXT, "ward" TEXT, "locality" TEXT, "natureOfWork" TEXT, "workType" TEXT, "workTypeId" TEXT, "modeOfAllotment" TEXT, "latitude" REAL, "longitude" REAL, "addedToWatchlist" INTEGER DEFAULT 0, "mbookCreated" INTEGER DEFAULT 0, "adminSanctionNumber" TEXT, "adminSanctionDate" INTEGER, "adminSanctionBy" TEXT, "technicalSanctionNumber" TEXT, "technicalSanctionDate" INTEGER, "technicalSanctionBy" TEXT, "workProgressPercentage" REAL, "initialInspectionCompleted" INTEGER DEFAULT 0, "agreementNumber" TEXT, "estimatedContractValue" REAL, "inMBookHierarchy" INTEGER DEFAULT 0, "mainCategory" TEXT, "mainCategoryId" TEXT, "estimateAmount" REAL,"areFortNightsCreated" INTEGER DEFAULT 0,"isActive" INTEGER DEFAULT 0,"isRetendered" INTEGER DEFAULT 0,"isFinalBillGenerated" INTEGER DEFAULT 0,"recommendedBy" TEXT,"parentWinCode" TEXT, "parentWorkName" TEXT,"skipAgreement" INTEGER DEFAULT 0,"isMigratedFromTransitional" INTEGER DEFAULT 0,"migrationStage" TEXT,"areas" TEXT,"functionariesData" TEXT,"adminSanctionAmount" REAL, "technicalSanctionAmount" REAL,"scheme" TEXT,"subScheme" TEXT,"startDate" REAL,"endDate" REAL,"contractorName" TEXT,"fileNumber" TEXT,"billType" TEXT,"udAsnDate" INTEGER,"udAsnFile" TEXT ,"yearOfSanction" TEXT,"udAsnAmount" REAL,"udAsnNumber" TEXT ,"udAsnDescription" TEXT,"performanceGuranteeAmount" REAL,"bankGuranteeAmount" REAL);
CREATE TABLE "functionaries" ( "_id" INTEGER PRIMARY KEY, "workId" TEXT, "employeeId" TEXT, "firstName" TEXT, "lastName" TEXT, "designation" TEXT, "phoneNumber" TEXT);
CREATE TABLE "contractor" ( "_id" INTEGER PRIMARY KEY, "contractorCode" TEXT NOT NULL, "name" TEXT, "address" TEXT, "email" TEXT, "mobileNumber" TEXT, "panNumber" TEXT, "tinNumber" TEXT, "aadharNumber" TEXT, "registrationNumber" TEXT, "description" TEXT, "deleted" INTEGER DEFAULT 0, "code" TEXT);
CREATE TABLE "boq" ( "_id" INTEGER PRIMARY KEY, "boqId" TEXT, "serialNo" INTEGER, "workOrderId" TEXT, "boqItemNumber" TEXT, "aliasName" TEXT, "itemDescription" TEXT, "isSOR" INTEGER DEFAULT 0, "uomId" INTEGER, "uomName" TEXT, "approvedQuantity" REAL, "approvedRate" REAL, "units" INTEGER DEFAULT 1, "isNewBOQ" INTEGER DEFAULT 0, "milestoneId" TEXT, "milestoneNumber" TEXT,"executedAmount" REAL,"executedQuantity" REAL,"tempExecutedQuantity" REAL,"employeeId" TEXT);
CREATE TABLE "milestone" ( "_id" INTEGER PRIMARY KEY, "milestoneId" TEXT, "workOrderId" TEXT, "milestoneNumber" TEXT, "milestoneName" TEXT, "description" TEXT, "weightagePercentage" REAL, "progressPercentage" REAL, "startDate" INTEGER, "endDate" INTEGER, "milestoneType" INTEGER, "isInspectionCompleted" INTEGER DEFAULT 0, "mileStoneReadStatus" INTEGER DEFAULT 0, "readStatusSent" INTEGER, "milestoneStatus" TEXT, "stageId" INTEGER);
CREATE TABLE "checklist" ( "_id" INTEGER PRIMARY KEY, "checkListId" TEXT, "name" TEXT);
CREATE TABLE "milestoneChecklist" ( "_id" INTEGER PRIMARY KEY, "milestoneId" TEXT, "checkListId" TEXT);
CREATE TABLE "milestoneInspection" ( "_id" INTEGER PRIMARY KEY, "milestoneId" TEXT, "milestoneName " TEXT, "createdAt" INTEGER, "createdBy" TEXT,"employeeId" TEXT, "gpsLocation" TEXT, "inspectionTime" INTEGER, "workProgressPercentage" INTEGER, "itemsDescription" TEXT, "defectsDescription" TEXT, "actionToBeTaken" TEXT, "contractorSignature" TEXT, "engineerSignature" TEXT, "referenceNumber" TEXT, "syncStatus" INTEGER DEFAULT 0, "statusId" TEXT, "winCode" TEXT, "milestoneName" TEXT, "workName" TEXT, "contractorCode" TEXT);
CREATE TABLE "milestoneInspectionImages" ( "_id" INTEGER PRIMARY KEY, "milestoneId" TEXT, "imageFileName" TEXT, "imageType" INTEGER);
CREATE TABLE "milestoneInspectionChecklist" ( "_id" INTEGER PRIMARY KEY, "milestoneId" TEXT, "checkListId" TEXT, "checkListName" TEXT, "checkListStatus" INTEGER);
CREATE TABLE "sms" ("_id" INTEGER PRIMARY KEY,"workOrderId" TEXT,"winCode" TEXT, "message" TEXT, "createdAt" INTEGER, "messageReferenceNumber" TEXT,"deliveryStatus" INTEGER DEFAULT 0,"deliveredAt" INTEGER,"syncStatus" INTEGER DEFAULT 0,"employeeId" TEXT);
CREATE TABLE "smsDelivery" ("_id" INTEGER PRIMARY KEY,"firstName" TEXT, "lastName" TEXT,"designation" TEXT,"deliveredAt" INTEGER,"deliveryStatus" INTEGER DEFAULT 0, "messageReferenceNumber" TEXT, "syncStatus" INTEGER DEFAULT 0,"employeeId" TEXT);

CREATE TABLE "ward" ( "_id" INTEGER PRIMARY KEY, "id" TEXT, "name" TEXT, "ulbId" TEXT);

CREATE TABLE "qcChecklist" ( "_id" INTEGER PRIMARY KEY, "checkListId" TEXT, "name" TEXT, "typeOfWorkId" TEXT,"typeOfWorks" TEXT);
CREATE TABLE "qcInspection" ( "_id" INTEGER PRIMARY KEY, "name" TEXT, "testType" TEXT, "status" INTEGER, "createdAt" INTEGER, "createdBy" TEXT,"inspectedAt" INTEGER, "gpsLocation" TEXT, "employeeId" TEXT, "referenceNumber" TEXT, "workOrderId" TEXT, "remarks" TEXT, "inspectorSignature" TEXT, "contractorSignature" TEXT, "syncStatus" INTEGER,"nextApproverEmployeeId" TEXT, "comments" TEXT,"fileExtension" TEXT);
CREATE TABLE "qcInspectionChecklist" ( "_id" INTEGER PRIMARY KEY, "inspectionId" TEXT, "question" TEXT, "status" INTEGER DEFAULT 0);
CREATE TABLE "qcInspectionImage" ( "_id" INTEGER PRIMARY KEY, "inspectionId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "image" TEXT);
CREATE TABLE "qcInspectionDocument" ( "_id" INTEGER PRIMARY KEY, "inspectionId" TEXT, "name" TEXT,"fileExtension" TEXT);
CREATE TABLE "unapprovedBOQ" ( "_id" INTEGER PRIMARY KEY, "boqId" TEXT, "employeeId" TEXT, "serialNo" INTEGER,"createdBy" TEXT, "workOrderId" TEXT, "boqItemNumber" TEXT, "aliasName" TEXT, "itemDescription" TEXT, "uomId" INTEGER, "uomName" TEXT, "approvedQuantity" REAL, "approvedRate" REAL, "units" INTEGER DEFAULT 1, "nextApproverId" TEXT, "approvedAmount" REAL, "createdAt" INTEGER, "gpsLocation" TEXT, "referenceNumber" TEXT, "syncStatus" INTEGER, "milestoneId" TEXT, "milestoneNumber" TEXT, "comments" TEXT);

CREATE TABLE "mbookRecording" ( "_id" INTEGER PRIMARY KEY, "mbRecordingId" TEXT, "workOrderId" TEXT, "workName" TEXT,"createdBy" TEXT, "ulbId" TEXT,"recordingDate" INTEGER, "createdAt" INTEGER, "employeeId" TEXT, "gpsLocation" TEXT, "comments" TEXT,"previousComments" TEXT, "defectsDescription" TEXT, "actionToBeTaken" TEXT, "referenceNumber" TEXT, "engineerSignature" TEXT, "contractorSignature" TEXT, "winCode" TEXT, "mbReferenceNumber" TEXT, "mbookId" TEXT, "senderFirstName" TEXT, "senderLastName" TEXT, "senderDesignation" TEXT, "contractorName" TEXT, "syncStatus" INTEGER DEFAULT 0, "isCheckMeasurement" INTEGER DEFAULT 0, "readStatus" INTEGER DEFAULT 0, "isApproved" INTEGER DEFAULT 0, "isFinalApprover" INTEGER DEFAULT 0, "boqStatus" INTEGER, "readStatusSent" INTEGER,"nextApprover" TEXT,"isCheckMeasureInDraft" INTEGER  DEFAULT 0,"draftMbReferenceNumber" TEXT,"isRecordedFromCloud" INTEGER  DEFAULT 0,"checkedPercentage" REAL,"hierarchyLevel" INTEGER DEFAULT 0,"mbookReferenceNumber" TEXT,"hierarchyOrder" INTEGER DEFAULT 0,"fileNumber" TEXT,"periodOfWork" TEXT ,"dateOfMeasurement" INTEGER);
CREATE TABLE "mbookImages" ( "_id" INTEGER PRIMARY KEY, "mbookRecordingId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "image" TEXT);
CREATE TABLE "boqMeasurement" ( "_id" INTEGER PRIMARY KEY, "boqMeasurementId" TEXT, "mbookRecordingId" TEXT, "boqId" TEXT, "boqItemNumber" TEXT, "aliasName" TEXT, "uomId" INTEGER, "uomName" TEXT, "boqItemDescription" TEXT, "measuredQuantity" REAL, "deviationsAddition" REAL, "deviationsDeduction" REAL,"serialNo" INTEGER, "isNewBOQ" INTEGER DEFAULT 0, "referenceNumber" TEXT, "milestoneNumber" TEXT,"tempExecutedQuantity" REAL,"checkedPercentage" REAL);
CREATE TABLE "measurement" ( "_id" INTEGER PRIMARY KEY, "measurementId" TEXT, "boqMeasurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER, "measurementsQuantity" REAL, "colorCodeRefNumber" TEXT, "colorCoding" TEXT, "isNewRecord" INTEGER DEFAULT 0, "diameter" TEXT, "count" TEXT, "isCheckedForPercentage" INTEGER DEFAULT 0,"lexpression" TEXT,"wexpression" TEXT,"hexpression" TEXT,"cexpression" TEXT,"nexpression" TEXT,"coefficient" REAL,"isDeviation" INTEGER);
CREATE TABLE "deviation" ( "_id" INTEGER PRIMARY KEY, "deviationId" TEXT, "measurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER, "deviationQuantity" REAL, "colorCodeRefNumber" TEXT, "colorCoding" TEXT, "isNewRecord" INTEGER DEFAULT 0, "diameter" TEXT, "count" TEXT,"lexpression" TEXT,"wexpression" TEXT,"hexpression" TEXT,"cexpression" TEXT,"nexpression" TEXT,"coefficient" REAL);
CREATE TABLE "partialMBookRecording" ( "_id" INTEGER PRIMARY KEY, "mbRecordingId" TEXT, "id" TEXT, "workOrderId" TEXT,"ulbId" TEXT, "workName" TEXT, "recordingDate" INTEGER, "createdAt" INTEGER, "employeeId" TEXT, "gpsLocation" TEXT, "comments" TEXT,"previousComments" TEXT, "defectsDescription" TEXT, "actionToBeTaken" TEXT, "referenceNumber" TEXT, "engineerSignature" TEXT, "contractorSignature" TEXT, "winCode" TEXT, "mbReferenceNumber" TEXT, "mbookId" TEXT, "senderFirstName" TEXT, "senderLastName" TEXT, "senderDesignation" TEXT, "contractorName" TEXT, "isCheckMeasurement" INTEGER DEFAULT 0, "readStatus" INTEGER DEFAULT 0, "isFinalApprover" INTEGER DEFAULT 0, "boqStatus" INTEGER, "isFirstRequest" INTEGER DEFAULT 0, "syncStatus" INTEGER DEFAULT 0,"shared" INTEGER DEFAULT 0,"draftMbReferenceNumber" TEXT,"mainMbReferenceNumber" TEXT, "isDraft" INTEGER DEFAULT 1,"checkedPercentage" REAL,"hierarchyLevel" INTEGER DEFAULT 0,"mbookReferenceNumber" TEXT,"hierarchyOrder" INTEGER DEFAULT 0,"fileNumber" TEXT,"periodOfWork" TEXT ,"dateOfMeasurement" INTEGER);
CREATE TABLE "partialMBookImages" ( "_id" INTEGER PRIMARY KEY, "mbookRecordingId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "image" TEXT, "employeeId" TEXT);
CREATE TABLE "partialBOQMeasurement" ( "_id" INTEGER PRIMARY KEY, "boqMeasurementId" TEXT,"id" TEXT, "mbookRecordingId" TEXT, "boqId" TEXT, "boqItemNumber" TEXT, "aliasName" TEXT, "uomId" INTEGER, "uomName" TEXT, "boqItemDescription" TEXT, "measuredQuantity" REAL, "deviationsAddition" REAL, "deviationsDeduction" REAL, "isMeasured" INTEGER, "serialNo" INTEGER, "isNewBOQ" INTEGER DEFAULT 0, "referenceNumber" TEXT, "milestoneNumber" TEXT,"checkedPercentage" REAL,"units" INTEGER DEFAULT 0,"approvedQuantity" INTEGER DEFAULT 0);
CREATE TABLE "partialMeasurement" ( "_id" INTEGER PRIMARY KEY, "measurementId" TEXT,"id" TEXT, "boqMeasurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER, "measurementsQuantity" REAL, "colorCodeRefNumber" TEXT, "colorCoding" TEXT, "isNewRecord" INTEGER DEFAULT 0, "hasComments" INTEGER DEFAULT 0, "diameter" TEXT, "count" TEXT,"isCheckedForPercentage" INTEGER DEFAULT 0,"lexpression" TEXT,"wexpression" TEXT,"hexpression" TEXT,"cexpression" TEXT,"nexpression" TEXT,"coefficient" REAL,"isDeviation" INTEGER);
CREATE TABLE "partialDeviation" ( "_id" INTEGER PRIMARY KEY, "deviationId" TEXT,"id" TEXT, "measurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER,  "deviationQuantity" REAL, "colorCodeRefNumber" TEXT, "colorCoding" TEXT, "isNewRecord" INTEGER DEFAULT 0, "diameter" TEXT, "count" TEXT, "lexpression" TEXT, "wexpression" TEXT, "hexpression" TEXT, "cexpression" TEXT, "nexpression" TEXT,"coefficient" REAL);
CREATE TABLE "adhocMBookRecording" ( "_id" INTEGER PRIMARY KEY,"ulbId" TEXT, "workName" TEXT, "recordingDate" INTEGER, "createdAt" INTEGER, "employeeId" TEXT, "gpsLocation" TEXT, "comments" TEXT, "referenceNumber" TEXT, "engineerSignature" TEXT, "contractorName" TEXT, "contractorSignature" TEXT, "syncStatus" INTEGER DEFAULT 0, "createdBy" TEXT);
CREATE TABLE "adhocMBookImages" ( "_id" INTEGER PRIMARY KEY, "mbookRecordingId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "image" TEXT);
CREATE TABLE "adhocBOQMeasurement" ( "_id" INTEGER PRIMARY KEY, "boqMeasurementId" TEXT, "mbookRecordingId" TEXT, "boqId" TEXT, "boqName" TEXT, "uomId" INTEGER, "measuredQuantity" REAL, "deviationsAddition" REAL, "deviationsDeduction" REAL, "uomName" TEXT);
CREATE TABLE "adhocMeasurement" ( "_id" INTEGER PRIMARY KEY, "measurementId" TEXT, "boqMeasurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "count" REAL,"breadth" REAL, "diameter" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER, "measurementsQuantity" REAL);
CREATE TABLE "adhocDeviation" ( "_id" INTEGER PRIMARY KEY, "deviationId" TEXT, "measurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER, "deviationQuantity" REAL);
CREATE TABLE "partialAdhocMBookRecording" ( "_id" INTEGER PRIMARY KEY,"ulbId" TEXT, "workName" TEXT, "recordingDate" INTEGER, "createdAt" INTEGER, "employeeId" TEXT, "gpsLocation" TEXT, "comments" TEXT, "referenceNumber" TEXT, "engineerSignature" TEXT, "contractorName" TEXT, "contractorSignature" TEXT, "syncStatus" INTEGER DEFAULT 0, "createdBy" TEXT);
CREATE TABLE "partialAdhocMBookImages" ( "_id" INTEGER PRIMARY KEY, "mbookRecordingId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "image" TEXT);
CREATE TABLE "partialAdhocBOQMeasurement" ( "_id" INTEGER PRIMARY KEY, "boqMeasurementId" TEXT, "mbookRecordingId" TEXT, "boqId" TEXT, "boqName" TEXT, "uomId" INTEGER, "measuredQuantity" REAL, "deviationsAddition" REAL, "deviationsDeduction" REAL, "uomName" TEXT);
CREATE TABLE "partialAdhocMeasurement" ( "_id" INTEGER PRIMARY KEY, "measurementId" TEXT, "boqMeasurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER, "measurementsQuantity" REAL);
CREATE TABLE "partialAdhocDeviation" ( "_id" INTEGER PRIMARY KEY, "deviationId" TEXT, "measurementId" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "numbers" REAL, "length" REAL, "breadth" REAL, "height" REAL, "description" TEXT, "measurementsOrder" INTEGER,  "deviationQuantity" REAL);

CREATE TABLE "workFunctinaries" ( "_id" INTEGER PRIMARY KEY, "workId" TEXT, "employee_id" TEXT);
CREATE TABLE "WorkAreas" ( "_id" INTEGER PRIMARY KEY, "work_id" TEXT,"area_key" TEXT,"area_value" TEXT);

CREATE TABLE "mbookHierarcy" ( "_id" INTEGER PRIMARY KEY, "workOrderId" TEXT, "employeeDesignationId" TEXT,"hierarchyLevel" INTEGER DEFAULT 0,"mbookReferenceNumber" TEXT, "hierarchyOrder" INTEGER DEFAULT 0);
CREATE TABLE "mileStonesReadStatus" ( "_id" INTEGER PRIMARY KEY,"mainMileStoneId" TEXT,"readStatus" INTEGER DEFAULT 0,"workOrderId" TEXT, "mileStoneId" TEXT, "employeeId" TEXT,"readStatusSent" INTEGER DEFAULT 0);
CREATE TABLE "addedToWatchlistDesg" ( "_id" INTEGER PRIMARY KEY, "workOrderId" TEXT, "employeeDesignationId" TEXT);
CREATE TABLE "unreadCountAll" ("_id" INTEGER PRIMARY KEY, "employeeDesignationId" TEXT, "unreadEstimatesCount" INTEGER, "unreadDetailedEstimatesCount" INTEGER, "unreadProcurementsCount" INTEGER, "unreadTsnCount" INTEGER, "unreadAsnCount" INTEGER, "unreadAuthorityCount" INTEGER,  "toBeGeneratedLOACount" INTEGER, "unreadTESCount" INTEGER, "unreadFBCount" INTEGER, "unreadNominationCount" INTEGER, "inprinciplesCount" INTEGER,"asnOrGOsCount" INTEGER,"loaCount" INTEGER,"woCount" INTEGER,"unreadRequisitionCount" INTEGER,"inceptionCount" INTEGER);

CREATE TABLE "ulbEmpDesignation" ( "_id" INTEGER PRIMARY KEY, "employeeId" TEXT,"empUlbDesignationId" TEXT ,"designationId" INTEGER,"hasAERole" INTEGER DEFAULT 0, "designationName" TEXT, "designationAcronym" TEXT, "ulbName" TEXT, "ulbCode" TEXT, "ulbGradeId" TEXT, "ulbGradeName" TEXT, "ulbMagnitude" TEXT,"districtName" TEXT,"noOfWorksInProgress" INTEGER,"totalWorks" INTEGER,"activeStatus" INTEGER DEFAULT 0 ,"fromDate" INTEGER, "toDate" INTEGER, "latitude" TEXT, "longitude" TEXT,"boundaryLatLng" TEXT);
CREATE TABLE "mainCategory" ( "_id" INTEGER PRIMARY KEY, "id" TEXT, "name" TEXT);
CREATE TABLE "draftComments" ( "_id" INTEGER PRIMARY KEY, "mbReferenceNumber" TEXT, "id" TEXT,"measurementId" TEXT, "createdBy" TEXT, "employeeName" TEXT, "designationName" TEXT, "createdAt" INTEGER, "comment" TEXT, "mbRecordBOQMeasurementId" TEXT);
CREATE TABLE "milestoneBOQs" ( "_id" INTEGER PRIMARY KEY, "milestoneNumber" TEXT, "winCode" TEXT, "boqItemNumber" TEXT, "milestoneName" TEXT, "milestoneBOQApprovedQuantity" REAL,"etlExecutedQty" REAL ,"executedQuantity" REAL);
CREATE TABLE "scheme" ( "_id" INTEGER PRIMARY KEY, "schemeName" TEXT, "code" TEXT);

CREATE TABLE "inception" ( "_id" INTEGER PRIMARY KEY, "referenceNumber" TEXT, "workName" TEXT, "mainCategory" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "description" TEXT, "employeeId" TEXT, "syncStatus" INTEGER DEFAULT 0, "engineerSignature" TEXT, "winCode" TEXT, "nextApproverEmployeeId" TEXT, "comments" TEXT,"isInceptionInDraft" INTEGER DEFAULT 0, "clientCode" INTEGER,"clientName" TEXT,"schemeCode" TEXT,"schemeName" TEXT);
CREATE TABLE "inceptionDraft" ( "_id" INTEGER PRIMARY KEY, "referenceNumber" TEXT, "workName" TEXT, "mainCategory" TEXT, "createdAt" INTEGER, "gpsLocation" TEXT, "description" TEXT, "employeeId" TEXT, "syncStatus" INTEGER DEFAULT 0, "engineerSignature" TEXT, "winCode" TEXT, "nextApproverEmployeeId" TEXT, "comments" TEXT,"isInceptionInDraft" INTEGER DEFAULT 0,"isFromInceptionPage" INTEGER DEFAULT 0,"isEdited" INTEGER DEFAULT 0, "clientCode" INTEGER,"clientName" TEXT,"schemeCode" TEXT,"schemeName" TEXT);
CREATE TABLE "inceptionLocations" ( "_id" INTEGER PRIMARY KEY, "referenceNumber" TEXT, "imageIdentificationReferenceNumber" TEXT, "accuracy" TEXT, "sequence" INTEGER, "createdAt" INTEGER, "gpsLocation" TEXT);
CREATE TABLE "inceptionImages" ( "_id" INTEGER PRIMARY KEY, "imageIdentificationReferenceNumber" TEXT, "imageFileName" TEXT, "imageFileNameInStorage" TEXT);
CREATE TABLE "uoms" ( "_id" INTEGER PRIMARY KEY,"id" INTEGER,"numberOfFields" INTEGER,"hasDiameter" INTEGER, "uomName" TEXT, "uomAliasName" TEXT, "divisionFactor" REAL);



CREATE TABLE "ipwaList" ( "_id" INTEGER PRIMARY KEY, "workName" TEXT, "mainCategory" TEXT, "createdAt" TEXT, "description" TEXT,
 "referenceNumber" TEXT,"employeeId" TEXT,"winCode" TEXT,"inPrincipleWorkApprovalName" TEXT,"inPrincipleWorkApprovalNumber" TEXT,"inPrincipleWorkApprovalDate" INTEGER
 ,"isInPrincipleWorkApproved" INTEGER DEFAULT 0,"inPrincipleWorkApprovalComment" TEXT,"nextApproverEmployeeId" TEXT,"currentStatus" TEXT,"currentApproverDesignation" TEXT,"currentApproverEmployeeName" TEXT);

CREATE TABLE "workStage" ( "_id" INTEGER PRIMARY KEY, "id" INTEGER, "mainCategory" TEXT, "stageorder" INTEGER, "stageName" TEXT);
CREATE TABLE "client" ( "_id" INTEGER PRIMARY KEY, "clientCode" INTEGER, "clientName" TEXT , "abbreviation" TEXT);

CREATE TABLE "requisition" ( "_id" INTEGER PRIMARY KEY, "ulbCode" TEXT, "requisitionDate" INTEGER, "memoNumber" TEXT, "clientName" TEXT, "ulbName" TEXT, "winCode" TEXT, "workName" TEXT,"isInceptionCreated"  INTEGER DEFAULT 0,"mainCategory" TEXT,"scheme" TEXT,"schemeCode" TEXT,"fileNumber" TEXT,"requisitionDescription" TEXT,"typeOfWorks" TEXT,"department" TEXT,"recommendedBy" TEXT,"natureOfWork" TEXT,"ward" TEXT,"areas" TEXT);
CREATE TABLE "requisitionFunctinaries" ( "_id" INTEGER PRIMARY KEY, "winCode" TEXT, "employee_id" TEXT );
CREATE TABLE "modeOfAllotment"("_id" INTEGER PRIMARY KEY, "name" TEXT, "id" INTEGER, "type" INTEGER);
