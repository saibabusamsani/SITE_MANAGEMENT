package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.WorkRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class WorkRoomDAO_Impl implements WorkRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfWorkRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfWorkRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllWorks;

  private final SharedSQLiteStatement __preparedStmtOfDeleteWorkById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteWorkByWorkIdentififcationNumber;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAddToWatchList;

  public WorkRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorkRoomEntity = new EntityInsertionAdapter<WorkRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `work`(`_id`,`workId`,`ulbId`,`createdAt`,`workOrderNumber`,`workIdentificationNumber`,`contractorCode`,`agreementDate`,`agreementAmount`,`securityDeposit`,`tenderPercentage`,`contractPeriod`,`defectLiabilityPeriod`,`engineerInChargeFirstName`,`engineerInChargeLastName`,`engineerInChargeDesignation`,`statusId`,`statusName`,`wardCode`,`cancellationReason`,`cancellationRemarks`,`emd2`,`contractPeriodInString`,`asdAmount`,`emd1Amount`,`lineEstimateNumber`,`department`,`subject`,`ward`,`locality`,`natureOfWork`,`workType`,`workTypeId`,`modeOfAllotment`,`latitude`,`longitude`,`addedToWatchlist`,`mbookCreated`,`adminSanctionNumber`,`adminSanctionDate`,`adminSanctionBy`,`technicalSanctionNumber`,`technicalSanctionDate`,`technicalSanctionBy`,`workProgressPercentage`,`initialInspectionCompleted`,`agreementNumber`,`estimatedContractValue`,`inMBookHierarchy`,`mainCategory`,`mainCategoryId`,`estimateAmount`,`areFortNightsCreated`,`isActive`,`isRetendered`,`isFinalBillGenerated`,`recommendedBy`,`parentWinCode`,`parentWorkName`,`skipAgreement`,`isMigratedFromTransitional`,`migrationStage`,`areas`,`functionariesData`,`adminSanctionAmount`,`technicalSanctionAmount`,`scheme`,`subScheme`,`startDate`,`endDate`,`contractorName`,`fileNumber`,`billType`,`udAsnDate`,`udAsnFile`,`yearOfSanction`,`udAsnAmount`,`udAsnNumber`,`udAsnDescription`,`performanceGuranteeAmount`,`bankGuranteeAmount`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkId());
        }
        if (value.getUlbId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getUlbId());
        }
        stmt.bindLong(4, value.getCreatedAt());
        if (value.getWorkOrderNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getWorkOrderNumber());
        }
        if (value.getWorkIdentificationNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getWorkIdentificationNumber());
        }
        if (value.getContractorCode() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getContractorCode());
        }
        stmt.bindLong(8, value.getAgreementDate());
        stmt.bindDouble(9, value.getAgreementAmount());
        stmt.bindDouble(10, value.getSecurityDeposit());
        stmt.bindDouble(11, value.getTenderPercentage());
        stmt.bindLong(12, value.getContractPeriod());
        stmt.bindDouble(13, value.getDefectLiabilityPeriod());
        if (value.getEngineerInChargeFirstName() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getEngineerInChargeFirstName());
        }
        if (value.getEngineerInChargeLastName() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getEngineerInChargeLastName());
        }
        if (value.getEngineerInChargeDesignation() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getEngineerInChargeDesignation());
        }
        stmt.bindLong(17, value.getStatusId());
        if (value.getStatusName() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getStatusName());
        }
        if (value.getWardCode() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getWardCode());
        }
        if (value.getCancellationReason() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getCancellationReason());
        }
        if (value.getCancellationRemarks() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getCancellationRemarks());
        }
        stmt.bindDouble(22, value.getEmd2());
        if (value.getContractPeriodInString() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getContractPeriodInString());
        }
        stmt.bindDouble(24, value.getAsdAmount());
        stmt.bindDouble(25, value.getEmd1Amount());
        if (value.getLineEstimateNumber() == null) {
          stmt.bindNull(26);
        } else {
          stmt.bindString(26, value.getLineEstimateNumber());
        }
        if (value.getDepartment() == null) {
          stmt.bindNull(27);
        } else {
          stmt.bindString(27, value.getDepartment());
        }
        if (value.getSubject() == null) {
          stmt.bindNull(28);
        } else {
          stmt.bindString(28, value.getSubject());
        }
        if (value.getWard() == null) {
          stmt.bindNull(29);
        } else {
          stmt.bindString(29, value.getWard());
        }
        if (value.getLocality() == null) {
          stmt.bindNull(30);
        } else {
          stmt.bindString(30, value.getLocality());
        }
        if (value.getNatureOfWork() == null) {
          stmt.bindNull(31);
        } else {
          stmt.bindString(31, value.getNatureOfWork());
        }
        if (value.getWorkType() == null) {
          stmt.bindNull(32);
        } else {
          stmt.bindString(32, value.getWorkType());
        }
        if (value.getWorkTypeId() == null) {
          stmt.bindNull(33);
        } else {
          stmt.bindString(33, value.getWorkTypeId());
        }
        if (value.getModeOfAllotment() == null) {
          stmt.bindNull(34);
        } else {
          stmt.bindString(34, value.getModeOfAllotment());
        }
        stmt.bindDouble(35, value.getLatitude());
        stmt.bindDouble(36, value.getLongitude());
        stmt.bindLong(37, value.getAddedToWatchlist());
        stmt.bindLong(38, value.getMbookCreated());
        if (value.getAdminSanctionNumber() == null) {
          stmt.bindNull(39);
        } else {
          stmt.bindString(39, value.getAdminSanctionNumber());
        }
        stmt.bindLong(40, value.getAdminSanctionDate());
        if (value.getAdminSanctionBy() == null) {
          stmt.bindNull(41);
        } else {
          stmt.bindString(41, value.getAdminSanctionBy());
        }
        if (value.getTechnicalSanctionNumber() == null) {
          stmt.bindNull(42);
        } else {
          stmt.bindString(42, value.getTechnicalSanctionNumber());
        }
        stmt.bindLong(43, value.getTechnicalSanctionDate());
        if (value.getTechnicalSanctionBy() == null) {
          stmt.bindNull(44);
        } else {
          stmt.bindString(44, value.getTechnicalSanctionBy());
        }
        stmt.bindDouble(45, value.getWorkProgressPercentage());
        stmt.bindLong(46, value.getInitialInspectionCompleted());
        if (value.getAgreementNumber() == null) {
          stmt.bindNull(47);
        } else {
          stmt.bindString(47, value.getAgreementNumber());
        }
        stmt.bindDouble(48, value.getEstimatedContractValue());
        stmt.bindLong(49, value.getInMBookHierarchy());
        if (value.getMainCategory() == null) {
          stmt.bindNull(50);
        } else {
          stmt.bindString(50, value.getMainCategory());
        }
        if (value.getMainCategoryId() == null) {
          stmt.bindNull(51);
        } else {
          stmt.bindString(51, value.getMainCategoryId());
        }
        stmt.bindDouble(52, value.getEstimateAmount());
        stmt.bindLong(53, value.getAreFortNightsCreated());
        stmt.bindLong(54, value.getIsActive());
        stmt.bindLong(55, value.getIsRetendered());
        stmt.bindLong(56, value.getIsFinalBillGenerated());
        if (value.getRecommendedBy() == null) {
          stmt.bindNull(57);
        } else {
          stmt.bindString(57, value.getRecommendedBy());
        }
        if (value.getParentWinCode() == null) {
          stmt.bindNull(58);
        } else {
          stmt.bindString(58, value.getParentWinCode());
        }
        if (value.getParentWorkName() == null) {
          stmt.bindNull(59);
        } else {
          stmt.bindString(59, value.getParentWorkName());
        }
        stmt.bindLong(60, value.getSkipAgreement());
        stmt.bindLong(61, value.getIsMigratedFromTransitional());
        if (value.getMigrationStage() == null) {
          stmt.bindNull(62);
        } else {
          stmt.bindString(62, value.getMigrationStage());
        }
        if (value.getAreas() == null) {
          stmt.bindNull(63);
        } else {
          stmt.bindString(63, value.getAreas());
        }
        if (value.getFunctionariesData() == null) {
          stmt.bindNull(64);
        } else {
          stmt.bindString(64, value.getFunctionariesData());
        }
        stmt.bindDouble(65, value.getAdminSanctionAmount());
        stmt.bindDouble(66, value.getTechnicalSanctionAmount());
        if (value.getScheme() == null) {
          stmt.bindNull(67);
        } else {
          stmt.bindString(67, value.getScheme());
        }
        if (value.getSubScheme() == null) {
          stmt.bindNull(68);
        } else {
          stmt.bindString(68, value.getSubScheme());
        }
        stmt.bindLong(69, value.getStartDate());
        stmt.bindLong(70, value.getEndDate());
        if (value.getContractorName() == null) {
          stmt.bindNull(71);
        } else {
          stmt.bindString(71, value.getContractorName());
        }
        if (value.getFileNumber() == null) {
          stmt.bindNull(72);
        } else {
          stmt.bindString(72, value.getFileNumber());
        }
        if (value.getBillType() == null) {
          stmt.bindNull(73);
        } else {
          stmt.bindString(73, value.getBillType());
        }
        stmt.bindLong(74, value.getUdAsnDate());
        if (value.getUdAsnFile() == null) {
          stmt.bindNull(75);
        } else {
          stmt.bindString(75, value.getUdAsnFile());
        }
        if (value.getYearOfSanction() == null) {
          stmt.bindNull(76);
        } else {
          stmt.bindString(76, value.getYearOfSanction());
        }
        stmt.bindDouble(77, value.getUdAsnAmount());
        if (value.getUdAsnNumber() == null) {
          stmt.bindNull(78);
        } else {
          stmt.bindString(78, value.getUdAsnNumber());
        }
        if (value.getUdAsnDescription() == null) {
          stmt.bindNull(79);
        } else {
          stmt.bindString(79, value.getUdAsnDescription());
        }
        stmt.bindDouble(80, value.getPerformanceGuranteeAmount());
        stmt.bindDouble(81, value.getBankGuranteeAmount());
      }
    };
    this.__updateAdapterOfWorkRoomEntity = new EntityDeletionOrUpdateAdapter<WorkRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `work` SET `_id` = ?,`workId` = ?,`ulbId` = ?,`createdAt` = ?,`workOrderNumber` = ?,`workIdentificationNumber` = ?,`contractorCode` = ?,`agreementDate` = ?,`agreementAmount` = ?,`securityDeposit` = ?,`tenderPercentage` = ?,`contractPeriod` = ?,`defectLiabilityPeriod` = ?,`engineerInChargeFirstName` = ?,`engineerInChargeLastName` = ?,`engineerInChargeDesignation` = ?,`statusId` = ?,`statusName` = ?,`wardCode` = ?,`cancellationReason` = ?,`cancellationRemarks` = ?,`emd2` = ?,`contractPeriodInString` = ?,`asdAmount` = ?,`emd1Amount` = ?,`lineEstimateNumber` = ?,`department` = ?,`subject` = ?,`ward` = ?,`locality` = ?,`natureOfWork` = ?,`workType` = ?,`workTypeId` = ?,`modeOfAllotment` = ?,`latitude` = ?,`longitude` = ?,`addedToWatchlist` = ?,`mbookCreated` = ?,`adminSanctionNumber` = ?,`adminSanctionDate` = ?,`adminSanctionBy` = ?,`technicalSanctionNumber` = ?,`technicalSanctionDate` = ?,`technicalSanctionBy` = ?,`workProgressPercentage` = ?,`initialInspectionCompleted` = ?,`agreementNumber` = ?,`estimatedContractValue` = ?,`inMBookHierarchy` = ?,`mainCategory` = ?,`mainCategoryId` = ?,`estimateAmount` = ?,`areFortNightsCreated` = ?,`isActive` = ?,`isRetendered` = ?,`isFinalBillGenerated` = ?,`recommendedBy` = ?,`parentWinCode` = ?,`parentWorkName` = ?,`skipAgreement` = ?,`isMigratedFromTransitional` = ?,`migrationStage` = ?,`areas` = ?,`functionariesData` = ?,`adminSanctionAmount` = ?,`technicalSanctionAmount` = ?,`scheme` = ?,`subScheme` = ?,`startDate` = ?,`endDate` = ?,`contractorName` = ?,`fileNumber` = ?,`billType` = ?,`udAsnDate` = ?,`udAsnFile` = ?,`yearOfSanction` = ?,`udAsnAmount` = ?,`udAsnNumber` = ?,`udAsnDescription` = ?,`performanceGuranteeAmount` = ?,`bankGuranteeAmount` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkId());
        }
        if (value.getUlbId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getUlbId());
        }
        stmt.bindLong(4, value.getCreatedAt());
        if (value.getWorkOrderNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getWorkOrderNumber());
        }
        if (value.getWorkIdentificationNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getWorkIdentificationNumber());
        }
        if (value.getContractorCode() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getContractorCode());
        }
        stmt.bindLong(8, value.getAgreementDate());
        stmt.bindDouble(9, value.getAgreementAmount());
        stmt.bindDouble(10, value.getSecurityDeposit());
        stmt.bindDouble(11, value.getTenderPercentage());
        stmt.bindLong(12, value.getContractPeriod());
        stmt.bindDouble(13, value.getDefectLiabilityPeriod());
        if (value.getEngineerInChargeFirstName() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getEngineerInChargeFirstName());
        }
        if (value.getEngineerInChargeLastName() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getEngineerInChargeLastName());
        }
        if (value.getEngineerInChargeDesignation() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getEngineerInChargeDesignation());
        }
        stmt.bindLong(17, value.getStatusId());
        if (value.getStatusName() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getStatusName());
        }
        if (value.getWardCode() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getWardCode());
        }
        if (value.getCancellationReason() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getCancellationReason());
        }
        if (value.getCancellationRemarks() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getCancellationRemarks());
        }
        stmt.bindDouble(22, value.getEmd2());
        if (value.getContractPeriodInString() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getContractPeriodInString());
        }
        stmt.bindDouble(24, value.getAsdAmount());
        stmt.bindDouble(25, value.getEmd1Amount());
        if (value.getLineEstimateNumber() == null) {
          stmt.bindNull(26);
        } else {
          stmt.bindString(26, value.getLineEstimateNumber());
        }
        if (value.getDepartment() == null) {
          stmt.bindNull(27);
        } else {
          stmt.bindString(27, value.getDepartment());
        }
        if (value.getSubject() == null) {
          stmt.bindNull(28);
        } else {
          stmt.bindString(28, value.getSubject());
        }
        if (value.getWard() == null) {
          stmt.bindNull(29);
        } else {
          stmt.bindString(29, value.getWard());
        }
        if (value.getLocality() == null) {
          stmt.bindNull(30);
        } else {
          stmt.bindString(30, value.getLocality());
        }
        if (value.getNatureOfWork() == null) {
          stmt.bindNull(31);
        } else {
          stmt.bindString(31, value.getNatureOfWork());
        }
        if (value.getWorkType() == null) {
          stmt.bindNull(32);
        } else {
          stmt.bindString(32, value.getWorkType());
        }
        if (value.getWorkTypeId() == null) {
          stmt.bindNull(33);
        } else {
          stmt.bindString(33, value.getWorkTypeId());
        }
        if (value.getModeOfAllotment() == null) {
          stmt.bindNull(34);
        } else {
          stmt.bindString(34, value.getModeOfAllotment());
        }
        stmt.bindDouble(35, value.getLatitude());
        stmt.bindDouble(36, value.getLongitude());
        stmt.bindLong(37, value.getAddedToWatchlist());
        stmt.bindLong(38, value.getMbookCreated());
        if (value.getAdminSanctionNumber() == null) {
          stmt.bindNull(39);
        } else {
          stmt.bindString(39, value.getAdminSanctionNumber());
        }
        stmt.bindLong(40, value.getAdminSanctionDate());
        if (value.getAdminSanctionBy() == null) {
          stmt.bindNull(41);
        } else {
          stmt.bindString(41, value.getAdminSanctionBy());
        }
        if (value.getTechnicalSanctionNumber() == null) {
          stmt.bindNull(42);
        } else {
          stmt.bindString(42, value.getTechnicalSanctionNumber());
        }
        stmt.bindLong(43, value.getTechnicalSanctionDate());
        if (value.getTechnicalSanctionBy() == null) {
          stmt.bindNull(44);
        } else {
          stmt.bindString(44, value.getTechnicalSanctionBy());
        }
        stmt.bindDouble(45, value.getWorkProgressPercentage());
        stmt.bindLong(46, value.getInitialInspectionCompleted());
        if (value.getAgreementNumber() == null) {
          stmt.bindNull(47);
        } else {
          stmt.bindString(47, value.getAgreementNumber());
        }
        stmt.bindDouble(48, value.getEstimatedContractValue());
        stmt.bindLong(49, value.getInMBookHierarchy());
        if (value.getMainCategory() == null) {
          stmt.bindNull(50);
        } else {
          stmt.bindString(50, value.getMainCategory());
        }
        if (value.getMainCategoryId() == null) {
          stmt.bindNull(51);
        } else {
          stmt.bindString(51, value.getMainCategoryId());
        }
        stmt.bindDouble(52, value.getEstimateAmount());
        stmt.bindLong(53, value.getAreFortNightsCreated());
        stmt.bindLong(54, value.getIsActive());
        stmt.bindLong(55, value.getIsRetendered());
        stmt.bindLong(56, value.getIsFinalBillGenerated());
        if (value.getRecommendedBy() == null) {
          stmt.bindNull(57);
        } else {
          stmt.bindString(57, value.getRecommendedBy());
        }
        if (value.getParentWinCode() == null) {
          stmt.bindNull(58);
        } else {
          stmt.bindString(58, value.getParentWinCode());
        }
        if (value.getParentWorkName() == null) {
          stmt.bindNull(59);
        } else {
          stmt.bindString(59, value.getParentWorkName());
        }
        stmt.bindLong(60, value.getSkipAgreement());
        stmt.bindLong(61, value.getIsMigratedFromTransitional());
        if (value.getMigrationStage() == null) {
          stmt.bindNull(62);
        } else {
          stmt.bindString(62, value.getMigrationStage());
        }
        if (value.getAreas() == null) {
          stmt.bindNull(63);
        } else {
          stmt.bindString(63, value.getAreas());
        }
        if (value.getFunctionariesData() == null) {
          stmt.bindNull(64);
        } else {
          stmt.bindString(64, value.getFunctionariesData());
        }
        stmt.bindDouble(65, value.getAdminSanctionAmount());
        stmt.bindDouble(66, value.getTechnicalSanctionAmount());
        if (value.getScheme() == null) {
          stmt.bindNull(67);
        } else {
          stmt.bindString(67, value.getScheme());
        }
        if (value.getSubScheme() == null) {
          stmt.bindNull(68);
        } else {
          stmt.bindString(68, value.getSubScheme());
        }
        stmt.bindLong(69, value.getStartDate());
        stmt.bindLong(70, value.getEndDate());
        if (value.getContractorName() == null) {
          stmt.bindNull(71);
        } else {
          stmt.bindString(71, value.getContractorName());
        }
        if (value.getFileNumber() == null) {
          stmt.bindNull(72);
        } else {
          stmt.bindString(72, value.getFileNumber());
        }
        if (value.getBillType() == null) {
          stmt.bindNull(73);
        } else {
          stmt.bindString(73, value.getBillType());
        }
        stmt.bindLong(74, value.getUdAsnDate());
        if (value.getUdAsnFile() == null) {
          stmt.bindNull(75);
        } else {
          stmt.bindString(75, value.getUdAsnFile());
        }
        if (value.getYearOfSanction() == null) {
          stmt.bindNull(76);
        } else {
          stmt.bindString(76, value.getYearOfSanction());
        }
        stmt.bindDouble(77, value.getUdAsnAmount());
        if (value.getUdAsnNumber() == null) {
          stmt.bindNull(78);
        } else {
          stmt.bindString(78, value.getUdAsnNumber());
        }
        if (value.getUdAsnDescription() == null) {
          stmt.bindNull(79);
        } else {
          stmt.bindString(79, value.getUdAsnDescription());
        }
        stmt.bindDouble(80, value.getPerformanceGuranteeAmount());
        stmt.bindDouble(81, value.getBankGuranteeAmount());
        stmt.bindLong(82, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllWorks = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM work";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteWorkById = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM work WHERE workId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteWorkByWorkIdentififcationNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM work WHERE workIdentificationNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateAddToWatchList = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE work SET addedToWatchlist = ? WHERE workIdentificationNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertWorks(List<WorkRoomEntity> works) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkRoomEntity.insert(works);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertWork(WorkRoomEntity work) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkRoomEntity.insert(work);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateWork(WorkRoomEntity work) {
    __db.beginTransaction();
    try {
      __updateAdapterOfWorkRoomEntity.handle(work);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllWorks() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllWorks.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllWorks.release(_stmt);
    }
  }

  @Override
  public void deleteWorkById(String workId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteWorkById.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (workId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteWorkById.release(_stmt);
    }
  }

  @Override
  public void deleteWorkByWorkIdentififcationNumber(String workIdentificationNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteWorkByWorkIdentififcationNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (workIdentificationNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workIdentificationNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteWorkByWorkIdentififcationNumber.release(_stmt);
    }
  }

  @Override
  public void updateAddToWatchList(int addedToWatchlist, String workIdentificationNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAddToWatchList.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, addedToWatchlist);
      _argIndex = 2;
      if (workIdentificationNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workIdentificationNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateAddToWatchList.release(_stmt);
    }
  }

  @Override
  public WorkRoomEntity getWorkByWorkIdentificationNumber(String workIdentificationNumber) {
    final String _sql = "SELECT * FROM work WHERE workIdentificationNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workIdentificationNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workIdentificationNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkOrderNumber = _cursor.getColumnIndexOrThrow("workOrderNumber");
      final int _cursorIndexOfWorkIdentificationNumber = _cursor.getColumnIndexOrThrow("workIdentificationNumber");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final int _cursorIndexOfAgreementDate = _cursor.getColumnIndexOrThrow("agreementDate");
      final int _cursorIndexOfAgreementAmount = _cursor.getColumnIndexOrThrow("agreementAmount");
      final int _cursorIndexOfSecurityDeposit = _cursor.getColumnIndexOrThrow("securityDeposit");
      final int _cursorIndexOfTenderPercentage = _cursor.getColumnIndexOrThrow("tenderPercentage");
      final int _cursorIndexOfContractPeriod = _cursor.getColumnIndexOrThrow("contractPeriod");
      final int _cursorIndexOfDefectLiabilityPeriod = _cursor.getColumnIndexOrThrow("defectLiabilityPeriod");
      final int _cursorIndexOfEngineerInChargeFirstName = _cursor.getColumnIndexOrThrow("engineerInChargeFirstName");
      final int _cursorIndexOfEngineerInChargeLastName = _cursor.getColumnIndexOrThrow("engineerInChargeLastName");
      final int _cursorIndexOfEngineerInChargeDesignation = _cursor.getColumnIndexOrThrow("engineerInChargeDesignation");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfStatusName = _cursor.getColumnIndexOrThrow("statusName");
      final int _cursorIndexOfWardCode = _cursor.getColumnIndexOrThrow("wardCode");
      final int _cursorIndexOfCancellationReason = _cursor.getColumnIndexOrThrow("cancellationReason");
      final int _cursorIndexOfCancellationRemarks = _cursor.getColumnIndexOrThrow("cancellationRemarks");
      final int _cursorIndexOfEmd2 = _cursor.getColumnIndexOrThrow("emd2");
      final int _cursorIndexOfContractPeriodInString = _cursor.getColumnIndexOrThrow("contractPeriodInString");
      final int _cursorIndexOfAsdAmount = _cursor.getColumnIndexOrThrow("asdAmount");
      final int _cursorIndexOfEmd1Amount = _cursor.getColumnIndexOrThrow("emd1Amount");
      final int _cursorIndexOfLineEstimateNumber = _cursor.getColumnIndexOrThrow("lineEstimateNumber");
      final int _cursorIndexOfDepartment = _cursor.getColumnIndexOrThrow("department");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWard = _cursor.getColumnIndexOrThrow("ward");
      final int _cursorIndexOfLocality = _cursor.getColumnIndexOrThrow("locality");
      final int _cursorIndexOfNatureOfWork = _cursor.getColumnIndexOrThrow("natureOfWork");
      final int _cursorIndexOfWorkType = _cursor.getColumnIndexOrThrow("workType");
      final int _cursorIndexOfWorkTypeId = _cursor.getColumnIndexOrThrow("workTypeId");
      final int _cursorIndexOfModeOfAllotment = _cursor.getColumnIndexOrThrow("modeOfAllotment");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfAddedToWatchlist = _cursor.getColumnIndexOrThrow("addedToWatchlist");
      final int _cursorIndexOfMbookCreated = _cursor.getColumnIndexOrThrow("mbookCreated");
      final int _cursorIndexOfAdminSanctionNumber = _cursor.getColumnIndexOrThrow("adminSanctionNumber");
      final int _cursorIndexOfAdminSanctionDate = _cursor.getColumnIndexOrThrow("adminSanctionDate");
      final int _cursorIndexOfAdminSanctionBy = _cursor.getColumnIndexOrThrow("adminSanctionBy");
      final int _cursorIndexOfTechnicalSanctionNumber = _cursor.getColumnIndexOrThrow("technicalSanctionNumber");
      final int _cursorIndexOfTechnicalSanctionDate = _cursor.getColumnIndexOrThrow("technicalSanctionDate");
      final int _cursorIndexOfTechnicalSanctionBy = _cursor.getColumnIndexOrThrow("technicalSanctionBy");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfInitialInspectionCompleted = _cursor.getColumnIndexOrThrow("initialInspectionCompleted");
      final int _cursorIndexOfAgreementNumber = _cursor.getColumnIndexOrThrow("agreementNumber");
      final int _cursorIndexOfEstimatedContractValue = _cursor.getColumnIndexOrThrow("estimatedContractValue");
      final int _cursorIndexOfInMBookHierarchy = _cursor.getColumnIndexOrThrow("inMBookHierarchy");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfEstimateAmount = _cursor.getColumnIndexOrThrow("estimateAmount");
      final int _cursorIndexOfAreFortNightsCreated = _cursor.getColumnIndexOrThrow("areFortNightsCreated");
      final int _cursorIndexOfIsActive = _cursor.getColumnIndexOrThrow("isActive");
      final int _cursorIndexOfIsRetendered = _cursor.getColumnIndexOrThrow("isRetendered");
      final int _cursorIndexOfIsFinalBillGenerated = _cursor.getColumnIndexOrThrow("isFinalBillGenerated");
      final int _cursorIndexOfRecommendedBy = _cursor.getColumnIndexOrThrow("recommendedBy");
      final int _cursorIndexOfParentWinCode = _cursor.getColumnIndexOrThrow("parentWinCode");
      final int _cursorIndexOfParentWorkName = _cursor.getColumnIndexOrThrow("parentWorkName");
      final int _cursorIndexOfSkipAgreement = _cursor.getColumnIndexOrThrow("skipAgreement");
      final int _cursorIndexOfIsMigratedFromTransitional = _cursor.getColumnIndexOrThrow("isMigratedFromTransitional");
      final int _cursorIndexOfMigrationStage = _cursor.getColumnIndexOrThrow("migrationStage");
      final int _cursorIndexOfAreas = _cursor.getColumnIndexOrThrow("areas");
      final int _cursorIndexOfFunctionariesData = _cursor.getColumnIndexOrThrow("functionariesData");
      final int _cursorIndexOfAdminSanctionAmount = _cursor.getColumnIndexOrThrow("adminSanctionAmount");
      final int _cursorIndexOfTechnicalSanctionAmount = _cursor.getColumnIndexOrThrow("technicalSanctionAmount");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfSubScheme = _cursor.getColumnIndexOrThrow("subScheme");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfBillType = _cursor.getColumnIndexOrThrow("billType");
      final int _cursorIndexOfUdAsnDate = _cursor.getColumnIndexOrThrow("udAsnDate");
      final int _cursorIndexOfUdAsnFile = _cursor.getColumnIndexOrThrow("udAsnFile");
      final int _cursorIndexOfYearOfSanction = _cursor.getColumnIndexOrThrow("yearOfSanction");
      final int _cursorIndexOfUdAsnAmount = _cursor.getColumnIndexOrThrow("udAsnAmount");
      final int _cursorIndexOfUdAsnNumber = _cursor.getColumnIndexOrThrow("udAsnNumber");
      final int _cursorIndexOfUdAsnDescription = _cursor.getColumnIndexOrThrow("udAsnDescription");
      final int _cursorIndexOfPerformanceGuranteeAmount = _cursor.getColumnIndexOrThrow("performanceGuranteeAmount");
      final int _cursorIndexOfBankGuranteeAmount = _cursor.getColumnIndexOrThrow("bankGuranteeAmount");
      final WorkRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new WorkRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _result.setWorkId(_tmpWorkId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _result.setUlbId(_tmpUlbId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpWorkOrderNumber;
        _tmpWorkOrderNumber = _cursor.getString(_cursorIndexOfWorkOrderNumber);
        _result.setWorkOrderNumber(_tmpWorkOrderNumber);
        final String _tmpWorkIdentificationNumber;
        _tmpWorkIdentificationNumber = _cursor.getString(_cursorIndexOfWorkIdentificationNumber);
        _result.setWorkIdentificationNumber(_tmpWorkIdentificationNumber);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _result.setContractorCode(_tmpContractorCode);
        final long _tmpAgreementDate;
        _tmpAgreementDate = _cursor.getLong(_cursorIndexOfAgreementDate);
        _result.setAgreementDate(_tmpAgreementDate);
        final double _tmpAgreementAmount;
        _tmpAgreementAmount = _cursor.getDouble(_cursorIndexOfAgreementAmount);
        _result.setAgreementAmount(_tmpAgreementAmount);
        final double _tmpSecurityDeposit;
        _tmpSecurityDeposit = _cursor.getDouble(_cursorIndexOfSecurityDeposit);
        _result.setSecurityDeposit(_tmpSecurityDeposit);
        final double _tmpTenderPercentage;
        _tmpTenderPercentage = _cursor.getDouble(_cursorIndexOfTenderPercentage);
        _result.setTenderPercentage(_tmpTenderPercentage);
        final int _tmpContractPeriod;
        _tmpContractPeriod = _cursor.getInt(_cursorIndexOfContractPeriod);
        _result.setContractPeriod(_tmpContractPeriod);
        final double _tmpDefectLiabilityPeriod;
        _tmpDefectLiabilityPeriod = _cursor.getDouble(_cursorIndexOfDefectLiabilityPeriod);
        _result.setDefectLiabilityPeriod(_tmpDefectLiabilityPeriod);
        final String _tmpEngineerInChargeFirstName;
        _tmpEngineerInChargeFirstName = _cursor.getString(_cursorIndexOfEngineerInChargeFirstName);
        _result.setEngineerInChargeFirstName(_tmpEngineerInChargeFirstName);
        final String _tmpEngineerInChargeLastName;
        _tmpEngineerInChargeLastName = _cursor.getString(_cursorIndexOfEngineerInChargeLastName);
        _result.setEngineerInChargeLastName(_tmpEngineerInChargeLastName);
        final String _tmpEngineerInChargeDesignation;
        _tmpEngineerInChargeDesignation = _cursor.getString(_cursorIndexOfEngineerInChargeDesignation);
        _result.setEngineerInChargeDesignation(_tmpEngineerInChargeDesignation);
        final int _tmpStatusId;
        _tmpStatusId = _cursor.getInt(_cursorIndexOfStatusId);
        _result.setStatusId(_tmpStatusId);
        final String _tmpStatusName;
        _tmpStatusName = _cursor.getString(_cursorIndexOfStatusName);
        _result.setStatusName(_tmpStatusName);
        final String _tmpWardCode;
        _tmpWardCode = _cursor.getString(_cursorIndexOfWardCode);
        _result.setWardCode(_tmpWardCode);
        final String _tmpCancellationReason;
        _tmpCancellationReason = _cursor.getString(_cursorIndexOfCancellationReason);
        _result.setCancellationReason(_tmpCancellationReason);
        final String _tmpCancellationRemarks;
        _tmpCancellationRemarks = _cursor.getString(_cursorIndexOfCancellationRemarks);
        _result.setCancellationRemarks(_tmpCancellationRemarks);
        final double _tmpEmd2;
        _tmpEmd2 = _cursor.getDouble(_cursorIndexOfEmd2);
        _result.setEmd2(_tmpEmd2);
        final String _tmpContractPeriodInString;
        _tmpContractPeriodInString = _cursor.getString(_cursorIndexOfContractPeriodInString);
        _result.setContractPeriodInString(_tmpContractPeriodInString);
        final double _tmpAsdAmount;
        _tmpAsdAmount = _cursor.getDouble(_cursorIndexOfAsdAmount);
        _result.setAsdAmount(_tmpAsdAmount);
        final double _tmpEmd1Amount;
        _tmpEmd1Amount = _cursor.getDouble(_cursorIndexOfEmd1Amount);
        _result.setEmd1Amount(_tmpEmd1Amount);
        final String _tmpLineEstimateNumber;
        _tmpLineEstimateNumber = _cursor.getString(_cursorIndexOfLineEstimateNumber);
        _result.setLineEstimateNumber(_tmpLineEstimateNumber);
        final String _tmpDepartment;
        _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
        _result.setDepartment(_tmpDepartment);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _result.setSubject(_tmpSubject);
        final String _tmpWard;
        _tmpWard = _cursor.getString(_cursorIndexOfWard);
        _result.setWard(_tmpWard);
        final String _tmpLocality;
        _tmpLocality = _cursor.getString(_cursorIndexOfLocality);
        _result.setLocality(_tmpLocality);
        final String _tmpNatureOfWork;
        _tmpNatureOfWork = _cursor.getString(_cursorIndexOfNatureOfWork);
        _result.setNatureOfWork(_tmpNatureOfWork);
        final String _tmpWorkType;
        _tmpWorkType = _cursor.getString(_cursorIndexOfWorkType);
        _result.setWorkType(_tmpWorkType);
        final String _tmpWorkTypeId;
        _tmpWorkTypeId = _cursor.getString(_cursorIndexOfWorkTypeId);
        _result.setWorkTypeId(_tmpWorkTypeId);
        final String _tmpModeOfAllotment;
        _tmpModeOfAllotment = _cursor.getString(_cursorIndexOfModeOfAllotment);
        _result.setModeOfAllotment(_tmpModeOfAllotment);
        final double _tmpLatitude;
        _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
        _result.setLatitude(_tmpLatitude);
        final double _tmpLongitude;
        _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
        _result.setLongitude(_tmpLongitude);
        final int _tmpAddedToWatchlist;
        _tmpAddedToWatchlist = _cursor.getInt(_cursorIndexOfAddedToWatchlist);
        _result.setAddedToWatchlist(_tmpAddedToWatchlist);
        final int _tmpMbookCreated;
        _tmpMbookCreated = _cursor.getInt(_cursorIndexOfMbookCreated);
        _result.setMbookCreated(_tmpMbookCreated);
        final String _tmpAdminSanctionNumber;
        _tmpAdminSanctionNumber = _cursor.getString(_cursorIndexOfAdminSanctionNumber);
        _result.setAdminSanctionNumber(_tmpAdminSanctionNumber);
        final long _tmpAdminSanctionDate;
        _tmpAdminSanctionDate = _cursor.getLong(_cursorIndexOfAdminSanctionDate);
        _result.setAdminSanctionDate(_tmpAdminSanctionDate);
        final String _tmpAdminSanctionBy;
        _tmpAdminSanctionBy = _cursor.getString(_cursorIndexOfAdminSanctionBy);
        _result.setAdminSanctionBy(_tmpAdminSanctionBy);
        final String _tmpTechnicalSanctionNumber;
        _tmpTechnicalSanctionNumber = _cursor.getString(_cursorIndexOfTechnicalSanctionNumber);
        _result.setTechnicalSanctionNumber(_tmpTechnicalSanctionNumber);
        final long _tmpTechnicalSanctionDate;
        _tmpTechnicalSanctionDate = _cursor.getLong(_cursorIndexOfTechnicalSanctionDate);
        _result.setTechnicalSanctionDate(_tmpTechnicalSanctionDate);
        final String _tmpTechnicalSanctionBy;
        _tmpTechnicalSanctionBy = _cursor.getString(_cursorIndexOfTechnicalSanctionBy);
        _result.setTechnicalSanctionBy(_tmpTechnicalSanctionBy);
        final double _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getDouble(_cursorIndexOfWorkProgressPercentage);
        _result.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final int _tmpInitialInspectionCompleted;
        _tmpInitialInspectionCompleted = _cursor.getInt(_cursorIndexOfInitialInspectionCompleted);
        _result.setInitialInspectionCompleted(_tmpInitialInspectionCompleted);
        final String _tmpAgreementNumber;
        _tmpAgreementNumber = _cursor.getString(_cursorIndexOfAgreementNumber);
        _result.setAgreementNumber(_tmpAgreementNumber);
        final double _tmpEstimatedContractValue;
        _tmpEstimatedContractValue = _cursor.getDouble(_cursorIndexOfEstimatedContractValue);
        _result.setEstimatedContractValue(_tmpEstimatedContractValue);
        final int _tmpInMBookHierarchy;
        _tmpInMBookHierarchy = _cursor.getInt(_cursorIndexOfInMBookHierarchy);
        _result.setInMBookHierarchy(_tmpInMBookHierarchy);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _result.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _result.setMainCategoryId(_tmpMainCategoryId);
        final double _tmpEstimateAmount;
        _tmpEstimateAmount = _cursor.getDouble(_cursorIndexOfEstimateAmount);
        _result.setEstimateAmount(_tmpEstimateAmount);
        final int _tmpAreFortNightsCreated;
        _tmpAreFortNightsCreated = _cursor.getInt(_cursorIndexOfAreFortNightsCreated);
        _result.setAreFortNightsCreated(_tmpAreFortNightsCreated);
        final int _tmpIsActive;
        _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
        _result.setIsActive(_tmpIsActive);
        final int _tmpIsRetendered;
        _tmpIsRetendered = _cursor.getInt(_cursorIndexOfIsRetendered);
        _result.setIsRetendered(_tmpIsRetendered);
        final int _tmpIsFinalBillGenerated;
        _tmpIsFinalBillGenerated = _cursor.getInt(_cursorIndexOfIsFinalBillGenerated);
        _result.setIsFinalBillGenerated(_tmpIsFinalBillGenerated);
        final String _tmpRecommendedBy;
        _tmpRecommendedBy = _cursor.getString(_cursorIndexOfRecommendedBy);
        _result.setRecommendedBy(_tmpRecommendedBy);
        final String _tmpParentWinCode;
        _tmpParentWinCode = _cursor.getString(_cursorIndexOfParentWinCode);
        _result.setParentWinCode(_tmpParentWinCode);
        final String _tmpParentWorkName;
        _tmpParentWorkName = _cursor.getString(_cursorIndexOfParentWorkName);
        _result.setParentWorkName(_tmpParentWorkName);
        final int _tmpSkipAgreement;
        _tmpSkipAgreement = _cursor.getInt(_cursorIndexOfSkipAgreement);
        _result.setSkipAgreement(_tmpSkipAgreement);
        final int _tmpIsMigratedFromTransitional;
        _tmpIsMigratedFromTransitional = _cursor.getInt(_cursorIndexOfIsMigratedFromTransitional);
        _result.setIsMigratedFromTransitional(_tmpIsMigratedFromTransitional);
        final String _tmpMigrationStage;
        _tmpMigrationStage = _cursor.getString(_cursorIndexOfMigrationStage);
        _result.setMigrationStage(_tmpMigrationStage);
        final String _tmpAreas;
        _tmpAreas = _cursor.getString(_cursorIndexOfAreas);
        _result.setAreas(_tmpAreas);
        final String _tmpFunctionariesData;
        _tmpFunctionariesData = _cursor.getString(_cursorIndexOfFunctionariesData);
        _result.setFunctionariesData(_tmpFunctionariesData);
        final double _tmpAdminSanctionAmount;
        _tmpAdminSanctionAmount = _cursor.getDouble(_cursorIndexOfAdminSanctionAmount);
        _result.setAdminSanctionAmount(_tmpAdminSanctionAmount);
        final double _tmpTechnicalSanctionAmount;
        _tmpTechnicalSanctionAmount = _cursor.getDouble(_cursorIndexOfTechnicalSanctionAmount);
        _result.setTechnicalSanctionAmount(_tmpTechnicalSanctionAmount);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _result.setScheme(_tmpScheme);
        final String _tmpSubScheme;
        _tmpSubScheme = _cursor.getString(_cursorIndexOfSubScheme);
        _result.setSubScheme(_tmpSubScheme);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _result.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _result.setEndDate(_tmpEndDate);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _result.setContractorName(_tmpContractorName);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _result.setFileNumber(_tmpFileNumber);
        final String _tmpBillType;
        _tmpBillType = _cursor.getString(_cursorIndexOfBillType);
        _result.setBillType(_tmpBillType);
        final long _tmpUdAsnDate;
        _tmpUdAsnDate = _cursor.getLong(_cursorIndexOfUdAsnDate);
        _result.setUdAsnDate(_tmpUdAsnDate);
        final String _tmpUdAsnFile;
        _tmpUdAsnFile = _cursor.getString(_cursorIndexOfUdAsnFile);
        _result.setUdAsnFile(_tmpUdAsnFile);
        final String _tmpYearOfSanction;
        _tmpYearOfSanction = _cursor.getString(_cursorIndexOfYearOfSanction);
        _result.setYearOfSanction(_tmpYearOfSanction);
        final double _tmpUdAsnAmount;
        _tmpUdAsnAmount = _cursor.getDouble(_cursorIndexOfUdAsnAmount);
        _result.setUdAsnAmount(_tmpUdAsnAmount);
        final String _tmpUdAsnNumber;
        _tmpUdAsnNumber = _cursor.getString(_cursorIndexOfUdAsnNumber);
        _result.setUdAsnNumber(_tmpUdAsnNumber);
        final String _tmpUdAsnDescription;
        _tmpUdAsnDescription = _cursor.getString(_cursorIndexOfUdAsnDescription);
        _result.setUdAsnDescription(_tmpUdAsnDescription);
        final double _tmpPerformanceGuranteeAmount;
        _tmpPerformanceGuranteeAmount = _cursor.getDouble(_cursorIndexOfPerformanceGuranteeAmount);
        _result.setPerformanceGuranteeAmount(_tmpPerformanceGuranteeAmount);
        final double _tmpBankGuranteeAmount;
        _tmpBankGuranteeAmount = _cursor.getDouble(_cursorIndexOfBankGuranteeAmount);
        _result.setBankGuranteeAmount(_tmpBankGuranteeAmount);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<WorkRoomEntity> getAllWorks() {
    final String _sql = "SELECT * FROM work ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkOrderNumber = _cursor.getColumnIndexOrThrow("workOrderNumber");
      final int _cursorIndexOfWorkIdentificationNumber = _cursor.getColumnIndexOrThrow("workIdentificationNumber");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final int _cursorIndexOfAgreementDate = _cursor.getColumnIndexOrThrow("agreementDate");
      final int _cursorIndexOfAgreementAmount = _cursor.getColumnIndexOrThrow("agreementAmount");
      final int _cursorIndexOfSecurityDeposit = _cursor.getColumnIndexOrThrow("securityDeposit");
      final int _cursorIndexOfTenderPercentage = _cursor.getColumnIndexOrThrow("tenderPercentage");
      final int _cursorIndexOfContractPeriod = _cursor.getColumnIndexOrThrow("contractPeriod");
      final int _cursorIndexOfDefectLiabilityPeriod = _cursor.getColumnIndexOrThrow("defectLiabilityPeriod");
      final int _cursorIndexOfEngineerInChargeFirstName = _cursor.getColumnIndexOrThrow("engineerInChargeFirstName");
      final int _cursorIndexOfEngineerInChargeLastName = _cursor.getColumnIndexOrThrow("engineerInChargeLastName");
      final int _cursorIndexOfEngineerInChargeDesignation = _cursor.getColumnIndexOrThrow("engineerInChargeDesignation");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfStatusName = _cursor.getColumnIndexOrThrow("statusName");
      final int _cursorIndexOfWardCode = _cursor.getColumnIndexOrThrow("wardCode");
      final int _cursorIndexOfCancellationReason = _cursor.getColumnIndexOrThrow("cancellationReason");
      final int _cursorIndexOfCancellationRemarks = _cursor.getColumnIndexOrThrow("cancellationRemarks");
      final int _cursorIndexOfEmd2 = _cursor.getColumnIndexOrThrow("emd2");
      final int _cursorIndexOfContractPeriodInString = _cursor.getColumnIndexOrThrow("contractPeriodInString");
      final int _cursorIndexOfAsdAmount = _cursor.getColumnIndexOrThrow("asdAmount");
      final int _cursorIndexOfEmd1Amount = _cursor.getColumnIndexOrThrow("emd1Amount");
      final int _cursorIndexOfLineEstimateNumber = _cursor.getColumnIndexOrThrow("lineEstimateNumber");
      final int _cursorIndexOfDepartment = _cursor.getColumnIndexOrThrow("department");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWard = _cursor.getColumnIndexOrThrow("ward");
      final int _cursorIndexOfLocality = _cursor.getColumnIndexOrThrow("locality");
      final int _cursorIndexOfNatureOfWork = _cursor.getColumnIndexOrThrow("natureOfWork");
      final int _cursorIndexOfWorkType = _cursor.getColumnIndexOrThrow("workType");
      final int _cursorIndexOfWorkTypeId = _cursor.getColumnIndexOrThrow("workTypeId");
      final int _cursorIndexOfModeOfAllotment = _cursor.getColumnIndexOrThrow("modeOfAllotment");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfAddedToWatchlist = _cursor.getColumnIndexOrThrow("addedToWatchlist");
      final int _cursorIndexOfMbookCreated = _cursor.getColumnIndexOrThrow("mbookCreated");
      final int _cursorIndexOfAdminSanctionNumber = _cursor.getColumnIndexOrThrow("adminSanctionNumber");
      final int _cursorIndexOfAdminSanctionDate = _cursor.getColumnIndexOrThrow("adminSanctionDate");
      final int _cursorIndexOfAdminSanctionBy = _cursor.getColumnIndexOrThrow("adminSanctionBy");
      final int _cursorIndexOfTechnicalSanctionNumber = _cursor.getColumnIndexOrThrow("technicalSanctionNumber");
      final int _cursorIndexOfTechnicalSanctionDate = _cursor.getColumnIndexOrThrow("technicalSanctionDate");
      final int _cursorIndexOfTechnicalSanctionBy = _cursor.getColumnIndexOrThrow("technicalSanctionBy");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfInitialInspectionCompleted = _cursor.getColumnIndexOrThrow("initialInspectionCompleted");
      final int _cursorIndexOfAgreementNumber = _cursor.getColumnIndexOrThrow("agreementNumber");
      final int _cursorIndexOfEstimatedContractValue = _cursor.getColumnIndexOrThrow("estimatedContractValue");
      final int _cursorIndexOfInMBookHierarchy = _cursor.getColumnIndexOrThrow("inMBookHierarchy");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfEstimateAmount = _cursor.getColumnIndexOrThrow("estimateAmount");
      final int _cursorIndexOfAreFortNightsCreated = _cursor.getColumnIndexOrThrow("areFortNightsCreated");
      final int _cursorIndexOfIsActive = _cursor.getColumnIndexOrThrow("isActive");
      final int _cursorIndexOfIsRetendered = _cursor.getColumnIndexOrThrow("isRetendered");
      final int _cursorIndexOfIsFinalBillGenerated = _cursor.getColumnIndexOrThrow("isFinalBillGenerated");
      final int _cursorIndexOfRecommendedBy = _cursor.getColumnIndexOrThrow("recommendedBy");
      final int _cursorIndexOfParentWinCode = _cursor.getColumnIndexOrThrow("parentWinCode");
      final int _cursorIndexOfParentWorkName = _cursor.getColumnIndexOrThrow("parentWorkName");
      final int _cursorIndexOfSkipAgreement = _cursor.getColumnIndexOrThrow("skipAgreement");
      final int _cursorIndexOfIsMigratedFromTransitional = _cursor.getColumnIndexOrThrow("isMigratedFromTransitional");
      final int _cursorIndexOfMigrationStage = _cursor.getColumnIndexOrThrow("migrationStage");
      final int _cursorIndexOfAreas = _cursor.getColumnIndexOrThrow("areas");
      final int _cursorIndexOfFunctionariesData = _cursor.getColumnIndexOrThrow("functionariesData");
      final int _cursorIndexOfAdminSanctionAmount = _cursor.getColumnIndexOrThrow("adminSanctionAmount");
      final int _cursorIndexOfTechnicalSanctionAmount = _cursor.getColumnIndexOrThrow("technicalSanctionAmount");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfSubScheme = _cursor.getColumnIndexOrThrow("subScheme");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfBillType = _cursor.getColumnIndexOrThrow("billType");
      final int _cursorIndexOfUdAsnDate = _cursor.getColumnIndexOrThrow("udAsnDate");
      final int _cursorIndexOfUdAsnFile = _cursor.getColumnIndexOrThrow("udAsnFile");
      final int _cursorIndexOfYearOfSanction = _cursor.getColumnIndexOrThrow("yearOfSanction");
      final int _cursorIndexOfUdAsnAmount = _cursor.getColumnIndexOrThrow("udAsnAmount");
      final int _cursorIndexOfUdAsnNumber = _cursor.getColumnIndexOrThrow("udAsnNumber");
      final int _cursorIndexOfUdAsnDescription = _cursor.getColumnIndexOrThrow("udAsnDescription");
      final int _cursorIndexOfPerformanceGuranteeAmount = _cursor.getColumnIndexOrThrow("performanceGuranteeAmount");
      final int _cursorIndexOfBankGuranteeAmount = _cursor.getColumnIndexOrThrow("bankGuranteeAmount");
      final List<WorkRoomEntity> _result = new ArrayList<WorkRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkRoomEntity _item;
        _item = new WorkRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _item.setWorkId(_tmpWorkId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpWorkOrderNumber;
        _tmpWorkOrderNumber = _cursor.getString(_cursorIndexOfWorkOrderNumber);
        _item.setWorkOrderNumber(_tmpWorkOrderNumber);
        final String _tmpWorkIdentificationNumber;
        _tmpWorkIdentificationNumber = _cursor.getString(_cursorIndexOfWorkIdentificationNumber);
        _item.setWorkIdentificationNumber(_tmpWorkIdentificationNumber);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _item.setContractorCode(_tmpContractorCode);
        final long _tmpAgreementDate;
        _tmpAgreementDate = _cursor.getLong(_cursorIndexOfAgreementDate);
        _item.setAgreementDate(_tmpAgreementDate);
        final double _tmpAgreementAmount;
        _tmpAgreementAmount = _cursor.getDouble(_cursorIndexOfAgreementAmount);
        _item.setAgreementAmount(_tmpAgreementAmount);
        final double _tmpSecurityDeposit;
        _tmpSecurityDeposit = _cursor.getDouble(_cursorIndexOfSecurityDeposit);
        _item.setSecurityDeposit(_tmpSecurityDeposit);
        final double _tmpTenderPercentage;
        _tmpTenderPercentage = _cursor.getDouble(_cursorIndexOfTenderPercentage);
        _item.setTenderPercentage(_tmpTenderPercentage);
        final int _tmpContractPeriod;
        _tmpContractPeriod = _cursor.getInt(_cursorIndexOfContractPeriod);
        _item.setContractPeriod(_tmpContractPeriod);
        final double _tmpDefectLiabilityPeriod;
        _tmpDefectLiabilityPeriod = _cursor.getDouble(_cursorIndexOfDefectLiabilityPeriod);
        _item.setDefectLiabilityPeriod(_tmpDefectLiabilityPeriod);
        final String _tmpEngineerInChargeFirstName;
        _tmpEngineerInChargeFirstName = _cursor.getString(_cursorIndexOfEngineerInChargeFirstName);
        _item.setEngineerInChargeFirstName(_tmpEngineerInChargeFirstName);
        final String _tmpEngineerInChargeLastName;
        _tmpEngineerInChargeLastName = _cursor.getString(_cursorIndexOfEngineerInChargeLastName);
        _item.setEngineerInChargeLastName(_tmpEngineerInChargeLastName);
        final String _tmpEngineerInChargeDesignation;
        _tmpEngineerInChargeDesignation = _cursor.getString(_cursorIndexOfEngineerInChargeDesignation);
        _item.setEngineerInChargeDesignation(_tmpEngineerInChargeDesignation);
        final int _tmpStatusId;
        _tmpStatusId = _cursor.getInt(_cursorIndexOfStatusId);
        _item.setStatusId(_tmpStatusId);
        final String _tmpStatusName;
        _tmpStatusName = _cursor.getString(_cursorIndexOfStatusName);
        _item.setStatusName(_tmpStatusName);
        final String _tmpWardCode;
        _tmpWardCode = _cursor.getString(_cursorIndexOfWardCode);
        _item.setWardCode(_tmpWardCode);
        final String _tmpCancellationReason;
        _tmpCancellationReason = _cursor.getString(_cursorIndexOfCancellationReason);
        _item.setCancellationReason(_tmpCancellationReason);
        final String _tmpCancellationRemarks;
        _tmpCancellationRemarks = _cursor.getString(_cursorIndexOfCancellationRemarks);
        _item.setCancellationRemarks(_tmpCancellationRemarks);
        final double _tmpEmd2;
        _tmpEmd2 = _cursor.getDouble(_cursorIndexOfEmd2);
        _item.setEmd2(_tmpEmd2);
        final String _tmpContractPeriodInString;
        _tmpContractPeriodInString = _cursor.getString(_cursorIndexOfContractPeriodInString);
        _item.setContractPeriodInString(_tmpContractPeriodInString);
        final double _tmpAsdAmount;
        _tmpAsdAmount = _cursor.getDouble(_cursorIndexOfAsdAmount);
        _item.setAsdAmount(_tmpAsdAmount);
        final double _tmpEmd1Amount;
        _tmpEmd1Amount = _cursor.getDouble(_cursorIndexOfEmd1Amount);
        _item.setEmd1Amount(_tmpEmd1Amount);
        final String _tmpLineEstimateNumber;
        _tmpLineEstimateNumber = _cursor.getString(_cursorIndexOfLineEstimateNumber);
        _item.setLineEstimateNumber(_tmpLineEstimateNumber);
        final String _tmpDepartment;
        _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
        _item.setDepartment(_tmpDepartment);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _item.setSubject(_tmpSubject);
        final String _tmpWard;
        _tmpWard = _cursor.getString(_cursorIndexOfWard);
        _item.setWard(_tmpWard);
        final String _tmpLocality;
        _tmpLocality = _cursor.getString(_cursorIndexOfLocality);
        _item.setLocality(_tmpLocality);
        final String _tmpNatureOfWork;
        _tmpNatureOfWork = _cursor.getString(_cursorIndexOfNatureOfWork);
        _item.setNatureOfWork(_tmpNatureOfWork);
        final String _tmpWorkType;
        _tmpWorkType = _cursor.getString(_cursorIndexOfWorkType);
        _item.setWorkType(_tmpWorkType);
        final String _tmpWorkTypeId;
        _tmpWorkTypeId = _cursor.getString(_cursorIndexOfWorkTypeId);
        _item.setWorkTypeId(_tmpWorkTypeId);
        final String _tmpModeOfAllotment;
        _tmpModeOfAllotment = _cursor.getString(_cursorIndexOfModeOfAllotment);
        _item.setModeOfAllotment(_tmpModeOfAllotment);
        final double _tmpLatitude;
        _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
        _item.setLatitude(_tmpLatitude);
        final double _tmpLongitude;
        _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
        _item.setLongitude(_tmpLongitude);
        final int _tmpAddedToWatchlist;
        _tmpAddedToWatchlist = _cursor.getInt(_cursorIndexOfAddedToWatchlist);
        _item.setAddedToWatchlist(_tmpAddedToWatchlist);
        final int _tmpMbookCreated;
        _tmpMbookCreated = _cursor.getInt(_cursorIndexOfMbookCreated);
        _item.setMbookCreated(_tmpMbookCreated);
        final String _tmpAdminSanctionNumber;
        _tmpAdminSanctionNumber = _cursor.getString(_cursorIndexOfAdminSanctionNumber);
        _item.setAdminSanctionNumber(_tmpAdminSanctionNumber);
        final long _tmpAdminSanctionDate;
        _tmpAdminSanctionDate = _cursor.getLong(_cursorIndexOfAdminSanctionDate);
        _item.setAdminSanctionDate(_tmpAdminSanctionDate);
        final String _tmpAdminSanctionBy;
        _tmpAdminSanctionBy = _cursor.getString(_cursorIndexOfAdminSanctionBy);
        _item.setAdminSanctionBy(_tmpAdminSanctionBy);
        final String _tmpTechnicalSanctionNumber;
        _tmpTechnicalSanctionNumber = _cursor.getString(_cursorIndexOfTechnicalSanctionNumber);
        _item.setTechnicalSanctionNumber(_tmpTechnicalSanctionNumber);
        final long _tmpTechnicalSanctionDate;
        _tmpTechnicalSanctionDate = _cursor.getLong(_cursorIndexOfTechnicalSanctionDate);
        _item.setTechnicalSanctionDate(_tmpTechnicalSanctionDate);
        final String _tmpTechnicalSanctionBy;
        _tmpTechnicalSanctionBy = _cursor.getString(_cursorIndexOfTechnicalSanctionBy);
        _item.setTechnicalSanctionBy(_tmpTechnicalSanctionBy);
        final double _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getDouble(_cursorIndexOfWorkProgressPercentage);
        _item.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final int _tmpInitialInspectionCompleted;
        _tmpInitialInspectionCompleted = _cursor.getInt(_cursorIndexOfInitialInspectionCompleted);
        _item.setInitialInspectionCompleted(_tmpInitialInspectionCompleted);
        final String _tmpAgreementNumber;
        _tmpAgreementNumber = _cursor.getString(_cursorIndexOfAgreementNumber);
        _item.setAgreementNumber(_tmpAgreementNumber);
        final double _tmpEstimatedContractValue;
        _tmpEstimatedContractValue = _cursor.getDouble(_cursorIndexOfEstimatedContractValue);
        _item.setEstimatedContractValue(_tmpEstimatedContractValue);
        final int _tmpInMBookHierarchy;
        _tmpInMBookHierarchy = _cursor.getInt(_cursorIndexOfInMBookHierarchy);
        _item.setInMBookHierarchy(_tmpInMBookHierarchy);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _item.setMainCategoryId(_tmpMainCategoryId);
        final double _tmpEstimateAmount;
        _tmpEstimateAmount = _cursor.getDouble(_cursorIndexOfEstimateAmount);
        _item.setEstimateAmount(_tmpEstimateAmount);
        final int _tmpAreFortNightsCreated;
        _tmpAreFortNightsCreated = _cursor.getInt(_cursorIndexOfAreFortNightsCreated);
        _item.setAreFortNightsCreated(_tmpAreFortNightsCreated);
        final int _tmpIsActive;
        _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
        _item.setIsActive(_tmpIsActive);
        final int _tmpIsRetendered;
        _tmpIsRetendered = _cursor.getInt(_cursorIndexOfIsRetendered);
        _item.setIsRetendered(_tmpIsRetendered);
        final int _tmpIsFinalBillGenerated;
        _tmpIsFinalBillGenerated = _cursor.getInt(_cursorIndexOfIsFinalBillGenerated);
        _item.setIsFinalBillGenerated(_tmpIsFinalBillGenerated);
        final String _tmpRecommendedBy;
        _tmpRecommendedBy = _cursor.getString(_cursorIndexOfRecommendedBy);
        _item.setRecommendedBy(_tmpRecommendedBy);
        final String _tmpParentWinCode;
        _tmpParentWinCode = _cursor.getString(_cursorIndexOfParentWinCode);
        _item.setParentWinCode(_tmpParentWinCode);
        final String _tmpParentWorkName;
        _tmpParentWorkName = _cursor.getString(_cursorIndexOfParentWorkName);
        _item.setParentWorkName(_tmpParentWorkName);
        final int _tmpSkipAgreement;
        _tmpSkipAgreement = _cursor.getInt(_cursorIndexOfSkipAgreement);
        _item.setSkipAgreement(_tmpSkipAgreement);
        final int _tmpIsMigratedFromTransitional;
        _tmpIsMigratedFromTransitional = _cursor.getInt(_cursorIndexOfIsMigratedFromTransitional);
        _item.setIsMigratedFromTransitional(_tmpIsMigratedFromTransitional);
        final String _tmpMigrationStage;
        _tmpMigrationStage = _cursor.getString(_cursorIndexOfMigrationStage);
        _item.setMigrationStage(_tmpMigrationStage);
        final String _tmpAreas;
        _tmpAreas = _cursor.getString(_cursorIndexOfAreas);
        _item.setAreas(_tmpAreas);
        final String _tmpFunctionariesData;
        _tmpFunctionariesData = _cursor.getString(_cursorIndexOfFunctionariesData);
        _item.setFunctionariesData(_tmpFunctionariesData);
        final double _tmpAdminSanctionAmount;
        _tmpAdminSanctionAmount = _cursor.getDouble(_cursorIndexOfAdminSanctionAmount);
        _item.setAdminSanctionAmount(_tmpAdminSanctionAmount);
        final double _tmpTechnicalSanctionAmount;
        _tmpTechnicalSanctionAmount = _cursor.getDouble(_cursorIndexOfTechnicalSanctionAmount);
        _item.setTechnicalSanctionAmount(_tmpTechnicalSanctionAmount);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item.setScheme(_tmpScheme);
        final String _tmpSubScheme;
        _tmpSubScheme = _cursor.getString(_cursorIndexOfSubScheme);
        _item.setSubScheme(_tmpSubScheme);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _item.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _item.setEndDate(_tmpEndDate);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpBillType;
        _tmpBillType = _cursor.getString(_cursorIndexOfBillType);
        _item.setBillType(_tmpBillType);
        final long _tmpUdAsnDate;
        _tmpUdAsnDate = _cursor.getLong(_cursorIndexOfUdAsnDate);
        _item.setUdAsnDate(_tmpUdAsnDate);
        final String _tmpUdAsnFile;
        _tmpUdAsnFile = _cursor.getString(_cursorIndexOfUdAsnFile);
        _item.setUdAsnFile(_tmpUdAsnFile);
        final String _tmpYearOfSanction;
        _tmpYearOfSanction = _cursor.getString(_cursorIndexOfYearOfSanction);
        _item.setYearOfSanction(_tmpYearOfSanction);
        final double _tmpUdAsnAmount;
        _tmpUdAsnAmount = _cursor.getDouble(_cursorIndexOfUdAsnAmount);
        _item.setUdAsnAmount(_tmpUdAsnAmount);
        final String _tmpUdAsnNumber;
        _tmpUdAsnNumber = _cursor.getString(_cursorIndexOfUdAsnNumber);
        _item.setUdAsnNumber(_tmpUdAsnNumber);
        final String _tmpUdAsnDescription;
        _tmpUdAsnDescription = _cursor.getString(_cursorIndexOfUdAsnDescription);
        _item.setUdAsnDescription(_tmpUdAsnDescription);
        final double _tmpPerformanceGuranteeAmount;
        _tmpPerformanceGuranteeAmount = _cursor.getDouble(_cursorIndexOfPerformanceGuranteeAmount);
        _item.setPerformanceGuranteeAmount(_tmpPerformanceGuranteeAmount);
        final double _tmpBankGuranteeAmount;
        _tmpBankGuranteeAmount = _cursor.getDouble(_cursorIndexOfBankGuranteeAmount);
        _item.setBankGuranteeAmount(_tmpBankGuranteeAmount);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<WorkRoomEntity> getActiveWorks() {
    final String _sql = "SELECT * FROM work WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkOrderNumber = _cursor.getColumnIndexOrThrow("workOrderNumber");
      final int _cursorIndexOfWorkIdentificationNumber = _cursor.getColumnIndexOrThrow("workIdentificationNumber");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final int _cursorIndexOfAgreementDate = _cursor.getColumnIndexOrThrow("agreementDate");
      final int _cursorIndexOfAgreementAmount = _cursor.getColumnIndexOrThrow("agreementAmount");
      final int _cursorIndexOfSecurityDeposit = _cursor.getColumnIndexOrThrow("securityDeposit");
      final int _cursorIndexOfTenderPercentage = _cursor.getColumnIndexOrThrow("tenderPercentage");
      final int _cursorIndexOfContractPeriod = _cursor.getColumnIndexOrThrow("contractPeriod");
      final int _cursorIndexOfDefectLiabilityPeriod = _cursor.getColumnIndexOrThrow("defectLiabilityPeriod");
      final int _cursorIndexOfEngineerInChargeFirstName = _cursor.getColumnIndexOrThrow("engineerInChargeFirstName");
      final int _cursorIndexOfEngineerInChargeLastName = _cursor.getColumnIndexOrThrow("engineerInChargeLastName");
      final int _cursorIndexOfEngineerInChargeDesignation = _cursor.getColumnIndexOrThrow("engineerInChargeDesignation");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfStatusName = _cursor.getColumnIndexOrThrow("statusName");
      final int _cursorIndexOfWardCode = _cursor.getColumnIndexOrThrow("wardCode");
      final int _cursorIndexOfCancellationReason = _cursor.getColumnIndexOrThrow("cancellationReason");
      final int _cursorIndexOfCancellationRemarks = _cursor.getColumnIndexOrThrow("cancellationRemarks");
      final int _cursorIndexOfEmd2 = _cursor.getColumnIndexOrThrow("emd2");
      final int _cursorIndexOfContractPeriodInString = _cursor.getColumnIndexOrThrow("contractPeriodInString");
      final int _cursorIndexOfAsdAmount = _cursor.getColumnIndexOrThrow("asdAmount");
      final int _cursorIndexOfEmd1Amount = _cursor.getColumnIndexOrThrow("emd1Amount");
      final int _cursorIndexOfLineEstimateNumber = _cursor.getColumnIndexOrThrow("lineEstimateNumber");
      final int _cursorIndexOfDepartment = _cursor.getColumnIndexOrThrow("department");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWard = _cursor.getColumnIndexOrThrow("ward");
      final int _cursorIndexOfLocality = _cursor.getColumnIndexOrThrow("locality");
      final int _cursorIndexOfNatureOfWork = _cursor.getColumnIndexOrThrow("natureOfWork");
      final int _cursorIndexOfWorkType = _cursor.getColumnIndexOrThrow("workType");
      final int _cursorIndexOfWorkTypeId = _cursor.getColumnIndexOrThrow("workTypeId");
      final int _cursorIndexOfModeOfAllotment = _cursor.getColumnIndexOrThrow("modeOfAllotment");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfAddedToWatchlist = _cursor.getColumnIndexOrThrow("addedToWatchlist");
      final int _cursorIndexOfMbookCreated = _cursor.getColumnIndexOrThrow("mbookCreated");
      final int _cursorIndexOfAdminSanctionNumber = _cursor.getColumnIndexOrThrow("adminSanctionNumber");
      final int _cursorIndexOfAdminSanctionDate = _cursor.getColumnIndexOrThrow("adminSanctionDate");
      final int _cursorIndexOfAdminSanctionBy = _cursor.getColumnIndexOrThrow("adminSanctionBy");
      final int _cursorIndexOfTechnicalSanctionNumber = _cursor.getColumnIndexOrThrow("technicalSanctionNumber");
      final int _cursorIndexOfTechnicalSanctionDate = _cursor.getColumnIndexOrThrow("technicalSanctionDate");
      final int _cursorIndexOfTechnicalSanctionBy = _cursor.getColumnIndexOrThrow("technicalSanctionBy");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfInitialInspectionCompleted = _cursor.getColumnIndexOrThrow("initialInspectionCompleted");
      final int _cursorIndexOfAgreementNumber = _cursor.getColumnIndexOrThrow("agreementNumber");
      final int _cursorIndexOfEstimatedContractValue = _cursor.getColumnIndexOrThrow("estimatedContractValue");
      final int _cursorIndexOfInMBookHierarchy = _cursor.getColumnIndexOrThrow("inMBookHierarchy");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfEstimateAmount = _cursor.getColumnIndexOrThrow("estimateAmount");
      final int _cursorIndexOfAreFortNightsCreated = _cursor.getColumnIndexOrThrow("areFortNightsCreated");
      final int _cursorIndexOfIsActive = _cursor.getColumnIndexOrThrow("isActive");
      final int _cursorIndexOfIsRetendered = _cursor.getColumnIndexOrThrow("isRetendered");
      final int _cursorIndexOfIsFinalBillGenerated = _cursor.getColumnIndexOrThrow("isFinalBillGenerated");
      final int _cursorIndexOfRecommendedBy = _cursor.getColumnIndexOrThrow("recommendedBy");
      final int _cursorIndexOfParentWinCode = _cursor.getColumnIndexOrThrow("parentWinCode");
      final int _cursorIndexOfParentWorkName = _cursor.getColumnIndexOrThrow("parentWorkName");
      final int _cursorIndexOfSkipAgreement = _cursor.getColumnIndexOrThrow("skipAgreement");
      final int _cursorIndexOfIsMigratedFromTransitional = _cursor.getColumnIndexOrThrow("isMigratedFromTransitional");
      final int _cursorIndexOfMigrationStage = _cursor.getColumnIndexOrThrow("migrationStage");
      final int _cursorIndexOfAreas = _cursor.getColumnIndexOrThrow("areas");
      final int _cursorIndexOfFunctionariesData = _cursor.getColumnIndexOrThrow("functionariesData");
      final int _cursorIndexOfAdminSanctionAmount = _cursor.getColumnIndexOrThrow("adminSanctionAmount");
      final int _cursorIndexOfTechnicalSanctionAmount = _cursor.getColumnIndexOrThrow("technicalSanctionAmount");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfSubScheme = _cursor.getColumnIndexOrThrow("subScheme");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfBillType = _cursor.getColumnIndexOrThrow("billType");
      final int _cursorIndexOfUdAsnDate = _cursor.getColumnIndexOrThrow("udAsnDate");
      final int _cursorIndexOfUdAsnFile = _cursor.getColumnIndexOrThrow("udAsnFile");
      final int _cursorIndexOfYearOfSanction = _cursor.getColumnIndexOrThrow("yearOfSanction");
      final int _cursorIndexOfUdAsnAmount = _cursor.getColumnIndexOrThrow("udAsnAmount");
      final int _cursorIndexOfUdAsnNumber = _cursor.getColumnIndexOrThrow("udAsnNumber");
      final int _cursorIndexOfUdAsnDescription = _cursor.getColumnIndexOrThrow("udAsnDescription");
      final int _cursorIndexOfPerformanceGuranteeAmount = _cursor.getColumnIndexOrThrow("performanceGuranteeAmount");
      final int _cursorIndexOfBankGuranteeAmount = _cursor.getColumnIndexOrThrow("bankGuranteeAmount");
      final List<WorkRoomEntity> _result = new ArrayList<WorkRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkRoomEntity _item;
        _item = new WorkRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _item.setWorkId(_tmpWorkId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpWorkOrderNumber;
        _tmpWorkOrderNumber = _cursor.getString(_cursorIndexOfWorkOrderNumber);
        _item.setWorkOrderNumber(_tmpWorkOrderNumber);
        final String _tmpWorkIdentificationNumber;
        _tmpWorkIdentificationNumber = _cursor.getString(_cursorIndexOfWorkIdentificationNumber);
        _item.setWorkIdentificationNumber(_tmpWorkIdentificationNumber);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _item.setContractorCode(_tmpContractorCode);
        final long _tmpAgreementDate;
        _tmpAgreementDate = _cursor.getLong(_cursorIndexOfAgreementDate);
        _item.setAgreementDate(_tmpAgreementDate);
        final double _tmpAgreementAmount;
        _tmpAgreementAmount = _cursor.getDouble(_cursorIndexOfAgreementAmount);
        _item.setAgreementAmount(_tmpAgreementAmount);
        final double _tmpSecurityDeposit;
        _tmpSecurityDeposit = _cursor.getDouble(_cursorIndexOfSecurityDeposit);
        _item.setSecurityDeposit(_tmpSecurityDeposit);
        final double _tmpTenderPercentage;
        _tmpTenderPercentage = _cursor.getDouble(_cursorIndexOfTenderPercentage);
        _item.setTenderPercentage(_tmpTenderPercentage);
        final int _tmpContractPeriod;
        _tmpContractPeriod = _cursor.getInt(_cursorIndexOfContractPeriod);
        _item.setContractPeriod(_tmpContractPeriod);
        final double _tmpDefectLiabilityPeriod;
        _tmpDefectLiabilityPeriod = _cursor.getDouble(_cursorIndexOfDefectLiabilityPeriod);
        _item.setDefectLiabilityPeriod(_tmpDefectLiabilityPeriod);
        final String _tmpEngineerInChargeFirstName;
        _tmpEngineerInChargeFirstName = _cursor.getString(_cursorIndexOfEngineerInChargeFirstName);
        _item.setEngineerInChargeFirstName(_tmpEngineerInChargeFirstName);
        final String _tmpEngineerInChargeLastName;
        _tmpEngineerInChargeLastName = _cursor.getString(_cursorIndexOfEngineerInChargeLastName);
        _item.setEngineerInChargeLastName(_tmpEngineerInChargeLastName);
        final String _tmpEngineerInChargeDesignation;
        _tmpEngineerInChargeDesignation = _cursor.getString(_cursorIndexOfEngineerInChargeDesignation);
        _item.setEngineerInChargeDesignation(_tmpEngineerInChargeDesignation);
        final int _tmpStatusId;
        _tmpStatusId = _cursor.getInt(_cursorIndexOfStatusId);
        _item.setStatusId(_tmpStatusId);
        final String _tmpStatusName;
        _tmpStatusName = _cursor.getString(_cursorIndexOfStatusName);
        _item.setStatusName(_tmpStatusName);
        final String _tmpWardCode;
        _tmpWardCode = _cursor.getString(_cursorIndexOfWardCode);
        _item.setWardCode(_tmpWardCode);
        final String _tmpCancellationReason;
        _tmpCancellationReason = _cursor.getString(_cursorIndexOfCancellationReason);
        _item.setCancellationReason(_tmpCancellationReason);
        final String _tmpCancellationRemarks;
        _tmpCancellationRemarks = _cursor.getString(_cursorIndexOfCancellationRemarks);
        _item.setCancellationRemarks(_tmpCancellationRemarks);
        final double _tmpEmd2;
        _tmpEmd2 = _cursor.getDouble(_cursorIndexOfEmd2);
        _item.setEmd2(_tmpEmd2);
        final String _tmpContractPeriodInString;
        _tmpContractPeriodInString = _cursor.getString(_cursorIndexOfContractPeriodInString);
        _item.setContractPeriodInString(_tmpContractPeriodInString);
        final double _tmpAsdAmount;
        _tmpAsdAmount = _cursor.getDouble(_cursorIndexOfAsdAmount);
        _item.setAsdAmount(_tmpAsdAmount);
        final double _tmpEmd1Amount;
        _tmpEmd1Amount = _cursor.getDouble(_cursorIndexOfEmd1Amount);
        _item.setEmd1Amount(_tmpEmd1Amount);
        final String _tmpLineEstimateNumber;
        _tmpLineEstimateNumber = _cursor.getString(_cursorIndexOfLineEstimateNumber);
        _item.setLineEstimateNumber(_tmpLineEstimateNumber);
        final String _tmpDepartment;
        _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
        _item.setDepartment(_tmpDepartment);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _item.setSubject(_tmpSubject);
        final String _tmpWard;
        _tmpWard = _cursor.getString(_cursorIndexOfWard);
        _item.setWard(_tmpWard);
        final String _tmpLocality;
        _tmpLocality = _cursor.getString(_cursorIndexOfLocality);
        _item.setLocality(_tmpLocality);
        final String _tmpNatureOfWork;
        _tmpNatureOfWork = _cursor.getString(_cursorIndexOfNatureOfWork);
        _item.setNatureOfWork(_tmpNatureOfWork);
        final String _tmpWorkType;
        _tmpWorkType = _cursor.getString(_cursorIndexOfWorkType);
        _item.setWorkType(_tmpWorkType);
        final String _tmpWorkTypeId;
        _tmpWorkTypeId = _cursor.getString(_cursorIndexOfWorkTypeId);
        _item.setWorkTypeId(_tmpWorkTypeId);
        final String _tmpModeOfAllotment;
        _tmpModeOfAllotment = _cursor.getString(_cursorIndexOfModeOfAllotment);
        _item.setModeOfAllotment(_tmpModeOfAllotment);
        final double _tmpLatitude;
        _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
        _item.setLatitude(_tmpLatitude);
        final double _tmpLongitude;
        _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
        _item.setLongitude(_tmpLongitude);
        final int _tmpAddedToWatchlist;
        _tmpAddedToWatchlist = _cursor.getInt(_cursorIndexOfAddedToWatchlist);
        _item.setAddedToWatchlist(_tmpAddedToWatchlist);
        final int _tmpMbookCreated;
        _tmpMbookCreated = _cursor.getInt(_cursorIndexOfMbookCreated);
        _item.setMbookCreated(_tmpMbookCreated);
        final String _tmpAdminSanctionNumber;
        _tmpAdminSanctionNumber = _cursor.getString(_cursorIndexOfAdminSanctionNumber);
        _item.setAdminSanctionNumber(_tmpAdminSanctionNumber);
        final long _tmpAdminSanctionDate;
        _tmpAdminSanctionDate = _cursor.getLong(_cursorIndexOfAdminSanctionDate);
        _item.setAdminSanctionDate(_tmpAdminSanctionDate);
        final String _tmpAdminSanctionBy;
        _tmpAdminSanctionBy = _cursor.getString(_cursorIndexOfAdminSanctionBy);
        _item.setAdminSanctionBy(_tmpAdminSanctionBy);
        final String _tmpTechnicalSanctionNumber;
        _tmpTechnicalSanctionNumber = _cursor.getString(_cursorIndexOfTechnicalSanctionNumber);
        _item.setTechnicalSanctionNumber(_tmpTechnicalSanctionNumber);
        final long _tmpTechnicalSanctionDate;
        _tmpTechnicalSanctionDate = _cursor.getLong(_cursorIndexOfTechnicalSanctionDate);
        _item.setTechnicalSanctionDate(_tmpTechnicalSanctionDate);
        final String _tmpTechnicalSanctionBy;
        _tmpTechnicalSanctionBy = _cursor.getString(_cursorIndexOfTechnicalSanctionBy);
        _item.setTechnicalSanctionBy(_tmpTechnicalSanctionBy);
        final double _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getDouble(_cursorIndexOfWorkProgressPercentage);
        _item.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final int _tmpInitialInspectionCompleted;
        _tmpInitialInspectionCompleted = _cursor.getInt(_cursorIndexOfInitialInspectionCompleted);
        _item.setInitialInspectionCompleted(_tmpInitialInspectionCompleted);
        final String _tmpAgreementNumber;
        _tmpAgreementNumber = _cursor.getString(_cursorIndexOfAgreementNumber);
        _item.setAgreementNumber(_tmpAgreementNumber);
        final double _tmpEstimatedContractValue;
        _tmpEstimatedContractValue = _cursor.getDouble(_cursorIndexOfEstimatedContractValue);
        _item.setEstimatedContractValue(_tmpEstimatedContractValue);
        final int _tmpInMBookHierarchy;
        _tmpInMBookHierarchy = _cursor.getInt(_cursorIndexOfInMBookHierarchy);
        _item.setInMBookHierarchy(_tmpInMBookHierarchy);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _item.setMainCategoryId(_tmpMainCategoryId);
        final double _tmpEstimateAmount;
        _tmpEstimateAmount = _cursor.getDouble(_cursorIndexOfEstimateAmount);
        _item.setEstimateAmount(_tmpEstimateAmount);
        final int _tmpAreFortNightsCreated;
        _tmpAreFortNightsCreated = _cursor.getInt(_cursorIndexOfAreFortNightsCreated);
        _item.setAreFortNightsCreated(_tmpAreFortNightsCreated);
        final int _tmpIsActive;
        _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
        _item.setIsActive(_tmpIsActive);
        final int _tmpIsRetendered;
        _tmpIsRetendered = _cursor.getInt(_cursorIndexOfIsRetendered);
        _item.setIsRetendered(_tmpIsRetendered);
        final int _tmpIsFinalBillGenerated;
        _tmpIsFinalBillGenerated = _cursor.getInt(_cursorIndexOfIsFinalBillGenerated);
        _item.setIsFinalBillGenerated(_tmpIsFinalBillGenerated);
        final String _tmpRecommendedBy;
        _tmpRecommendedBy = _cursor.getString(_cursorIndexOfRecommendedBy);
        _item.setRecommendedBy(_tmpRecommendedBy);
        final String _tmpParentWinCode;
        _tmpParentWinCode = _cursor.getString(_cursorIndexOfParentWinCode);
        _item.setParentWinCode(_tmpParentWinCode);
        final String _tmpParentWorkName;
        _tmpParentWorkName = _cursor.getString(_cursorIndexOfParentWorkName);
        _item.setParentWorkName(_tmpParentWorkName);
        final int _tmpSkipAgreement;
        _tmpSkipAgreement = _cursor.getInt(_cursorIndexOfSkipAgreement);
        _item.setSkipAgreement(_tmpSkipAgreement);
        final int _tmpIsMigratedFromTransitional;
        _tmpIsMigratedFromTransitional = _cursor.getInt(_cursorIndexOfIsMigratedFromTransitional);
        _item.setIsMigratedFromTransitional(_tmpIsMigratedFromTransitional);
        final String _tmpMigrationStage;
        _tmpMigrationStage = _cursor.getString(_cursorIndexOfMigrationStage);
        _item.setMigrationStage(_tmpMigrationStage);
        final String _tmpAreas;
        _tmpAreas = _cursor.getString(_cursorIndexOfAreas);
        _item.setAreas(_tmpAreas);
        final String _tmpFunctionariesData;
        _tmpFunctionariesData = _cursor.getString(_cursorIndexOfFunctionariesData);
        _item.setFunctionariesData(_tmpFunctionariesData);
        final double _tmpAdminSanctionAmount;
        _tmpAdminSanctionAmount = _cursor.getDouble(_cursorIndexOfAdminSanctionAmount);
        _item.setAdminSanctionAmount(_tmpAdminSanctionAmount);
        final double _tmpTechnicalSanctionAmount;
        _tmpTechnicalSanctionAmount = _cursor.getDouble(_cursorIndexOfTechnicalSanctionAmount);
        _item.setTechnicalSanctionAmount(_tmpTechnicalSanctionAmount);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item.setScheme(_tmpScheme);
        final String _tmpSubScheme;
        _tmpSubScheme = _cursor.getString(_cursorIndexOfSubScheme);
        _item.setSubScheme(_tmpSubScheme);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _item.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _item.setEndDate(_tmpEndDate);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpBillType;
        _tmpBillType = _cursor.getString(_cursorIndexOfBillType);
        _item.setBillType(_tmpBillType);
        final long _tmpUdAsnDate;
        _tmpUdAsnDate = _cursor.getLong(_cursorIndexOfUdAsnDate);
        _item.setUdAsnDate(_tmpUdAsnDate);
        final String _tmpUdAsnFile;
        _tmpUdAsnFile = _cursor.getString(_cursorIndexOfUdAsnFile);
        _item.setUdAsnFile(_tmpUdAsnFile);
        final String _tmpYearOfSanction;
        _tmpYearOfSanction = _cursor.getString(_cursorIndexOfYearOfSanction);
        _item.setYearOfSanction(_tmpYearOfSanction);
        final double _tmpUdAsnAmount;
        _tmpUdAsnAmount = _cursor.getDouble(_cursorIndexOfUdAsnAmount);
        _item.setUdAsnAmount(_tmpUdAsnAmount);
        final String _tmpUdAsnNumber;
        _tmpUdAsnNumber = _cursor.getString(_cursorIndexOfUdAsnNumber);
        _item.setUdAsnNumber(_tmpUdAsnNumber);
        final String _tmpUdAsnDescription;
        _tmpUdAsnDescription = _cursor.getString(_cursorIndexOfUdAsnDescription);
        _item.setUdAsnDescription(_tmpUdAsnDescription);
        final double _tmpPerformanceGuranteeAmount;
        _tmpPerformanceGuranteeAmount = _cursor.getDouble(_cursorIndexOfPerformanceGuranteeAmount);
        _item.setPerformanceGuranteeAmount(_tmpPerformanceGuranteeAmount);
        final double _tmpBankGuranteeAmount;
        _tmpBankGuranteeAmount = _cursor.getDouble(_cursorIndexOfBankGuranteeAmount);
        _item.setBankGuranteeAmount(_tmpBankGuranteeAmount);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<WorkRoomEntity> getWorksByWorkIds(List<String> workIds) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM work WHERE workIdentificationNumber IN (");
    final int _inputSize = workIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(") ORDER BY createdAt DESC");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : workIds) {
      if (_item == null) {
        _statement.bindNull(_argIndex);
      } else {
        _statement.bindString(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkOrderNumber = _cursor.getColumnIndexOrThrow("workOrderNumber");
      final int _cursorIndexOfWorkIdentificationNumber = _cursor.getColumnIndexOrThrow("workIdentificationNumber");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final int _cursorIndexOfAgreementDate = _cursor.getColumnIndexOrThrow("agreementDate");
      final int _cursorIndexOfAgreementAmount = _cursor.getColumnIndexOrThrow("agreementAmount");
      final int _cursorIndexOfSecurityDeposit = _cursor.getColumnIndexOrThrow("securityDeposit");
      final int _cursorIndexOfTenderPercentage = _cursor.getColumnIndexOrThrow("tenderPercentage");
      final int _cursorIndexOfContractPeriod = _cursor.getColumnIndexOrThrow("contractPeriod");
      final int _cursorIndexOfDefectLiabilityPeriod = _cursor.getColumnIndexOrThrow("defectLiabilityPeriod");
      final int _cursorIndexOfEngineerInChargeFirstName = _cursor.getColumnIndexOrThrow("engineerInChargeFirstName");
      final int _cursorIndexOfEngineerInChargeLastName = _cursor.getColumnIndexOrThrow("engineerInChargeLastName");
      final int _cursorIndexOfEngineerInChargeDesignation = _cursor.getColumnIndexOrThrow("engineerInChargeDesignation");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfStatusName = _cursor.getColumnIndexOrThrow("statusName");
      final int _cursorIndexOfWardCode = _cursor.getColumnIndexOrThrow("wardCode");
      final int _cursorIndexOfCancellationReason = _cursor.getColumnIndexOrThrow("cancellationReason");
      final int _cursorIndexOfCancellationRemarks = _cursor.getColumnIndexOrThrow("cancellationRemarks");
      final int _cursorIndexOfEmd2 = _cursor.getColumnIndexOrThrow("emd2");
      final int _cursorIndexOfContractPeriodInString = _cursor.getColumnIndexOrThrow("contractPeriodInString");
      final int _cursorIndexOfAsdAmount = _cursor.getColumnIndexOrThrow("asdAmount");
      final int _cursorIndexOfEmd1Amount = _cursor.getColumnIndexOrThrow("emd1Amount");
      final int _cursorIndexOfLineEstimateNumber = _cursor.getColumnIndexOrThrow("lineEstimateNumber");
      final int _cursorIndexOfDepartment = _cursor.getColumnIndexOrThrow("department");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWard = _cursor.getColumnIndexOrThrow("ward");
      final int _cursorIndexOfLocality = _cursor.getColumnIndexOrThrow("locality");
      final int _cursorIndexOfNatureOfWork = _cursor.getColumnIndexOrThrow("natureOfWork");
      final int _cursorIndexOfWorkType = _cursor.getColumnIndexOrThrow("workType");
      final int _cursorIndexOfWorkTypeId = _cursor.getColumnIndexOrThrow("workTypeId");
      final int _cursorIndexOfModeOfAllotment = _cursor.getColumnIndexOrThrow("modeOfAllotment");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfAddedToWatchlist = _cursor.getColumnIndexOrThrow("addedToWatchlist");
      final int _cursorIndexOfMbookCreated = _cursor.getColumnIndexOrThrow("mbookCreated");
      final int _cursorIndexOfAdminSanctionNumber = _cursor.getColumnIndexOrThrow("adminSanctionNumber");
      final int _cursorIndexOfAdminSanctionDate = _cursor.getColumnIndexOrThrow("adminSanctionDate");
      final int _cursorIndexOfAdminSanctionBy = _cursor.getColumnIndexOrThrow("adminSanctionBy");
      final int _cursorIndexOfTechnicalSanctionNumber = _cursor.getColumnIndexOrThrow("technicalSanctionNumber");
      final int _cursorIndexOfTechnicalSanctionDate = _cursor.getColumnIndexOrThrow("technicalSanctionDate");
      final int _cursorIndexOfTechnicalSanctionBy = _cursor.getColumnIndexOrThrow("technicalSanctionBy");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfInitialInspectionCompleted = _cursor.getColumnIndexOrThrow("initialInspectionCompleted");
      final int _cursorIndexOfAgreementNumber = _cursor.getColumnIndexOrThrow("agreementNumber");
      final int _cursorIndexOfEstimatedContractValue = _cursor.getColumnIndexOrThrow("estimatedContractValue");
      final int _cursorIndexOfInMBookHierarchy = _cursor.getColumnIndexOrThrow("inMBookHierarchy");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfEstimateAmount = _cursor.getColumnIndexOrThrow("estimateAmount");
      final int _cursorIndexOfAreFortNightsCreated = _cursor.getColumnIndexOrThrow("areFortNightsCreated");
      final int _cursorIndexOfIsActive = _cursor.getColumnIndexOrThrow("isActive");
      final int _cursorIndexOfIsRetendered = _cursor.getColumnIndexOrThrow("isRetendered");
      final int _cursorIndexOfIsFinalBillGenerated = _cursor.getColumnIndexOrThrow("isFinalBillGenerated");
      final int _cursorIndexOfRecommendedBy = _cursor.getColumnIndexOrThrow("recommendedBy");
      final int _cursorIndexOfParentWinCode = _cursor.getColumnIndexOrThrow("parentWinCode");
      final int _cursorIndexOfParentWorkName = _cursor.getColumnIndexOrThrow("parentWorkName");
      final int _cursorIndexOfSkipAgreement = _cursor.getColumnIndexOrThrow("skipAgreement");
      final int _cursorIndexOfIsMigratedFromTransitional = _cursor.getColumnIndexOrThrow("isMigratedFromTransitional");
      final int _cursorIndexOfMigrationStage = _cursor.getColumnIndexOrThrow("migrationStage");
      final int _cursorIndexOfAreas = _cursor.getColumnIndexOrThrow("areas");
      final int _cursorIndexOfFunctionariesData = _cursor.getColumnIndexOrThrow("functionariesData");
      final int _cursorIndexOfAdminSanctionAmount = _cursor.getColumnIndexOrThrow("adminSanctionAmount");
      final int _cursorIndexOfTechnicalSanctionAmount = _cursor.getColumnIndexOrThrow("technicalSanctionAmount");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfSubScheme = _cursor.getColumnIndexOrThrow("subScheme");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfBillType = _cursor.getColumnIndexOrThrow("billType");
      final int _cursorIndexOfUdAsnDate = _cursor.getColumnIndexOrThrow("udAsnDate");
      final int _cursorIndexOfUdAsnFile = _cursor.getColumnIndexOrThrow("udAsnFile");
      final int _cursorIndexOfYearOfSanction = _cursor.getColumnIndexOrThrow("yearOfSanction");
      final int _cursorIndexOfUdAsnAmount = _cursor.getColumnIndexOrThrow("udAsnAmount");
      final int _cursorIndexOfUdAsnNumber = _cursor.getColumnIndexOrThrow("udAsnNumber");
      final int _cursorIndexOfUdAsnDescription = _cursor.getColumnIndexOrThrow("udAsnDescription");
      final int _cursorIndexOfPerformanceGuranteeAmount = _cursor.getColumnIndexOrThrow("performanceGuranteeAmount");
      final int _cursorIndexOfBankGuranteeAmount = _cursor.getColumnIndexOrThrow("bankGuranteeAmount");
      final List<WorkRoomEntity> _result = new ArrayList<WorkRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkRoomEntity _item_1;
        _item_1 = new WorkRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item_1.setId(_tmpId);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _item_1.setWorkId(_tmpWorkId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item_1.setUlbId(_tmpUlbId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item_1.setCreatedAt(_tmpCreatedAt);
        final String _tmpWorkOrderNumber;
        _tmpWorkOrderNumber = _cursor.getString(_cursorIndexOfWorkOrderNumber);
        _item_1.setWorkOrderNumber(_tmpWorkOrderNumber);
        final String _tmpWorkIdentificationNumber;
        _tmpWorkIdentificationNumber = _cursor.getString(_cursorIndexOfWorkIdentificationNumber);
        _item_1.setWorkIdentificationNumber(_tmpWorkIdentificationNumber);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _item_1.setContractorCode(_tmpContractorCode);
        final long _tmpAgreementDate;
        _tmpAgreementDate = _cursor.getLong(_cursorIndexOfAgreementDate);
        _item_1.setAgreementDate(_tmpAgreementDate);
        final double _tmpAgreementAmount;
        _tmpAgreementAmount = _cursor.getDouble(_cursorIndexOfAgreementAmount);
        _item_1.setAgreementAmount(_tmpAgreementAmount);
        final double _tmpSecurityDeposit;
        _tmpSecurityDeposit = _cursor.getDouble(_cursorIndexOfSecurityDeposit);
        _item_1.setSecurityDeposit(_tmpSecurityDeposit);
        final double _tmpTenderPercentage;
        _tmpTenderPercentage = _cursor.getDouble(_cursorIndexOfTenderPercentage);
        _item_1.setTenderPercentage(_tmpTenderPercentage);
        final int _tmpContractPeriod;
        _tmpContractPeriod = _cursor.getInt(_cursorIndexOfContractPeriod);
        _item_1.setContractPeriod(_tmpContractPeriod);
        final double _tmpDefectLiabilityPeriod;
        _tmpDefectLiabilityPeriod = _cursor.getDouble(_cursorIndexOfDefectLiabilityPeriod);
        _item_1.setDefectLiabilityPeriod(_tmpDefectLiabilityPeriod);
        final String _tmpEngineerInChargeFirstName;
        _tmpEngineerInChargeFirstName = _cursor.getString(_cursorIndexOfEngineerInChargeFirstName);
        _item_1.setEngineerInChargeFirstName(_tmpEngineerInChargeFirstName);
        final String _tmpEngineerInChargeLastName;
        _tmpEngineerInChargeLastName = _cursor.getString(_cursorIndexOfEngineerInChargeLastName);
        _item_1.setEngineerInChargeLastName(_tmpEngineerInChargeLastName);
        final String _tmpEngineerInChargeDesignation;
        _tmpEngineerInChargeDesignation = _cursor.getString(_cursorIndexOfEngineerInChargeDesignation);
        _item_1.setEngineerInChargeDesignation(_tmpEngineerInChargeDesignation);
        final int _tmpStatusId;
        _tmpStatusId = _cursor.getInt(_cursorIndexOfStatusId);
        _item_1.setStatusId(_tmpStatusId);
        final String _tmpStatusName;
        _tmpStatusName = _cursor.getString(_cursorIndexOfStatusName);
        _item_1.setStatusName(_tmpStatusName);
        final String _tmpWardCode;
        _tmpWardCode = _cursor.getString(_cursorIndexOfWardCode);
        _item_1.setWardCode(_tmpWardCode);
        final String _tmpCancellationReason;
        _tmpCancellationReason = _cursor.getString(_cursorIndexOfCancellationReason);
        _item_1.setCancellationReason(_tmpCancellationReason);
        final String _tmpCancellationRemarks;
        _tmpCancellationRemarks = _cursor.getString(_cursorIndexOfCancellationRemarks);
        _item_1.setCancellationRemarks(_tmpCancellationRemarks);
        final double _tmpEmd2;
        _tmpEmd2 = _cursor.getDouble(_cursorIndexOfEmd2);
        _item_1.setEmd2(_tmpEmd2);
        final String _tmpContractPeriodInString;
        _tmpContractPeriodInString = _cursor.getString(_cursorIndexOfContractPeriodInString);
        _item_1.setContractPeriodInString(_tmpContractPeriodInString);
        final double _tmpAsdAmount;
        _tmpAsdAmount = _cursor.getDouble(_cursorIndexOfAsdAmount);
        _item_1.setAsdAmount(_tmpAsdAmount);
        final double _tmpEmd1Amount;
        _tmpEmd1Amount = _cursor.getDouble(_cursorIndexOfEmd1Amount);
        _item_1.setEmd1Amount(_tmpEmd1Amount);
        final String _tmpLineEstimateNumber;
        _tmpLineEstimateNumber = _cursor.getString(_cursorIndexOfLineEstimateNumber);
        _item_1.setLineEstimateNumber(_tmpLineEstimateNumber);
        final String _tmpDepartment;
        _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
        _item_1.setDepartment(_tmpDepartment);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _item_1.setSubject(_tmpSubject);
        final String _tmpWard;
        _tmpWard = _cursor.getString(_cursorIndexOfWard);
        _item_1.setWard(_tmpWard);
        final String _tmpLocality;
        _tmpLocality = _cursor.getString(_cursorIndexOfLocality);
        _item_1.setLocality(_tmpLocality);
        final String _tmpNatureOfWork;
        _tmpNatureOfWork = _cursor.getString(_cursorIndexOfNatureOfWork);
        _item_1.setNatureOfWork(_tmpNatureOfWork);
        final String _tmpWorkType;
        _tmpWorkType = _cursor.getString(_cursorIndexOfWorkType);
        _item_1.setWorkType(_tmpWorkType);
        final String _tmpWorkTypeId;
        _tmpWorkTypeId = _cursor.getString(_cursorIndexOfWorkTypeId);
        _item_1.setWorkTypeId(_tmpWorkTypeId);
        final String _tmpModeOfAllotment;
        _tmpModeOfAllotment = _cursor.getString(_cursorIndexOfModeOfAllotment);
        _item_1.setModeOfAllotment(_tmpModeOfAllotment);
        final double _tmpLatitude;
        _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
        _item_1.setLatitude(_tmpLatitude);
        final double _tmpLongitude;
        _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
        _item_1.setLongitude(_tmpLongitude);
        final int _tmpAddedToWatchlist;
        _tmpAddedToWatchlist = _cursor.getInt(_cursorIndexOfAddedToWatchlist);
        _item_1.setAddedToWatchlist(_tmpAddedToWatchlist);
        final int _tmpMbookCreated;
        _tmpMbookCreated = _cursor.getInt(_cursorIndexOfMbookCreated);
        _item_1.setMbookCreated(_tmpMbookCreated);
        final String _tmpAdminSanctionNumber;
        _tmpAdminSanctionNumber = _cursor.getString(_cursorIndexOfAdminSanctionNumber);
        _item_1.setAdminSanctionNumber(_tmpAdminSanctionNumber);
        final long _tmpAdminSanctionDate;
        _tmpAdminSanctionDate = _cursor.getLong(_cursorIndexOfAdminSanctionDate);
        _item_1.setAdminSanctionDate(_tmpAdminSanctionDate);
        final String _tmpAdminSanctionBy;
        _tmpAdminSanctionBy = _cursor.getString(_cursorIndexOfAdminSanctionBy);
        _item_1.setAdminSanctionBy(_tmpAdminSanctionBy);
        final String _tmpTechnicalSanctionNumber;
        _tmpTechnicalSanctionNumber = _cursor.getString(_cursorIndexOfTechnicalSanctionNumber);
        _item_1.setTechnicalSanctionNumber(_tmpTechnicalSanctionNumber);
        final long _tmpTechnicalSanctionDate;
        _tmpTechnicalSanctionDate = _cursor.getLong(_cursorIndexOfTechnicalSanctionDate);
        _item_1.setTechnicalSanctionDate(_tmpTechnicalSanctionDate);
        final String _tmpTechnicalSanctionBy;
        _tmpTechnicalSanctionBy = _cursor.getString(_cursorIndexOfTechnicalSanctionBy);
        _item_1.setTechnicalSanctionBy(_tmpTechnicalSanctionBy);
        final double _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getDouble(_cursorIndexOfWorkProgressPercentage);
        _item_1.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final int _tmpInitialInspectionCompleted;
        _tmpInitialInspectionCompleted = _cursor.getInt(_cursorIndexOfInitialInspectionCompleted);
        _item_1.setInitialInspectionCompleted(_tmpInitialInspectionCompleted);
        final String _tmpAgreementNumber;
        _tmpAgreementNumber = _cursor.getString(_cursorIndexOfAgreementNumber);
        _item_1.setAgreementNumber(_tmpAgreementNumber);
        final double _tmpEstimatedContractValue;
        _tmpEstimatedContractValue = _cursor.getDouble(_cursorIndexOfEstimatedContractValue);
        _item_1.setEstimatedContractValue(_tmpEstimatedContractValue);
        final int _tmpInMBookHierarchy;
        _tmpInMBookHierarchy = _cursor.getInt(_cursorIndexOfInMBookHierarchy);
        _item_1.setInMBookHierarchy(_tmpInMBookHierarchy);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item_1.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _item_1.setMainCategoryId(_tmpMainCategoryId);
        final double _tmpEstimateAmount;
        _tmpEstimateAmount = _cursor.getDouble(_cursorIndexOfEstimateAmount);
        _item_1.setEstimateAmount(_tmpEstimateAmount);
        final int _tmpAreFortNightsCreated;
        _tmpAreFortNightsCreated = _cursor.getInt(_cursorIndexOfAreFortNightsCreated);
        _item_1.setAreFortNightsCreated(_tmpAreFortNightsCreated);
        final int _tmpIsActive;
        _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
        _item_1.setIsActive(_tmpIsActive);
        final int _tmpIsRetendered;
        _tmpIsRetendered = _cursor.getInt(_cursorIndexOfIsRetendered);
        _item_1.setIsRetendered(_tmpIsRetendered);
        final int _tmpIsFinalBillGenerated;
        _tmpIsFinalBillGenerated = _cursor.getInt(_cursorIndexOfIsFinalBillGenerated);
        _item_1.setIsFinalBillGenerated(_tmpIsFinalBillGenerated);
        final String _tmpRecommendedBy;
        _tmpRecommendedBy = _cursor.getString(_cursorIndexOfRecommendedBy);
        _item_1.setRecommendedBy(_tmpRecommendedBy);
        final String _tmpParentWinCode;
        _tmpParentWinCode = _cursor.getString(_cursorIndexOfParentWinCode);
        _item_1.setParentWinCode(_tmpParentWinCode);
        final String _tmpParentWorkName;
        _tmpParentWorkName = _cursor.getString(_cursorIndexOfParentWorkName);
        _item_1.setParentWorkName(_tmpParentWorkName);
        final int _tmpSkipAgreement;
        _tmpSkipAgreement = _cursor.getInt(_cursorIndexOfSkipAgreement);
        _item_1.setSkipAgreement(_tmpSkipAgreement);
        final int _tmpIsMigratedFromTransitional;
        _tmpIsMigratedFromTransitional = _cursor.getInt(_cursorIndexOfIsMigratedFromTransitional);
        _item_1.setIsMigratedFromTransitional(_tmpIsMigratedFromTransitional);
        final String _tmpMigrationStage;
        _tmpMigrationStage = _cursor.getString(_cursorIndexOfMigrationStage);
        _item_1.setMigrationStage(_tmpMigrationStage);
        final String _tmpAreas;
        _tmpAreas = _cursor.getString(_cursorIndexOfAreas);
        _item_1.setAreas(_tmpAreas);
        final String _tmpFunctionariesData;
        _tmpFunctionariesData = _cursor.getString(_cursorIndexOfFunctionariesData);
        _item_1.setFunctionariesData(_tmpFunctionariesData);
        final double _tmpAdminSanctionAmount;
        _tmpAdminSanctionAmount = _cursor.getDouble(_cursorIndexOfAdminSanctionAmount);
        _item_1.setAdminSanctionAmount(_tmpAdminSanctionAmount);
        final double _tmpTechnicalSanctionAmount;
        _tmpTechnicalSanctionAmount = _cursor.getDouble(_cursorIndexOfTechnicalSanctionAmount);
        _item_1.setTechnicalSanctionAmount(_tmpTechnicalSanctionAmount);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item_1.setScheme(_tmpScheme);
        final String _tmpSubScheme;
        _tmpSubScheme = _cursor.getString(_cursorIndexOfSubScheme);
        _item_1.setSubScheme(_tmpSubScheme);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _item_1.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _item_1.setEndDate(_tmpEndDate);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item_1.setContractorName(_tmpContractorName);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item_1.setFileNumber(_tmpFileNumber);
        final String _tmpBillType;
        _tmpBillType = _cursor.getString(_cursorIndexOfBillType);
        _item_1.setBillType(_tmpBillType);
        final long _tmpUdAsnDate;
        _tmpUdAsnDate = _cursor.getLong(_cursorIndexOfUdAsnDate);
        _item_1.setUdAsnDate(_tmpUdAsnDate);
        final String _tmpUdAsnFile;
        _tmpUdAsnFile = _cursor.getString(_cursorIndexOfUdAsnFile);
        _item_1.setUdAsnFile(_tmpUdAsnFile);
        final String _tmpYearOfSanction;
        _tmpYearOfSanction = _cursor.getString(_cursorIndexOfYearOfSanction);
        _item_1.setYearOfSanction(_tmpYearOfSanction);
        final double _tmpUdAsnAmount;
        _tmpUdAsnAmount = _cursor.getDouble(_cursorIndexOfUdAsnAmount);
        _item_1.setUdAsnAmount(_tmpUdAsnAmount);
        final String _tmpUdAsnNumber;
        _tmpUdAsnNumber = _cursor.getString(_cursorIndexOfUdAsnNumber);
        _item_1.setUdAsnNumber(_tmpUdAsnNumber);
        final String _tmpUdAsnDescription;
        _tmpUdAsnDescription = _cursor.getString(_cursorIndexOfUdAsnDescription);
        _item_1.setUdAsnDescription(_tmpUdAsnDescription);
        final double _tmpPerformanceGuranteeAmount;
        _tmpPerformanceGuranteeAmount = _cursor.getDouble(_cursorIndexOfPerformanceGuranteeAmount);
        _item_1.setPerformanceGuranteeAmount(_tmpPerformanceGuranteeAmount);
        final double _tmpBankGuranteeAmount;
        _tmpBankGuranteeAmount = _cursor.getDouble(_cursorIndexOfBankGuranteeAmount);
        _item_1.setBankGuranteeAmount(_tmpBankGuranteeAmount);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public WorkRoomEntity getWorkDetailsByWinCode(String workId) {
    final String _sql = "SELECT * FROM work WHERE workIdentificationNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkOrderNumber = _cursor.getColumnIndexOrThrow("workOrderNumber");
      final int _cursorIndexOfWorkIdentificationNumber = _cursor.getColumnIndexOrThrow("workIdentificationNumber");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final int _cursorIndexOfAgreementDate = _cursor.getColumnIndexOrThrow("agreementDate");
      final int _cursorIndexOfAgreementAmount = _cursor.getColumnIndexOrThrow("agreementAmount");
      final int _cursorIndexOfSecurityDeposit = _cursor.getColumnIndexOrThrow("securityDeposit");
      final int _cursorIndexOfTenderPercentage = _cursor.getColumnIndexOrThrow("tenderPercentage");
      final int _cursorIndexOfContractPeriod = _cursor.getColumnIndexOrThrow("contractPeriod");
      final int _cursorIndexOfDefectLiabilityPeriod = _cursor.getColumnIndexOrThrow("defectLiabilityPeriod");
      final int _cursorIndexOfEngineerInChargeFirstName = _cursor.getColumnIndexOrThrow("engineerInChargeFirstName");
      final int _cursorIndexOfEngineerInChargeLastName = _cursor.getColumnIndexOrThrow("engineerInChargeLastName");
      final int _cursorIndexOfEngineerInChargeDesignation = _cursor.getColumnIndexOrThrow("engineerInChargeDesignation");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfStatusName = _cursor.getColumnIndexOrThrow("statusName");
      final int _cursorIndexOfWardCode = _cursor.getColumnIndexOrThrow("wardCode");
      final int _cursorIndexOfCancellationReason = _cursor.getColumnIndexOrThrow("cancellationReason");
      final int _cursorIndexOfCancellationRemarks = _cursor.getColumnIndexOrThrow("cancellationRemarks");
      final int _cursorIndexOfEmd2 = _cursor.getColumnIndexOrThrow("emd2");
      final int _cursorIndexOfContractPeriodInString = _cursor.getColumnIndexOrThrow("contractPeriodInString");
      final int _cursorIndexOfAsdAmount = _cursor.getColumnIndexOrThrow("asdAmount");
      final int _cursorIndexOfEmd1Amount = _cursor.getColumnIndexOrThrow("emd1Amount");
      final int _cursorIndexOfLineEstimateNumber = _cursor.getColumnIndexOrThrow("lineEstimateNumber");
      final int _cursorIndexOfDepartment = _cursor.getColumnIndexOrThrow("department");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWard = _cursor.getColumnIndexOrThrow("ward");
      final int _cursorIndexOfLocality = _cursor.getColumnIndexOrThrow("locality");
      final int _cursorIndexOfNatureOfWork = _cursor.getColumnIndexOrThrow("natureOfWork");
      final int _cursorIndexOfWorkType = _cursor.getColumnIndexOrThrow("workType");
      final int _cursorIndexOfWorkTypeId = _cursor.getColumnIndexOrThrow("workTypeId");
      final int _cursorIndexOfModeOfAllotment = _cursor.getColumnIndexOrThrow("modeOfAllotment");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfAddedToWatchlist = _cursor.getColumnIndexOrThrow("addedToWatchlist");
      final int _cursorIndexOfMbookCreated = _cursor.getColumnIndexOrThrow("mbookCreated");
      final int _cursorIndexOfAdminSanctionNumber = _cursor.getColumnIndexOrThrow("adminSanctionNumber");
      final int _cursorIndexOfAdminSanctionDate = _cursor.getColumnIndexOrThrow("adminSanctionDate");
      final int _cursorIndexOfAdminSanctionBy = _cursor.getColumnIndexOrThrow("adminSanctionBy");
      final int _cursorIndexOfTechnicalSanctionNumber = _cursor.getColumnIndexOrThrow("technicalSanctionNumber");
      final int _cursorIndexOfTechnicalSanctionDate = _cursor.getColumnIndexOrThrow("technicalSanctionDate");
      final int _cursorIndexOfTechnicalSanctionBy = _cursor.getColumnIndexOrThrow("technicalSanctionBy");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfInitialInspectionCompleted = _cursor.getColumnIndexOrThrow("initialInspectionCompleted");
      final int _cursorIndexOfAgreementNumber = _cursor.getColumnIndexOrThrow("agreementNumber");
      final int _cursorIndexOfEstimatedContractValue = _cursor.getColumnIndexOrThrow("estimatedContractValue");
      final int _cursorIndexOfInMBookHierarchy = _cursor.getColumnIndexOrThrow("inMBookHierarchy");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfEstimateAmount = _cursor.getColumnIndexOrThrow("estimateAmount");
      final int _cursorIndexOfAreFortNightsCreated = _cursor.getColumnIndexOrThrow("areFortNightsCreated");
      final int _cursorIndexOfIsActive = _cursor.getColumnIndexOrThrow("isActive");
      final int _cursorIndexOfIsRetendered = _cursor.getColumnIndexOrThrow("isRetendered");
      final int _cursorIndexOfIsFinalBillGenerated = _cursor.getColumnIndexOrThrow("isFinalBillGenerated");
      final int _cursorIndexOfRecommendedBy = _cursor.getColumnIndexOrThrow("recommendedBy");
      final int _cursorIndexOfParentWinCode = _cursor.getColumnIndexOrThrow("parentWinCode");
      final int _cursorIndexOfParentWorkName = _cursor.getColumnIndexOrThrow("parentWorkName");
      final int _cursorIndexOfSkipAgreement = _cursor.getColumnIndexOrThrow("skipAgreement");
      final int _cursorIndexOfIsMigratedFromTransitional = _cursor.getColumnIndexOrThrow("isMigratedFromTransitional");
      final int _cursorIndexOfMigrationStage = _cursor.getColumnIndexOrThrow("migrationStage");
      final int _cursorIndexOfAreas = _cursor.getColumnIndexOrThrow("areas");
      final int _cursorIndexOfFunctionariesData = _cursor.getColumnIndexOrThrow("functionariesData");
      final int _cursorIndexOfAdminSanctionAmount = _cursor.getColumnIndexOrThrow("adminSanctionAmount");
      final int _cursorIndexOfTechnicalSanctionAmount = _cursor.getColumnIndexOrThrow("technicalSanctionAmount");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfSubScheme = _cursor.getColumnIndexOrThrow("subScheme");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfBillType = _cursor.getColumnIndexOrThrow("billType");
      final int _cursorIndexOfUdAsnDate = _cursor.getColumnIndexOrThrow("udAsnDate");
      final int _cursorIndexOfUdAsnFile = _cursor.getColumnIndexOrThrow("udAsnFile");
      final int _cursorIndexOfYearOfSanction = _cursor.getColumnIndexOrThrow("yearOfSanction");
      final int _cursorIndexOfUdAsnAmount = _cursor.getColumnIndexOrThrow("udAsnAmount");
      final int _cursorIndexOfUdAsnNumber = _cursor.getColumnIndexOrThrow("udAsnNumber");
      final int _cursorIndexOfUdAsnDescription = _cursor.getColumnIndexOrThrow("udAsnDescription");
      final int _cursorIndexOfPerformanceGuranteeAmount = _cursor.getColumnIndexOrThrow("performanceGuranteeAmount");
      final int _cursorIndexOfBankGuranteeAmount = _cursor.getColumnIndexOrThrow("bankGuranteeAmount");
      final WorkRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new WorkRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _result.setWorkId(_tmpWorkId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _result.setUlbId(_tmpUlbId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpWorkOrderNumber;
        _tmpWorkOrderNumber = _cursor.getString(_cursorIndexOfWorkOrderNumber);
        _result.setWorkOrderNumber(_tmpWorkOrderNumber);
        final String _tmpWorkIdentificationNumber;
        _tmpWorkIdentificationNumber = _cursor.getString(_cursorIndexOfWorkIdentificationNumber);
        _result.setWorkIdentificationNumber(_tmpWorkIdentificationNumber);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _result.setContractorCode(_tmpContractorCode);
        final long _tmpAgreementDate;
        _tmpAgreementDate = _cursor.getLong(_cursorIndexOfAgreementDate);
        _result.setAgreementDate(_tmpAgreementDate);
        final double _tmpAgreementAmount;
        _tmpAgreementAmount = _cursor.getDouble(_cursorIndexOfAgreementAmount);
        _result.setAgreementAmount(_tmpAgreementAmount);
        final double _tmpSecurityDeposit;
        _tmpSecurityDeposit = _cursor.getDouble(_cursorIndexOfSecurityDeposit);
        _result.setSecurityDeposit(_tmpSecurityDeposit);
        final double _tmpTenderPercentage;
        _tmpTenderPercentage = _cursor.getDouble(_cursorIndexOfTenderPercentage);
        _result.setTenderPercentage(_tmpTenderPercentage);
        final int _tmpContractPeriod;
        _tmpContractPeriod = _cursor.getInt(_cursorIndexOfContractPeriod);
        _result.setContractPeriod(_tmpContractPeriod);
        final double _tmpDefectLiabilityPeriod;
        _tmpDefectLiabilityPeriod = _cursor.getDouble(_cursorIndexOfDefectLiabilityPeriod);
        _result.setDefectLiabilityPeriod(_tmpDefectLiabilityPeriod);
        final String _tmpEngineerInChargeFirstName;
        _tmpEngineerInChargeFirstName = _cursor.getString(_cursorIndexOfEngineerInChargeFirstName);
        _result.setEngineerInChargeFirstName(_tmpEngineerInChargeFirstName);
        final String _tmpEngineerInChargeLastName;
        _tmpEngineerInChargeLastName = _cursor.getString(_cursorIndexOfEngineerInChargeLastName);
        _result.setEngineerInChargeLastName(_tmpEngineerInChargeLastName);
        final String _tmpEngineerInChargeDesignation;
        _tmpEngineerInChargeDesignation = _cursor.getString(_cursorIndexOfEngineerInChargeDesignation);
        _result.setEngineerInChargeDesignation(_tmpEngineerInChargeDesignation);
        final int _tmpStatusId;
        _tmpStatusId = _cursor.getInt(_cursorIndexOfStatusId);
        _result.setStatusId(_tmpStatusId);
        final String _tmpStatusName;
        _tmpStatusName = _cursor.getString(_cursorIndexOfStatusName);
        _result.setStatusName(_tmpStatusName);
        final String _tmpWardCode;
        _tmpWardCode = _cursor.getString(_cursorIndexOfWardCode);
        _result.setWardCode(_tmpWardCode);
        final String _tmpCancellationReason;
        _tmpCancellationReason = _cursor.getString(_cursorIndexOfCancellationReason);
        _result.setCancellationReason(_tmpCancellationReason);
        final String _tmpCancellationRemarks;
        _tmpCancellationRemarks = _cursor.getString(_cursorIndexOfCancellationRemarks);
        _result.setCancellationRemarks(_tmpCancellationRemarks);
        final double _tmpEmd2;
        _tmpEmd2 = _cursor.getDouble(_cursorIndexOfEmd2);
        _result.setEmd2(_tmpEmd2);
        final String _tmpContractPeriodInString;
        _tmpContractPeriodInString = _cursor.getString(_cursorIndexOfContractPeriodInString);
        _result.setContractPeriodInString(_tmpContractPeriodInString);
        final double _tmpAsdAmount;
        _tmpAsdAmount = _cursor.getDouble(_cursorIndexOfAsdAmount);
        _result.setAsdAmount(_tmpAsdAmount);
        final double _tmpEmd1Amount;
        _tmpEmd1Amount = _cursor.getDouble(_cursorIndexOfEmd1Amount);
        _result.setEmd1Amount(_tmpEmd1Amount);
        final String _tmpLineEstimateNumber;
        _tmpLineEstimateNumber = _cursor.getString(_cursorIndexOfLineEstimateNumber);
        _result.setLineEstimateNumber(_tmpLineEstimateNumber);
        final String _tmpDepartment;
        _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
        _result.setDepartment(_tmpDepartment);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _result.setSubject(_tmpSubject);
        final String _tmpWard;
        _tmpWard = _cursor.getString(_cursorIndexOfWard);
        _result.setWard(_tmpWard);
        final String _tmpLocality;
        _tmpLocality = _cursor.getString(_cursorIndexOfLocality);
        _result.setLocality(_tmpLocality);
        final String _tmpNatureOfWork;
        _tmpNatureOfWork = _cursor.getString(_cursorIndexOfNatureOfWork);
        _result.setNatureOfWork(_tmpNatureOfWork);
        final String _tmpWorkType;
        _tmpWorkType = _cursor.getString(_cursorIndexOfWorkType);
        _result.setWorkType(_tmpWorkType);
        final String _tmpWorkTypeId;
        _tmpWorkTypeId = _cursor.getString(_cursorIndexOfWorkTypeId);
        _result.setWorkTypeId(_tmpWorkTypeId);
        final String _tmpModeOfAllotment;
        _tmpModeOfAllotment = _cursor.getString(_cursorIndexOfModeOfAllotment);
        _result.setModeOfAllotment(_tmpModeOfAllotment);
        final double _tmpLatitude;
        _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
        _result.setLatitude(_tmpLatitude);
        final double _tmpLongitude;
        _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
        _result.setLongitude(_tmpLongitude);
        final int _tmpAddedToWatchlist;
        _tmpAddedToWatchlist = _cursor.getInt(_cursorIndexOfAddedToWatchlist);
        _result.setAddedToWatchlist(_tmpAddedToWatchlist);
        final int _tmpMbookCreated;
        _tmpMbookCreated = _cursor.getInt(_cursorIndexOfMbookCreated);
        _result.setMbookCreated(_tmpMbookCreated);
        final String _tmpAdminSanctionNumber;
        _tmpAdminSanctionNumber = _cursor.getString(_cursorIndexOfAdminSanctionNumber);
        _result.setAdminSanctionNumber(_tmpAdminSanctionNumber);
        final long _tmpAdminSanctionDate;
        _tmpAdminSanctionDate = _cursor.getLong(_cursorIndexOfAdminSanctionDate);
        _result.setAdminSanctionDate(_tmpAdminSanctionDate);
        final String _tmpAdminSanctionBy;
        _tmpAdminSanctionBy = _cursor.getString(_cursorIndexOfAdminSanctionBy);
        _result.setAdminSanctionBy(_tmpAdminSanctionBy);
        final String _tmpTechnicalSanctionNumber;
        _tmpTechnicalSanctionNumber = _cursor.getString(_cursorIndexOfTechnicalSanctionNumber);
        _result.setTechnicalSanctionNumber(_tmpTechnicalSanctionNumber);
        final long _tmpTechnicalSanctionDate;
        _tmpTechnicalSanctionDate = _cursor.getLong(_cursorIndexOfTechnicalSanctionDate);
        _result.setTechnicalSanctionDate(_tmpTechnicalSanctionDate);
        final String _tmpTechnicalSanctionBy;
        _tmpTechnicalSanctionBy = _cursor.getString(_cursorIndexOfTechnicalSanctionBy);
        _result.setTechnicalSanctionBy(_tmpTechnicalSanctionBy);
        final double _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getDouble(_cursorIndexOfWorkProgressPercentage);
        _result.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final int _tmpInitialInspectionCompleted;
        _tmpInitialInspectionCompleted = _cursor.getInt(_cursorIndexOfInitialInspectionCompleted);
        _result.setInitialInspectionCompleted(_tmpInitialInspectionCompleted);
        final String _tmpAgreementNumber;
        _tmpAgreementNumber = _cursor.getString(_cursorIndexOfAgreementNumber);
        _result.setAgreementNumber(_tmpAgreementNumber);
        final double _tmpEstimatedContractValue;
        _tmpEstimatedContractValue = _cursor.getDouble(_cursorIndexOfEstimatedContractValue);
        _result.setEstimatedContractValue(_tmpEstimatedContractValue);
        final int _tmpInMBookHierarchy;
        _tmpInMBookHierarchy = _cursor.getInt(_cursorIndexOfInMBookHierarchy);
        _result.setInMBookHierarchy(_tmpInMBookHierarchy);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _result.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _result.setMainCategoryId(_tmpMainCategoryId);
        final double _tmpEstimateAmount;
        _tmpEstimateAmount = _cursor.getDouble(_cursorIndexOfEstimateAmount);
        _result.setEstimateAmount(_tmpEstimateAmount);
        final int _tmpAreFortNightsCreated;
        _tmpAreFortNightsCreated = _cursor.getInt(_cursorIndexOfAreFortNightsCreated);
        _result.setAreFortNightsCreated(_tmpAreFortNightsCreated);
        final int _tmpIsActive;
        _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
        _result.setIsActive(_tmpIsActive);
        final int _tmpIsRetendered;
        _tmpIsRetendered = _cursor.getInt(_cursorIndexOfIsRetendered);
        _result.setIsRetendered(_tmpIsRetendered);
        final int _tmpIsFinalBillGenerated;
        _tmpIsFinalBillGenerated = _cursor.getInt(_cursorIndexOfIsFinalBillGenerated);
        _result.setIsFinalBillGenerated(_tmpIsFinalBillGenerated);
        final String _tmpRecommendedBy;
        _tmpRecommendedBy = _cursor.getString(_cursorIndexOfRecommendedBy);
        _result.setRecommendedBy(_tmpRecommendedBy);
        final String _tmpParentWinCode;
        _tmpParentWinCode = _cursor.getString(_cursorIndexOfParentWinCode);
        _result.setParentWinCode(_tmpParentWinCode);
        final String _tmpParentWorkName;
        _tmpParentWorkName = _cursor.getString(_cursorIndexOfParentWorkName);
        _result.setParentWorkName(_tmpParentWorkName);
        final int _tmpSkipAgreement;
        _tmpSkipAgreement = _cursor.getInt(_cursorIndexOfSkipAgreement);
        _result.setSkipAgreement(_tmpSkipAgreement);
        final int _tmpIsMigratedFromTransitional;
        _tmpIsMigratedFromTransitional = _cursor.getInt(_cursorIndexOfIsMigratedFromTransitional);
        _result.setIsMigratedFromTransitional(_tmpIsMigratedFromTransitional);
        final String _tmpMigrationStage;
        _tmpMigrationStage = _cursor.getString(_cursorIndexOfMigrationStage);
        _result.setMigrationStage(_tmpMigrationStage);
        final String _tmpAreas;
        _tmpAreas = _cursor.getString(_cursorIndexOfAreas);
        _result.setAreas(_tmpAreas);
        final String _tmpFunctionariesData;
        _tmpFunctionariesData = _cursor.getString(_cursorIndexOfFunctionariesData);
        _result.setFunctionariesData(_tmpFunctionariesData);
        final double _tmpAdminSanctionAmount;
        _tmpAdminSanctionAmount = _cursor.getDouble(_cursorIndexOfAdminSanctionAmount);
        _result.setAdminSanctionAmount(_tmpAdminSanctionAmount);
        final double _tmpTechnicalSanctionAmount;
        _tmpTechnicalSanctionAmount = _cursor.getDouble(_cursorIndexOfTechnicalSanctionAmount);
        _result.setTechnicalSanctionAmount(_tmpTechnicalSanctionAmount);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _result.setScheme(_tmpScheme);
        final String _tmpSubScheme;
        _tmpSubScheme = _cursor.getString(_cursorIndexOfSubScheme);
        _result.setSubScheme(_tmpSubScheme);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _result.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _result.setEndDate(_tmpEndDate);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _result.setContractorName(_tmpContractorName);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _result.setFileNumber(_tmpFileNumber);
        final String _tmpBillType;
        _tmpBillType = _cursor.getString(_cursorIndexOfBillType);
        _result.setBillType(_tmpBillType);
        final long _tmpUdAsnDate;
        _tmpUdAsnDate = _cursor.getLong(_cursorIndexOfUdAsnDate);
        _result.setUdAsnDate(_tmpUdAsnDate);
        final String _tmpUdAsnFile;
        _tmpUdAsnFile = _cursor.getString(_cursorIndexOfUdAsnFile);
        _result.setUdAsnFile(_tmpUdAsnFile);
        final String _tmpYearOfSanction;
        _tmpYearOfSanction = _cursor.getString(_cursorIndexOfYearOfSanction);
        _result.setYearOfSanction(_tmpYearOfSanction);
        final double _tmpUdAsnAmount;
        _tmpUdAsnAmount = _cursor.getDouble(_cursorIndexOfUdAsnAmount);
        _result.setUdAsnAmount(_tmpUdAsnAmount);
        final String _tmpUdAsnNumber;
        _tmpUdAsnNumber = _cursor.getString(_cursorIndexOfUdAsnNumber);
        _result.setUdAsnNumber(_tmpUdAsnNumber);
        final String _tmpUdAsnDescription;
        _tmpUdAsnDescription = _cursor.getString(_cursorIndexOfUdAsnDescription);
        _result.setUdAsnDescription(_tmpUdAsnDescription);
        final double _tmpPerformanceGuranteeAmount;
        _tmpPerformanceGuranteeAmount = _cursor.getDouble(_cursorIndexOfPerformanceGuranteeAmount);
        _result.setPerformanceGuranteeAmount(_tmpPerformanceGuranteeAmount);
        final double _tmpBankGuranteeAmount;
        _tmpBankGuranteeAmount = _cursor.getDouble(_cursorIndexOfBankGuranteeAmount);
        _result.setBankGuranteeAmount(_tmpBankGuranteeAmount);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getWinCodeByWorkId(String workId) {
    final String _sql = "SELECT workIdentificationNumber FROM work WHERE workId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final String _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getString(0);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getWorkNameByWinCode(String workIdentificationNumber) {
    final String _sql = "SELECT subject FROM work WHERE workIdentificationNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workIdentificationNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workIdentificationNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final String _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getString(0);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getWorkNameByWorkId(String workId) {
    final String _sql = "SELECT subject FROM work WHERE workId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final String _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getString(0);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getContractorCode(String workId) {
    final String _sql = "SELECT contractorCode FROM work WHERE workId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final String _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getString(0);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
