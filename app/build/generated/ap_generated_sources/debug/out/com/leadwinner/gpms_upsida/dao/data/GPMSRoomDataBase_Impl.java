package com.leadwinner.gpms_upsida.dao.data;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomOpenHelper.Delegate;
import androidx.room.util.TableInfo;
import androidx.room.util.TableInfo.Column;
import androidx.room.util.TableInfo.ForeignKey;
import androidx.room.util.TableInfo.Index;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Callback;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration;
import com.leadwinner.gpms_upsida.dao.AdhocDeviationDAONewRoom;
import com.leadwinner.gpms_upsida.dao.AdhocDeviationDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.BOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.BOQMeasurementDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AddedToWatchlistRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AddedToWatchlistRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocBOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocBOQMeasurementDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookImagesDAONewRooom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookImagesDAONewRooom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookRecordingDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookRecordingDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AreaDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AreaDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.BOQRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.BOQRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ClientRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ClientRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ContractorRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ContractorRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DelayReasonsRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DelayReasonsRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DraftCommentsDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DraftCommentsDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FieldReportRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FieldReportRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FunctionariesDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FunctionariesDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionDraftDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionDraftDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionImagesRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionImagesRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionLocationRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionLocationRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.IpwaListRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.IpwaListRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookHierarchyRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookHierarchyRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookImagesDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookImagesDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAONew;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAONew_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MainCategoryDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MainCategoryDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MileStoneDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MileStoneDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneBOQDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneBOQDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneChecklistDaoRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneChecklistDaoRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionChecklistDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionImagesDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionImagesDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneReadStatusDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneReadStatusDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ModeOfAllotementRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ModeOfAllotementRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocBOQMeasurementRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocBOQMeasurementRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocDeviationDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocDeviationDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMeasurementRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMeasurementRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialMBookImagesRoomDAONew;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialMBookImagesRoomDAONew_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCChecklistDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionChecklistDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDocumentDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDocumentDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionImageDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionImageDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionFunctinariesDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionFunctinariesDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDeliveryRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDeliveryRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SchemesRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SchemesRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ULBDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ULBDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.UnapprovedBOQRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.UnapprovedBOQRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.UomRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.UomRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkFunctonariesRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkFunctonariesRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkRoomDAO_Impl;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkStageRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkStageRoomDao_Impl;
import com.leadwinner.gpms_upsida.dao.MeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.MeasurementDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.PartialBOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialBOQMeasurementDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.PartialDeviationDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialDeviationDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONewRoom_Impl;
import com.leadwinner.gpms_upsida.dao.PartialMeasurementDAORoom;
import com.leadwinner.gpms_upsida.dao.PartialMeasurementDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAORoom;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementDAORoom;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementDAORoom_Impl;
import com.leadwinner.gpms_upsida.dao.entity.WardDAO;
import com.leadwinner.gpms_upsida.dao.entity.WardDAO_Impl;
import java.lang.IllegalStateException;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

@SuppressWarnings("unchecked")
public final class GPMSRoomDataBase_Impl extends GPMSRoomDataBase {
  private volatile WardDAO _wardDAO;

  private volatile MainCategoryDAO _mainCategoryDAO;

  private volatile InceptionDraftDAORoom _inceptionDraftDAORoom;

  private volatile FieldReportRoomDAO _fieldReportRoomDAO;

  private volatile DelayReasonsRoomDAO _delayReasonsRoomDAO;

  private volatile QCChecklistDAORoom _qCChecklistDAORoom;

  private volatile QCInspectionDAORoom _qCInspectionDAORoom;

  private volatile QCInspectionImageDAORoom _qCInspectionImageDAORoom;

  private volatile QCInspectionDocumentDAORoom _qCInspectionDocumentDAORoom;

  private volatile QCInspectionChecklistDAORoom _qCInspectionChecklistDAORoom;

  private volatile MilestoneInspectionDAORoom _milestoneInspectionDAORoom;

  private volatile MilestoneInspectionImagesDAORoom _milestoneInspectionImagesDAORoom;

  private volatile MilestoneInspectionChecklistDAORoom _milestoneInspectionChecklistDAORoom;

  private volatile AdhocMBookRecordingDAONewRoom _adhocMBookRecordingDAONewRoom;

  private volatile AdhocBOQMeasurementDAONewRoom _adhocBOQMeasurementDAONewRoom;

  private volatile MBookImagesDAONewRoom _mBookImagesDAONewRoom;

  private volatile MilestoneReadStatusDAORoom _milestoneReadStatusDAORoom;

  private volatile SMSDAORoom _sMSDAORoom;

  private volatile AreaDAORoom _areaDAORoom;

  private volatile PartialAdhocMBookImagesDAONewRoom _partialAdhocMBookImagesDAONewRoom;

  private volatile PartialAdhocDeviationDAONewRoom _partialAdhocDeviationDAONewRoom;

  private volatile AdhocMBookImagesDAONewRooom _adhocMBookImagesDAONewRooom;

  private volatile WorkFunctonariesRoomDAO _workFunctonariesRoomDAO;

  private volatile WorkRoomDAO _workRoomDAO;

  private volatile ModeOfAllotementRoomDAO _modeOfAllotementRoomDAO;

  private volatile SchemesRoomDao _schemesRoomDao;

  private volatile MilestoneChecklistDaoRoom _milestoneChecklistDaoRoom;

  private volatile ClientRoomDao _clientRoomDao;

  private volatile IpwaListRoomDao _ipwaListRoomDao;

  private volatile MileStoneDAORoom _mileStoneDAORoom;

  private volatile MilestoneBOQDAORoom _milestoneBOQDAORoom;

  private volatile WorkStageRoomDao _workStageRoomDao;

  private volatile ContractorRoomDAO _contractorRoomDAO;

  private volatile UnapprovedBOQRoomDAO _unapprovedBOQRoomDAO;

  private volatile UomRoomDao _uomRoomDao;

  private volatile MBookHierarchyRoomDAO _mBookHierarchyRoomDAO;

  private volatile MBookRecordingRoomDAO _mBookRecordingRoomDAO;

  private volatile PartialAdhocMBookImagesRoomDAO _partialAdhocMBookImagesRoomDAO;

  private volatile PartialAdhocBOQMeasurementRoomDAO _partialAdhocBOQMeasurementRoomDAO;

  private volatile PartialAdhocMeasurementRoomDAO _partialAdhocMeasurementRoomDAO;

  private volatile InceptionLocationRoomDAO _inceptionLocationRoomDAO;

  private volatile AddedToWatchlistRoomDao _addedToWatchlistRoomDao;

  private volatile InceptionImagesRoomDAO _inceptionImagesRoomDAO;

  private volatile ULBDAORoom _uLBDAORoom;

  private volatile RequisitionFunctinariesDAORoom _requisitionFunctinariesDAORoom;

  private volatile RequisitionDAORoom _requisitionDAORoom;

  private volatile DraftCommentsDAORoom _draftCommentsDAORoom;

  private volatile FunctionariesDAORoom _functionariesDAORoom;

  private volatile MeasurementDAONewRoom _measurementDAONewRoom;

  private volatile BOQMeasurementDAONewRoom _bOQMeasurementDAONewRoom;

  private volatile AdhocMeasurementDAORoom _adhocMeasurementDAORoom;

  private volatile AdhocDeviationDAONewRoom _adhocDeviationDAONewRoom;

  private volatile PartialDeviationDAONewRoom _partialDeviationDAONewRoom;

  private volatile PartialMeasurementDAORoom _partialMeasurementDAORoom;

  private volatile PartialBOQMeasurementDAONewRoom _partialBOQMeasurementDAONewRoom;

  private volatile PartialMBookRecordingDAONewRoom _partialMBookRecordingDAONewRoom;

  private volatile UnreadCountDAORoom _unreadCountDAORoom;

  private volatile MBookRecordingRoomDAONew _mBookRecordingRoomDAONew;

  private volatile BOQRoomDao _bOQRoomDao;

  private volatile PartialMBookImagesRoomDAONew _partialMBookImagesRoomDAONew;

  private volatile SMSDeliveryRoomDAO _sMSDeliveryRoomDAO;

  @Override
  protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("CREATE TABLE IF NOT EXISTS `wardroomdata` (`WardId` TEXT NOT NULL, `Name` TEXT, `UlbId` TEXT, `totalWorks` INTEGER NOT NULL, `localitiesCount` INTEGER NOT NULL, `notStarted` INTEGER NOT NULL, `inprogress` INTEGER NOT NULL, `intialized` INTEGER NOT NULL, `onhold` INTEGER NOT NULL, `executedAmount` REAL NOT NULL, `remainingAmount` REAL NOT NULL, `approvedAmount` REAL NOT NULL, `percentage` REAL NOT NULL, PRIMARY KEY(`WardId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `QCChecklistEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `question` TEXT, `mainCategory` TEXT, `range` TEXT, `remarks` TEXT, `status` INTEGER NOT NULL, `typeOfWorks` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `MainCategoryEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `WorkInceptionEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `createdAt` INTEGER NOT NULL, `workModifiedAt` INTEGER NOT NULL, `gpsLocation` TEXT, `isInceptionApproved` INTEGER NOT NULL, `isInceptionInDraft` INTEGER NOT NULL, `subject` TEXT, `workName` TEXT, `mainCategoryId` TEXT, `mainCategory` TEXT, `mainCategoryName` TEXT, `designation` TEXT, `firstName` TEXT, `lastName` TEXT, `ulbName` TEXT, `description` TEXT, `engineerSignature` TEXT, `ulbId` TEXT, `employeeName` TEXT, `winCode` TEXT, `schemeCode` TEXT, `nextApproverDesignation` TEXT, `currentApproverDesignation` TEXT, `currentStatus` TEXT, `currentApproverEmployeeName` TEXT, `currentApproverEmployeeId` TEXT, `nextApproverEmployee` TEXT, `referenceNumber` TEXT, `employeeId` TEXT, `name` TEXT, `clientCode` INTEGER, `clientName` TEXT, `nextApproverEmployeeId` TEXT, `comments` TEXT, `isEdited` INTEGER NOT NULL, `isFromInceptionPage` INTEGER NOT NULL, `scheme` TEXT, `fileNumber` TEXT, `isFromInception` INTEGER NOT NULL, `syncStatus` INTEGER NOT NULL, `submitStatus` INTEGER NOT NULL)");
        _db.execSQL("CREATE UNIQUE INDEX `index_WorkInceptionEntity_winCode_referenceNumber` ON `WorkInceptionEntity` (`winCode`, `referenceNumber`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `InceptionLocationEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `inceptionParentId` INTEGER, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `sequence` INTEGER NOT NULL, `accuracy` REAL NOT NULL, `imageIdentificationReferenceNumber` TEXT, `imageFileNames` TEXT, `gpsAddress` TEXT, `winCode` TEXT, `referenceNumber` TEXT, `imageName` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `Images` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `imageId` INTEGER, `imageRefrenceNumber` TEXT, `imageFileName` TEXT, `imageFileNameInStorage` TEXT, `referenceNumber` TEXT, `winCode` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `DPRFormEntity` (`winCodeNumber` INTEGER PRIMARY KEY AUTOINCREMENT, `createdAt` INTEGER NOT NULL, `modifiedAt` INTEGER NOT NULL, `workOrderId` TEXT, `winCode` TEXT, `gpsAddress` TEXT, `gpsLocation` TEXT, `contractorSignature` TEXT, `engineerEmployeeName` TEXT, `signature` TEXT, `contractorCode` TEXT, `dprImages` TEXT, `employeeId` TEXT, `isFromEngineer` INTEGER NOT NULL, `dprReferenceNumber` TEXT, `dprImagesAsString` TEXT, `engineerSignature` TEXT, `physicalStatus` TEXT, `delayReasons` TEXT, `delayReasonsName` TEXT, `delayReasonsId` TEXT, `dprStatus` TEXT, `status` TEXT, `comments` TEXT, `nextApproverEmployeeId` TEXT, `nextApproverEmployeeName` TEXT, `nextApproverDesignation` TEXT, `createdByEmployeeName` TEXT, `createdByEmployeeDesignation` TEXT, `contractorName` TEXT, `contractorSignatureResult` TEXT, `sender` TEXT, `workName` TEXT, `estimatedAmount` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `qcInspection` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `testType` TEXT, `status` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `inspectedAt` INTEGER NOT NULL, `createdBy` TEXT, `gpsLocation` TEXT, `employeeId` TEXT, `referenceNumber` TEXT, `winCode` TEXT, `workOrderId` TEXT, `chainageNumber` TEXT, `frequencyTest` TEXT, `remarks` TEXT, `fileExtension` TEXT, `inspectorSignature` TEXT, `contractorSignature` TEXT, `currentApproverEmployeeId` TEXT, `nextApproverEmployeeId` TEXT, `currentStatus` TEXT, `comments` TEXT, `syncStatus` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `ImageEntity` (`id` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `gpsAddress` TEXT, `image` TEXT, `employeeId` TEXT, `contractorId` TEXT, `locationId` INTEGER NOT NULL, `dprId` INTEGER, PRIMARY KEY(`id`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `qcInspectionDocument` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `inspectionId` TEXT, `name` TEXT, `fileExtension` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `qcInspectionChecklist` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `inspectionId` TEXT, `question` TEXT, `status` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `qcInspectionImage` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `inspectionId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `image` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `milestoneChecklist` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `milestoneId` INTEGER NOT NULL, `checkListId` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `clients` (`clientCode` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `clientName` TEXT, `abbreviation` TEXT, `udAsnId` TEXT, `udAsnNumber` TEXT, `description` TEXT, `udAsnDate` INTEGER NOT NULL, `yearOfSanction` TEXT, `udAsnAmount` REAL NOT NULL, `udAsnDescription` TEXT, `totalNoOfWorks` INTEGER NOT NULL, `udAsnFile` TEXT, `allocatedAmount` REAL NOT NULL, `fundCode` TEXT, `fund` TEXT, `budgetCode` TEXT, `budget` TEXT, `id` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `milestone` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `milestoneId` TEXT, `workOrderId` TEXT, `winCode` TEXT, `milestoneNumber` TEXT, `milestoneName` TEXT, `description` TEXT, `weightagePercentage` REAL NOT NULL, `progressPercentage` REAL NOT NULL, `startDate` INTEGER NOT NULL, `endDate` INTEGER NOT NULL, `milestoneType` INTEGER NOT NULL, `isInspectionCompleted` INTEGER NOT NULL, `mileStoneReadStatus` INTEGER NOT NULL, `readStatusSent` INTEGER NOT NULL, `milestoneStatus` TEXT, `stageId` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `milestoneBOQs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `milestoneNumber` TEXT, `milestoneName` TEXT, `winCode` TEXT, `boqItemNumber` TEXT, `milestoneBOQApprovedQuantity` REAL NOT NULL, `etlExecutedQty` REAL NOT NULL, `executedQuantity` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `DPRImageEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `gpsAddress` TEXT, `image` TEXT, `employeeId` TEXT, `contractorId` TEXT, `locationId` INTEGER NOT NULL, `dprId` INTEGER)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `DelayReasonListEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `delayReasonsId` TEXT, `delayReasonsName` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `ulbEmpDesignation` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ulbId` TEXT, `specialType` INTEGER NOT NULL, `employeeDesignationId` TEXT, `empUlbDesignationId` TEXT, `employeeId` TEXT, `designationId` INTEGER NOT NULL, `hasAERole` INTEGER NOT NULL, `designationName` TEXT, `designationAcronym` TEXT, `ulbCode` TEXT, `ulbName` TEXT, `ulbGradeId` INTEGER NOT NULL, `ulbMagnitude` TEXT, `ulbGradeName` TEXT, `districtName` TEXT, `noOfWorksInProgress` INTEGER NOT NULL, `totalWorks` INTEGER NOT NULL, `activeStatus` INTEGER NOT NULL, `fromDate` INTEGER NOT NULL, `toDate` INTEGER NOT NULL, `latitude` TEXT, `longitude` TEXT, `percentage` REAL NOT NULL, `numberOfWards` INTEGER NOT NULL, `numberOfWorks` INTEGER NOT NULL, `boundaryLatLng` TEXT, `name` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `requisitionFunctinaries` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `winCode` TEXT, `employeeId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `milestoneInspectionImages` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `milestoneId` TEXT, `imageFileName` TEXT, `imageType` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `milestoneInspectionChecklist` (`id` INTEGER NOT NULL, `milestoneId` TEXT, `checkListId` TEXT, `checkListName` TEXT, `checkListStatus` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `adhocMBookImages` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mbookRecordingId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `image` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `unreadCountAll` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `employeeDesignationId` TEXT, `unreadEstimatesCount` INTEGER NOT NULL, `unreadDetailedEstimatesCount` INTEGER NOT NULL, `unreadProcurementsCount` INTEGER NOT NULL, `unreadTsnCount` INTEGER NOT NULL, `unreadAsnCount` INTEGER NOT NULL, `unreadAuthorityCount` INTEGER NOT NULL, `toBeGeneratedLOACount` INTEGER NOT NULL, `unreadTESCount` INTEGER NOT NULL, `unreadFBCount` INTEGER NOT NULL, `unreadNominationCount` INTEGER NOT NULL, `inprinciplesCount` INTEGER NOT NULL, `asnOrGOsCount` INTEGER NOT NULL, `loaCount` INTEGER NOT NULL, `woCount` INTEGER NOT NULL, `unreadRequisitionCount` INTEGER NOT NULL, `inceptionCount` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `boq` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `boqId` TEXT, `serialNo` INTEGER NOT NULL, `workOrderId` TEXT, `boqItemNumber` TEXT, `aliasName` TEXT, `itemDescription` TEXT, `isSOR` INTEGER NOT NULL, `uomId` INTEGER NOT NULL, `uomName` TEXT, `approvedQuantity` REAL NOT NULL, `approvedRate` REAL NOT NULL, `units` INTEGER NOT NULL, `isNewBOQ` INTEGER NOT NULL, `milestoneId` TEXT, `milestoneNumber` TEXT, `executedAmount` REAL NOT NULL, `executedQuantity` REAL NOT NULL, `tempExecutedQuantity` REAL NOT NULL, `employeeId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialAdhocMBookImages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mbookRecordingId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `image` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `adhocDeviation` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `deviationId` TEXT, `measurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `breadth` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `deviationQuantity` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `adhocMBookRecording` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workName` TEXT, `createdBy` TEXT, `createdAt` INTEGER NOT NULL, `recordingDate` INTEGER NOT NULL, `gpsLocation` TEXT, `employeeId` TEXT, `ulbId` TEXT, `syncStatus` INTEGER NOT NULL, `contractorSignature` TEXT, `contractorName` TEXT, `engineerSignature` TEXT, `referenceNumber` TEXT, `comments` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `adhocBOQMeasurement` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `boqMeasurementId` TEXT, `boqId` TEXT, `boqName` TEXT, `mbookRecordingId` TEXT, `units` INTEGER NOT NULL, `measuredQuantity` REAL NOT NULL, `deviationsAddition` REAL NOT NULL, `deductionQuantity` REAL NOT NULL, `uomId` INTEGER NOT NULL, `uomName` TEXT, `deviationsDeduction` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `mbookImages` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `gpsAddress` TEXT, `image` TEXT, `employeeId` TEXT, `mbookRecordingId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialDeviation` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id` TEXT, `deviationId` TEXT, `measurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `breadth` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `deviationQuantity` REAL NOT NULL, `colorCodeRefNumber` TEXT, `colorCoding` TEXT, `isNewRecord` INTEGER NOT NULL, `diameter` TEXT, `count` TEXT, `lexpression` TEXT, `wexpression` TEXT, `hexpression` TEXT, `cexpression` TEXT, `nexpression` TEXT, `coefficient` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialMeasurement` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `measurementId` TEXT, `id` TEXT, `boqMeasurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `breadth` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `measurementsQuantity` REAL NOT NULL, `colorCodeRefNumber` TEXT, `colorCoding` TEXT, `isNewRecord` INTEGER NOT NULL, `hasComments` INTEGER NOT NULL, `diameter` TEXT, `count` TEXT, `isCheckedForPercentage` INTEGER NOT NULL, `lexpression` TEXT, `wexpression` TEXT, `hexpression` TEXT, `cexpression` TEXT, `nexpression` TEXT, `coefficient` REAL NOT NULL, `isDeviation` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialBOQMeasurement` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `boqMeasurementId` TEXT, `id` TEXT, `mbookRecordingId` TEXT, `boqId` TEXT, `boqItemNumber` TEXT, `aliasName` TEXT, `uomId` INTEGER, `uomName` TEXT, `boqItemDescription` TEXT, `measuredQuantity` REAL, `deviationsAddition` REAL, `deviationsDeduction` REAL, `isMeasured` INTEGER, `serialNo` INTEGER, `isNewBOQ` INTEGER, `referenceNumber` TEXT, `milestoneNumber` TEXT, `checkedPercentage` REAL, `units` INTEGER, `approvedQuantity` INTEGER)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `draftComments` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `comment` TEXT, `mbReferenceNumber` TEXT, `measurementId` TEXT, `createdBy` TEXT, `employeeName` TEXT, `designationName` TEXT, `createdAt` INTEGER NOT NULL, `mbRecordBOQMeasurementId` TEXT, `replay` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `adhocMeasurement` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `measurementId` TEXT, `boqMeasurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `count` REAL NOT NULL, `breadth` REAL NOT NULL, `diameter` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `measurementsQuantity` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialAdhocBOQMeasurement` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `boqMeasurementId` TEXT, `mbookRecordingId` TEXT, `boqId` TEXT, `boqName` TEXT, `uomId` INTEGER NOT NULL, `measuredQuantity` REAL NOT NULL, `deviationsAddition` REAL NOT NULL, `deviationsDeduction` REAL NOT NULL, `uomName` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialAdhocMeasurement` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `measurementId` TEXT, `boqMeasurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `breadth` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `measurementsQuantity` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `inceptionLocations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `referenceNumber` TEXT, `imageIdentificationReferenceNumber` TEXT, `accuracy` TEXT, `sequence` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `inceptionImages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `imageIdentificationReferenceNumber` TEXT, `imageFileName` TEXT, `imageFileNameInStorage` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `WorkAreas` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `work_id` TEXT, `area_key` TEXT, `area_value` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialMBookRecording` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id` TEXT, `mbRecordingId` TEXT, `workOrderId` TEXT, `ulbId` TEXT, `workName` TEXT, `recordingDate` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `employeeId` TEXT, `gpsLocation` TEXT, `comments` TEXT, `previousComments` TEXT, `defectsDescription` TEXT, `actionToBeTaken` TEXT, `referenceNumber` TEXT, `engineerSignature` TEXT, `contractorSignature` TEXT, `winCode` TEXT, `mbReferenceNumber` TEXT, `mbookId` TEXT, `senderFirstName` TEXT, `senderLastName` TEXT, `senderDesignation` TEXT, `contractorName` TEXT, `isCheckMeasurement` INTEGER NOT NULL, `readStatus` INTEGER NOT NULL, `isFinalApprover` INTEGER NOT NULL, `boqStatus` INTEGER NOT NULL, `isFirstRequest` INTEGER NOT NULL, `syncStatus` INTEGER NOT NULL, `shared` INTEGER NOT NULL, `draftMbReferenceNumber` TEXT, `mainMbReferenceNumber` TEXT, `isDraft` INTEGER NOT NULL, `checkedPercentage` REAL NOT NULL, `hierarchyLevel` INTEGER NOT NULL, `mbookReferenceNumber` TEXT, `hierarchyOrder` INTEGER NOT NULL, `fileNumber` TEXT, `periodOfWork` TEXT, `dateOfMeasurement` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `sms` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workOrderId` TEXT, `winCode` TEXT, `message` TEXT, `createdAt` INTEGER NOT NULL, `messageReferenceNumber` TEXT, `deliveryStatus` INTEGER NOT NULL, `deliveredAt` INTEGER, `syncStatus` INTEGER NOT NULL, `employeeId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `qcChecklist` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `checkListId` TEXT, `name` TEXT, `typeOfWorkId` TEXT, `typeOfWorks` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialAdhocDeviation` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `deviationId` TEXT, `measurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `breadth` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `deviationQuantity` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `workFunctinaries` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workId` TEXT, `employee_id` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `modeOfAllotment` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `id` INTEGER NOT NULL, `type` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `work` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workId` TEXT, `ulbId` TEXT, `createdAt` INTEGER NOT NULL, `workOrderNumber` TEXT, `workIdentificationNumber` TEXT, `contractorCode` TEXT, `agreementDate` INTEGER NOT NULL, `agreementAmount` REAL NOT NULL, `securityDeposit` REAL NOT NULL, `tenderPercentage` REAL NOT NULL, `contractPeriod` INTEGER NOT NULL, `defectLiabilityPeriod` REAL NOT NULL, `engineerInChargeFirstName` TEXT, `engineerInChargeLastName` TEXT, `engineerInChargeDesignation` TEXT, `statusId` INTEGER NOT NULL, `statusName` TEXT, `wardCode` TEXT, `cancellationReason` TEXT, `cancellationRemarks` TEXT, `emd2` REAL NOT NULL, `contractPeriodInString` TEXT, `asdAmount` REAL NOT NULL, `emd1Amount` REAL NOT NULL, `lineEstimateNumber` TEXT, `department` TEXT, `subject` TEXT, `ward` TEXT, `locality` TEXT, `natureOfWork` TEXT, `workType` TEXT, `workTypeId` TEXT, `modeOfAllotment` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `addedToWatchlist` INTEGER NOT NULL, `mbookCreated` INTEGER NOT NULL, `adminSanctionNumber` TEXT, `adminSanctionDate` INTEGER NOT NULL, `adminSanctionBy` TEXT, `technicalSanctionNumber` TEXT, `technicalSanctionDate` INTEGER NOT NULL, `technicalSanctionBy` TEXT, `workProgressPercentage` REAL NOT NULL, `initialInspectionCompleted` INTEGER NOT NULL, `agreementNumber` TEXT, `estimatedContractValue` REAL NOT NULL, `inMBookHierarchy` INTEGER NOT NULL, `mainCategory` TEXT, `mainCategoryId` TEXT, `estimateAmount` REAL NOT NULL, `areFortNightsCreated` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, `isRetendered` INTEGER NOT NULL, `isFinalBillGenerated` INTEGER NOT NULL, `recommendedBy` TEXT, `parentWinCode` TEXT, `parentWorkName` TEXT, `skipAgreement` INTEGER NOT NULL, `isMigratedFromTransitional` INTEGER NOT NULL, `migrationStage` TEXT, `areas` TEXT, `functionariesData` TEXT, `adminSanctionAmount` REAL NOT NULL, `technicalSanctionAmount` REAL NOT NULL, `scheme` TEXT, `subScheme` TEXT, `startDate` INTEGER NOT NULL, `endDate` INTEGER NOT NULL, `contractorName` TEXT, `fileNumber` TEXT, `billType` TEXT, `udAsnDate` INTEGER NOT NULL, `udAsnFile` TEXT, `yearOfSanction` TEXT, `udAsnAmount` REAL NOT NULL, `udAsnNumber` TEXT, `udAsnDescription` TEXT, `performanceGuranteeAmount` REAL NOT NULL, `bankGuranteeAmount` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `mbookRecording` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mbRecordingId` TEXT, `workOrderId` TEXT, `workName` TEXT, `createdBy` TEXT, `ulbId` TEXT, `recordingDate` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `employeeId` TEXT, `gpsLocation` TEXT, `comments` TEXT, `previousComments` TEXT, `defectsDescription` TEXT, `actionToBeTaken` TEXT, `referenceNumber` TEXT, `engineerSignature` TEXT, `contractorSignature` TEXT, `winCode` TEXT, `mbReferenceNumber` TEXT, `mbookId` TEXT, `senderFirstName` TEXT, `senderLastName` TEXT, `senderDesignation` TEXT, `contractorName` TEXT, `syncStatus` INTEGER NOT NULL, `isCheckMeasurement` INTEGER NOT NULL, `readStatus` INTEGER NOT NULL, `isApproved` INTEGER NOT NULL, `isFinalApprover` INTEGER NOT NULL, `boqStatus` INTEGER NOT NULL, `readStatusSent` INTEGER NOT NULL, `nextApprover` TEXT, `isCheckMeasureInDraft` INTEGER NOT NULL, `draftMbReferenceNumber` TEXT, `isRecordedFromCloud` INTEGER NOT NULL, `checkedPercentage` REAL NOT NULL, `hierarchyLevel` INTEGER NOT NULL, `mbookReferenceNumber` TEXT, `hierarchyOrder` INTEGER NOT NULL, `fileNumber` TEXT, `periodOfWork` TEXT, `dateOfMeasurement` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `measurement` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `measurementId` TEXT, `boqMeasurementId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `numbers` REAL NOT NULL, `length` REAL NOT NULL, `breadth` REAL NOT NULL, `height` REAL NOT NULL, `description` TEXT, `measurementsOrder` INTEGER NOT NULL, `measurementsQuantity` REAL NOT NULL, `colorCodeRefNumber` TEXT, `colorCoding` TEXT, `isNewRecord` INTEGER NOT NULL, `diameter` TEXT, `count` TEXT, `isCheckedForPercentage` INTEGER NOT NULL, `lexpression` TEXT, `wexpression` TEXT, `hexpression` TEXT, `cexpression` TEXT, `nexpression` TEXT, `coefficient` REAL NOT NULL, `isDeviation` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `functionaries` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workId` TEXT, `employeeId` TEXT, `firstName` TEXT, `lastName` TEXT, `designation` TEXT, `phoneNumber` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `addedToWatchlistDesg` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workOrderId` TEXT, `employeeDesignationId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `mbookHierarcy` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workOrderId` TEXT, `employeeDesignationId` TEXT, `hierarchyLevel` INTEGER NOT NULL, `mbookReferenceNumber` TEXT, `hierarchyOrder` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `uoms` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id` INTEGER NOT NULL, `numberOfFields` INTEGER NOT NULL, `hasDiameter` INTEGER NOT NULL, `uomName` TEXT, `uomAliasName` TEXT, `divisionFactor` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `unapprovedBOQ` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `boqId` TEXT, `employeeId` TEXT, `serialNo` INTEGER NOT NULL, `createdBy` TEXT, `workOrderId` TEXT, `boqItemNumber` TEXT, `aliasName` TEXT, `itemDescription` TEXT, `uomId` INTEGER NOT NULL, `uomName` TEXT, `approvedQuantity` REAL NOT NULL, `approvedRate` REAL NOT NULL, `units` INTEGER NOT NULL, `nextApproverId` TEXT, `approvedAmount` REAL NOT NULL, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `referenceNumber` TEXT, `syncStatus` INTEGER NOT NULL, `milestoneId` TEXT, `milestoneNumber` TEXT, `comments` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `contractor` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `contractorCode` TEXT, `name` TEXT, `address` TEXT, `email` TEXT, `mobileNumber` TEXT, `panNumber` TEXT, `tinNumber` TEXT, `aadharNumber` TEXT, `registrationNumber` TEXT, `description` TEXT, `deleted` INTEGER NOT NULL, `code` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `workStage` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id` INTEGER NOT NULL, `mainCategory` TEXT, `stageorder` INTEGER NOT NULL, `stageName` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `ipwaList` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workName` TEXT, `mainCategory` TEXT, `createdAt` TEXT, `description` TEXT, `referenceNumber` TEXT, `employeeId` TEXT, `winCode` TEXT, `inPrincipleWorkApprovalName` TEXT, `inPrincipleWorkApprovalNumber` TEXT, `inPrincipleWorkApprovalDate` INTEGER NOT NULL, `isInPrincipleWorkApproved` INTEGER NOT NULL, `inPrincipleWorkApprovalComment` TEXT, `nextApproverEmployeeId` TEXT, `currentStatus` TEXT, `currentApproverDesignation` TEXT, `currentApproverEmployeeName` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `client` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `clientCode` INTEGER NOT NULL, `clientName` TEXT, `abbreviation` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `scheme` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `schemeName` TEXT, `code` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialMBookImages` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mbookRecordingId` TEXT, `createdAt` INTEGER NOT NULL, `gpsLocation` TEXT, `image` TEXT, `employeeId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `requisition` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ulbCode` TEXT, `requisitionDate` INTEGER NOT NULL, `memoNumber` TEXT, `clientName` TEXT, `ulbName` TEXT, `winCode` TEXT, `workName` TEXT, `isInceptionCreated` INTEGER NOT NULL, `mainCategory` TEXT, `scheme` TEXT, `schemeCode` TEXT, `fileNumber` TEXT, `requisitionDescription` TEXT, `typeOfWorks` TEXT, `department` TEXT, `recommendedBy` TEXT, `natureOfWork` TEXT, `ward` TEXT, `areas` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `partialAdhocMBookRecording` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ulbId` TEXT, `workName` TEXT, `recordingDate` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `employeeId` TEXT, `gpsLocation` TEXT, `comments` TEXT, `referenceNumber` TEXT, `engineerSignature` TEXT, `contractorName` TEXT, `contractorSignature` TEXT, `syncStatus` INTEGER NOT NULL, `createdBy` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `milestoneInspection` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `milestoneId` TEXT, `milestoneName` TEXT, `createdAt` INTEGER NOT NULL, `createdBy` TEXT, `employeeId` TEXT, `gpsLocation` TEXT, `inspectionTime` INTEGER NOT NULL, `workProgressPercentage` INTEGER NOT NULL, `itemsDescription` TEXT, `defectsDescription` TEXT, `actionToBeTaken` TEXT, `contractorSignature` TEXT, `engineerSignature` TEXT, `referenceNumber` TEXT, `syncStatus` INTEGER NOT NULL, `statusId` TEXT, `winCode` TEXT, `workName` TEXT, `contractorCode` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `boqMeasurement` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `boqMeasurementId` TEXT, `mbookRecordingId` TEXT, `boqId` TEXT, `boqItemNumber` TEXT, `aliasName` TEXT, `uomId` INTEGER, `uomName` TEXT, `boqItemDescription` TEXT, `measuredQuantity` REAL NOT NULL, `deviationsAddition` REAL NOT NULL, `deviationsDeduction` REAL NOT NULL, `serialNo` INTEGER, `isNewBOQ` INTEGER, `referenceNumber` TEXT, `milestoneNumber` TEXT, `tempExecutedQuantity` REAL NOT NULL, `checkedPercentage` REAL NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `mileStonesReadStatus` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mainMileStoneId` TEXT, `readStatus` INTEGER, `workOrderId` TEXT, `mileStoneId` TEXT, `employeeId` TEXT, `readStatusSent` INTEGER)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `smsDelivery` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `firstName` TEXT, `lastName` TEXT, `designation` TEXT, `deliveredAt` INTEGER NOT NULL, `deliveryStatus` INTEGER NOT NULL, `messageReferenceNumber` TEXT, `syncStatus` INTEGER NOT NULL, `employeeId` TEXT)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"fea3cdb9428d92356d35a58921be1d1e\")");
      }

      @Override
      public void dropAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("DROP TABLE IF EXISTS `wardroomdata`");
        _db.execSQL("DROP TABLE IF EXISTS `QCChecklistEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `MainCategoryEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `WorkInceptionEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `InceptionLocationEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `Images`");
        _db.execSQL("DROP TABLE IF EXISTS `DPRFormEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `qcInspection`");
        _db.execSQL("DROP TABLE IF EXISTS `ImageEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `qcInspectionDocument`");
        _db.execSQL("DROP TABLE IF EXISTS `qcInspectionChecklist`");
        _db.execSQL("DROP TABLE IF EXISTS `qcInspectionImage`");
        _db.execSQL("DROP TABLE IF EXISTS `milestoneChecklist`");
        _db.execSQL("DROP TABLE IF EXISTS `clients`");
        _db.execSQL("DROP TABLE IF EXISTS `milestone`");
        _db.execSQL("DROP TABLE IF EXISTS `milestoneBOQs`");
        _db.execSQL("DROP TABLE IF EXISTS `DPRImageEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `DelayReasonListEntity`");
        _db.execSQL("DROP TABLE IF EXISTS `ulbEmpDesignation`");
        _db.execSQL("DROP TABLE IF EXISTS `requisitionFunctinaries`");
        _db.execSQL("DROP TABLE IF EXISTS `milestoneInspectionImages`");
        _db.execSQL("DROP TABLE IF EXISTS `milestoneInspectionChecklist`");
        _db.execSQL("DROP TABLE IF EXISTS `adhocMBookImages`");
        _db.execSQL("DROP TABLE IF EXISTS `unreadCountAll`");
        _db.execSQL("DROP TABLE IF EXISTS `boq`");
        _db.execSQL("DROP TABLE IF EXISTS `partialAdhocMBookImages`");
        _db.execSQL("DROP TABLE IF EXISTS `adhocDeviation`");
        _db.execSQL("DROP TABLE IF EXISTS `adhocMBookRecording`");
        _db.execSQL("DROP TABLE IF EXISTS `adhocBOQMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `mbookImages`");
        _db.execSQL("DROP TABLE IF EXISTS `partialDeviation`");
        _db.execSQL("DROP TABLE IF EXISTS `partialMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `partialBOQMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `draftComments`");
        _db.execSQL("DROP TABLE IF EXISTS `adhocMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `partialAdhocBOQMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `partialAdhocMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `inceptionLocations`");
        _db.execSQL("DROP TABLE IF EXISTS `inceptionImages`");
        _db.execSQL("DROP TABLE IF EXISTS `WorkAreas`");
        _db.execSQL("DROP TABLE IF EXISTS `partialMBookRecording`");
        _db.execSQL("DROP TABLE IF EXISTS `sms`");
        _db.execSQL("DROP TABLE IF EXISTS `qcChecklist`");
        _db.execSQL("DROP TABLE IF EXISTS `partialAdhocDeviation`");
        _db.execSQL("DROP TABLE IF EXISTS `workFunctinaries`");
        _db.execSQL("DROP TABLE IF EXISTS `modeOfAllotment`");
        _db.execSQL("DROP TABLE IF EXISTS `work`");
        _db.execSQL("DROP TABLE IF EXISTS `mbookRecording`");
        _db.execSQL("DROP TABLE IF EXISTS `measurement`");
        _db.execSQL("DROP TABLE IF EXISTS `functionaries`");
        _db.execSQL("DROP TABLE IF EXISTS `addedToWatchlistDesg`");
        _db.execSQL("DROP TABLE IF EXISTS `mbookHierarcy`");
        _db.execSQL("DROP TABLE IF EXISTS `uoms`");
        _db.execSQL("DROP TABLE IF EXISTS `unapprovedBOQ`");
        _db.execSQL("DROP TABLE IF EXISTS `contractor`");
        _db.execSQL("DROP TABLE IF EXISTS `workStage`");
        _db.execSQL("DROP TABLE IF EXISTS `ipwaList`");
        _db.execSQL("DROP TABLE IF EXISTS `client`");
        _db.execSQL("DROP TABLE IF EXISTS `scheme`");
        _db.execSQL("DROP TABLE IF EXISTS `partialMBookImages`");
        _db.execSQL("DROP TABLE IF EXISTS `requisition`");
        _db.execSQL("DROP TABLE IF EXISTS `partialAdhocMBookRecording`");
        _db.execSQL("DROP TABLE IF EXISTS `milestoneInspection`");
        _db.execSQL("DROP TABLE IF EXISTS `boqMeasurement`");
        _db.execSQL("DROP TABLE IF EXISTS `mileStonesReadStatus`");
        _db.execSQL("DROP TABLE IF EXISTS `smsDelivery`");
      }

      @Override
      protected void onCreate(SupportSQLiteDatabase _db) {
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onCreate(_db);
          }
        }
      }

      @Override
      public void onOpen(SupportSQLiteDatabase _db) {
        mDatabase = _db;
        internalInitInvalidationTracker(_db);
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onOpen(_db);
          }
        }
      }

      @Override
      protected void validateMigration(SupportSQLiteDatabase _db) {
        final HashMap<String, TableInfo.Column> _columnsWardroomdata = new HashMap<String, TableInfo.Column>(13);
        _columnsWardroomdata.put("WardId", new TableInfo.Column("WardId", "TEXT", true, 1));
        _columnsWardroomdata.put("Name", new TableInfo.Column("Name", "TEXT", false, 0));
        _columnsWardroomdata.put("UlbId", new TableInfo.Column("UlbId", "TEXT", false, 0));
        _columnsWardroomdata.put("totalWorks", new TableInfo.Column("totalWorks", "INTEGER", true, 0));
        _columnsWardroomdata.put("localitiesCount", new TableInfo.Column("localitiesCount", "INTEGER", true, 0));
        _columnsWardroomdata.put("notStarted", new TableInfo.Column("notStarted", "INTEGER", true, 0));
        _columnsWardroomdata.put("inprogress", new TableInfo.Column("inprogress", "INTEGER", true, 0));
        _columnsWardroomdata.put("intialized", new TableInfo.Column("intialized", "INTEGER", true, 0));
        _columnsWardroomdata.put("onhold", new TableInfo.Column("onhold", "INTEGER", true, 0));
        _columnsWardroomdata.put("executedAmount", new TableInfo.Column("executedAmount", "REAL", true, 0));
        _columnsWardroomdata.put("remainingAmount", new TableInfo.Column("remainingAmount", "REAL", true, 0));
        _columnsWardroomdata.put("approvedAmount", new TableInfo.Column("approvedAmount", "REAL", true, 0));
        _columnsWardroomdata.put("percentage", new TableInfo.Column("percentage", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWardroomdata = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWardroomdata = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWardroomdata = new TableInfo("wardroomdata", _columnsWardroomdata, _foreignKeysWardroomdata, _indicesWardroomdata);
        final TableInfo _existingWardroomdata = TableInfo.read(_db, "wardroomdata");
        if (! _infoWardroomdata.equals(_existingWardroomdata)) {
          throw new IllegalStateException("Migration didn't properly handle wardroomdata(com.leadwinner.gpms_upsida.dao.entity.WardEntity).\n"
                  + " Expected:\n" + _infoWardroomdata + "\n"
                  + " Found:\n" + _existingWardroomdata);
        }
        final HashMap<String, TableInfo.Column> _columnsQCChecklistEntity = new HashMap<String, TableInfo.Column>(7);
        _columnsQCChecklistEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsQCChecklistEntity.put("question", new TableInfo.Column("question", "TEXT", false, 0));
        _columnsQCChecklistEntity.put("mainCategory", new TableInfo.Column("mainCategory", "TEXT", false, 0));
        _columnsQCChecklistEntity.put("range", new TableInfo.Column("range", "TEXT", false, 0));
        _columnsQCChecklistEntity.put("remarks", new TableInfo.Column("remarks", "TEXT", false, 0));
        _columnsQCChecklistEntity.put("status", new TableInfo.Column("status", "INTEGER", true, 0));
        _columnsQCChecklistEntity.put("typeOfWorks", new TableInfo.Column("typeOfWorks", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQCChecklistEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQCChecklistEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQCChecklistEntity = new TableInfo("QCChecklistEntity", _columnsQCChecklistEntity, _foreignKeysQCChecklistEntity, _indicesQCChecklistEntity);
        final TableInfo _existingQCChecklistEntity = TableInfo.read(_db, "QCChecklistEntity");
        if (! _infoQCChecklistEntity.equals(_existingQCChecklistEntity)) {
          throw new IllegalStateException("Migration didn't properly handle QCChecklistEntity(com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity).\n"
                  + " Expected:\n" + _infoQCChecklistEntity + "\n"
                  + " Found:\n" + _existingQCChecklistEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsMainCategoryEntity = new HashMap<String, TableInfo.Column>(2);
        _columnsMainCategoryEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMainCategoryEntity.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMainCategoryEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMainCategoryEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMainCategoryEntity = new TableInfo("MainCategoryEntity", _columnsMainCategoryEntity, _foreignKeysMainCategoryEntity, _indicesMainCategoryEntity);
        final TableInfo _existingMainCategoryEntity = TableInfo.read(_db, "MainCategoryEntity");
        if (! _infoMainCategoryEntity.equals(_existingMainCategoryEntity)) {
          throw new IllegalStateException("Migration didn't properly handle MainCategoryEntity(com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity).\n"
                  + " Expected:\n" + _infoMainCategoryEntity + "\n"
                  + " Found:\n" + _existingMainCategoryEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkInceptionEntity = new HashMap<String, TableInfo.Column>(41);
        _columnsWorkInceptionEntity.put("id", new TableInfo.Column("id", "INTEGER", false, 1));
        _columnsWorkInceptionEntity.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("workModifiedAt", new TableInfo.Column("workModifiedAt", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("isInceptionApproved", new TableInfo.Column("isInceptionApproved", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("isInceptionInDraft", new TableInfo.Column("isInceptionInDraft", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("subject", new TableInfo.Column("subject", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("mainCategoryId", new TableInfo.Column("mainCategoryId", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("mainCategory", new TableInfo.Column("mainCategory", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("mainCategoryName", new TableInfo.Column("mainCategoryName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("designation", new TableInfo.Column("designation", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("firstName", new TableInfo.Column("firstName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("lastName", new TableInfo.Column("lastName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("ulbName", new TableInfo.Column("ulbName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("employeeName", new TableInfo.Column("employeeName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("schemeCode", new TableInfo.Column("schemeCode", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("nextApproverDesignation", new TableInfo.Column("nextApproverDesignation", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("currentApproverDesignation", new TableInfo.Column("currentApproverDesignation", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("currentStatus", new TableInfo.Column("currentStatus", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("currentApproverEmployeeName", new TableInfo.Column("currentApproverEmployeeName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("currentApproverEmployeeId", new TableInfo.Column("currentApproverEmployeeId", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("nextApproverEmployee", new TableInfo.Column("nextApproverEmployee", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("clientCode", new TableInfo.Column("clientCode", "INTEGER", false, 0));
        _columnsWorkInceptionEntity.put("clientName", new TableInfo.Column("clientName", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("nextApproverEmployeeId", new TableInfo.Column("nextApproverEmployeeId", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("isEdited", new TableInfo.Column("isEdited", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("isFromInceptionPage", new TableInfo.Column("isFromInceptionPage", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("scheme", new TableInfo.Column("scheme", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("fileNumber", new TableInfo.Column("fileNumber", "TEXT", false, 0));
        _columnsWorkInceptionEntity.put("isFromInception", new TableInfo.Column("isFromInception", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsWorkInceptionEntity.put("submitStatus", new TableInfo.Column("submitStatus", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkInceptionEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkInceptionEntity = new HashSet<TableInfo.Index>(1);
        _indicesWorkInceptionEntity.add(new TableInfo.Index("index_WorkInceptionEntity_winCode_referenceNumber", true, Arrays.asList("winCode","referenceNumber")));
        final TableInfo _infoWorkInceptionEntity = new TableInfo("WorkInceptionEntity", _columnsWorkInceptionEntity, _foreignKeysWorkInceptionEntity, _indicesWorkInceptionEntity);
        final TableInfo _existingWorkInceptionEntity = TableInfo.read(_db, "WorkInceptionEntity");
        if (! _infoWorkInceptionEntity.equals(_existingWorkInceptionEntity)) {
          throw new IllegalStateException("Migration didn't properly handle WorkInceptionEntity(com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity).\n"
                  + " Expected:\n" + _infoWorkInceptionEntity + "\n"
                  + " Found:\n" + _existingWorkInceptionEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsInceptionLocationEntity = new HashMap<String, TableInfo.Column>(12);
        _columnsInceptionLocationEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsInceptionLocationEntity.put("inceptionParentId", new TableInfo.Column("inceptionParentId", "INTEGER", false, 0));
        _columnsInceptionLocationEntity.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsInceptionLocationEntity.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsInceptionLocationEntity.put("sequence", new TableInfo.Column("sequence", "INTEGER", true, 0));
        _columnsInceptionLocationEntity.put("accuracy", new TableInfo.Column("accuracy", "REAL", true, 0));
        _columnsInceptionLocationEntity.put("imageIdentificationReferenceNumber", new TableInfo.Column("imageIdentificationReferenceNumber", "TEXT", false, 0));
        _columnsInceptionLocationEntity.put("imageFileNames", new TableInfo.Column("imageFileNames", "TEXT", false, 0));
        _columnsInceptionLocationEntity.put("gpsAddress", new TableInfo.Column("gpsAddress", "TEXT", false, 0));
        _columnsInceptionLocationEntity.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsInceptionLocationEntity.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsInceptionLocationEntity.put("imageName", new TableInfo.Column("imageName", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysInceptionLocationEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesInceptionLocationEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoInceptionLocationEntity = new TableInfo("InceptionLocationEntity", _columnsInceptionLocationEntity, _foreignKeysInceptionLocationEntity, _indicesInceptionLocationEntity);
        final TableInfo _existingInceptionLocationEntity = TableInfo.read(_db, "InceptionLocationEntity");
        if (! _infoInceptionLocationEntity.equals(_existingInceptionLocationEntity)) {
          throw new IllegalStateException("Migration didn't properly handle InceptionLocationEntity(com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity).\n"
                  + " Expected:\n" + _infoInceptionLocationEntity + "\n"
                  + " Found:\n" + _existingInceptionLocationEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsImages = new HashMap<String, TableInfo.Column>(7);
        _columnsImages.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsImages.put("imageId", new TableInfo.Column("imageId", "INTEGER", false, 0));
        _columnsImages.put("imageRefrenceNumber", new TableInfo.Column("imageRefrenceNumber", "TEXT", false, 0));
        _columnsImages.put("imageFileName", new TableInfo.Column("imageFileName", "TEXT", false, 0));
        _columnsImages.put("imageFileNameInStorage", new TableInfo.Column("imageFileNameInStorage", "TEXT", false, 0));
        _columnsImages.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsImages.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoImages = new TableInfo("Images", _columnsImages, _foreignKeysImages, _indicesImages);
        final TableInfo _existingImages = TableInfo.read(_db, "Images");
        if (! _infoImages.equals(_existingImages)) {
          throw new IllegalStateException("Migration didn't properly handle Images(com.leadwinner.gpms_upsida.dao.entity.Images).\n"
                  + " Expected:\n" + _infoImages + "\n"
                  + " Found:\n" + _existingImages);
        }
        final HashMap<String, TableInfo.Column> _columnsDPRFormEntity = new HashMap<String, TableInfo.Column>(34);
        _columnsDPRFormEntity.put("winCodeNumber", new TableInfo.Column("winCodeNumber", "INTEGER", false, 1));
        _columnsDPRFormEntity.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsDPRFormEntity.put("modifiedAt", new TableInfo.Column("modifiedAt", "INTEGER", true, 0));
        _columnsDPRFormEntity.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsDPRFormEntity.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsDPRFormEntity.put("gpsAddress", new TableInfo.Column("gpsAddress", "TEXT", false, 0));
        _columnsDPRFormEntity.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsDPRFormEntity.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsDPRFormEntity.put("engineerEmployeeName", new TableInfo.Column("engineerEmployeeName", "TEXT", false, 0));
        _columnsDPRFormEntity.put("signature", new TableInfo.Column("signature", "TEXT", false, 0));
        _columnsDPRFormEntity.put("contractorCode", new TableInfo.Column("contractorCode", "TEXT", false, 0));
        _columnsDPRFormEntity.put("dprImages", new TableInfo.Column("dprImages", "TEXT", false, 0));
        _columnsDPRFormEntity.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsDPRFormEntity.put("isFromEngineer", new TableInfo.Column("isFromEngineer", "INTEGER", true, 0));
        _columnsDPRFormEntity.put("dprReferenceNumber", new TableInfo.Column("dprReferenceNumber", "TEXT", false, 0));
        _columnsDPRFormEntity.put("dprImagesAsString", new TableInfo.Column("dprImagesAsString", "TEXT", false, 0));
        _columnsDPRFormEntity.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsDPRFormEntity.put("physicalStatus", new TableInfo.Column("physicalStatus", "TEXT", false, 0));
        _columnsDPRFormEntity.put("delayReasons", new TableInfo.Column("delayReasons", "TEXT", false, 0));
        _columnsDPRFormEntity.put("delayReasonsName", new TableInfo.Column("delayReasonsName", "TEXT", false, 0));
        _columnsDPRFormEntity.put("delayReasonsId", new TableInfo.Column("delayReasonsId", "TEXT", false, 0));
        _columnsDPRFormEntity.put("dprStatus", new TableInfo.Column("dprStatus", "TEXT", false, 0));
        _columnsDPRFormEntity.put("status", new TableInfo.Column("status", "TEXT", false, 0));
        _columnsDPRFormEntity.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        _columnsDPRFormEntity.put("nextApproverEmployeeId", new TableInfo.Column("nextApproverEmployeeId", "TEXT", false, 0));
        _columnsDPRFormEntity.put("nextApproverEmployeeName", new TableInfo.Column("nextApproverEmployeeName", "TEXT", false, 0));
        _columnsDPRFormEntity.put("nextApproverDesignation", new TableInfo.Column("nextApproverDesignation", "TEXT", false, 0));
        _columnsDPRFormEntity.put("createdByEmployeeName", new TableInfo.Column("createdByEmployeeName", "TEXT", false, 0));
        _columnsDPRFormEntity.put("createdByEmployeeDesignation", new TableInfo.Column("createdByEmployeeDesignation", "TEXT", false, 0));
        _columnsDPRFormEntity.put("contractorName", new TableInfo.Column("contractorName", "TEXT", false, 0));
        _columnsDPRFormEntity.put("contractorSignatureResult", new TableInfo.Column("contractorSignatureResult", "TEXT", false, 0));
        _columnsDPRFormEntity.put("sender", new TableInfo.Column("sender", "TEXT", false, 0));
        _columnsDPRFormEntity.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsDPRFormEntity.put("estimatedAmount", new TableInfo.Column("estimatedAmount", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDPRFormEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDPRFormEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDPRFormEntity = new TableInfo("DPRFormEntity", _columnsDPRFormEntity, _foreignKeysDPRFormEntity, _indicesDPRFormEntity);
        final TableInfo _existingDPRFormEntity = TableInfo.read(_db, "DPRFormEntity");
        if (! _infoDPRFormEntity.equals(_existingDPRFormEntity)) {
          throw new IllegalStateException("Migration didn't properly handle DPRFormEntity(com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity).\n"
                  + " Expected:\n" + _infoDPRFormEntity + "\n"
                  + " Found:\n" + _existingDPRFormEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsQcInspection = new HashMap<String, TableInfo.Column>(23);
        _columnsQcInspection.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsQcInspection.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        _columnsQcInspection.put("testType", new TableInfo.Column("testType", "TEXT", false, 0));
        _columnsQcInspection.put("status", new TableInfo.Column("status", "INTEGER", true, 0));
        _columnsQcInspection.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsQcInspection.put("inspectedAt", new TableInfo.Column("inspectedAt", "INTEGER", true, 0));
        _columnsQcInspection.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        _columnsQcInspection.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsQcInspection.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsQcInspection.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsQcInspection.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsQcInspection.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsQcInspection.put("chainageNumber", new TableInfo.Column("chainageNumber", "TEXT", false, 0));
        _columnsQcInspection.put("frequencyTest", new TableInfo.Column("frequencyTest", "TEXT", false, 0));
        _columnsQcInspection.put("remarks", new TableInfo.Column("remarks", "TEXT", false, 0));
        _columnsQcInspection.put("fileExtension", new TableInfo.Column("fileExtension", "TEXT", false, 0));
        _columnsQcInspection.put("inspectorSignature", new TableInfo.Column("inspectorSignature", "TEXT", false, 0));
        _columnsQcInspection.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsQcInspection.put("currentApproverEmployeeId", new TableInfo.Column("currentApproverEmployeeId", "TEXT", false, 0));
        _columnsQcInspection.put("nextApproverEmployeeId", new TableInfo.Column("nextApproverEmployeeId", "TEXT", false, 0));
        _columnsQcInspection.put("currentStatus", new TableInfo.Column("currentStatus", "TEXT", false, 0));
        _columnsQcInspection.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        _columnsQcInspection.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQcInspection = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQcInspection = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQcInspection = new TableInfo("qcInspection", _columnsQcInspection, _foreignKeysQcInspection, _indicesQcInspection);
        final TableInfo _existingQcInspection = TableInfo.read(_db, "qcInspection");
        if (! _infoQcInspection.equals(_existingQcInspection)) {
          throw new IllegalStateException("Migration didn't properly handle qcInspection(com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity).\n"
                  + " Expected:\n" + _infoQcInspection + "\n"
                  + " Found:\n" + _existingQcInspection);
        }
        final HashMap<String, TableInfo.Column> _columnsImageEntity = new HashMap<String, TableInfo.Column>(9);
        _columnsImageEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsImageEntity.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsImageEntity.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsImageEntity.put("gpsAddress", new TableInfo.Column("gpsAddress", "TEXT", false, 0));
        _columnsImageEntity.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        _columnsImageEntity.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsImageEntity.put("contractorId", new TableInfo.Column("contractorId", "TEXT", false, 0));
        _columnsImageEntity.put("locationId", new TableInfo.Column("locationId", "INTEGER", true, 0));
        _columnsImageEntity.put("dprId", new TableInfo.Column("dprId", "INTEGER", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysImageEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesImageEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoImageEntity = new TableInfo("ImageEntity", _columnsImageEntity, _foreignKeysImageEntity, _indicesImageEntity);
        final TableInfo _existingImageEntity = TableInfo.read(_db, "ImageEntity");
        if (! _infoImageEntity.equals(_existingImageEntity)) {
          throw new IllegalStateException("Migration didn't properly handle ImageEntity(com.leadwinner.gpms_upsida.dao.entity.ImageEntity).\n"
                  + " Expected:\n" + _infoImageEntity + "\n"
                  + " Found:\n" + _existingImageEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsQcInspectionDocument = new HashMap<String, TableInfo.Column>(4);
        _columnsQcInspectionDocument.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsQcInspectionDocument.put("inspectionId", new TableInfo.Column("inspectionId", "TEXT", false, 0));
        _columnsQcInspectionDocument.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        _columnsQcInspectionDocument.put("fileExtension", new TableInfo.Column("fileExtension", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQcInspectionDocument = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQcInspectionDocument = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQcInspectionDocument = new TableInfo("qcInspectionDocument", _columnsQcInspectionDocument, _foreignKeysQcInspectionDocument, _indicesQcInspectionDocument);
        final TableInfo _existingQcInspectionDocument = TableInfo.read(_db, "qcInspectionDocument");
        if (! _infoQcInspectionDocument.equals(_existingQcInspectionDocument)) {
          throw new IllegalStateException("Migration didn't properly handle qcInspectionDocument(com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity).\n"
                  + " Expected:\n" + _infoQcInspectionDocument + "\n"
                  + " Found:\n" + _existingQcInspectionDocument);
        }
        final HashMap<String, TableInfo.Column> _columnsQcInspectionChecklist = new HashMap<String, TableInfo.Column>(4);
        _columnsQcInspectionChecklist.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsQcInspectionChecklist.put("inspectionId", new TableInfo.Column("inspectionId", "TEXT", false, 0));
        _columnsQcInspectionChecklist.put("question", new TableInfo.Column("question", "TEXT", false, 0));
        _columnsQcInspectionChecklist.put("status", new TableInfo.Column("status", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQcInspectionChecklist = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQcInspectionChecklist = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQcInspectionChecklist = new TableInfo("qcInspectionChecklist", _columnsQcInspectionChecklist, _foreignKeysQcInspectionChecklist, _indicesQcInspectionChecklist);
        final TableInfo _existingQcInspectionChecklist = TableInfo.read(_db, "qcInspectionChecklist");
        if (! _infoQcInspectionChecklist.equals(_existingQcInspectionChecklist)) {
          throw new IllegalStateException("Migration didn't properly handle qcInspectionChecklist(com.leadwinner.gpms_upsida.dao.entity.QCInspectionChecklistEntity).\n"
                  + " Expected:\n" + _infoQcInspectionChecklist + "\n"
                  + " Found:\n" + _existingQcInspectionChecklist);
        }
        final HashMap<String, TableInfo.Column> _columnsQcInspectionImage = new HashMap<String, TableInfo.Column>(5);
        _columnsQcInspectionImage.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsQcInspectionImage.put("inspectionId", new TableInfo.Column("inspectionId", "TEXT", false, 0));
        _columnsQcInspectionImage.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsQcInspectionImage.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsQcInspectionImage.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQcInspectionImage = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQcInspectionImage = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQcInspectionImage = new TableInfo("qcInspectionImage", _columnsQcInspectionImage, _foreignKeysQcInspectionImage, _indicesQcInspectionImage);
        final TableInfo _existingQcInspectionImage = TableInfo.read(_db, "qcInspectionImage");
        if (! _infoQcInspectionImage.equals(_existingQcInspectionImage)) {
          throw new IllegalStateException("Migration didn't properly handle qcInspectionImage(com.leadwinner.gpms_upsida.dao.entity.QCInspectionImageEntity).\n"
                  + " Expected:\n" + _infoQcInspectionImage + "\n"
                  + " Found:\n" + _existingQcInspectionImage);
        }
        final HashMap<String, TableInfo.Column> _columnsMilestoneChecklist = new HashMap<String, TableInfo.Column>(3);
        _columnsMilestoneChecklist.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMilestoneChecklist.put("milestoneId", new TableInfo.Column("milestoneId", "INTEGER", true, 0));
        _columnsMilestoneChecklist.put("checkListId", new TableInfo.Column("checkListId", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilestoneChecklist = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMilestoneChecklist = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMilestoneChecklist = new TableInfo("milestoneChecklist", _columnsMilestoneChecklist, _foreignKeysMilestoneChecklist, _indicesMilestoneChecklist);
        final TableInfo _existingMilestoneChecklist = TableInfo.read(_db, "milestoneChecklist");
        if (! _infoMilestoneChecklist.equals(_existingMilestoneChecklist)) {
          throw new IllegalStateException("Migration didn't properly handle milestoneChecklist(com.leadwinner.gpms_upsida.dao.entity.MilestoneChecklistEntity).\n"
                  + " Expected:\n" + _infoMilestoneChecklist + "\n"
                  + " Found:\n" + _existingMilestoneChecklist);
        }
        final HashMap<String, TableInfo.Column> _columnsClients = new HashMap<String, TableInfo.Column>(18);
        _columnsClients.put("clientCode", new TableInfo.Column("clientCode", "INTEGER", true, 1));
        _columnsClients.put("clientName", new TableInfo.Column("clientName", "TEXT", false, 0));
        _columnsClients.put("abbreviation", new TableInfo.Column("abbreviation", "TEXT", false, 0));
        _columnsClients.put("udAsnId", new TableInfo.Column("udAsnId", "TEXT", false, 0));
        _columnsClients.put("udAsnNumber", new TableInfo.Column("udAsnNumber", "TEXT", false, 0));
        _columnsClients.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsClients.put("udAsnDate", new TableInfo.Column("udAsnDate", "INTEGER", true, 0));
        _columnsClients.put("yearOfSanction", new TableInfo.Column("yearOfSanction", "TEXT", false, 0));
        _columnsClients.put("udAsnAmount", new TableInfo.Column("udAsnAmount", "REAL", true, 0));
        _columnsClients.put("udAsnDescription", new TableInfo.Column("udAsnDescription", "TEXT", false, 0));
        _columnsClients.put("totalNoOfWorks", new TableInfo.Column("totalNoOfWorks", "INTEGER", true, 0));
        _columnsClients.put("udAsnFile", new TableInfo.Column("udAsnFile", "TEXT", false, 0));
        _columnsClients.put("allocatedAmount", new TableInfo.Column("allocatedAmount", "REAL", true, 0));
        _columnsClients.put("fundCode", new TableInfo.Column("fundCode", "TEXT", false, 0));
        _columnsClients.put("fund", new TableInfo.Column("fund", "TEXT", false, 0));
        _columnsClients.put("budgetCode", new TableInfo.Column("budgetCode", "TEXT", false, 0));
        _columnsClients.put("budget", new TableInfo.Column("budget", "TEXT", false, 0));
        _columnsClients.put("id", new TableInfo.Column("id", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysClients = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesClients = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoClients = new TableInfo("clients", _columnsClients, _foreignKeysClients, _indicesClients);
        final TableInfo _existingClients = TableInfo.read(_db, "clients");
        if (! _infoClients.equals(_existingClients)) {
          throw new IllegalStateException("Migration didn't properly handle clients(com.leadwinner.gpms_upsida.dao.entity.ClientEntity).\n"
                  + " Expected:\n" + _infoClients + "\n"
                  + " Found:\n" + _existingClients);
        }
        final HashMap<String, TableInfo.Column> _columnsMilestone = new HashMap<String, TableInfo.Column>(17);
        _columnsMilestone.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsMilestone.put("milestoneId", new TableInfo.Column("milestoneId", "TEXT", false, 0));
        _columnsMilestone.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsMilestone.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsMilestone.put("milestoneNumber", new TableInfo.Column("milestoneNumber", "TEXT", false, 0));
        _columnsMilestone.put("milestoneName", new TableInfo.Column("milestoneName", "TEXT", false, 0));
        _columnsMilestone.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsMilestone.put("weightagePercentage", new TableInfo.Column("weightagePercentage", "REAL", true, 0));
        _columnsMilestone.put("progressPercentage", new TableInfo.Column("progressPercentage", "REAL", true, 0));
        _columnsMilestone.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0));
        _columnsMilestone.put("endDate", new TableInfo.Column("endDate", "INTEGER", true, 0));
        _columnsMilestone.put("milestoneType", new TableInfo.Column("milestoneType", "INTEGER", true, 0));
        _columnsMilestone.put("isInspectionCompleted", new TableInfo.Column("isInspectionCompleted", "INTEGER", true, 0));
        _columnsMilestone.put("mileStoneReadStatus", new TableInfo.Column("mileStoneReadStatus", "INTEGER", true, 0));
        _columnsMilestone.put("readStatusSent", new TableInfo.Column("readStatusSent", "INTEGER", true, 0));
        _columnsMilestone.put("milestoneStatus", new TableInfo.Column("milestoneStatus", "TEXT", false, 0));
        _columnsMilestone.put("stageId", new TableInfo.Column("stageId", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilestone = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMilestone = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMilestone = new TableInfo("milestone", _columnsMilestone, _foreignKeysMilestone, _indicesMilestone);
        final TableInfo _existingMilestone = TableInfo.read(_db, "milestone");
        if (! _infoMilestone.equals(_existingMilestone)) {
          throw new IllegalStateException("Migration didn't properly handle milestone(com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity).\n"
                  + " Expected:\n" + _infoMilestone + "\n"
                  + " Found:\n" + _existingMilestone);
        }
        final HashMap<String, TableInfo.Column> _columnsMilestoneBOQs = new HashMap<String, TableInfo.Column>(8);
        _columnsMilestoneBOQs.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMilestoneBOQs.put("milestoneNumber", new TableInfo.Column("milestoneNumber", "TEXT", false, 0));
        _columnsMilestoneBOQs.put("milestoneName", new TableInfo.Column("milestoneName", "TEXT", false, 0));
        _columnsMilestoneBOQs.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsMilestoneBOQs.put("boqItemNumber", new TableInfo.Column("boqItemNumber", "TEXT", false, 0));
        _columnsMilestoneBOQs.put("milestoneBOQApprovedQuantity", new TableInfo.Column("milestoneBOQApprovedQuantity", "REAL", true, 0));
        _columnsMilestoneBOQs.put("etlExecutedQty", new TableInfo.Column("etlExecutedQty", "REAL", true, 0));
        _columnsMilestoneBOQs.put("executedQuantity", new TableInfo.Column("executedQuantity", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilestoneBOQs = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMilestoneBOQs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMilestoneBOQs = new TableInfo("milestoneBOQs", _columnsMilestoneBOQs, _foreignKeysMilestoneBOQs, _indicesMilestoneBOQs);
        final TableInfo _existingMilestoneBOQs = TableInfo.read(_db, "milestoneBOQs");
        if (! _infoMilestoneBOQs.equals(_existingMilestoneBOQs)) {
          throw new IllegalStateException("Migration didn't properly handle milestoneBOQs(com.leadwinner.gpms_upsida.dao.entity.MilestoneBoqQuantityEntity).\n"
                  + " Expected:\n" + _infoMilestoneBOQs + "\n"
                  + " Found:\n" + _existingMilestoneBOQs);
        }
        final HashMap<String, TableInfo.Column> _columnsDPRImageEntity = new HashMap<String, TableInfo.Column>(9);
        _columnsDPRImageEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsDPRImageEntity.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsDPRImageEntity.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsDPRImageEntity.put("gpsAddress", new TableInfo.Column("gpsAddress", "TEXT", false, 0));
        _columnsDPRImageEntity.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        _columnsDPRImageEntity.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsDPRImageEntity.put("contractorId", new TableInfo.Column("contractorId", "TEXT", false, 0));
        _columnsDPRImageEntity.put("locationId", new TableInfo.Column("locationId", "INTEGER", true, 0));
        _columnsDPRImageEntity.put("dprId", new TableInfo.Column("dprId", "INTEGER", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDPRImageEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDPRImageEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDPRImageEntity = new TableInfo("DPRImageEntity", _columnsDPRImageEntity, _foreignKeysDPRImageEntity, _indicesDPRImageEntity);
        final TableInfo _existingDPRImageEntity = TableInfo.read(_db, "DPRImageEntity");
        if (! _infoDPRImageEntity.equals(_existingDPRImageEntity)) {
          throw new IllegalStateException("Migration didn't properly handle DPRImageEntity(com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity).\n"
                  + " Expected:\n" + _infoDPRImageEntity + "\n"
                  + " Found:\n" + _existingDPRImageEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsDelayReasonListEntity = new HashMap<String, TableInfo.Column>(3);
        _columnsDelayReasonListEntity.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsDelayReasonListEntity.put("delayReasonsId", new TableInfo.Column("delayReasonsId", "TEXT", false, 0));
        _columnsDelayReasonListEntity.put("delayReasonsName", new TableInfo.Column("delayReasonsName", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDelayReasonListEntity = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDelayReasonListEntity = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDelayReasonListEntity = new TableInfo("DelayReasonListEntity", _columnsDelayReasonListEntity, _foreignKeysDelayReasonListEntity, _indicesDelayReasonListEntity);
        final TableInfo _existingDelayReasonListEntity = TableInfo.read(_db, "DelayReasonListEntity");
        if (! _infoDelayReasonListEntity.equals(_existingDelayReasonListEntity)) {
          throw new IllegalStateException("Migration didn't properly handle DelayReasonListEntity(com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity).\n"
                  + " Expected:\n" + _infoDelayReasonListEntity + "\n"
                  + " Found:\n" + _existingDelayReasonListEntity);
        }
        final HashMap<String, TableInfo.Column> _columnsUlbEmpDesignation = new HashMap<String, TableInfo.Column>(28);
        _columnsUlbEmpDesignation.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsUlbEmpDesignation.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("specialType", new TableInfo.Column("specialType", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("employeeDesignationId", new TableInfo.Column("employeeDesignationId", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("empUlbDesignationId", new TableInfo.Column("empUlbDesignationId", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("designationId", new TableInfo.Column("designationId", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("hasAERole", new TableInfo.Column("hasAERole", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("designationName", new TableInfo.Column("designationName", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("designationAcronym", new TableInfo.Column("designationAcronym", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("ulbCode", new TableInfo.Column("ulbCode", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("ulbName", new TableInfo.Column("ulbName", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("ulbGradeId", new TableInfo.Column("ulbGradeId", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("ulbMagnitude", new TableInfo.Column("ulbMagnitude", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("ulbGradeName", new TableInfo.Column("ulbGradeName", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("districtName", new TableInfo.Column("districtName", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("noOfWorksInProgress", new TableInfo.Column("noOfWorksInProgress", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("totalWorks", new TableInfo.Column("totalWorks", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("activeStatus", new TableInfo.Column("activeStatus", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("fromDate", new TableInfo.Column("fromDate", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("toDate", new TableInfo.Column("toDate", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("latitude", new TableInfo.Column("latitude", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("longitude", new TableInfo.Column("longitude", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("percentage", new TableInfo.Column("percentage", "REAL", true, 0));
        _columnsUlbEmpDesignation.put("numberOfWards", new TableInfo.Column("numberOfWards", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("numberOfWorks", new TableInfo.Column("numberOfWorks", "INTEGER", true, 0));
        _columnsUlbEmpDesignation.put("boundaryLatLng", new TableInfo.Column("boundaryLatLng", "TEXT", false, 0));
        _columnsUlbEmpDesignation.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUlbEmpDesignation = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUlbEmpDesignation = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUlbEmpDesignation = new TableInfo("ulbEmpDesignation", _columnsUlbEmpDesignation, _foreignKeysUlbEmpDesignation, _indicesUlbEmpDesignation);
        final TableInfo _existingUlbEmpDesignation = TableInfo.read(_db, "ulbEmpDesignation");
        if (! _infoUlbEmpDesignation.equals(_existingUlbEmpDesignation)) {
          throw new IllegalStateException("Migration didn't properly handle ulbEmpDesignation(com.leadwinner.gpms_upsida.dao.entity.ULBEntity).\n"
                  + " Expected:\n" + _infoUlbEmpDesignation + "\n"
                  + " Found:\n" + _existingUlbEmpDesignation);
        }
        final HashMap<String, TableInfo.Column> _columnsRequisitionFunctinaries = new HashMap<String, TableInfo.Column>(3);
        _columnsRequisitionFunctinaries.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsRequisitionFunctinaries.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsRequisitionFunctinaries.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRequisitionFunctinaries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRequisitionFunctinaries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRequisitionFunctinaries = new TableInfo("requisitionFunctinaries", _columnsRequisitionFunctinaries, _foreignKeysRequisitionFunctinaries, _indicesRequisitionFunctinaries);
        final TableInfo _existingRequisitionFunctinaries = TableInfo.read(_db, "requisitionFunctinaries");
        if (! _infoRequisitionFunctinaries.equals(_existingRequisitionFunctinaries)) {
          throw new IllegalStateException("Migration didn't properly handle requisitionFunctinaries(com.leadwinner.gpms_upsida.dao.entity.RequisitionFunctinariesEntity).\n"
                  + " Expected:\n" + _infoRequisitionFunctinaries + "\n"
                  + " Found:\n" + _existingRequisitionFunctinaries);
        }
        final HashMap<String, TableInfo.Column> _columnsMilestoneInspectionImages = new HashMap<String, TableInfo.Column>(4);
        _columnsMilestoneInspectionImages.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsMilestoneInspectionImages.put("milestoneId", new TableInfo.Column("milestoneId", "TEXT", false, 0));
        _columnsMilestoneInspectionImages.put("imageFileName", new TableInfo.Column("imageFileName", "TEXT", false, 0));
        _columnsMilestoneInspectionImages.put("imageType", new TableInfo.Column("imageType", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilestoneInspectionImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMilestoneInspectionImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMilestoneInspectionImages = new TableInfo("milestoneInspectionImages", _columnsMilestoneInspectionImages, _foreignKeysMilestoneInspectionImages, _indicesMilestoneInspectionImages);
        final TableInfo _existingMilestoneInspectionImages = TableInfo.read(_db, "milestoneInspectionImages");
        if (! _infoMilestoneInspectionImages.equals(_existingMilestoneInspectionImages)) {
          throw new IllegalStateException("Migration didn't properly handle milestoneInspectionImages(com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionImagesEntity).\n"
                  + " Expected:\n" + _infoMilestoneInspectionImages + "\n"
                  + " Found:\n" + _existingMilestoneInspectionImages);
        }
        final HashMap<String, TableInfo.Column> _columnsMilestoneInspectionChecklist = new HashMap<String, TableInfo.Column>(5);
        _columnsMilestoneInspectionChecklist.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMilestoneInspectionChecklist.put("milestoneId", new TableInfo.Column("milestoneId", "TEXT", false, 0));
        _columnsMilestoneInspectionChecklist.put("checkListId", new TableInfo.Column("checkListId", "TEXT", false, 0));
        _columnsMilestoneInspectionChecklist.put("checkListName", new TableInfo.Column("checkListName", "TEXT", false, 0));
        _columnsMilestoneInspectionChecklist.put("checkListStatus", new TableInfo.Column("checkListStatus", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilestoneInspectionChecklist = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMilestoneInspectionChecklist = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMilestoneInspectionChecklist = new TableInfo("milestoneInspectionChecklist", _columnsMilestoneInspectionChecklist, _foreignKeysMilestoneInspectionChecklist, _indicesMilestoneInspectionChecklist);
        final TableInfo _existingMilestoneInspectionChecklist = TableInfo.read(_db, "milestoneInspectionChecklist");
        if (! _infoMilestoneInspectionChecklist.equals(_existingMilestoneInspectionChecklist)) {
          throw new IllegalStateException("Migration didn't properly handle milestoneInspectionChecklist(com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionChecklistEntity).\n"
                  + " Expected:\n" + _infoMilestoneInspectionChecklist + "\n"
                  + " Found:\n" + _existingMilestoneInspectionChecklist);
        }
        final HashMap<String, TableInfo.Column> _columnsAdhocMBookImages = new HashMap<String, TableInfo.Column>(5);
        _columnsAdhocMBookImages.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsAdhocMBookImages.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsAdhocMBookImages.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsAdhocMBookImages.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsAdhocMBookImages.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAdhocMBookImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAdhocMBookImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAdhocMBookImages = new TableInfo("adhocMBookImages", _columnsAdhocMBookImages, _foreignKeysAdhocMBookImages, _indicesAdhocMBookImages);
        final TableInfo _existingAdhocMBookImages = TableInfo.read(_db, "adhocMBookImages");
        if (! _infoAdhocMBookImages.equals(_existingAdhocMBookImages)) {
          throw new IllegalStateException("Migration didn't properly handle adhocMBookImages(com.leadwinner.gpms_upsida.dao.entity.AdhocMBookImagesEntity).\n"
                  + " Expected:\n" + _infoAdhocMBookImages + "\n"
                  + " Found:\n" + _existingAdhocMBookImages);
        }
        final HashMap<String, TableInfo.Column> _columnsUnreadCountAll = new HashMap<String, TableInfo.Column>(18);
        _columnsUnreadCountAll.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsUnreadCountAll.put("employeeDesignationId", new TableInfo.Column("employeeDesignationId", "TEXT", false, 0));
        _columnsUnreadCountAll.put("unreadEstimatesCount", new TableInfo.Column("unreadEstimatesCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadDetailedEstimatesCount", new TableInfo.Column("unreadDetailedEstimatesCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadProcurementsCount", new TableInfo.Column("unreadProcurementsCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadTsnCount", new TableInfo.Column("unreadTsnCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadAsnCount", new TableInfo.Column("unreadAsnCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadAuthorityCount", new TableInfo.Column("unreadAuthorityCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("toBeGeneratedLOACount", new TableInfo.Column("toBeGeneratedLOACount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadTESCount", new TableInfo.Column("unreadTESCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadFBCount", new TableInfo.Column("unreadFBCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadNominationCount", new TableInfo.Column("unreadNominationCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("inprinciplesCount", new TableInfo.Column("inprinciplesCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("asnOrGOsCount", new TableInfo.Column("asnOrGOsCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("loaCount", new TableInfo.Column("loaCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("woCount", new TableInfo.Column("woCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("unreadRequisitionCount", new TableInfo.Column("unreadRequisitionCount", "INTEGER", true, 0));
        _columnsUnreadCountAll.put("inceptionCount", new TableInfo.Column("inceptionCount", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUnreadCountAll = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUnreadCountAll = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUnreadCountAll = new TableInfo("unreadCountAll", _columnsUnreadCountAll, _foreignKeysUnreadCountAll, _indicesUnreadCountAll);
        final TableInfo _existingUnreadCountAll = TableInfo.read(_db, "unreadCountAll");
        if (! _infoUnreadCountAll.equals(_existingUnreadCountAll)) {
          throw new IllegalStateException("Migration didn't properly handle unreadCountAll(com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity).\n"
                  + " Expected:\n" + _infoUnreadCountAll + "\n"
                  + " Found:\n" + _existingUnreadCountAll);
        }
        final HashMap<String, TableInfo.Column> _columnsBoq = new HashMap<String, TableInfo.Column>(20);
        _columnsBoq.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsBoq.put("boqId", new TableInfo.Column("boqId", "TEXT", false, 0));
        _columnsBoq.put("serialNo", new TableInfo.Column("serialNo", "INTEGER", true, 0));
        _columnsBoq.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsBoq.put("boqItemNumber", new TableInfo.Column("boqItemNumber", "TEXT", false, 0));
        _columnsBoq.put("aliasName", new TableInfo.Column("aliasName", "TEXT", false, 0));
        _columnsBoq.put("itemDescription", new TableInfo.Column("itemDescription", "TEXT", false, 0));
        _columnsBoq.put("isSOR", new TableInfo.Column("isSOR", "INTEGER", true, 0));
        _columnsBoq.put("uomId", new TableInfo.Column("uomId", "INTEGER", true, 0));
        _columnsBoq.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        _columnsBoq.put("approvedQuantity", new TableInfo.Column("approvedQuantity", "REAL", true, 0));
        _columnsBoq.put("approvedRate", new TableInfo.Column("approvedRate", "REAL", true, 0));
        _columnsBoq.put("units", new TableInfo.Column("units", "INTEGER", true, 0));
        _columnsBoq.put("isNewBOQ", new TableInfo.Column("isNewBOQ", "INTEGER", true, 0));
        _columnsBoq.put("milestoneId", new TableInfo.Column("milestoneId", "TEXT", false, 0));
        _columnsBoq.put("milestoneNumber", new TableInfo.Column("milestoneNumber", "TEXT", false, 0));
        _columnsBoq.put("executedAmount", new TableInfo.Column("executedAmount", "REAL", true, 0));
        _columnsBoq.put("executedQuantity", new TableInfo.Column("executedQuantity", "REAL", true, 0));
        _columnsBoq.put("tempExecutedQuantity", new TableInfo.Column("tempExecutedQuantity", "REAL", true, 0));
        _columnsBoq.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBoq = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBoq = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBoq = new TableInfo("boq", _columnsBoq, _foreignKeysBoq, _indicesBoq);
        final TableInfo _existingBoq = TableInfo.read(_db, "boq");
        if (! _infoBoq.equals(_existingBoq)) {
          throw new IllegalStateException("Migration didn't properly handle boq(com.leadwinner.gpms_upsida.dao.entity.BOQRoomEntity).\n"
                  + " Expected:\n" + _infoBoq + "\n"
                  + " Found:\n" + _existingBoq);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialAdhocMBookImages = new HashMap<String, TableInfo.Column>(5);
        _columnsPartialAdhocMBookImages.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsPartialAdhocMBookImages.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsPartialAdhocMBookImages.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialAdhocMBookImages.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialAdhocMBookImages.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialAdhocMBookImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialAdhocMBookImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialAdhocMBookImages = new TableInfo("partialAdhocMBookImages", _columnsPartialAdhocMBookImages, _foreignKeysPartialAdhocMBookImages, _indicesPartialAdhocMBookImages);
        final TableInfo _existingPartialAdhocMBookImages = TableInfo.read(_db, "partialAdhocMBookImages");
        if (! _infoPartialAdhocMBookImages.equals(_existingPartialAdhocMBookImages)) {
          throw new IllegalStateException("Migration didn't properly handle partialAdhocMBookImages(com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity).\n"
                  + " Expected:\n" + _infoPartialAdhocMBookImages + "\n"
                  + " Found:\n" + _existingPartialAdhocMBookImages);
        }
        final HashMap<String, TableInfo.Column> _columnsAdhocDeviation = new HashMap<String, TableInfo.Column>(12);
        _columnsAdhocDeviation.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsAdhocDeviation.put("deviationId", new TableInfo.Column("deviationId", "TEXT", false, 0));
        _columnsAdhocDeviation.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsAdhocDeviation.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsAdhocDeviation.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsAdhocDeviation.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsAdhocDeviation.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsAdhocDeviation.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsAdhocDeviation.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsAdhocDeviation.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsAdhocDeviation.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsAdhocDeviation.put("deviationQuantity", new TableInfo.Column("deviationQuantity", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAdhocDeviation = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAdhocDeviation = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAdhocDeviation = new TableInfo("adhocDeviation", _columnsAdhocDeviation, _foreignKeysAdhocDeviation, _indicesAdhocDeviation);
        final TableInfo _existingAdhocDeviation = TableInfo.read(_db, "adhocDeviation");
        if (! _infoAdhocDeviation.equals(_existingAdhocDeviation)) {
          throw new IllegalStateException("Migration didn't properly handle adhocDeviation(com.leadwinner.gpms_upsida.dao.entity.AdhocDeviationEntity).\n"
                  + " Expected:\n" + _infoAdhocDeviation + "\n"
                  + " Found:\n" + _existingAdhocDeviation);
        }
        final HashMap<String, TableInfo.Column> _columnsAdhocMBookRecording = new HashMap<String, TableInfo.Column>(14);
        _columnsAdhocMBookRecording.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsAdhocMBookRecording.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsAdhocMBookRecording.put("recordingDate", new TableInfo.Column("recordingDate", "INTEGER", true, 0));
        _columnsAdhocMBookRecording.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsAdhocMBookRecording.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("contractorName", new TableInfo.Column("contractorName", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsAdhocMBookRecording.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAdhocMBookRecording = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAdhocMBookRecording = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAdhocMBookRecording = new TableInfo("adhocMBookRecording", _columnsAdhocMBookRecording, _foreignKeysAdhocMBookRecording, _indicesAdhocMBookRecording);
        final TableInfo _existingAdhocMBookRecording = TableInfo.read(_db, "adhocMBookRecording");
        if (! _infoAdhocMBookRecording.equals(_existingAdhocMBookRecording)) {
          throw new IllegalStateException("Migration didn't properly handle adhocMBookRecording(com.leadwinner.gpms_upsida.dao.entity.AdhocMBookRecordingEntity).\n"
                  + " Expected:\n" + _infoAdhocMBookRecording + "\n"
                  + " Found:\n" + _existingAdhocMBookRecording);
        }
        final HashMap<String, TableInfo.Column> _columnsAdhocBOQMeasurement = new HashMap<String, TableInfo.Column>(12);
        _columnsAdhocBOQMeasurement.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsAdhocBOQMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsAdhocBOQMeasurement.put("boqId", new TableInfo.Column("boqId", "TEXT", false, 0));
        _columnsAdhocBOQMeasurement.put("boqName", new TableInfo.Column("boqName", "TEXT", false, 0));
        _columnsAdhocBOQMeasurement.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsAdhocBOQMeasurement.put("units", new TableInfo.Column("units", "INTEGER", true, 0));
        _columnsAdhocBOQMeasurement.put("measuredQuantity", new TableInfo.Column("measuredQuantity", "REAL", true, 0));
        _columnsAdhocBOQMeasurement.put("deviationsAddition", new TableInfo.Column("deviationsAddition", "REAL", true, 0));
        _columnsAdhocBOQMeasurement.put("deductionQuantity", new TableInfo.Column("deductionQuantity", "REAL", true, 0));
        _columnsAdhocBOQMeasurement.put("uomId", new TableInfo.Column("uomId", "INTEGER", true, 0));
        _columnsAdhocBOQMeasurement.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        _columnsAdhocBOQMeasurement.put("deviationsDeduction", new TableInfo.Column("deviationsDeduction", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAdhocBOQMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAdhocBOQMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAdhocBOQMeasurement = new TableInfo("adhocBOQMeasurement", _columnsAdhocBOQMeasurement, _foreignKeysAdhocBOQMeasurement, _indicesAdhocBOQMeasurement);
        final TableInfo _existingAdhocBOQMeasurement = TableInfo.read(_db, "adhocBOQMeasurement");
        if (! _infoAdhocBOQMeasurement.equals(_existingAdhocBOQMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle adhocBOQMeasurement(com.leadwinner.gpms_upsida.dao.entity.AdhocBOQMeasurementEntity).\n"
                  + " Expected:\n" + _infoAdhocBOQMeasurement + "\n"
                  + " Found:\n" + _existingAdhocBOQMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsMbookImages = new HashMap<String, TableInfo.Column>(7);
        _columnsMbookImages.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsMbookImages.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsMbookImages.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsMbookImages.put("gpsAddress", new TableInfo.Column("gpsAddress", "TEXT", false, 0));
        _columnsMbookImages.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        _columnsMbookImages.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsMbookImages.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMbookImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMbookImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMbookImages = new TableInfo("mbookImages", _columnsMbookImages, _foreignKeysMbookImages, _indicesMbookImages);
        final TableInfo _existingMbookImages = TableInfo.read(_db, "mbookImages");
        if (! _infoMbookImages.equals(_existingMbookImages)) {
          throw new IllegalStateException("Migration didn't properly handle mbookImages(com.leadwinner.gpms_upsida.dao.entity.MbookImagesEntity).\n"
                  + " Expected:\n" + _infoMbookImages + "\n"
                  + " Found:\n" + _existingMbookImages);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialDeviation = new HashMap<String, TableInfo.Column>(24);
        _columnsPartialDeviation.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsPartialDeviation.put("id", new TableInfo.Column("id", "TEXT", false, 0));
        _columnsPartialDeviation.put("deviationId", new TableInfo.Column("deviationId", "TEXT", false, 0));
        _columnsPartialDeviation.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsPartialDeviation.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialDeviation.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialDeviation.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsPartialDeviation.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsPartialDeviation.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsPartialDeviation.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsPartialDeviation.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsPartialDeviation.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsPartialDeviation.put("deviationQuantity", new TableInfo.Column("deviationQuantity", "REAL", true, 0));
        _columnsPartialDeviation.put("colorCodeRefNumber", new TableInfo.Column("colorCodeRefNumber", "TEXT", false, 0));
        _columnsPartialDeviation.put("colorCoding", new TableInfo.Column("colorCoding", "TEXT", false, 0));
        _columnsPartialDeviation.put("isNewRecord", new TableInfo.Column("isNewRecord", "INTEGER", true, 0));
        _columnsPartialDeviation.put("diameter", new TableInfo.Column("diameter", "TEXT", false, 0));
        _columnsPartialDeviation.put("count", new TableInfo.Column("count", "TEXT", false, 0));
        _columnsPartialDeviation.put("lexpression", new TableInfo.Column("lexpression", "TEXT", false, 0));
        _columnsPartialDeviation.put("wexpression", new TableInfo.Column("wexpression", "TEXT", false, 0));
        _columnsPartialDeviation.put("hexpression", new TableInfo.Column("hexpression", "TEXT", false, 0));
        _columnsPartialDeviation.put("cexpression", new TableInfo.Column("cexpression", "TEXT", false, 0));
        _columnsPartialDeviation.put("nexpression", new TableInfo.Column("nexpression", "TEXT", false, 0));
        _columnsPartialDeviation.put("coefficient", new TableInfo.Column("coefficient", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialDeviation = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialDeviation = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialDeviation = new TableInfo("partialDeviation", _columnsPartialDeviation, _foreignKeysPartialDeviation, _indicesPartialDeviation);
        final TableInfo _existingPartialDeviation = TableInfo.read(_db, "partialDeviation");
        if (! _infoPartialDeviation.equals(_existingPartialDeviation)) {
          throw new IllegalStateException("Migration didn't properly handle partialDeviation(com.leadwinner.gpms_upsida.dao.entity.PartialDeviationEntity).\n"
                  + " Expected:\n" + _infoPartialDeviation + "\n"
                  + " Found:\n" + _existingPartialDeviation);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialMeasurement = new HashMap<String, TableInfo.Column>(27);
        _columnsPartialMeasurement.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsPartialMeasurement.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsPartialMeasurement.put("id", new TableInfo.Column("id", "TEXT", false, 0));
        _columnsPartialMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsPartialMeasurement.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialMeasurement.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialMeasurement.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsPartialMeasurement.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsPartialMeasurement.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsPartialMeasurement.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsPartialMeasurement.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsPartialMeasurement.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsPartialMeasurement.put("measurementsQuantity", new TableInfo.Column("measurementsQuantity", "REAL", true, 0));
        _columnsPartialMeasurement.put("colorCodeRefNumber", new TableInfo.Column("colorCodeRefNumber", "TEXT", false, 0));
        _columnsPartialMeasurement.put("colorCoding", new TableInfo.Column("colorCoding", "TEXT", false, 0));
        _columnsPartialMeasurement.put("isNewRecord", new TableInfo.Column("isNewRecord", "INTEGER", true, 0));
        _columnsPartialMeasurement.put("hasComments", new TableInfo.Column("hasComments", "INTEGER", true, 0));
        _columnsPartialMeasurement.put("diameter", new TableInfo.Column("diameter", "TEXT", false, 0));
        _columnsPartialMeasurement.put("count", new TableInfo.Column("count", "TEXT", false, 0));
        _columnsPartialMeasurement.put("isCheckedForPercentage", new TableInfo.Column("isCheckedForPercentage", "INTEGER", true, 0));
        _columnsPartialMeasurement.put("lexpression", new TableInfo.Column("lexpression", "TEXT", false, 0));
        _columnsPartialMeasurement.put("wexpression", new TableInfo.Column("wexpression", "TEXT", false, 0));
        _columnsPartialMeasurement.put("hexpression", new TableInfo.Column("hexpression", "TEXT", false, 0));
        _columnsPartialMeasurement.put("cexpression", new TableInfo.Column("cexpression", "TEXT", false, 0));
        _columnsPartialMeasurement.put("nexpression", new TableInfo.Column("nexpression", "TEXT", false, 0));
        _columnsPartialMeasurement.put("coefficient", new TableInfo.Column("coefficient", "REAL", true, 0));
        _columnsPartialMeasurement.put("isDeviation", new TableInfo.Column("isDeviation", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialMeasurement = new TableInfo("partialMeasurement", _columnsPartialMeasurement, _foreignKeysPartialMeasurement, _indicesPartialMeasurement);
        final TableInfo _existingPartialMeasurement = TableInfo.read(_db, "partialMeasurement");
        if (! _infoPartialMeasurement.equals(_existingPartialMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle partialMeasurement(com.leadwinner.gpms_upsida.dao.entity.PartialMeasurementEntity).\n"
                  + " Expected:\n" + _infoPartialMeasurement + "\n"
                  + " Found:\n" + _existingPartialMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialBOQMeasurement = new HashMap<String, TableInfo.Column>(21);
        _columnsPartialBOQMeasurement.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsPartialBOQMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("id", new TableInfo.Column("id", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("boqId", new TableInfo.Column("boqId", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("boqItemNumber", new TableInfo.Column("boqItemNumber", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("aliasName", new TableInfo.Column("aliasName", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("uomId", new TableInfo.Column("uomId", "INTEGER", false, 0));
        _columnsPartialBOQMeasurement.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("boqItemDescription", new TableInfo.Column("boqItemDescription", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("measuredQuantity", new TableInfo.Column("measuredQuantity", "REAL", false, 0));
        _columnsPartialBOQMeasurement.put("deviationsAddition", new TableInfo.Column("deviationsAddition", "REAL", false, 0));
        _columnsPartialBOQMeasurement.put("deviationsDeduction", new TableInfo.Column("deviationsDeduction", "REAL", false, 0));
        _columnsPartialBOQMeasurement.put("isMeasured", new TableInfo.Column("isMeasured", "INTEGER", false, 0));
        _columnsPartialBOQMeasurement.put("serialNo", new TableInfo.Column("serialNo", "INTEGER", false, 0));
        _columnsPartialBOQMeasurement.put("isNewBOQ", new TableInfo.Column("isNewBOQ", "INTEGER", false, 0));
        _columnsPartialBOQMeasurement.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("milestoneNumber", new TableInfo.Column("milestoneNumber", "TEXT", false, 0));
        _columnsPartialBOQMeasurement.put("checkedPercentage", new TableInfo.Column("checkedPercentage", "REAL", false, 0));
        _columnsPartialBOQMeasurement.put("units", new TableInfo.Column("units", "INTEGER", false, 0));
        _columnsPartialBOQMeasurement.put("approvedQuantity", new TableInfo.Column("approvedQuantity", "INTEGER", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialBOQMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialBOQMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialBOQMeasurement = new TableInfo("partialBOQMeasurement", _columnsPartialBOQMeasurement, _foreignKeysPartialBOQMeasurement, _indicesPartialBOQMeasurement);
        final TableInfo _existingPartialBOQMeasurement = TableInfo.read(_db, "partialBOQMeasurement");
        if (! _infoPartialBOQMeasurement.equals(_existingPartialBOQMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle partialBOQMeasurement(com.leadwinner.gpms_upsida.dao.entity.PartialBOQMeasurementEntity).\n"
                  + " Expected:\n" + _infoPartialBOQMeasurement + "\n"
                  + " Found:\n" + _existingPartialBOQMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsDraftComments = new HashMap<String, TableInfo.Column>(10);
        _columnsDraftComments.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsDraftComments.put("comment", new TableInfo.Column("comment", "TEXT", false, 0));
        _columnsDraftComments.put("mbReferenceNumber", new TableInfo.Column("mbReferenceNumber", "TEXT", false, 0));
        _columnsDraftComments.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsDraftComments.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        _columnsDraftComments.put("employeeName", new TableInfo.Column("employeeName", "TEXT", false, 0));
        _columnsDraftComments.put("designationName", new TableInfo.Column("designationName", "TEXT", false, 0));
        _columnsDraftComments.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsDraftComments.put("mbRecordBOQMeasurementId", new TableInfo.Column("mbRecordBOQMeasurementId", "TEXT", false, 0));
        _columnsDraftComments.put("replay", new TableInfo.Column("replay", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDraftComments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDraftComments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDraftComments = new TableInfo("draftComments", _columnsDraftComments, _foreignKeysDraftComments, _indicesDraftComments);
        final TableInfo _existingDraftComments = TableInfo.read(_db, "draftComments");
        if (! _infoDraftComments.equals(_existingDraftComments)) {
          throw new IllegalStateException("Migration didn't properly handle draftComments(com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity).\n"
                  + " Expected:\n" + _infoDraftComments + "\n"
                  + " Found:\n" + _existingDraftComments);
        }
        final HashMap<String, TableInfo.Column> _columnsAdhocMeasurement = new HashMap<String, TableInfo.Column>(14);
        _columnsAdhocMeasurement.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsAdhocMeasurement.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsAdhocMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsAdhocMeasurement.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsAdhocMeasurement.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsAdhocMeasurement.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsAdhocMeasurement.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsAdhocMeasurement.put("count", new TableInfo.Column("count", "REAL", true, 0));
        _columnsAdhocMeasurement.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsAdhocMeasurement.put("diameter", new TableInfo.Column("diameter", "REAL", true, 0));
        _columnsAdhocMeasurement.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsAdhocMeasurement.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsAdhocMeasurement.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsAdhocMeasurement.put("measurementsQuantity", new TableInfo.Column("measurementsQuantity", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAdhocMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAdhocMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAdhocMeasurement = new TableInfo("adhocMeasurement", _columnsAdhocMeasurement, _foreignKeysAdhocMeasurement, _indicesAdhocMeasurement);
        final TableInfo _existingAdhocMeasurement = TableInfo.read(_db, "adhocMeasurement");
        if (! _infoAdhocMeasurement.equals(_existingAdhocMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle adhocMeasurement(com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementEntity).\n"
                  + " Expected:\n" + _infoAdhocMeasurement + "\n"
                  + " Found:\n" + _existingAdhocMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialAdhocBOQMeasurement = new HashMap<String, TableInfo.Column>(10);
        _columnsPartialAdhocBOQMeasurement.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsPartialAdhocBOQMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsPartialAdhocBOQMeasurement.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsPartialAdhocBOQMeasurement.put("boqId", new TableInfo.Column("boqId", "TEXT", false, 0));
        _columnsPartialAdhocBOQMeasurement.put("boqName", new TableInfo.Column("boqName", "TEXT", false, 0));
        _columnsPartialAdhocBOQMeasurement.put("uomId", new TableInfo.Column("uomId", "INTEGER", true, 0));
        _columnsPartialAdhocBOQMeasurement.put("measuredQuantity", new TableInfo.Column("measuredQuantity", "REAL", true, 0));
        _columnsPartialAdhocBOQMeasurement.put("deviationsAddition", new TableInfo.Column("deviationsAddition", "REAL", true, 0));
        _columnsPartialAdhocBOQMeasurement.put("deviationsDeduction", new TableInfo.Column("deviationsDeduction", "REAL", true, 0));
        _columnsPartialAdhocBOQMeasurement.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialAdhocBOQMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialAdhocBOQMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialAdhocBOQMeasurement = new TableInfo("partialAdhocBOQMeasurement", _columnsPartialAdhocBOQMeasurement, _foreignKeysPartialAdhocBOQMeasurement, _indicesPartialAdhocBOQMeasurement);
        final TableInfo _existingPartialAdhocBOQMeasurement = TableInfo.read(_db, "partialAdhocBOQMeasurement");
        if (! _infoPartialAdhocBOQMeasurement.equals(_existingPartialAdhocBOQMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle partialAdhocBOQMeasurement(com.leadwinner.gpms_upsida.dao.entity.PartialAdhocBOQMeasurementRoomEntity).\n"
                  + " Expected:\n" + _infoPartialAdhocBOQMeasurement + "\n"
                  + " Found:\n" + _existingPartialAdhocBOQMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialAdhocMeasurement = new HashMap<String, TableInfo.Column>(12);
        _columnsPartialAdhocMeasurement.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsPartialAdhocMeasurement.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsPartialAdhocMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsPartialAdhocMeasurement.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialAdhocMeasurement.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialAdhocMeasurement.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsPartialAdhocMeasurement.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsPartialAdhocMeasurement.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsPartialAdhocMeasurement.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsPartialAdhocMeasurement.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsPartialAdhocMeasurement.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsPartialAdhocMeasurement.put("measurementsQuantity", new TableInfo.Column("measurementsQuantity", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialAdhocMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialAdhocMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialAdhocMeasurement = new TableInfo("partialAdhocMeasurement", _columnsPartialAdhocMeasurement, _foreignKeysPartialAdhocMeasurement, _indicesPartialAdhocMeasurement);
        final TableInfo _existingPartialAdhocMeasurement = TableInfo.read(_db, "partialAdhocMeasurement");
        if (! _infoPartialAdhocMeasurement.equals(_existingPartialAdhocMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle partialAdhocMeasurement(com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMeasurementRoomEntity).\n"
                  + " Expected:\n" + _infoPartialAdhocMeasurement + "\n"
                  + " Found:\n" + _existingPartialAdhocMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsInceptionLocations = new HashMap<String, TableInfo.Column>(7);
        _columnsInceptionLocations.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsInceptionLocations.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsInceptionLocations.put("imageIdentificationReferenceNumber", new TableInfo.Column("imageIdentificationReferenceNumber", "TEXT", false, 0));
        _columnsInceptionLocations.put("accuracy", new TableInfo.Column("accuracy", "TEXT", false, 0));
        _columnsInceptionLocations.put("sequence", new TableInfo.Column("sequence", "INTEGER", true, 0));
        _columnsInceptionLocations.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsInceptionLocations.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysInceptionLocations = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesInceptionLocations = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoInceptionLocations = new TableInfo("inceptionLocations", _columnsInceptionLocations, _foreignKeysInceptionLocations, _indicesInceptionLocations);
        final TableInfo _existingInceptionLocations = TableInfo.read(_db, "inceptionLocations");
        if (! _infoInceptionLocations.equals(_existingInceptionLocations)) {
          throw new IllegalStateException("Migration didn't properly handle inceptionLocations(com.leadwinner.gpms_upsida.dao.entity.InceptionLocationRoomEntity).\n"
                  + " Expected:\n" + _infoInceptionLocations + "\n"
                  + " Found:\n" + _existingInceptionLocations);
        }
        final HashMap<String, TableInfo.Column> _columnsInceptionImages = new HashMap<String, TableInfo.Column>(4);
        _columnsInceptionImages.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsInceptionImages.put("imageIdentificationReferenceNumber", new TableInfo.Column("imageIdentificationReferenceNumber", "TEXT", false, 0));
        _columnsInceptionImages.put("imageFileName", new TableInfo.Column("imageFileName", "TEXT", false, 0));
        _columnsInceptionImages.put("imageFileNameInStorage", new TableInfo.Column("imageFileNameInStorage", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysInceptionImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesInceptionImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoInceptionImages = new TableInfo("inceptionImages", _columnsInceptionImages, _foreignKeysInceptionImages, _indicesInceptionImages);
        final TableInfo _existingInceptionImages = TableInfo.read(_db, "inceptionImages");
        if (! _infoInceptionImages.equals(_existingInceptionImages)) {
          throw new IllegalStateException("Migration didn't properly handle inceptionImages(com.leadwinner.gpms_upsida.dao.entity.InceptionImagesRoomEntity).\n"
                  + " Expected:\n" + _infoInceptionImages + "\n"
                  + " Found:\n" + _existingInceptionImages);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkAreas = new HashMap<String, TableInfo.Column>(4);
        _columnsWorkAreas.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsWorkAreas.put("work_id", new TableInfo.Column("work_id", "TEXT", false, 0));
        _columnsWorkAreas.put("area_key", new TableInfo.Column("area_key", "TEXT", false, 0));
        _columnsWorkAreas.put("area_value", new TableInfo.Column("area_value", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkAreas = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkAreas = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWorkAreas = new TableInfo("WorkAreas", _columnsWorkAreas, _foreignKeysWorkAreas, _indicesWorkAreas);
        final TableInfo _existingWorkAreas = TableInfo.read(_db, "WorkAreas");
        if (! _infoWorkAreas.equals(_existingWorkAreas)) {
          throw new IllegalStateException("Migration didn't properly handle WorkAreas(com.leadwinner.gpms_upsida.dao.entity.AreaEntity).\n"
                  + " Expected:\n" + _infoWorkAreas + "\n"
                  + " Found:\n" + _existingWorkAreas);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialMBookRecording = new HashMap<String, TableInfo.Column>(41);
        _columnsPartialMBookRecording.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsPartialMBookRecording.put("id", new TableInfo.Column("id", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("mbRecordingId", new TableInfo.Column("mbRecordingId", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("recordingDate", new TableInfo.Column("recordingDate", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("previousComments", new TableInfo.Column("previousComments", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("defectsDescription", new TableInfo.Column("defectsDescription", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("actionToBeTaken", new TableInfo.Column("actionToBeTaken", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("mbReferenceNumber", new TableInfo.Column("mbReferenceNumber", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("mbookId", new TableInfo.Column("mbookId", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("senderFirstName", new TableInfo.Column("senderFirstName", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("senderLastName", new TableInfo.Column("senderLastName", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("senderDesignation", new TableInfo.Column("senderDesignation", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("contractorName", new TableInfo.Column("contractorName", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("isCheckMeasurement", new TableInfo.Column("isCheckMeasurement", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("readStatus", new TableInfo.Column("readStatus", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("isFinalApprover", new TableInfo.Column("isFinalApprover", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("boqStatus", new TableInfo.Column("boqStatus", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("isFirstRequest", new TableInfo.Column("isFirstRequest", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("shared", new TableInfo.Column("shared", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("draftMbReferenceNumber", new TableInfo.Column("draftMbReferenceNumber", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("mainMbReferenceNumber", new TableInfo.Column("mainMbReferenceNumber", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("isDraft", new TableInfo.Column("isDraft", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("checkedPercentage", new TableInfo.Column("checkedPercentage", "REAL", true, 0));
        _columnsPartialMBookRecording.put("hierarchyLevel", new TableInfo.Column("hierarchyLevel", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("mbookReferenceNumber", new TableInfo.Column("mbookReferenceNumber", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("hierarchyOrder", new TableInfo.Column("hierarchyOrder", "INTEGER", true, 0));
        _columnsPartialMBookRecording.put("fileNumber", new TableInfo.Column("fileNumber", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("periodOfWork", new TableInfo.Column("periodOfWork", "TEXT", false, 0));
        _columnsPartialMBookRecording.put("dateOfMeasurement", new TableInfo.Column("dateOfMeasurement", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialMBookRecording = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialMBookRecording = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialMBookRecording = new TableInfo("partialMBookRecording", _columnsPartialMBookRecording, _foreignKeysPartialMBookRecording, _indicesPartialMBookRecording);
        final TableInfo _existingPartialMBookRecording = TableInfo.read(_db, "partialMBookRecording");
        if (! _infoPartialMBookRecording.equals(_existingPartialMBookRecording)) {
          throw new IllegalStateException("Migration didn't properly handle partialMBookRecording(com.leadwinner.gpms_upsida.dao.entity.PartialMBookRecordingEntity).\n"
                  + " Expected:\n" + _infoPartialMBookRecording + "\n"
                  + " Found:\n" + _existingPartialMBookRecording);
        }
        final HashMap<String, TableInfo.Column> _columnsSms = new HashMap<String, TableInfo.Column>(10);
        _columnsSms.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsSms.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsSms.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsSms.put("message", new TableInfo.Column("message", "TEXT", false, 0));
        _columnsSms.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsSms.put("messageReferenceNumber", new TableInfo.Column("messageReferenceNumber", "TEXT", false, 0));
        _columnsSms.put("deliveryStatus", new TableInfo.Column("deliveryStatus", "INTEGER", true, 0));
        _columnsSms.put("deliveredAt", new TableInfo.Column("deliveredAt", "INTEGER", false, 0));
        _columnsSms.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsSms.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSms = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSms = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSms = new TableInfo("sms", _columnsSms, _foreignKeysSms, _indicesSms);
        final TableInfo _existingSms = TableInfo.read(_db, "sms");
        if (! _infoSms.equals(_existingSms)) {
          throw new IllegalStateException("Migration didn't properly handle sms(com.leadwinner.gpms_upsida.dao.entity.SMSRoomEntity).\n"
                  + " Expected:\n" + _infoSms + "\n"
                  + " Found:\n" + _existingSms);
        }
        final HashMap<String, TableInfo.Column> _columnsQcChecklist = new HashMap<String, TableInfo.Column>(5);
        _columnsQcChecklist.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsQcChecklist.put("checkListId", new TableInfo.Column("checkListId", "TEXT", false, 0));
        _columnsQcChecklist.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        _columnsQcChecklist.put("typeOfWorkId", new TableInfo.Column("typeOfWorkId", "TEXT", false, 0));
        _columnsQcChecklist.put("typeOfWorks", new TableInfo.Column("typeOfWorks", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQcChecklist = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQcChecklist = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQcChecklist = new TableInfo("qcChecklist", _columnsQcChecklist, _foreignKeysQcChecklist, _indicesQcChecklist);
        final TableInfo _existingQcChecklist = TableInfo.read(_db, "qcChecklist");
        if (! _infoQcChecklist.equals(_existingQcChecklist)) {
          throw new IllegalStateException("Migration didn't properly handle qcChecklist(com.leadwinner.gpms_upsida.dao.entity.QCChecklistRoomEntity).\n"
                  + " Expected:\n" + _infoQcChecklist + "\n"
                  + " Found:\n" + _existingQcChecklist);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialAdhocDeviation = new HashMap<String, TableInfo.Column>(12);
        _columnsPartialAdhocDeviation.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsPartialAdhocDeviation.put("deviationId", new TableInfo.Column("deviationId", "TEXT", false, 0));
        _columnsPartialAdhocDeviation.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsPartialAdhocDeviation.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialAdhocDeviation.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialAdhocDeviation.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsPartialAdhocDeviation.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsPartialAdhocDeviation.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsPartialAdhocDeviation.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsPartialAdhocDeviation.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsPartialAdhocDeviation.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsPartialAdhocDeviation.put("deviationQuantity", new TableInfo.Column("deviationQuantity", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialAdhocDeviation = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialAdhocDeviation = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialAdhocDeviation = new TableInfo("partialAdhocDeviation", _columnsPartialAdhocDeviation, _foreignKeysPartialAdhocDeviation, _indicesPartialAdhocDeviation);
        final TableInfo _existingPartialAdhocDeviation = TableInfo.read(_db, "partialAdhocDeviation");
        if (! _infoPartialAdhocDeviation.equals(_existingPartialAdhocDeviation)) {
          throw new IllegalStateException("Migration didn't properly handle partialAdhocDeviation(com.leadwinner.gpms_upsida.dao.entity.PartialAdhocDeviationRoomEntity).\n"
                  + " Expected:\n" + _infoPartialAdhocDeviation + "\n"
                  + " Found:\n" + _existingPartialAdhocDeviation);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkFunctinaries = new HashMap<String, TableInfo.Column>(3);
        _columnsWorkFunctinaries.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsWorkFunctinaries.put("workId", new TableInfo.Column("workId", "TEXT", false, 0));
        _columnsWorkFunctinaries.put("employee_id", new TableInfo.Column("employee_id", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkFunctinaries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkFunctinaries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWorkFunctinaries = new TableInfo("workFunctinaries", _columnsWorkFunctinaries, _foreignKeysWorkFunctinaries, _indicesWorkFunctinaries);
        final TableInfo _existingWorkFunctinaries = TableInfo.read(_db, "workFunctinaries");
        if (! _infoWorkFunctinaries.equals(_existingWorkFunctinaries)) {
          throw new IllegalStateException("Migration didn't properly handle workFunctinaries(com.leadwinner.gpms_upsida.dao.entity.WorkFunctinariesRoomEntity).\n"
                  + " Expected:\n" + _infoWorkFunctinaries + "\n"
                  + " Found:\n" + _existingWorkFunctinaries);
        }
        final HashMap<String, TableInfo.Column> _columnsModeOfAllotment = new HashMap<String, TableInfo.Column>(4);
        _columnsModeOfAllotment.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsModeOfAllotment.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        _columnsModeOfAllotment.put("id", new TableInfo.Column("id", "INTEGER", true, 0));
        _columnsModeOfAllotment.put("type", new TableInfo.Column("type", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysModeOfAllotment = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesModeOfAllotment = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoModeOfAllotment = new TableInfo("modeOfAllotment", _columnsModeOfAllotment, _foreignKeysModeOfAllotment, _indicesModeOfAllotment);
        final TableInfo _existingModeOfAllotment = TableInfo.read(_db, "modeOfAllotment");
        if (! _infoModeOfAllotment.equals(_existingModeOfAllotment)) {
          throw new IllegalStateException("Migration didn't properly handle modeOfAllotment(com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentRoomEntity).\n"
                  + " Expected:\n" + _infoModeOfAllotment + "\n"
                  + " Found:\n" + _existingModeOfAllotment);
        }
        final HashMap<String, TableInfo.Column> _columnsWork = new HashMap<String, TableInfo.Column>(81);
        _columnsWork.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsWork.put("workId", new TableInfo.Column("workId", "TEXT", false, 0));
        _columnsWork.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsWork.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsWork.put("workOrderNumber", new TableInfo.Column("workOrderNumber", "TEXT", false, 0));
        _columnsWork.put("workIdentificationNumber", new TableInfo.Column("workIdentificationNumber", "TEXT", false, 0));
        _columnsWork.put("contractorCode", new TableInfo.Column("contractorCode", "TEXT", false, 0));
        _columnsWork.put("agreementDate", new TableInfo.Column("agreementDate", "INTEGER", true, 0));
        _columnsWork.put("agreementAmount", new TableInfo.Column("agreementAmount", "REAL", true, 0));
        _columnsWork.put("securityDeposit", new TableInfo.Column("securityDeposit", "REAL", true, 0));
        _columnsWork.put("tenderPercentage", new TableInfo.Column("tenderPercentage", "REAL", true, 0));
        _columnsWork.put("contractPeriod", new TableInfo.Column("contractPeriod", "INTEGER", true, 0));
        _columnsWork.put("defectLiabilityPeriod", new TableInfo.Column("defectLiabilityPeriod", "REAL", true, 0));
        _columnsWork.put("engineerInChargeFirstName", new TableInfo.Column("engineerInChargeFirstName", "TEXT", false, 0));
        _columnsWork.put("engineerInChargeLastName", new TableInfo.Column("engineerInChargeLastName", "TEXT", false, 0));
        _columnsWork.put("engineerInChargeDesignation", new TableInfo.Column("engineerInChargeDesignation", "TEXT", false, 0));
        _columnsWork.put("statusId", new TableInfo.Column("statusId", "INTEGER", true, 0));
        _columnsWork.put("statusName", new TableInfo.Column("statusName", "TEXT", false, 0));
        _columnsWork.put("wardCode", new TableInfo.Column("wardCode", "TEXT", false, 0));
        _columnsWork.put("cancellationReason", new TableInfo.Column("cancellationReason", "TEXT", false, 0));
        _columnsWork.put("cancellationRemarks", new TableInfo.Column("cancellationRemarks", "TEXT", false, 0));
        _columnsWork.put("emd2", new TableInfo.Column("emd2", "REAL", true, 0));
        _columnsWork.put("contractPeriodInString", new TableInfo.Column("contractPeriodInString", "TEXT", false, 0));
        _columnsWork.put("asdAmount", new TableInfo.Column("asdAmount", "REAL", true, 0));
        _columnsWork.put("emd1Amount", new TableInfo.Column("emd1Amount", "REAL", true, 0));
        _columnsWork.put("lineEstimateNumber", new TableInfo.Column("lineEstimateNumber", "TEXT", false, 0));
        _columnsWork.put("department", new TableInfo.Column("department", "TEXT", false, 0));
        _columnsWork.put("subject", new TableInfo.Column("subject", "TEXT", false, 0));
        _columnsWork.put("ward", new TableInfo.Column("ward", "TEXT", false, 0));
        _columnsWork.put("locality", new TableInfo.Column("locality", "TEXT", false, 0));
        _columnsWork.put("natureOfWork", new TableInfo.Column("natureOfWork", "TEXT", false, 0));
        _columnsWork.put("workType", new TableInfo.Column("workType", "TEXT", false, 0));
        _columnsWork.put("workTypeId", new TableInfo.Column("workTypeId", "TEXT", false, 0));
        _columnsWork.put("modeOfAllotment", new TableInfo.Column("modeOfAllotment", "TEXT", false, 0));
        _columnsWork.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0));
        _columnsWork.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0));
        _columnsWork.put("addedToWatchlist", new TableInfo.Column("addedToWatchlist", "INTEGER", true, 0));
        _columnsWork.put("mbookCreated", new TableInfo.Column("mbookCreated", "INTEGER", true, 0));
        _columnsWork.put("adminSanctionNumber", new TableInfo.Column("adminSanctionNumber", "TEXT", false, 0));
        _columnsWork.put("adminSanctionDate", new TableInfo.Column("adminSanctionDate", "INTEGER", true, 0));
        _columnsWork.put("adminSanctionBy", new TableInfo.Column("adminSanctionBy", "TEXT", false, 0));
        _columnsWork.put("technicalSanctionNumber", new TableInfo.Column("technicalSanctionNumber", "TEXT", false, 0));
        _columnsWork.put("technicalSanctionDate", new TableInfo.Column("technicalSanctionDate", "INTEGER", true, 0));
        _columnsWork.put("technicalSanctionBy", new TableInfo.Column("technicalSanctionBy", "TEXT", false, 0));
        _columnsWork.put("workProgressPercentage", new TableInfo.Column("workProgressPercentage", "REAL", true, 0));
        _columnsWork.put("initialInspectionCompleted", new TableInfo.Column("initialInspectionCompleted", "INTEGER", true, 0));
        _columnsWork.put("agreementNumber", new TableInfo.Column("agreementNumber", "TEXT", false, 0));
        _columnsWork.put("estimatedContractValue", new TableInfo.Column("estimatedContractValue", "REAL", true, 0));
        _columnsWork.put("inMBookHierarchy", new TableInfo.Column("inMBookHierarchy", "INTEGER", true, 0));
        _columnsWork.put("mainCategory", new TableInfo.Column("mainCategory", "TEXT", false, 0));
        _columnsWork.put("mainCategoryId", new TableInfo.Column("mainCategoryId", "TEXT", false, 0));
        _columnsWork.put("estimateAmount", new TableInfo.Column("estimateAmount", "REAL", true, 0));
        _columnsWork.put("areFortNightsCreated", new TableInfo.Column("areFortNightsCreated", "INTEGER", true, 0));
        _columnsWork.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0));
        _columnsWork.put("isRetendered", new TableInfo.Column("isRetendered", "INTEGER", true, 0));
        _columnsWork.put("isFinalBillGenerated", new TableInfo.Column("isFinalBillGenerated", "INTEGER", true, 0));
        _columnsWork.put("recommendedBy", new TableInfo.Column("recommendedBy", "TEXT", false, 0));
        _columnsWork.put("parentWinCode", new TableInfo.Column("parentWinCode", "TEXT", false, 0));
        _columnsWork.put("parentWorkName", new TableInfo.Column("parentWorkName", "TEXT", false, 0));
        _columnsWork.put("skipAgreement", new TableInfo.Column("skipAgreement", "INTEGER", true, 0));
        _columnsWork.put("isMigratedFromTransitional", new TableInfo.Column("isMigratedFromTransitional", "INTEGER", true, 0));
        _columnsWork.put("migrationStage", new TableInfo.Column("migrationStage", "TEXT", false, 0));
        _columnsWork.put("areas", new TableInfo.Column("areas", "TEXT", false, 0));
        _columnsWork.put("functionariesData", new TableInfo.Column("functionariesData", "TEXT", false, 0));
        _columnsWork.put("adminSanctionAmount", new TableInfo.Column("adminSanctionAmount", "REAL", true, 0));
        _columnsWork.put("technicalSanctionAmount", new TableInfo.Column("technicalSanctionAmount", "REAL", true, 0));
        _columnsWork.put("scheme", new TableInfo.Column("scheme", "TEXT", false, 0));
        _columnsWork.put("subScheme", new TableInfo.Column("subScheme", "TEXT", false, 0));
        _columnsWork.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0));
        _columnsWork.put("endDate", new TableInfo.Column("endDate", "INTEGER", true, 0));
        _columnsWork.put("contractorName", new TableInfo.Column("contractorName", "TEXT", false, 0));
        _columnsWork.put("fileNumber", new TableInfo.Column("fileNumber", "TEXT", false, 0));
        _columnsWork.put("billType", new TableInfo.Column("billType", "TEXT", false, 0));
        _columnsWork.put("udAsnDate", new TableInfo.Column("udAsnDate", "INTEGER", true, 0));
        _columnsWork.put("udAsnFile", new TableInfo.Column("udAsnFile", "TEXT", false, 0));
        _columnsWork.put("yearOfSanction", new TableInfo.Column("yearOfSanction", "TEXT", false, 0));
        _columnsWork.put("udAsnAmount", new TableInfo.Column("udAsnAmount", "REAL", true, 0));
        _columnsWork.put("udAsnNumber", new TableInfo.Column("udAsnNumber", "TEXT", false, 0));
        _columnsWork.put("udAsnDescription", new TableInfo.Column("udAsnDescription", "TEXT", false, 0));
        _columnsWork.put("performanceGuranteeAmount", new TableInfo.Column("performanceGuranteeAmount", "REAL", true, 0));
        _columnsWork.put("bankGuranteeAmount", new TableInfo.Column("bankGuranteeAmount", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWork = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWork = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWork = new TableInfo("work", _columnsWork, _foreignKeysWork, _indicesWork);
        final TableInfo _existingWork = TableInfo.read(_db, "work");
        if (! _infoWork.equals(_existingWork)) {
          throw new IllegalStateException("Migration didn't properly handle work(com.leadwinner.gpms_upsida.dao.entity.WorkRoomEntity).\n"
                  + " Expected:\n" + _infoWork + "\n"
                  + " Found:\n" + _existingWork);
        }
        final HashMap<String, TableInfo.Column> _columnsMbookRecording = new HashMap<String, TableInfo.Column>(42);
        _columnsMbookRecording.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMbookRecording.put("mbRecordingId", new TableInfo.Column("mbRecordingId", "TEXT", false, 0));
        _columnsMbookRecording.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsMbookRecording.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsMbookRecording.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        _columnsMbookRecording.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsMbookRecording.put("recordingDate", new TableInfo.Column("recordingDate", "INTEGER", true, 0));
        _columnsMbookRecording.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsMbookRecording.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsMbookRecording.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsMbookRecording.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        _columnsMbookRecording.put("previousComments", new TableInfo.Column("previousComments", "TEXT", false, 0));
        _columnsMbookRecording.put("defectsDescription", new TableInfo.Column("defectsDescription", "TEXT", false, 0));
        _columnsMbookRecording.put("actionToBeTaken", new TableInfo.Column("actionToBeTaken", "TEXT", false, 0));
        _columnsMbookRecording.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsMbookRecording.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsMbookRecording.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsMbookRecording.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsMbookRecording.put("mbReferenceNumber", new TableInfo.Column("mbReferenceNumber", "TEXT", false, 0));
        _columnsMbookRecording.put("mbookId", new TableInfo.Column("mbookId", "TEXT", false, 0));
        _columnsMbookRecording.put("senderFirstName", new TableInfo.Column("senderFirstName", "TEXT", false, 0));
        _columnsMbookRecording.put("senderLastName", new TableInfo.Column("senderLastName", "TEXT", false, 0));
        _columnsMbookRecording.put("senderDesignation", new TableInfo.Column("senderDesignation", "TEXT", false, 0));
        _columnsMbookRecording.put("contractorName", new TableInfo.Column("contractorName", "TEXT", false, 0));
        _columnsMbookRecording.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsMbookRecording.put("isCheckMeasurement", new TableInfo.Column("isCheckMeasurement", "INTEGER", true, 0));
        _columnsMbookRecording.put("readStatus", new TableInfo.Column("readStatus", "INTEGER", true, 0));
        _columnsMbookRecording.put("isApproved", new TableInfo.Column("isApproved", "INTEGER", true, 0));
        _columnsMbookRecording.put("isFinalApprover", new TableInfo.Column("isFinalApprover", "INTEGER", true, 0));
        _columnsMbookRecording.put("boqStatus", new TableInfo.Column("boqStatus", "INTEGER", true, 0));
        _columnsMbookRecording.put("readStatusSent", new TableInfo.Column("readStatusSent", "INTEGER", true, 0));
        _columnsMbookRecording.put("nextApprover", new TableInfo.Column("nextApprover", "TEXT", false, 0));
        _columnsMbookRecording.put("isCheckMeasureInDraft", new TableInfo.Column("isCheckMeasureInDraft", "INTEGER", true, 0));
        _columnsMbookRecording.put("draftMbReferenceNumber", new TableInfo.Column("draftMbReferenceNumber", "TEXT", false, 0));
        _columnsMbookRecording.put("isRecordedFromCloud", new TableInfo.Column("isRecordedFromCloud", "INTEGER", true, 0));
        _columnsMbookRecording.put("checkedPercentage", new TableInfo.Column("checkedPercentage", "REAL", true, 0));
        _columnsMbookRecording.put("hierarchyLevel", new TableInfo.Column("hierarchyLevel", "INTEGER", true, 0));
        _columnsMbookRecording.put("mbookReferenceNumber", new TableInfo.Column("mbookReferenceNumber", "TEXT", false, 0));
        _columnsMbookRecording.put("hierarchyOrder", new TableInfo.Column("hierarchyOrder", "INTEGER", true, 0));
        _columnsMbookRecording.put("fileNumber", new TableInfo.Column("fileNumber", "TEXT", false, 0));
        _columnsMbookRecording.put("periodOfWork", new TableInfo.Column("periodOfWork", "TEXT", false, 0));
        _columnsMbookRecording.put("dateOfMeasurement", new TableInfo.Column("dateOfMeasurement", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMbookRecording = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMbookRecording = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMbookRecording = new TableInfo("mbookRecording", _columnsMbookRecording, _foreignKeysMbookRecording, _indicesMbookRecording);
        final TableInfo _existingMbookRecording = TableInfo.read(_db, "mbookRecording");
        if (! _infoMbookRecording.equals(_existingMbookRecording)) {
          throw new IllegalStateException("Migration didn't properly handle mbookRecording(com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity).\n"
                  + " Expected:\n" + _infoMbookRecording + "\n"
                  + " Found:\n" + _existingMbookRecording);
        }
        final HashMap<String, TableInfo.Column> _columnsMeasurement = new HashMap<String, TableInfo.Column>(25);
        _columnsMeasurement.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsMeasurement.put("measurementId", new TableInfo.Column("measurementId", "TEXT", false, 0));
        _columnsMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsMeasurement.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsMeasurement.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsMeasurement.put("numbers", new TableInfo.Column("numbers", "REAL", true, 0));
        _columnsMeasurement.put("length", new TableInfo.Column("length", "REAL", true, 0));
        _columnsMeasurement.put("breadth", new TableInfo.Column("breadth", "REAL", true, 0));
        _columnsMeasurement.put("height", new TableInfo.Column("height", "REAL", true, 0));
        _columnsMeasurement.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsMeasurement.put("measurementsOrder", new TableInfo.Column("measurementsOrder", "INTEGER", true, 0));
        _columnsMeasurement.put("measurementsQuantity", new TableInfo.Column("measurementsQuantity", "REAL", true, 0));
        _columnsMeasurement.put("colorCodeRefNumber", new TableInfo.Column("colorCodeRefNumber", "TEXT", false, 0));
        _columnsMeasurement.put("colorCoding", new TableInfo.Column("colorCoding", "TEXT", false, 0));
        _columnsMeasurement.put("isNewRecord", new TableInfo.Column("isNewRecord", "INTEGER", true, 0));
        _columnsMeasurement.put("diameter", new TableInfo.Column("diameter", "TEXT", false, 0));
        _columnsMeasurement.put("count", new TableInfo.Column("count", "TEXT", false, 0));
        _columnsMeasurement.put("isCheckedForPercentage", new TableInfo.Column("isCheckedForPercentage", "INTEGER", true, 0));
        _columnsMeasurement.put("lexpression", new TableInfo.Column("lexpression", "TEXT", false, 0));
        _columnsMeasurement.put("wexpression", new TableInfo.Column("wexpression", "TEXT", false, 0));
        _columnsMeasurement.put("hexpression", new TableInfo.Column("hexpression", "TEXT", false, 0));
        _columnsMeasurement.put("cexpression", new TableInfo.Column("cexpression", "TEXT", false, 0));
        _columnsMeasurement.put("nexpression", new TableInfo.Column("nexpression", "TEXT", false, 0));
        _columnsMeasurement.put("coefficient", new TableInfo.Column("coefficient", "REAL", true, 0));
        _columnsMeasurement.put("isDeviation", new TableInfo.Column("isDeviation", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMeasurement = new TableInfo("measurement", _columnsMeasurement, _foreignKeysMeasurement, _indicesMeasurement);
        final TableInfo _existingMeasurement = TableInfo.read(_db, "measurement");
        if (! _infoMeasurement.equals(_existingMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle measurement(com.leadwinner.gpms_upsida.dao.entity.MeasurementRoomEntity).\n"
                  + " Expected:\n" + _infoMeasurement + "\n"
                  + " Found:\n" + _existingMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsFunctionaries = new HashMap<String, TableInfo.Column>(7);
        _columnsFunctionaries.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsFunctionaries.put("workId", new TableInfo.Column("workId", "TEXT", false, 0));
        _columnsFunctionaries.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsFunctionaries.put("firstName", new TableInfo.Column("firstName", "TEXT", false, 0));
        _columnsFunctionaries.put("lastName", new TableInfo.Column("lastName", "TEXT", false, 0));
        _columnsFunctionaries.put("designation", new TableInfo.Column("designation", "TEXT", false, 0));
        _columnsFunctionaries.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFunctionaries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFunctionaries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFunctionaries = new TableInfo("functionaries", _columnsFunctionaries, _foreignKeysFunctionaries, _indicesFunctionaries);
        final TableInfo _existingFunctionaries = TableInfo.read(_db, "functionaries");
        if (! _infoFunctionaries.equals(_existingFunctionaries)) {
          throw new IllegalStateException("Migration didn't properly handle functionaries(com.leadwinner.gpms_upsida.dao.entity.FunctionaryRoomEntity).\n"
                  + " Expected:\n" + _infoFunctionaries + "\n"
                  + " Found:\n" + _existingFunctionaries);
        }
        final HashMap<String, TableInfo.Column> _columnsAddedToWatchlistDesg = new HashMap<String, TableInfo.Column>(3);
        _columnsAddedToWatchlistDesg.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsAddedToWatchlistDesg.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsAddedToWatchlistDesg.put("employeeDesignationId", new TableInfo.Column("employeeDesignationId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAddedToWatchlistDesg = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAddedToWatchlistDesg = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAddedToWatchlistDesg = new TableInfo("addedToWatchlistDesg", _columnsAddedToWatchlistDesg, _foreignKeysAddedToWatchlistDesg, _indicesAddedToWatchlistDesg);
        final TableInfo _existingAddedToWatchlistDesg = TableInfo.read(_db, "addedToWatchlistDesg");
        if (! _infoAddedToWatchlistDesg.equals(_existingAddedToWatchlistDesg)) {
          throw new IllegalStateException("Migration didn't properly handle addedToWatchlistDesg(com.leadwinner.gpms_upsida.dao.entity.AddedToWatchlistRoomEntity).\n"
                  + " Expected:\n" + _infoAddedToWatchlistDesg + "\n"
                  + " Found:\n" + _existingAddedToWatchlistDesg);
        }
        final HashMap<String, TableInfo.Column> _columnsMbookHierarcy = new HashMap<String, TableInfo.Column>(6);
        _columnsMbookHierarcy.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMbookHierarcy.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsMbookHierarcy.put("employeeDesignationId", new TableInfo.Column("employeeDesignationId", "TEXT", false, 0));
        _columnsMbookHierarcy.put("hierarchyLevel", new TableInfo.Column("hierarchyLevel", "INTEGER", true, 0));
        _columnsMbookHierarcy.put("mbookReferenceNumber", new TableInfo.Column("mbookReferenceNumber", "TEXT", false, 0));
        _columnsMbookHierarcy.put("hierarchyOrder", new TableInfo.Column("hierarchyOrder", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMbookHierarcy = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMbookHierarcy = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMbookHierarcy = new TableInfo("mbookHierarcy", _columnsMbookHierarcy, _foreignKeysMbookHierarcy, _indicesMbookHierarcy);
        final TableInfo _existingMbookHierarcy = TableInfo.read(_db, "mbookHierarcy");
        if (! _infoMbookHierarcy.equals(_existingMbookHierarcy)) {
          throw new IllegalStateException("Migration didn't properly handle mbookHierarcy(com.leadwinner.gpms_upsida.dao.entity.MBookHierarchyRoomEntity).\n"
                  + " Expected:\n" + _infoMbookHierarcy + "\n"
                  + " Found:\n" + _existingMbookHierarcy);
        }
        final HashMap<String, TableInfo.Column> _columnsUoms = new HashMap<String, TableInfo.Column>(7);
        _columnsUoms.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsUoms.put("id", new TableInfo.Column("id", "INTEGER", true, 0));
        _columnsUoms.put("numberOfFields", new TableInfo.Column("numberOfFields", "INTEGER", true, 0));
        _columnsUoms.put("hasDiameter", new TableInfo.Column("hasDiameter", "INTEGER", true, 0));
        _columnsUoms.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        _columnsUoms.put("uomAliasName", new TableInfo.Column("uomAliasName", "TEXT", false, 0));
        _columnsUoms.put("divisionFactor", new TableInfo.Column("divisionFactor", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUoms = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUoms = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUoms = new TableInfo("uoms", _columnsUoms, _foreignKeysUoms, _indicesUoms);
        final TableInfo _existingUoms = TableInfo.read(_db, "uoms");
        if (! _infoUoms.equals(_existingUoms)) {
          throw new IllegalStateException("Migration didn't properly handle uoms(com.leadwinner.gpms_upsida.dao.entity.UomRoomEntity).\n"
                  + " Expected:\n" + _infoUoms + "\n"
                  + " Found:\n" + _existingUoms);
        }
        final HashMap<String, TableInfo.Column> _columnsUnapprovedBOQ = new HashMap<String, TableInfo.Column>(23);
        _columnsUnapprovedBOQ.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsUnapprovedBOQ.put("boqId", new TableInfo.Column("boqId", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("serialNo", new TableInfo.Column("serialNo", "INTEGER", true, 0));
        _columnsUnapprovedBOQ.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("boqItemNumber", new TableInfo.Column("boqItemNumber", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("aliasName", new TableInfo.Column("aliasName", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("itemDescription", new TableInfo.Column("itemDescription", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("uomId", new TableInfo.Column("uomId", "INTEGER", true, 0));
        _columnsUnapprovedBOQ.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("approvedQuantity", new TableInfo.Column("approvedQuantity", "REAL", true, 0));
        _columnsUnapprovedBOQ.put("approvedRate", new TableInfo.Column("approvedRate", "REAL", true, 0));
        _columnsUnapprovedBOQ.put("units", new TableInfo.Column("units", "INTEGER", true, 0));
        _columnsUnapprovedBOQ.put("nextApproverId", new TableInfo.Column("nextApproverId", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("approvedAmount", new TableInfo.Column("approvedAmount", "REAL", true, 0));
        _columnsUnapprovedBOQ.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsUnapprovedBOQ.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsUnapprovedBOQ.put("milestoneId", new TableInfo.Column("milestoneId", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("milestoneNumber", new TableInfo.Column("milestoneNumber", "TEXT", false, 0));
        _columnsUnapprovedBOQ.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUnapprovedBOQ = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUnapprovedBOQ = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUnapprovedBOQ = new TableInfo("unapprovedBOQ", _columnsUnapprovedBOQ, _foreignKeysUnapprovedBOQ, _indicesUnapprovedBOQ);
        final TableInfo _existingUnapprovedBOQ = TableInfo.read(_db, "unapprovedBOQ");
        if (! _infoUnapprovedBOQ.equals(_existingUnapprovedBOQ)) {
          throw new IllegalStateException("Migration didn't properly handle unapprovedBOQ(com.leadwinner.gpms_upsida.dao.entity.UnapprovedRoomBOQ).\n"
                  + " Expected:\n" + _infoUnapprovedBOQ + "\n"
                  + " Found:\n" + _existingUnapprovedBOQ);
        }
        final HashMap<String, TableInfo.Column> _columnsContractor = new HashMap<String, TableInfo.Column>(13);
        _columnsContractor.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsContractor.put("contractorCode", new TableInfo.Column("contractorCode", "TEXT", false, 0));
        _columnsContractor.put("name", new TableInfo.Column("name", "TEXT", false, 0));
        _columnsContractor.put("address", new TableInfo.Column("address", "TEXT", false, 0));
        _columnsContractor.put("email", new TableInfo.Column("email", "TEXT", false, 0));
        _columnsContractor.put("mobileNumber", new TableInfo.Column("mobileNumber", "TEXT", false, 0));
        _columnsContractor.put("panNumber", new TableInfo.Column("panNumber", "TEXT", false, 0));
        _columnsContractor.put("tinNumber", new TableInfo.Column("tinNumber", "TEXT", false, 0));
        _columnsContractor.put("aadharNumber", new TableInfo.Column("aadharNumber", "TEXT", false, 0));
        _columnsContractor.put("registrationNumber", new TableInfo.Column("registrationNumber", "TEXT", false, 0));
        _columnsContractor.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsContractor.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0));
        _columnsContractor.put("code", new TableInfo.Column("code", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysContractor = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesContractor = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoContractor = new TableInfo("contractor", _columnsContractor, _foreignKeysContractor, _indicesContractor);
        final TableInfo _existingContractor = TableInfo.read(_db, "contractor");
        if (! _infoContractor.equals(_existingContractor)) {
          throw new IllegalStateException("Migration didn't properly handle contractor(com.leadwinner.gpms_upsida.dao.entity.ContractorRoomEntity).\n"
                  + " Expected:\n" + _infoContractor + "\n"
                  + " Found:\n" + _existingContractor);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkStage = new HashMap<String, TableInfo.Column>(5);
        _columnsWorkStage.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsWorkStage.put("id", new TableInfo.Column("id", "INTEGER", true, 0));
        _columnsWorkStage.put("mainCategory", new TableInfo.Column("mainCategory", "TEXT", false, 0));
        _columnsWorkStage.put("stageorder", new TableInfo.Column("stageorder", "INTEGER", true, 0));
        _columnsWorkStage.put("stageName", new TableInfo.Column("stageName", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkStage = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkStage = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWorkStage = new TableInfo("workStage", _columnsWorkStage, _foreignKeysWorkStage, _indicesWorkStage);
        final TableInfo _existingWorkStage = TableInfo.read(_db, "workStage");
        if (! _infoWorkStage.equals(_existingWorkStage)) {
          throw new IllegalStateException("Migration didn't properly handle workStage(com.leadwinner.gpms_upsida.dao.entity.WorkStageEntity).\n"
                  + " Expected:\n" + _infoWorkStage + "\n"
                  + " Found:\n" + _existingWorkStage);
        }
        final HashMap<String, TableInfo.Column> _columnsIpwaList = new HashMap<String, TableInfo.Column>(17);
        _columnsIpwaList.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsIpwaList.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsIpwaList.put("mainCategory", new TableInfo.Column("mainCategory", "TEXT", false, 0));
        _columnsIpwaList.put("createdAt", new TableInfo.Column("createdAt", "TEXT", false, 0));
        _columnsIpwaList.put("description", new TableInfo.Column("description", "TEXT", false, 0));
        _columnsIpwaList.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsIpwaList.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsIpwaList.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsIpwaList.put("inPrincipleWorkApprovalName", new TableInfo.Column("inPrincipleWorkApprovalName", "TEXT", false, 0));
        _columnsIpwaList.put("inPrincipleWorkApprovalNumber", new TableInfo.Column("inPrincipleWorkApprovalNumber", "TEXT", false, 0));
        _columnsIpwaList.put("inPrincipleWorkApprovalDate", new TableInfo.Column("inPrincipleWorkApprovalDate", "INTEGER", true, 0));
        _columnsIpwaList.put("isInPrincipleWorkApproved", new TableInfo.Column("isInPrincipleWorkApproved", "INTEGER", true, 0));
        _columnsIpwaList.put("inPrincipleWorkApprovalComment", new TableInfo.Column("inPrincipleWorkApprovalComment", "TEXT", false, 0));
        _columnsIpwaList.put("nextApproverEmployeeId", new TableInfo.Column("nextApproverEmployeeId", "TEXT", false, 0));
        _columnsIpwaList.put("currentStatus", new TableInfo.Column("currentStatus", "TEXT", false, 0));
        _columnsIpwaList.put("currentApproverDesignation", new TableInfo.Column("currentApproverDesignation", "TEXT", false, 0));
        _columnsIpwaList.put("currentApproverEmployeeName", new TableInfo.Column("currentApproverEmployeeName", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysIpwaList = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesIpwaList = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoIpwaList = new TableInfo("ipwaList", _columnsIpwaList, _foreignKeysIpwaList, _indicesIpwaList);
        final TableInfo _existingIpwaList = TableInfo.read(_db, "ipwaList");
        if (! _infoIpwaList.equals(_existingIpwaList)) {
          throw new IllegalStateException("Migration didn't properly handle ipwaList(com.leadwinner.gpms_upsida.dao.entity.IPWAListRoomEntity).\n"
                  + " Expected:\n" + _infoIpwaList + "\n"
                  + " Found:\n" + _existingIpwaList);
        }
        final HashMap<String, TableInfo.Column> _columnsClient = new HashMap<String, TableInfo.Column>(4);
        _columnsClient.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsClient.put("clientCode", new TableInfo.Column("clientCode", "INTEGER", true, 0));
        _columnsClient.put("clientName", new TableInfo.Column("clientName", "TEXT", false, 0));
        _columnsClient.put("abbreviation", new TableInfo.Column("abbreviation", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysClient = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesClient = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoClient = new TableInfo("client", _columnsClient, _foreignKeysClient, _indicesClient);
        final TableInfo _existingClient = TableInfo.read(_db, "client");
        if (! _infoClient.equals(_existingClient)) {
          throw new IllegalStateException("Migration didn't properly handle client(com.leadwinner.gpms_upsida.dao.entity.ClientRoomEntity).\n"
                  + " Expected:\n" + _infoClient + "\n"
                  + " Found:\n" + _existingClient);
        }
        final HashMap<String, TableInfo.Column> _columnsScheme = new HashMap<String, TableInfo.Column>(3);
        _columnsScheme.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsScheme.put("schemeName", new TableInfo.Column("schemeName", "TEXT", false, 0));
        _columnsScheme.put("code", new TableInfo.Column("code", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysScheme = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesScheme = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoScheme = new TableInfo("scheme", _columnsScheme, _foreignKeysScheme, _indicesScheme);
        final TableInfo _existingScheme = TableInfo.read(_db, "scheme");
        if (! _infoScheme.equals(_existingScheme)) {
          throw new IllegalStateException("Migration didn't properly handle scheme(com.leadwinner.gpms_upsida.dao.entity.SchemeRoomEntity).\n"
                  + " Expected:\n" + _infoScheme + "\n"
                  + " Found:\n" + _existingScheme);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialMBookImages = new HashMap<String, TableInfo.Column>(6);
        _columnsPartialMBookImages.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsPartialMBookImages.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsPartialMBookImages.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialMBookImages.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialMBookImages.put("image", new TableInfo.Column("image", "TEXT", false, 0));
        _columnsPartialMBookImages.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialMBookImages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialMBookImages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialMBookImages = new TableInfo("partialMBookImages", _columnsPartialMBookImages, _foreignKeysPartialMBookImages, _indicesPartialMBookImages);
        final TableInfo _existingPartialMBookImages = TableInfo.read(_db, "partialMBookImages");
        if (! _infoPartialMBookImages.equals(_existingPartialMBookImages)) {
          throw new IllegalStateException("Migration didn't properly handle partialMBookImages(com.leadwinner.gpms_upsida.dao.entity.PartialMBookImageRoomEntity).\n"
                  + " Expected:\n" + _infoPartialMBookImages + "\n"
                  + " Found:\n" + _existingPartialMBookImages);
        }
        final HashMap<String, TableInfo.Column> _columnsRequisition = new HashMap<String, TableInfo.Column>(20);
        _columnsRequisition.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsRequisition.put("ulbCode", new TableInfo.Column("ulbCode", "TEXT", false, 0));
        _columnsRequisition.put("requisitionDate", new TableInfo.Column("requisitionDate", "INTEGER", true, 0));
        _columnsRequisition.put("memoNumber", new TableInfo.Column("memoNumber", "TEXT", false, 0));
        _columnsRequisition.put("clientName", new TableInfo.Column("clientName", "TEXT", false, 0));
        _columnsRequisition.put("ulbName", new TableInfo.Column("ulbName", "TEXT", false, 0));
        _columnsRequisition.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsRequisition.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsRequisition.put("isInceptionCreated", new TableInfo.Column("isInceptionCreated", "INTEGER", true, 0));
        _columnsRequisition.put("mainCategory", new TableInfo.Column("mainCategory", "TEXT", false, 0));
        _columnsRequisition.put("scheme", new TableInfo.Column("scheme", "TEXT", false, 0));
        _columnsRequisition.put("schemeCode", new TableInfo.Column("schemeCode", "TEXT", false, 0));
        _columnsRequisition.put("fileNumber", new TableInfo.Column("fileNumber", "TEXT", false, 0));
        _columnsRequisition.put("requisitionDescription", new TableInfo.Column("requisitionDescription", "TEXT", false, 0));
        _columnsRequisition.put("typeOfWorks", new TableInfo.Column("typeOfWorks", "TEXT", false, 0));
        _columnsRequisition.put("department", new TableInfo.Column("department", "TEXT", false, 0));
        _columnsRequisition.put("recommendedBy", new TableInfo.Column("recommendedBy", "TEXT", false, 0));
        _columnsRequisition.put("natureOfWork", new TableInfo.Column("natureOfWork", "TEXT", false, 0));
        _columnsRequisition.put("ward", new TableInfo.Column("ward", "TEXT", false, 0));
        _columnsRequisition.put("areas", new TableInfo.Column("areas", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRequisition = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRequisition = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRequisition = new TableInfo("requisition", _columnsRequisition, _foreignKeysRequisition, _indicesRequisition);
        final TableInfo _existingRequisition = TableInfo.read(_db, "requisition");
        if (! _infoRequisition.equals(_existingRequisition)) {
          throw new IllegalStateException("Migration didn't properly handle requisition(com.leadwinner.gpms_upsida.dao.entity.RequisitionRoomEntity).\n"
                  + " Expected:\n" + _infoRequisition + "\n"
                  + " Found:\n" + _existingRequisition);
        }
        final HashMap<String, TableInfo.Column> _columnsPartialAdhocMBookRecording = new HashMap<String, TableInfo.Column>(14);
        _columnsPartialAdhocMBookRecording.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsPartialAdhocMBookRecording.put("ulbId", new TableInfo.Column("ulbId", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("recordingDate", new TableInfo.Column("recordingDate", "INTEGER", true, 0));
        _columnsPartialAdhocMBookRecording.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsPartialAdhocMBookRecording.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("comments", new TableInfo.Column("comments", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("contractorName", new TableInfo.Column("contractorName", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsPartialAdhocMBookRecording.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsPartialAdhocMBookRecording.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPartialAdhocMBookRecording = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPartialAdhocMBookRecording = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPartialAdhocMBookRecording = new TableInfo("partialAdhocMBookRecording", _columnsPartialAdhocMBookRecording, _foreignKeysPartialAdhocMBookRecording, _indicesPartialAdhocMBookRecording);
        final TableInfo _existingPartialAdhocMBookRecording = TableInfo.read(_db, "partialAdhocMBookRecording");
        if (! _infoPartialAdhocMBookRecording.equals(_existingPartialAdhocMBookRecording)) {
          throw new IllegalStateException("Migration didn't properly handle partialAdhocMBookRecording(com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookRecordingRoomEntity).\n"
                  + " Expected:\n" + _infoPartialAdhocMBookRecording + "\n"
                  + " Found:\n" + _existingPartialAdhocMBookRecording);
        }
        final HashMap<String, TableInfo.Column> _columnsMilestoneInspection = new HashMap<String, TableInfo.Column>(20);
        _columnsMilestoneInspection.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMilestoneInspection.put("milestoneId", new TableInfo.Column("milestoneId", "TEXT", false, 0));
        _columnsMilestoneInspection.put("milestoneName", new TableInfo.Column("milestoneName", "TEXT", false, 0));
        _columnsMilestoneInspection.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0));
        _columnsMilestoneInspection.put("createdBy", new TableInfo.Column("createdBy", "TEXT", false, 0));
        _columnsMilestoneInspection.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsMilestoneInspection.put("gpsLocation", new TableInfo.Column("gpsLocation", "TEXT", false, 0));
        _columnsMilestoneInspection.put("inspectionTime", new TableInfo.Column("inspectionTime", "INTEGER", true, 0));
        _columnsMilestoneInspection.put("workProgressPercentage", new TableInfo.Column("workProgressPercentage", "INTEGER", true, 0));
        _columnsMilestoneInspection.put("itemsDescription", new TableInfo.Column("itemsDescription", "TEXT", false, 0));
        _columnsMilestoneInspection.put("defectsDescription", new TableInfo.Column("defectsDescription", "TEXT", false, 0));
        _columnsMilestoneInspection.put("actionToBeTaken", new TableInfo.Column("actionToBeTaken", "TEXT", false, 0));
        _columnsMilestoneInspection.put("contractorSignature", new TableInfo.Column("contractorSignature", "TEXT", false, 0));
        _columnsMilestoneInspection.put("engineerSignature", new TableInfo.Column("engineerSignature", "TEXT", false, 0));
        _columnsMilestoneInspection.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsMilestoneInspection.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsMilestoneInspection.put("statusId", new TableInfo.Column("statusId", "TEXT", false, 0));
        _columnsMilestoneInspection.put("winCode", new TableInfo.Column("winCode", "TEXT", false, 0));
        _columnsMilestoneInspection.put("workName", new TableInfo.Column("workName", "TEXT", false, 0));
        _columnsMilestoneInspection.put("contractorCode", new TableInfo.Column("contractorCode", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilestoneInspection = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMilestoneInspection = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMilestoneInspection = new TableInfo("milestoneInspection", _columnsMilestoneInspection, _foreignKeysMilestoneInspection, _indicesMilestoneInspection);
        final TableInfo _existingMilestoneInspection = TableInfo.read(_db, "milestoneInspection");
        if (! _infoMilestoneInspection.equals(_existingMilestoneInspection)) {
          throw new IllegalStateException("Migration didn't properly handle milestoneInspection(com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionRoomEntity).\n"
                  + " Expected:\n" + _infoMilestoneInspection + "\n"
                  + " Found:\n" + _existingMilestoneInspection);
        }
        final HashMap<String, TableInfo.Column> _columnsBoqMeasurement = new HashMap<String, TableInfo.Column>(18);
        _columnsBoqMeasurement.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsBoqMeasurement.put("boqMeasurementId", new TableInfo.Column("boqMeasurementId", "TEXT", false, 0));
        _columnsBoqMeasurement.put("mbookRecordingId", new TableInfo.Column("mbookRecordingId", "TEXT", false, 0));
        _columnsBoqMeasurement.put("boqId", new TableInfo.Column("boqId", "TEXT", false, 0));
        _columnsBoqMeasurement.put("boqItemNumber", new TableInfo.Column("boqItemNumber", "TEXT", false, 0));
        _columnsBoqMeasurement.put("aliasName", new TableInfo.Column("aliasName", "TEXT", false, 0));
        _columnsBoqMeasurement.put("uomId", new TableInfo.Column("uomId", "INTEGER", false, 0));
        _columnsBoqMeasurement.put("uomName", new TableInfo.Column("uomName", "TEXT", false, 0));
        _columnsBoqMeasurement.put("boqItemDescription", new TableInfo.Column("boqItemDescription", "TEXT", false, 0));
        _columnsBoqMeasurement.put("measuredQuantity", new TableInfo.Column("measuredQuantity", "REAL", true, 0));
        _columnsBoqMeasurement.put("deviationsAddition", new TableInfo.Column("deviationsAddition", "REAL", true, 0));
        _columnsBoqMeasurement.put("deviationsDeduction", new TableInfo.Column("deviationsDeduction", "REAL", true, 0));
        _columnsBoqMeasurement.put("serialNo", new TableInfo.Column("serialNo", "INTEGER", false, 0));
        _columnsBoqMeasurement.put("isNewBOQ", new TableInfo.Column("isNewBOQ", "INTEGER", false, 0));
        _columnsBoqMeasurement.put("referenceNumber", new TableInfo.Column("referenceNumber", "TEXT", false, 0));
        _columnsBoqMeasurement.put("milestoneNumber", new TableInfo.Column("milestoneNumber", "TEXT", false, 0));
        _columnsBoqMeasurement.put("tempExecutedQuantity", new TableInfo.Column("tempExecutedQuantity", "REAL", true, 0));
        _columnsBoqMeasurement.put("checkedPercentage", new TableInfo.Column("checkedPercentage", "REAL", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBoqMeasurement = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBoqMeasurement = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBoqMeasurement = new TableInfo("boqMeasurement", _columnsBoqMeasurement, _foreignKeysBoqMeasurement, _indicesBoqMeasurement);
        final TableInfo _existingBoqMeasurement = TableInfo.read(_db, "boqMeasurement");
        if (! _infoBoqMeasurement.equals(_existingBoqMeasurement)) {
          throw new IllegalStateException("Migration didn't properly handle boqMeasurement(com.leadwinner.gpms_upsida.dao.entity.BoqMeasurementRoomEntity).\n"
                  + " Expected:\n" + _infoBoqMeasurement + "\n"
                  + " Found:\n" + _existingBoqMeasurement);
        }
        final HashMap<String, TableInfo.Column> _columnsMileStonesReadStatus = new HashMap<String, TableInfo.Column>(7);
        _columnsMileStonesReadStatus.put("id", new TableInfo.Column("id", "INTEGER", true, 1));
        _columnsMileStonesReadStatus.put("mainMileStoneId", new TableInfo.Column("mainMileStoneId", "TEXT", false, 0));
        _columnsMileStonesReadStatus.put("readStatus", new TableInfo.Column("readStatus", "INTEGER", false, 0));
        _columnsMileStonesReadStatus.put("workOrderId", new TableInfo.Column("workOrderId", "TEXT", false, 0));
        _columnsMileStonesReadStatus.put("mileStoneId", new TableInfo.Column("mileStoneId", "TEXT", false, 0));
        _columnsMileStonesReadStatus.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        _columnsMileStonesReadStatus.put("readStatusSent", new TableInfo.Column("readStatusSent", "INTEGER", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMileStonesReadStatus = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMileStonesReadStatus = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMileStonesReadStatus = new TableInfo("mileStonesReadStatus", _columnsMileStonesReadStatus, _foreignKeysMileStonesReadStatus, _indicesMileStonesReadStatus);
        final TableInfo _existingMileStonesReadStatus = TableInfo.read(_db, "mileStonesReadStatus");
        if (! _infoMileStonesReadStatus.equals(_existingMileStonesReadStatus)) {
          throw new IllegalStateException("Migration didn't properly handle mileStonesReadStatus(com.leadwinner.gpms_upsida.dao.entity.MileStonesReadStatusRoomEntity).\n"
                  + " Expected:\n" + _infoMileStonesReadStatus + "\n"
                  + " Found:\n" + _existingMileStonesReadStatus);
        }
        final HashMap<String, TableInfo.Column> _columnsSmsDelivery = new HashMap<String, TableInfo.Column>(9);
        _columnsSmsDelivery.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1));
        _columnsSmsDelivery.put("firstName", new TableInfo.Column("firstName", "TEXT", false, 0));
        _columnsSmsDelivery.put("lastName", new TableInfo.Column("lastName", "TEXT", false, 0));
        _columnsSmsDelivery.put("designation", new TableInfo.Column("designation", "TEXT", false, 0));
        _columnsSmsDelivery.put("deliveredAt", new TableInfo.Column("deliveredAt", "INTEGER", true, 0));
        _columnsSmsDelivery.put("deliveryStatus", new TableInfo.Column("deliveryStatus", "INTEGER", true, 0));
        _columnsSmsDelivery.put("messageReferenceNumber", new TableInfo.Column("messageReferenceNumber", "TEXT", false, 0));
        _columnsSmsDelivery.put("syncStatus", new TableInfo.Column("syncStatus", "INTEGER", true, 0));
        _columnsSmsDelivery.put("employeeId", new TableInfo.Column("employeeId", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSmsDelivery = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSmsDelivery = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSmsDelivery = new TableInfo("smsDelivery", _columnsSmsDelivery, _foreignKeysSmsDelivery, _indicesSmsDelivery);
        final TableInfo _existingSmsDelivery = TableInfo.read(_db, "smsDelivery");
        if (! _infoSmsDelivery.equals(_existingSmsDelivery)) {
          throw new IllegalStateException("Migration didn't properly handle smsDelivery(com.leadwinner.gpms_upsida.dao.entity.SMSDeliveryRoomEntity).\n"
                  + " Expected:\n" + _infoSmsDelivery + "\n"
                  + " Found:\n" + _existingSmsDelivery);
        }
      }
    }, "fea3cdb9428d92356d35a58921be1d1e", "eeddbe02aa14b724b16abb7f0e14a226");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(configuration.context)
        .name(configuration.name)
        .callback(_openCallback)
        .build();
    final SupportSQLiteOpenHelper _helper = configuration.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  protected InvalidationTracker createInvalidationTracker() {
    return new InvalidationTracker(this, "wardroomdata","QCChecklistEntity","MainCategoryEntity","WorkInceptionEntity","InceptionLocationEntity","Images","DPRFormEntity","qcInspection","ImageEntity","qcInspectionDocument","qcInspectionChecklist","qcInspectionImage","milestoneChecklist","clients","milestone","milestoneBOQs","DPRImageEntity","DelayReasonListEntity","ulbEmpDesignation","requisitionFunctinaries","milestoneInspectionImages","milestoneInspectionChecklist","adhocMBookImages","unreadCountAll","boq","partialAdhocMBookImages","adhocDeviation","adhocMBookRecording","adhocBOQMeasurement","mbookImages","partialDeviation","partialMeasurement","partialBOQMeasurement","draftComments","adhocMeasurement","partialAdhocBOQMeasurement","partialAdhocMeasurement","inceptionLocations","inceptionImages","WorkAreas","partialMBookRecording","sms","qcChecklist","partialAdhocDeviation","workFunctinaries","modeOfAllotment","work","mbookRecording","measurement","functionaries","addedToWatchlistDesg","mbookHierarcy","uoms","unapprovedBOQ","contractor","workStage","ipwaList","client","scheme","partialMBookImages","requisition","partialAdhocMBookRecording","milestoneInspection","boqMeasurement","mileStonesReadStatus","smsDelivery");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `wardroomdata`");
      _db.execSQL("DELETE FROM `QCChecklistEntity`");
      _db.execSQL("DELETE FROM `MainCategoryEntity`");
      _db.execSQL("DELETE FROM `WorkInceptionEntity`");
      _db.execSQL("DELETE FROM `InceptionLocationEntity`");
      _db.execSQL("DELETE FROM `Images`");
      _db.execSQL("DELETE FROM `DPRFormEntity`");
      _db.execSQL("DELETE FROM `qcInspection`");
      _db.execSQL("DELETE FROM `ImageEntity`");
      _db.execSQL("DELETE FROM `qcInspectionDocument`");
      _db.execSQL("DELETE FROM `qcInspectionChecklist`");
      _db.execSQL("DELETE FROM `qcInspectionImage`");
      _db.execSQL("DELETE FROM `milestoneChecklist`");
      _db.execSQL("DELETE FROM `clients`");
      _db.execSQL("DELETE FROM `milestone`");
      _db.execSQL("DELETE FROM `milestoneBOQs`");
      _db.execSQL("DELETE FROM `DPRImageEntity`");
      _db.execSQL("DELETE FROM `DelayReasonListEntity`");
      _db.execSQL("DELETE FROM `ulbEmpDesignation`");
      _db.execSQL("DELETE FROM `requisitionFunctinaries`");
      _db.execSQL("DELETE FROM `milestoneInspectionImages`");
      _db.execSQL("DELETE FROM `milestoneInspectionChecklist`");
      _db.execSQL("DELETE FROM `adhocMBookImages`");
      _db.execSQL("DELETE FROM `unreadCountAll`");
      _db.execSQL("DELETE FROM `boq`");
      _db.execSQL("DELETE FROM `partialAdhocMBookImages`");
      _db.execSQL("DELETE FROM `adhocDeviation`");
      _db.execSQL("DELETE FROM `adhocMBookRecording`");
      _db.execSQL("DELETE FROM `adhocBOQMeasurement`");
      _db.execSQL("DELETE FROM `mbookImages`");
      _db.execSQL("DELETE FROM `partialDeviation`");
      _db.execSQL("DELETE FROM `partialMeasurement`");
      _db.execSQL("DELETE FROM `partialBOQMeasurement`");
      _db.execSQL("DELETE FROM `draftComments`");
      _db.execSQL("DELETE FROM `adhocMeasurement`");
      _db.execSQL("DELETE FROM `partialAdhocBOQMeasurement`");
      _db.execSQL("DELETE FROM `partialAdhocMeasurement`");
      _db.execSQL("DELETE FROM `inceptionLocations`");
      _db.execSQL("DELETE FROM `inceptionImages`");
      _db.execSQL("DELETE FROM `WorkAreas`");
      _db.execSQL("DELETE FROM `partialMBookRecording`");
      _db.execSQL("DELETE FROM `sms`");
      _db.execSQL("DELETE FROM `qcChecklist`");
      _db.execSQL("DELETE FROM `partialAdhocDeviation`");
      _db.execSQL("DELETE FROM `workFunctinaries`");
      _db.execSQL("DELETE FROM `modeOfAllotment`");
      _db.execSQL("DELETE FROM `work`");
      _db.execSQL("DELETE FROM `mbookRecording`");
      _db.execSQL("DELETE FROM `measurement`");
      _db.execSQL("DELETE FROM `functionaries`");
      _db.execSQL("DELETE FROM `addedToWatchlistDesg`");
      _db.execSQL("DELETE FROM `mbookHierarcy`");
      _db.execSQL("DELETE FROM `uoms`");
      _db.execSQL("DELETE FROM `unapprovedBOQ`");
      _db.execSQL("DELETE FROM `contractor`");
      _db.execSQL("DELETE FROM `workStage`");
      _db.execSQL("DELETE FROM `ipwaList`");
      _db.execSQL("DELETE FROM `client`");
      _db.execSQL("DELETE FROM `scheme`");
      _db.execSQL("DELETE FROM `partialMBookImages`");
      _db.execSQL("DELETE FROM `requisition`");
      _db.execSQL("DELETE FROM `partialAdhocMBookRecording`");
      _db.execSQL("DELETE FROM `milestoneInspection`");
      _db.execSQL("DELETE FROM `boqMeasurement`");
      _db.execSQL("DELETE FROM `mileStonesReadStatus`");
      _db.execSQL("DELETE FROM `smsDelivery`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  public WardDAO wardDAO() {
    if (_wardDAO != null) {
      return _wardDAO;
    } else {
      synchronized(this) {
        if(_wardDAO == null) {
          _wardDAO = new WardDAO_Impl(this);
        }
        return _wardDAO;
      }
    }
  }

  @Override
  public MainCategoryDAO mainCategoryDAO() {
    if (_mainCategoryDAO != null) {
      return _mainCategoryDAO;
    } else {
      synchronized(this) {
        if(_mainCategoryDAO == null) {
          _mainCategoryDAO = new MainCategoryDAO_Impl(this);
        }
        return _mainCategoryDAO;
      }
    }
  }

  @Override
  public InceptionDraftDAORoom inceptionDraftDAORoom() {
    if (_inceptionDraftDAORoom != null) {
      return _inceptionDraftDAORoom;
    } else {
      synchronized(this) {
        if(_inceptionDraftDAORoom == null) {
          _inceptionDraftDAORoom = new InceptionDraftDAORoom_Impl(this);
        }
        return _inceptionDraftDAORoom;
      }
    }
  }

  @Override
  public FieldReportRoomDAO filedReportRoomDataBase() {
    if (_fieldReportRoomDAO != null) {
      return _fieldReportRoomDAO;
    } else {
      synchronized(this) {
        if(_fieldReportRoomDAO == null) {
          _fieldReportRoomDAO = new FieldReportRoomDAO_Impl(this);
        }
        return _fieldReportRoomDAO;
      }
    }
  }

  @Override
  public DelayReasonsRoomDAO delayReasonsRoomDAO() {
    if (_delayReasonsRoomDAO != null) {
      return _delayReasonsRoomDAO;
    } else {
      synchronized(this) {
        if(_delayReasonsRoomDAO == null) {
          _delayReasonsRoomDAO = new DelayReasonsRoomDAO_Impl(this);
        }
        return _delayReasonsRoomDAO;
      }
    }
  }

  @Override
  public QCChecklistDAORoom qcChecklistDAORoom() {
    if (_qCChecklistDAORoom != null) {
      return _qCChecklistDAORoom;
    } else {
      synchronized(this) {
        if(_qCChecklistDAORoom == null) {
          _qCChecklistDAORoom = new QCChecklistDAORoom_Impl(this);
        }
        return _qCChecklistDAORoom;
      }
    }
  }

  @Override
  public QCInspectionDAORoom qcInspectionDAORoom() {
    if (_qCInspectionDAORoom != null) {
      return _qCInspectionDAORoom;
    } else {
      synchronized(this) {
        if(_qCInspectionDAORoom == null) {
          _qCInspectionDAORoom = new QCInspectionDAORoom_Impl(this);
        }
        return _qCInspectionDAORoom;
      }
    }
  }

  @Override
  public QCInspectionImageDAORoom qcInspectionImageDAORoom() {
    if (_qCInspectionImageDAORoom != null) {
      return _qCInspectionImageDAORoom;
    } else {
      synchronized(this) {
        if(_qCInspectionImageDAORoom == null) {
          _qCInspectionImageDAORoom = new QCInspectionImageDAORoom_Impl(this);
        }
        return _qCInspectionImageDAORoom;
      }
    }
  }

  @Override
  public QCInspectionDocumentDAORoom qcInspectionDocumentDAORoom() {
    if (_qCInspectionDocumentDAORoom != null) {
      return _qCInspectionDocumentDAORoom;
    } else {
      synchronized(this) {
        if(_qCInspectionDocumentDAORoom == null) {
          _qCInspectionDocumentDAORoom = new QCInspectionDocumentDAORoom_Impl(this);
        }
        return _qCInspectionDocumentDAORoom;
      }
    }
  }

  @Override
  public QCInspectionChecklistDAORoom qcInspectionChecklistDAORoom() {
    if (_qCInspectionChecklistDAORoom != null) {
      return _qCInspectionChecklistDAORoom;
    } else {
      synchronized(this) {
        if(_qCInspectionChecklistDAORoom == null) {
          _qCInspectionChecklistDAORoom = new QCInspectionChecklistDAORoom_Impl(this);
        }
        return _qCInspectionChecklistDAORoom;
      }
    }
  }

  @Override
  public MilestoneInspectionDAORoom milestoneInspectionDAORoom() {
    if (_milestoneInspectionDAORoom != null) {
      return _milestoneInspectionDAORoom;
    } else {
      synchronized(this) {
        if(_milestoneInspectionDAORoom == null) {
          _milestoneInspectionDAORoom = new MilestoneInspectionDAORoom_Impl(this);
        }
        return _milestoneInspectionDAORoom;
      }
    }
  }

  @Override
  public MilestoneInspectionImagesDAORoom milestoneInspectionImagesDAORoom() {
    if (_milestoneInspectionImagesDAORoom != null) {
      return _milestoneInspectionImagesDAORoom;
    } else {
      synchronized(this) {
        if(_milestoneInspectionImagesDAORoom == null) {
          _milestoneInspectionImagesDAORoom = new MilestoneInspectionImagesDAORoom_Impl(this);
        }
        return _milestoneInspectionImagesDAORoom;
      }
    }
  }

  @Override
  public MilestoneInspectionChecklistDAORoom milestoneInspectionChecklistDAORoom() {
    if (_milestoneInspectionChecklistDAORoom != null) {
      return _milestoneInspectionChecklistDAORoom;
    } else {
      synchronized(this) {
        if(_milestoneInspectionChecklistDAORoom == null) {
          _milestoneInspectionChecklistDAORoom = new MilestoneInspectionChecklistDAORoom_Impl(this);
        }
        return _milestoneInspectionChecklistDAORoom;
      }
    }
  }

  @Override
  public AdhocMBookRecordingDAONewRoom adhocMBookRecordingDAONewRoom() {
    if (_adhocMBookRecordingDAONewRoom != null) {
      return _adhocMBookRecordingDAONewRoom;
    } else {
      synchronized(this) {
        if(_adhocMBookRecordingDAONewRoom == null) {
          _adhocMBookRecordingDAONewRoom = new AdhocMBookRecordingDAONewRoom_Impl(this);
        }
        return _adhocMBookRecordingDAONewRoom;
      }
    }
  }

  @Override
  public AdhocBOQMeasurementDAONewRoom adhocBOQMeasurementDAONewRoom() {
    if (_adhocBOQMeasurementDAONewRoom != null) {
      return _adhocBOQMeasurementDAONewRoom;
    } else {
      synchronized(this) {
        if(_adhocBOQMeasurementDAONewRoom == null) {
          _adhocBOQMeasurementDAONewRoom = new AdhocBOQMeasurementDAONewRoom_Impl(this);
        }
        return _adhocBOQMeasurementDAONewRoom;
      }
    }
  }

  @Override
  public MBookImagesDAONewRoom mBookImagesDAONewRoom() {
    if (_mBookImagesDAONewRoom != null) {
      return _mBookImagesDAONewRoom;
    } else {
      synchronized(this) {
        if(_mBookImagesDAONewRoom == null) {
          _mBookImagesDAONewRoom = new MBookImagesDAONewRoom_Impl(this);
        }
        return _mBookImagesDAONewRoom;
      }
    }
  }

  @Override
  public MilestoneReadStatusDAORoom milestoneReadStatusDAORoom() {
    if (_milestoneReadStatusDAORoom != null) {
      return _milestoneReadStatusDAORoom;
    } else {
      synchronized(this) {
        if(_milestoneReadStatusDAORoom == null) {
          _milestoneReadStatusDAORoom = new MilestoneReadStatusDAORoom_Impl(this);
        }
        return _milestoneReadStatusDAORoom;
      }
    }
  }

  @Override
  public SMSDAORoom smsdaoRoom() {
    if (_sMSDAORoom != null) {
      return _sMSDAORoom;
    } else {
      synchronized(this) {
        if(_sMSDAORoom == null) {
          _sMSDAORoom = new SMSDAORoom_Impl(this);
        }
        return _sMSDAORoom;
      }
    }
  }

  @Override
  public AreaDAORoom areaDAORoom() {
    if (_areaDAORoom != null) {
      return _areaDAORoom;
    } else {
      synchronized(this) {
        if(_areaDAORoom == null) {
          _areaDAORoom = new AreaDAORoom_Impl(this);
        }
        return _areaDAORoom;
      }
    }
  }

  @Override
  public PartialAdhocMBookImagesDAONewRoom partialAdhocMBookImagesDAONewRoom() {
    if (_partialAdhocMBookImagesDAONewRoom != null) {
      return _partialAdhocMBookImagesDAONewRoom;
    } else {
      synchronized(this) {
        if(_partialAdhocMBookImagesDAONewRoom == null) {
          _partialAdhocMBookImagesDAONewRoom = new PartialAdhocMBookImagesDAONewRoom_Impl(this);
        }
        return _partialAdhocMBookImagesDAONewRoom;
      }
    }
  }

  @Override
  public PartialAdhocDeviationDAONewRoom partialAdhocDeviationDAONewRoom() {
    if (_partialAdhocDeviationDAONewRoom != null) {
      return _partialAdhocDeviationDAONewRoom;
    } else {
      synchronized(this) {
        if(_partialAdhocDeviationDAONewRoom == null) {
          _partialAdhocDeviationDAONewRoom = new PartialAdhocDeviationDAONewRoom_Impl(this);
        }
        return _partialAdhocDeviationDAONewRoom;
      }
    }
  }

  @Override
  public AdhocMBookImagesDAONewRooom adhocMBookImagesDAONewRooom() {
    if (_adhocMBookImagesDAONewRooom != null) {
      return _adhocMBookImagesDAONewRooom;
    } else {
      synchronized(this) {
        if(_adhocMBookImagesDAONewRooom == null) {
          _adhocMBookImagesDAONewRooom = new AdhocMBookImagesDAONewRooom_Impl(this);
        }
        return _adhocMBookImagesDAONewRooom;
      }
    }
  }

  @Override
  public WorkFunctonariesRoomDAO workFunctionariesDao() {
    if (_workFunctonariesRoomDAO != null) {
      return _workFunctonariesRoomDAO;
    } else {
      synchronized(this) {
        if(_workFunctonariesRoomDAO == null) {
          _workFunctonariesRoomDAO = new WorkFunctonariesRoomDAO_Impl(this);
        }
        return _workFunctonariesRoomDAO;
      }
    }
  }

  @Override
  public WorkRoomDAO workDAO() {
    if (_workRoomDAO != null) {
      return _workRoomDAO;
    } else {
      synchronized(this) {
        if(_workRoomDAO == null) {
          _workRoomDAO = new WorkRoomDAO_Impl(this);
        }
        return _workRoomDAO;
      }
    }
  }

  @Override
  public ModeOfAllotementRoomDAO modeOfAllotementRoomDAO() {
    if (_modeOfAllotementRoomDAO != null) {
      return _modeOfAllotementRoomDAO;
    } else {
      synchronized(this) {
        if(_modeOfAllotementRoomDAO == null) {
          _modeOfAllotementRoomDAO = new ModeOfAllotementRoomDAO_Impl(this);
        }
        return _modeOfAllotementRoomDAO;
      }
    }
  }

  @Override
  public SchemesRoomDao schemesRoomDao() {
    if (_schemesRoomDao != null) {
      return _schemesRoomDao;
    } else {
      synchronized(this) {
        if(_schemesRoomDao == null) {
          _schemesRoomDao = new SchemesRoomDao_Impl(this);
        }
        return _schemesRoomDao;
      }
    }
  }

  @Override
  public MilestoneChecklistDaoRoom milestoneChecklistDaoRoom() {
    if (_milestoneChecklistDaoRoom != null) {
      return _milestoneChecklistDaoRoom;
    } else {
      synchronized(this) {
        if(_milestoneChecklistDaoRoom == null) {
          _milestoneChecklistDaoRoom = new MilestoneChecklistDaoRoom_Impl(this);
        }
        return _milestoneChecklistDaoRoom;
      }
    }
  }

  @Override
  public ClientRoomDao clientRoomDao() {
    if (_clientRoomDao != null) {
      return _clientRoomDao;
    } else {
      synchronized(this) {
        if(_clientRoomDao == null) {
          _clientRoomDao = new ClientRoomDao_Impl(this);
        }
        return _clientRoomDao;
      }
    }
  }

  @Override
  public IpwaListRoomDao ipwaListRoomDao() {
    if (_ipwaListRoomDao != null) {
      return _ipwaListRoomDao;
    } else {
      synchronized(this) {
        if(_ipwaListRoomDao == null) {
          _ipwaListRoomDao = new IpwaListRoomDao_Impl(this);
        }
        return _ipwaListRoomDao;
      }
    }
  }

  @Override
  public MileStoneDAORoom mileStoneDAORoom() {
    if (_mileStoneDAORoom != null) {
      return _mileStoneDAORoom;
    } else {
      synchronized(this) {
        if(_mileStoneDAORoom == null) {
          _mileStoneDAORoom = new MileStoneDAORoom_Impl(this);
        }
        return _mileStoneDAORoom;
      }
    }
  }

  @Override
  public MilestoneBOQDAORoom milestoneBOQDAORoom() {
    if (_milestoneBOQDAORoom != null) {
      return _milestoneBOQDAORoom;
    } else {
      synchronized(this) {
        if(_milestoneBOQDAORoom == null) {
          _milestoneBOQDAORoom = new MilestoneBOQDAORoom_Impl(this);
        }
        return _milestoneBOQDAORoom;
      }
    }
  }

  @Override
  public WorkStageRoomDao workStageRoomDao() {
    if (_workStageRoomDao != null) {
      return _workStageRoomDao;
    } else {
      synchronized(this) {
        if(_workStageRoomDao == null) {
          _workStageRoomDao = new WorkStageRoomDao_Impl(this);
        }
        return _workStageRoomDao;
      }
    }
  }

  @Override
  public ContractorRoomDAO contractorRoomDAO() {
    if (_contractorRoomDAO != null) {
      return _contractorRoomDAO;
    } else {
      synchronized(this) {
        if(_contractorRoomDAO == null) {
          _contractorRoomDAO = new ContractorRoomDAO_Impl(this);
        }
        return _contractorRoomDAO;
      }
    }
  }

  @Override
  public UnapprovedBOQRoomDAO unapprovedBOQRoomDAO() {
    if (_unapprovedBOQRoomDAO != null) {
      return _unapprovedBOQRoomDAO;
    } else {
      synchronized(this) {
        if(_unapprovedBOQRoomDAO == null) {
          _unapprovedBOQRoomDAO = new UnapprovedBOQRoomDAO_Impl(this);
        }
        return _unapprovedBOQRoomDAO;
      }
    }
  }

  @Override
  public UomRoomDao uomRoomDao() {
    if (_uomRoomDao != null) {
      return _uomRoomDao;
    } else {
      synchronized(this) {
        if(_uomRoomDao == null) {
          _uomRoomDao = new UomRoomDao_Impl(this);
        }
        return _uomRoomDao;
      }
    }
  }

  @Override
  public MBookHierarchyRoomDAO mBookHierarchyDAO() {
    if (_mBookHierarchyRoomDAO != null) {
      return _mBookHierarchyRoomDAO;
    } else {
      synchronized(this) {
        if(_mBookHierarchyRoomDAO == null) {
          _mBookHierarchyRoomDAO = new MBookHierarchyRoomDAO_Impl(this);
        }
        return _mBookHierarchyRoomDAO;
      }
    }
  }

  @Override
  public MBookRecordingRoomDAO mBookRecordingDAO() {
    if (_mBookRecordingRoomDAO != null) {
      return _mBookRecordingRoomDAO;
    } else {
      synchronized(this) {
        if(_mBookRecordingRoomDAO == null) {
          _mBookRecordingRoomDAO = new MBookRecordingRoomDAO_Impl(this);
        }
        return _mBookRecordingRoomDAO;
      }
    }
  }

  @Override
  public PartialAdhocMBookImagesRoomDAO partialAdhocMBookImagesDAO() {
    if (_partialAdhocMBookImagesRoomDAO != null) {
      return _partialAdhocMBookImagesRoomDAO;
    } else {
      synchronized(this) {
        if(_partialAdhocMBookImagesRoomDAO == null) {
          _partialAdhocMBookImagesRoomDAO = new PartialAdhocMBookImagesRoomDAO_Impl(this);
        }
        return _partialAdhocMBookImagesRoomDAO;
      }
    }
  }

  @Override
  public PartialAdhocBOQMeasurementRoomDAO partialAdhocBOQMeasurementRDAO() {
    if (_partialAdhocBOQMeasurementRoomDAO != null) {
      return _partialAdhocBOQMeasurementRoomDAO;
    } else {
      synchronized(this) {
        if(_partialAdhocBOQMeasurementRoomDAO == null) {
          _partialAdhocBOQMeasurementRoomDAO = new PartialAdhocBOQMeasurementRoomDAO_Impl(this);
        }
        return _partialAdhocBOQMeasurementRoomDAO;
      }
    }
  }

  @Override
  public PartialAdhocMeasurementRoomDAO partialAdhocMeasurementDAO() {
    if (_partialAdhocMeasurementRoomDAO != null) {
      return _partialAdhocMeasurementRoomDAO;
    } else {
      synchronized(this) {
        if(_partialAdhocMeasurementRoomDAO == null) {
          _partialAdhocMeasurementRoomDAO = new PartialAdhocMeasurementRoomDAO_Impl(this);
        }
        return _partialAdhocMeasurementRoomDAO;
      }
    }
  }

  @Override
  public InceptionLocationRoomDAO inceptionLocationDAO() {
    if (_inceptionLocationRoomDAO != null) {
      return _inceptionLocationRoomDAO;
    } else {
      synchronized(this) {
        if(_inceptionLocationRoomDAO == null) {
          _inceptionLocationRoomDAO = new InceptionLocationRoomDAO_Impl(this);
        }
        return _inceptionLocationRoomDAO;
      }
    }
  }

  @Override
  public AddedToWatchlistRoomDao addedToWatchlistRoomDao() {
    if (_addedToWatchlistRoomDao != null) {
      return _addedToWatchlistRoomDao;
    } else {
      synchronized(this) {
        if(_addedToWatchlistRoomDao == null) {
          _addedToWatchlistRoomDao = new AddedToWatchlistRoomDao_Impl(this);
        }
        return _addedToWatchlistRoomDao;
      }
    }
  }

  @Override
  public InceptionImagesRoomDAO inceptionImagesDAO() {
    if (_inceptionImagesRoomDAO != null) {
      return _inceptionImagesRoomDAO;
    } else {
      synchronized(this) {
        if(_inceptionImagesRoomDAO == null) {
          _inceptionImagesRoomDAO = new InceptionImagesRoomDAO_Impl(this);
        }
        return _inceptionImagesRoomDAO;
      }
    }
  }

  @Override
  public ULBDAORoom ulbdaoRoom() {
    if (_uLBDAORoom != null) {
      return _uLBDAORoom;
    } else {
      synchronized(this) {
        if(_uLBDAORoom == null) {
          _uLBDAORoom = new ULBDAORoom_Impl(this);
        }
        return _uLBDAORoom;
      }
    }
  }

  @Override
  public RequisitionFunctinariesDAORoom requisitionFunctinariesDAORoom() {
    if (_requisitionFunctinariesDAORoom != null) {
      return _requisitionFunctinariesDAORoom;
    } else {
      synchronized(this) {
        if(_requisitionFunctinariesDAORoom == null) {
          _requisitionFunctinariesDAORoom = new RequisitionFunctinariesDAORoom_Impl(this);
        }
        return _requisitionFunctinariesDAORoom;
      }
    }
  }

  @Override
  public RequisitionDAORoom requisitionDAORoom() {
    if (_requisitionDAORoom != null) {
      return _requisitionDAORoom;
    } else {
      synchronized(this) {
        if(_requisitionDAORoom == null) {
          _requisitionDAORoom = new RequisitionDAORoom_Impl(this);
        }
        return _requisitionDAORoom;
      }
    }
  }

  @Override
  public DraftCommentsDAORoom draftCommentsDAORoom() {
    if (_draftCommentsDAORoom != null) {
      return _draftCommentsDAORoom;
    } else {
      synchronized(this) {
        if(_draftCommentsDAORoom == null) {
          _draftCommentsDAORoom = new DraftCommentsDAORoom_Impl(this);
        }
        return _draftCommentsDAORoom;
      }
    }
  }

  @Override
  public FunctionariesDAORoom functionariesDAORoom() {
    if (_functionariesDAORoom != null) {
      return _functionariesDAORoom;
    } else {
      synchronized(this) {
        if(_functionariesDAORoom == null) {
          _functionariesDAORoom = new FunctionariesDAORoom_Impl(this);
        }
        return _functionariesDAORoom;
      }
    }
  }

  @Override
  public MeasurementDAONewRoom measurementDAONewRoom() {
    if (_measurementDAONewRoom != null) {
      return _measurementDAONewRoom;
    } else {
      synchronized(this) {
        if(_measurementDAONewRoom == null) {
          _measurementDAONewRoom = new MeasurementDAONewRoom_Impl(this);
        }
        return _measurementDAONewRoom;
      }
    }
  }

  @Override
  public BOQMeasurementDAONewRoom boqMeasurementDAONewRoom() {
    if (_bOQMeasurementDAONewRoom != null) {
      return _bOQMeasurementDAONewRoom;
    } else {
      synchronized(this) {
        if(_bOQMeasurementDAONewRoom == null) {
          _bOQMeasurementDAONewRoom = new BOQMeasurementDAONewRoom_Impl(this);
        }
        return _bOQMeasurementDAONewRoom;
      }
    }
  }

  @Override
  public AdhocMeasurementDAORoom adhocMeasurementDAORoom() {
    if (_adhocMeasurementDAORoom != null) {
      return _adhocMeasurementDAORoom;
    } else {
      synchronized(this) {
        if(_adhocMeasurementDAORoom == null) {
          _adhocMeasurementDAORoom = new AdhocMeasurementDAORoom_Impl(this);
        }
        return _adhocMeasurementDAORoom;
      }
    }
  }

  @Override
  public AdhocDeviationDAONewRoom adhocDeviationDAONewRoom() {
    if (_adhocDeviationDAONewRoom != null) {
      return _adhocDeviationDAONewRoom;
    } else {
      synchronized(this) {
        if(_adhocDeviationDAONewRoom == null) {
          _adhocDeviationDAONewRoom = new AdhocDeviationDAONewRoom_Impl(this);
        }
        return _adhocDeviationDAONewRoom;
      }
    }
  }

  @Override
  public PartialDeviationDAONewRoom partialDeviationDAONewRoom() {
    if (_partialDeviationDAONewRoom != null) {
      return _partialDeviationDAONewRoom;
    } else {
      synchronized(this) {
        if(_partialDeviationDAONewRoom == null) {
          _partialDeviationDAONewRoom = new PartialDeviationDAONewRoom_Impl(this);
        }
        return _partialDeviationDAONewRoom;
      }
    }
  }

  @Override
  public PartialMeasurementDAORoom partialMeasurementDAORoom() {
    if (_partialMeasurementDAORoom != null) {
      return _partialMeasurementDAORoom;
    } else {
      synchronized(this) {
        if(_partialMeasurementDAORoom == null) {
          _partialMeasurementDAORoom = new PartialMeasurementDAORoom_Impl(this);
        }
        return _partialMeasurementDAORoom;
      }
    }
  }

  @Override
  public PartialBOQMeasurementDAONewRoom partialBOQMeasurementDAONewRoom() {
    if (_partialBOQMeasurementDAONewRoom != null) {
      return _partialBOQMeasurementDAONewRoom;
    } else {
      synchronized(this) {
        if(_partialBOQMeasurementDAONewRoom == null) {
          _partialBOQMeasurementDAONewRoom = new PartialBOQMeasurementDAONewRoom_Impl(this);
        }
        return _partialBOQMeasurementDAONewRoom;
      }
    }
  }

  @Override
  public PartialMBookRecordingDAONewRoom partialMBookRecordingDAONewRoom() {
    if (_partialMBookRecordingDAONewRoom != null) {
      return _partialMBookRecordingDAONewRoom;
    } else {
      synchronized(this) {
        if(_partialMBookRecordingDAONewRoom == null) {
          _partialMBookRecordingDAONewRoom = new PartialMBookRecordingDAONewRoom_Impl(this);
        }
        return _partialMBookRecordingDAONewRoom;
      }
    }
  }

  @Override
  public UnreadCountDAORoom unreadCountDAORoom() {
    if (_unreadCountDAORoom != null) {
      return _unreadCountDAORoom;
    } else {
      synchronized(this) {
        if(_unreadCountDAORoom == null) {
          _unreadCountDAORoom = new UnreadCountDAORoom_Impl(this);
        }
        return _unreadCountDAORoom;
      }
    }
  }

  @Override
  public MBookRecordingRoomDAONew mBookRecordingRoomDAONew() {
    if (_mBookRecordingRoomDAONew != null) {
      return _mBookRecordingRoomDAONew;
    } else {
      synchronized(this) {
        if(_mBookRecordingRoomDAONew == null) {
          _mBookRecordingRoomDAONew = new MBookRecordingRoomDAONew_Impl(this);
        }
        return _mBookRecordingRoomDAONew;
      }
    }
  }

  @Override
  public BOQRoomDao boqRoomDao() {
    if (_bOQRoomDao != null) {
      return _bOQRoomDao;
    } else {
      synchronized(this) {
        if(_bOQRoomDao == null) {
          _bOQRoomDao = new BOQRoomDao_Impl(this);
        }
        return _bOQRoomDao;
      }
    }
  }

  @Override
  public PartialMBookImagesRoomDAONew partialMBookImagesRoomDAONew() {
    if (_partialMBookImagesRoomDAONew != null) {
      return _partialMBookImagesRoomDAONew;
    } else {
      synchronized(this) {
        if(_partialMBookImagesRoomDAONew == null) {
          _partialMBookImagesRoomDAONew = new PartialMBookImagesRoomDAONew_Impl(this);
        }
        return _partialMBookImagesRoomDAONew;
      }
    }
  }

  @Override
  public SMSDeliveryRoomDAO smsDeliveryRoomDAO() {
    if (_sMSDeliveryRoomDAO != null) {
      return _sMSDeliveryRoomDAO;
    } else {
      synchronized(this) {
        if(_sMSDeliveryRoomDAO == null) {
          _sMSDeliveryRoomDAO = new SMSDeliveryRoomDAO_Impl(this);
        }
        return _sMSDeliveryRoomDAO;
      }
    }
  }
}
