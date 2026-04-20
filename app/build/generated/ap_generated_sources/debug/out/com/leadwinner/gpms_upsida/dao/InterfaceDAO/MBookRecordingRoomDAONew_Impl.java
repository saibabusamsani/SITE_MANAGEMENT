package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MBookRecordingRoomDAONew_Impl implements MBookRecordingRoomDAONew {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMbookRecordingRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfMbookRecordingRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllRecords;

  private final SharedSQLiteStatement __preparedStmtOfUpdateReadStatusSent;

  private final SharedSQLiteStatement __preparedStmtOfUpdateCheckMeasureDraftStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateDraftMbReferenceNumber;

  private final SharedSQLiteStatement __preparedStmtOfUpdateFlagForCheckM;

  private final SharedSQLiteStatement __preparedStmtOfDeleteBOQMeasurement;

  private final SharedSQLiteStatement __preparedStmtOfDeleteBOQMeasurementByMBReference;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWinCode;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSyncStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldRecords;

  public MBookRecordingRoomDAONew_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMbookRecordingRoomEntity = new EntityInsertionAdapter<MbookRecordingRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `mbookRecording`(`id`,`mbRecordingId`,`workOrderId`,`workName`,`createdBy`,`ulbId`,`recordingDate`,`createdAt`,`employeeId`,`gpsLocation`,`comments`,`previousComments`,`defectsDescription`,`actionToBeTaken`,`referenceNumber`,`engineerSignature`,`contractorSignature`,`winCode`,`mbReferenceNumber`,`mbookId`,`senderFirstName`,`senderLastName`,`senderDesignation`,`contractorName`,`syncStatus`,`isCheckMeasurement`,`readStatus`,`isApproved`,`isFinalApprover`,`boqStatus`,`readStatusSent`,`nextApprover`,`isCheckMeasureInDraft`,`draftMbReferenceNumber`,`isRecordedFromCloud`,`checkedPercentage`,`hierarchyLevel`,`mbookReferenceNumber`,`hierarchyOrder`,`fileNumber`,`periodOfWork`,`dateOfMeasurement`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MbookRecordingRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMbRecordingId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMbRecordingId());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWorkOrderId());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkName());
        }
        if (value.getCreatedBy() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCreatedBy());
        }
        if (value.getUlbId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getUlbId());
        }
        stmt.bindLong(7, value.getRecordingDate());
        stmt.bindLong(8, value.getCreatedAt());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getEmployeeId());
        }
        if (value.getGpsLocation() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getGpsLocation());
        }
        if (value.getComments() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getComments());
        }
        if (value.getPreviousComments() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getPreviousComments());
        }
        if (value.getDefectsDescription() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getDefectsDescription());
        }
        if (value.getActionToBeTaken() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getActionToBeTaken());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getReferenceNumber());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getEngineerSignature());
        }
        if (value.getContractorSignature() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getContractorSignature());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getWinCode());
        }
        if (value.getMbReferenceNumber() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getMbReferenceNumber());
        }
        if (value.getMbookId() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getMbookId());
        }
        if (value.getSenderFirstName() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getSenderFirstName());
        }
        if (value.getSenderLastName() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getSenderLastName());
        }
        if (value.getSenderDesignation() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getSenderDesignation());
        }
        if (value.getContractorName() == null) {
          stmt.bindNull(24);
        } else {
          stmt.bindString(24, value.getContractorName());
        }
        stmt.bindLong(25, value.getSyncStatus());
        stmt.bindLong(26, value.getIsCheckMeasurement());
        stmt.bindLong(27, value.getReadStatus());
        stmt.bindLong(28, value.getIsApproved());
        stmt.bindLong(29, value.getIsFinalApprover());
        stmt.bindLong(30, value.getBoqStatus());
        stmt.bindLong(31, value.getReadStatusSent());
        if (value.getNextApprover() == null) {
          stmt.bindNull(32);
        } else {
          stmt.bindString(32, value.getNextApprover());
        }
        stmt.bindLong(33, value.getIsCheckMeasureInDraft());
        if (value.getDraftMbReferenceNumber() == null) {
          stmt.bindNull(34);
        } else {
          stmt.bindString(34, value.getDraftMbReferenceNumber());
        }
        stmt.bindLong(35, value.getIsRecordedFromCloud());
        stmt.bindDouble(36, value.getCheckedPercentage());
        stmt.bindLong(37, value.getHierarchyLevel());
        if (value.getMbookReferenceNumber() == null) {
          stmt.bindNull(38);
        } else {
          stmt.bindString(38, value.getMbookReferenceNumber());
        }
        stmt.bindLong(39, value.getHierarchyOrder());
        if (value.getFileNumber() == null) {
          stmt.bindNull(40);
        } else {
          stmt.bindString(40, value.getFileNumber());
        }
        if (value.getPeriodOfWork() == null) {
          stmt.bindNull(41);
        } else {
          stmt.bindString(41, value.getPeriodOfWork());
        }
        stmt.bindLong(42, value.getDateOfMeasurement());
      }
    };
    this.__updateAdapterOfMbookRecordingRoomEntity = new EntityDeletionOrUpdateAdapter<MbookRecordingRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `mbookRecording` SET `id` = ?,`mbRecordingId` = ?,`workOrderId` = ?,`workName` = ?,`createdBy` = ?,`ulbId` = ?,`recordingDate` = ?,`createdAt` = ?,`employeeId` = ?,`gpsLocation` = ?,`comments` = ?,`previousComments` = ?,`defectsDescription` = ?,`actionToBeTaken` = ?,`referenceNumber` = ?,`engineerSignature` = ?,`contractorSignature` = ?,`winCode` = ?,`mbReferenceNumber` = ?,`mbookId` = ?,`senderFirstName` = ?,`senderLastName` = ?,`senderDesignation` = ?,`contractorName` = ?,`syncStatus` = ?,`isCheckMeasurement` = ?,`readStatus` = ?,`isApproved` = ?,`isFinalApprover` = ?,`boqStatus` = ?,`readStatusSent` = ?,`nextApprover` = ?,`isCheckMeasureInDraft` = ?,`draftMbReferenceNumber` = ?,`isRecordedFromCloud` = ?,`checkedPercentage` = ?,`hierarchyLevel` = ?,`mbookReferenceNumber` = ?,`hierarchyOrder` = ?,`fileNumber` = ?,`periodOfWork` = ?,`dateOfMeasurement` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MbookRecordingRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMbRecordingId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMbRecordingId());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWorkOrderId());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkName());
        }
        if (value.getCreatedBy() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCreatedBy());
        }
        if (value.getUlbId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getUlbId());
        }
        stmt.bindLong(7, value.getRecordingDate());
        stmt.bindLong(8, value.getCreatedAt());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getEmployeeId());
        }
        if (value.getGpsLocation() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getGpsLocation());
        }
        if (value.getComments() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getComments());
        }
        if (value.getPreviousComments() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getPreviousComments());
        }
        if (value.getDefectsDescription() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getDefectsDescription());
        }
        if (value.getActionToBeTaken() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getActionToBeTaken());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getReferenceNumber());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getEngineerSignature());
        }
        if (value.getContractorSignature() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getContractorSignature());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getWinCode());
        }
        if (value.getMbReferenceNumber() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getMbReferenceNumber());
        }
        if (value.getMbookId() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getMbookId());
        }
        if (value.getSenderFirstName() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getSenderFirstName());
        }
        if (value.getSenderLastName() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getSenderLastName());
        }
        if (value.getSenderDesignation() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getSenderDesignation());
        }
        if (value.getContractorName() == null) {
          stmt.bindNull(24);
        } else {
          stmt.bindString(24, value.getContractorName());
        }
        stmt.bindLong(25, value.getSyncStatus());
        stmt.bindLong(26, value.getIsCheckMeasurement());
        stmt.bindLong(27, value.getReadStatus());
        stmt.bindLong(28, value.getIsApproved());
        stmt.bindLong(29, value.getIsFinalApprover());
        stmt.bindLong(30, value.getBoqStatus());
        stmt.bindLong(31, value.getReadStatusSent());
        if (value.getNextApprover() == null) {
          stmt.bindNull(32);
        } else {
          stmt.bindString(32, value.getNextApprover());
        }
        stmt.bindLong(33, value.getIsCheckMeasureInDraft());
        if (value.getDraftMbReferenceNumber() == null) {
          stmt.bindNull(34);
        } else {
          stmt.bindString(34, value.getDraftMbReferenceNumber());
        }
        stmt.bindLong(35, value.getIsRecordedFromCloud());
        stmt.bindDouble(36, value.getCheckedPercentage());
        stmt.bindLong(37, value.getHierarchyLevel());
        if (value.getMbookReferenceNumber() == null) {
          stmt.bindNull(38);
        } else {
          stmt.bindString(38, value.getMbookReferenceNumber());
        }
        stmt.bindLong(39, value.getHierarchyOrder());
        if (value.getFileNumber() == null) {
          stmt.bindNull(40);
        } else {
          stmt.bindString(40, value.getFileNumber());
        }
        if (value.getPeriodOfWork() == null) {
          stmt.bindNull(41);
        } else {
          stmt.bindString(41, value.getPeriodOfWork());
        }
        stmt.bindLong(42, value.getDateOfMeasurement());
        stmt.bindLong(43, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllRecords = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookRecording";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateReadStatusSent = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mbookRecording SET readStatusSent = ? WHERE mbReferenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateCheckMeasureDraftStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mbookRecording SET isCheckMeasurement = ?, draftMbReferenceNumber = NULL WHERE draftMbReferenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateDraftMbReferenceNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mbookRecording SET draftMbReferenceNumber = ? WHERE mbReferenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateFlagForCheckM = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mbookRecording SET isCheckMeasurement = ? WHERE mbReferenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteBOQMeasurement = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookRecording WHERE referenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteBOQMeasurementByMBReference = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookRecording WHERE mbReferenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByWinCode = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookRecording WHERE winCode = ? AND syncStatus = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSyncStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mbookRecording SET syncStatus = ? WHERE referenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldRecords = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookRecording WHERE syncStatus = ? AND createdAt <= ?";
        return _query;
      }
    };
  }

  @Override
  public void saveMBookRecording(MbookRecordingRoomEntity mbookRecordingRoomEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMbookRecordingRoomEntity.insert(mbookRecordingRoomEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMBookRecording(MbookRecordingRoomEntity mbookRecordingRoomEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfMbookRecordingRoomEntity.handle(mbookRecordingRoomEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllRecords() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllRecords.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllRecords.release(_stmt);
    }
  }

  @Override
  public void updateReadStatusSent(String mbReferenceNumber, int readStatusSent) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateReadStatusSent.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, readStatusSent);
      _argIndex = 2;
      if (mbReferenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbReferenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateReadStatusSent.release(_stmt);
    }
  }

  @Override
  public void updateCheckMeasureDraftStatus(String mbReferenceNumber, int isCheckMeasureDraft) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateCheckMeasureDraftStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, isCheckMeasureDraft);
      _argIndex = 2;
      if (mbReferenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbReferenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateCheckMeasureDraftStatus.release(_stmt);
    }
  }

  @Override
  public void updateDraftMbReferenceNumber(String mbReferenceNumber, String draftRefNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateDraftMbReferenceNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (draftRefNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, draftRefNumber);
      }
      _argIndex = 2;
      if (mbReferenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbReferenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateDraftMbReferenceNumber.release(_stmt);
    }
  }

  @Override
  public void updateFlagForCheckM(String mbReferenceNumber, int checkMeasureDraft) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateFlagForCheckM.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, checkMeasureDraft);
      _argIndex = 2;
      if (mbReferenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbReferenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateFlagForCheckM.release(_stmt);
    }
  }

  @Override
  public void deleteBOQMeasurement(String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteBOQMeasurement.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteBOQMeasurement.release(_stmt);
    }
  }

  @Override
  public void deleteBOQMeasurementByMBReference(String mbReferenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteBOQMeasurementByMBReference.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (mbReferenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbReferenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteBOQMeasurementByMBReference.release(_stmt);
    }
  }

  @Override
  public void deleteByWinCode(String winCode, int syncStatus) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByWinCode.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (winCode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, winCode);
      }
      _argIndex = 2;
      _stmt.bindLong(_argIndex, syncStatus);
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByWinCode.release(_stmt);
    }
  }

  @Override
  public void updateSyncStatus(String referenceNumber, int syncStatus) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSyncStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateSyncStatus.release(_stmt);
    }
  }

  @Override
  public void deleteOldRecords(int syncStatus, long createdAt) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldRecords.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      _stmt.bindLong(_argIndex, createdAt);
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteOldRecords.release(_stmt);
    }
  }

  @Override
  public String getReferenceNumber(String mbReferenceNumber, String employeeId) {
    final String _sql = "SELECT referenceNumber FROM mbookRecording WHERE mbReferenceNumber = ? AND employeeId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (mbReferenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbReferenceNumber);
    }
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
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
  public List<MbookRecordingRoomEntity> getAllRecords() {
    final String _sql = "SELECT * FROM mbookRecording";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbRecordingId = _cursor.getColumnIndexOrThrow("mbRecordingId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfPreviousComments = _cursor.getColumnIndexOrThrow("previousComments");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMbookId = _cursor.getColumnIndexOrThrow("mbookId");
      final int _cursorIndexOfSenderFirstName = _cursor.getColumnIndexOrThrow("senderFirstName");
      final int _cursorIndexOfSenderLastName = _cursor.getColumnIndexOrThrow("senderLastName");
      final int _cursorIndexOfSenderDesignation = _cursor.getColumnIndexOrThrow("senderDesignation");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfIsCheckMeasurement = _cursor.getColumnIndexOrThrow("isCheckMeasurement");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfIsApproved = _cursor.getColumnIndexOrThrow("isApproved");
      final int _cursorIndexOfIsFinalApprover = _cursor.getColumnIndexOrThrow("isFinalApprover");
      final int _cursorIndexOfBoqStatus = _cursor.getColumnIndexOrThrow("boqStatus");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfNextApprover = _cursor.getColumnIndexOrThrow("nextApprover");
      final int _cursorIndexOfIsCheckMeasureInDraft = _cursor.getColumnIndexOrThrow("isCheckMeasureInDraft");
      final int _cursorIndexOfDraftMbReferenceNumber = _cursor.getColumnIndexOrThrow("draftMbReferenceNumber");
      final int _cursorIndexOfIsRecordedFromCloud = _cursor.getColumnIndexOrThrow("isRecordedFromCloud");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfPeriodOfWork = _cursor.getColumnIndexOrThrow("periodOfWork");
      final int _cursorIndexOfDateOfMeasurement = _cursor.getColumnIndexOrThrow("dateOfMeasurement");
      final List<MbookRecordingRoomEntity> _result = new ArrayList<MbookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MbookRecordingRoomEntity _item;
        _item = new MbookRecordingRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMbRecordingId;
        _tmpMbRecordingId = _cursor.getString(_cursorIndexOfMbRecordingId);
        _item.setMbRecordingId(_tmpMbRecordingId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _item.setRecordingDate(_tmpRecordingDate);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final String _tmpPreviousComments;
        _tmpPreviousComments = _cursor.getString(_cursorIndexOfPreviousComments);
        _item.setPreviousComments(_tmpPreviousComments);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _item.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMbookId;
        _tmpMbookId = _cursor.getString(_cursorIndexOfMbookId);
        _item.setMbookId(_tmpMbookId);
        final String _tmpSenderFirstName;
        _tmpSenderFirstName = _cursor.getString(_cursorIndexOfSenderFirstName);
        _item.setSenderFirstName(_tmpSenderFirstName);
        final String _tmpSenderLastName;
        _tmpSenderLastName = _cursor.getString(_cursorIndexOfSenderLastName);
        _item.setSenderLastName(_tmpSenderLastName);
        final String _tmpSenderDesignation;
        _tmpSenderDesignation = _cursor.getString(_cursorIndexOfSenderDesignation);
        _item.setSenderDesignation(_tmpSenderDesignation);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final int _tmpIsCheckMeasurement;
        _tmpIsCheckMeasurement = _cursor.getInt(_cursorIndexOfIsCheckMeasurement);
        _item.setIsCheckMeasurement(_tmpIsCheckMeasurement);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final int _tmpIsApproved;
        _tmpIsApproved = _cursor.getInt(_cursorIndexOfIsApproved);
        _item.setIsApproved(_tmpIsApproved);
        final int _tmpIsFinalApprover;
        _tmpIsFinalApprover = _cursor.getInt(_cursorIndexOfIsFinalApprover);
        _item.setIsFinalApprover(_tmpIsFinalApprover);
        final int _tmpBoqStatus;
        _tmpBoqStatus = _cursor.getInt(_cursorIndexOfBoqStatus);
        _item.setBoqStatus(_tmpBoqStatus);
        final int _tmpReadStatusSent;
        _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        _item.setReadStatusSent(_tmpReadStatusSent);
        final String _tmpNextApprover;
        _tmpNextApprover = _cursor.getString(_cursorIndexOfNextApprover);
        _item.setNextApprover(_tmpNextApprover);
        final int _tmpIsCheckMeasureInDraft;
        _tmpIsCheckMeasureInDraft = _cursor.getInt(_cursorIndexOfIsCheckMeasureInDraft);
        _item.setIsCheckMeasureInDraft(_tmpIsCheckMeasureInDraft);
        final String _tmpDraftMbReferenceNumber;
        _tmpDraftMbReferenceNumber = _cursor.getString(_cursorIndexOfDraftMbReferenceNumber);
        _item.setDraftMbReferenceNumber(_tmpDraftMbReferenceNumber);
        final int _tmpIsRecordedFromCloud;
        _tmpIsRecordedFromCloud = _cursor.getInt(_cursorIndexOfIsRecordedFromCloud);
        _item.setIsRecordedFromCloud(_tmpIsRecordedFromCloud);
        final float _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpPeriodOfWork;
        _tmpPeriodOfWork = _cursor.getString(_cursorIndexOfPeriodOfWork);
        _item.setPeriodOfWork(_tmpPeriodOfWork);
        final long _tmpDateOfMeasurement;
        _tmpDateOfMeasurement = _cursor.getLong(_cursorIndexOfDateOfMeasurement);
        _item.setDateOfMeasurement(_tmpDateOfMeasurement);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MbookRecordingRoomEntity> getRecordsBySyncStatus(int syncStatus) {
    final String _sql = "SELECT * FROM mbookRecording WHERE syncStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbRecordingId = _cursor.getColumnIndexOrThrow("mbRecordingId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfPreviousComments = _cursor.getColumnIndexOrThrow("previousComments");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMbookId = _cursor.getColumnIndexOrThrow("mbookId");
      final int _cursorIndexOfSenderFirstName = _cursor.getColumnIndexOrThrow("senderFirstName");
      final int _cursorIndexOfSenderLastName = _cursor.getColumnIndexOrThrow("senderLastName");
      final int _cursorIndexOfSenderDesignation = _cursor.getColumnIndexOrThrow("senderDesignation");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfIsCheckMeasurement = _cursor.getColumnIndexOrThrow("isCheckMeasurement");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfIsApproved = _cursor.getColumnIndexOrThrow("isApproved");
      final int _cursorIndexOfIsFinalApprover = _cursor.getColumnIndexOrThrow("isFinalApprover");
      final int _cursorIndexOfBoqStatus = _cursor.getColumnIndexOrThrow("boqStatus");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfNextApprover = _cursor.getColumnIndexOrThrow("nextApprover");
      final int _cursorIndexOfIsCheckMeasureInDraft = _cursor.getColumnIndexOrThrow("isCheckMeasureInDraft");
      final int _cursorIndexOfDraftMbReferenceNumber = _cursor.getColumnIndexOrThrow("draftMbReferenceNumber");
      final int _cursorIndexOfIsRecordedFromCloud = _cursor.getColumnIndexOrThrow("isRecordedFromCloud");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfPeriodOfWork = _cursor.getColumnIndexOrThrow("periodOfWork");
      final int _cursorIndexOfDateOfMeasurement = _cursor.getColumnIndexOrThrow("dateOfMeasurement");
      final List<MbookRecordingRoomEntity> _result = new ArrayList<MbookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MbookRecordingRoomEntity _item;
        _item = new MbookRecordingRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMbRecordingId;
        _tmpMbRecordingId = _cursor.getString(_cursorIndexOfMbRecordingId);
        _item.setMbRecordingId(_tmpMbRecordingId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _item.setRecordingDate(_tmpRecordingDate);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final String _tmpPreviousComments;
        _tmpPreviousComments = _cursor.getString(_cursorIndexOfPreviousComments);
        _item.setPreviousComments(_tmpPreviousComments);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _item.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMbookId;
        _tmpMbookId = _cursor.getString(_cursorIndexOfMbookId);
        _item.setMbookId(_tmpMbookId);
        final String _tmpSenderFirstName;
        _tmpSenderFirstName = _cursor.getString(_cursorIndexOfSenderFirstName);
        _item.setSenderFirstName(_tmpSenderFirstName);
        final String _tmpSenderLastName;
        _tmpSenderLastName = _cursor.getString(_cursorIndexOfSenderLastName);
        _item.setSenderLastName(_tmpSenderLastName);
        final String _tmpSenderDesignation;
        _tmpSenderDesignation = _cursor.getString(_cursorIndexOfSenderDesignation);
        _item.setSenderDesignation(_tmpSenderDesignation);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final int _tmpIsCheckMeasurement;
        _tmpIsCheckMeasurement = _cursor.getInt(_cursorIndexOfIsCheckMeasurement);
        _item.setIsCheckMeasurement(_tmpIsCheckMeasurement);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final int _tmpIsApproved;
        _tmpIsApproved = _cursor.getInt(_cursorIndexOfIsApproved);
        _item.setIsApproved(_tmpIsApproved);
        final int _tmpIsFinalApprover;
        _tmpIsFinalApprover = _cursor.getInt(_cursorIndexOfIsFinalApprover);
        _item.setIsFinalApprover(_tmpIsFinalApprover);
        final int _tmpBoqStatus;
        _tmpBoqStatus = _cursor.getInt(_cursorIndexOfBoqStatus);
        _item.setBoqStatus(_tmpBoqStatus);
        final int _tmpReadStatusSent;
        _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        _item.setReadStatusSent(_tmpReadStatusSent);
        final String _tmpNextApprover;
        _tmpNextApprover = _cursor.getString(_cursorIndexOfNextApprover);
        _item.setNextApprover(_tmpNextApprover);
        final int _tmpIsCheckMeasureInDraft;
        _tmpIsCheckMeasureInDraft = _cursor.getInt(_cursorIndexOfIsCheckMeasureInDraft);
        _item.setIsCheckMeasureInDraft(_tmpIsCheckMeasureInDraft);
        final String _tmpDraftMbReferenceNumber;
        _tmpDraftMbReferenceNumber = _cursor.getString(_cursorIndexOfDraftMbReferenceNumber);
        _item.setDraftMbReferenceNumber(_tmpDraftMbReferenceNumber);
        final int _tmpIsRecordedFromCloud;
        _tmpIsRecordedFromCloud = _cursor.getInt(_cursorIndexOfIsRecordedFromCloud);
        _item.setIsRecordedFromCloud(_tmpIsRecordedFromCloud);
        final float _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpPeriodOfWork;
        _tmpPeriodOfWork = _cursor.getString(_cursorIndexOfPeriodOfWork);
        _item.setPeriodOfWork(_tmpPeriodOfWork);
        final long _tmpDateOfMeasurement;
        _tmpDateOfMeasurement = _cursor.getLong(_cursorIndexOfDateOfMeasurement);
        _item.setDateOfMeasurement(_tmpDateOfMeasurement);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getReferenceNumberByMbReferenceNumber(String mbReferenceNumber) {
    final String _sql = "SELECT referenceNumber FROM mbookRecording WHERE mbReferenceNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbReferenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbReferenceNumber);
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
  public MbookRecordingRoomEntity getRecordByDraftMbReferenceNumber(String mbReferenceNumber) {
    final String _sql = "SELECT * FROM mbookRecording WHERE draftMbReferenceNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbReferenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbReferenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbRecordingId = _cursor.getColumnIndexOrThrow("mbRecordingId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfPreviousComments = _cursor.getColumnIndexOrThrow("previousComments");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMbookId = _cursor.getColumnIndexOrThrow("mbookId");
      final int _cursorIndexOfSenderFirstName = _cursor.getColumnIndexOrThrow("senderFirstName");
      final int _cursorIndexOfSenderLastName = _cursor.getColumnIndexOrThrow("senderLastName");
      final int _cursorIndexOfSenderDesignation = _cursor.getColumnIndexOrThrow("senderDesignation");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfIsCheckMeasurement = _cursor.getColumnIndexOrThrow("isCheckMeasurement");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfIsApproved = _cursor.getColumnIndexOrThrow("isApproved");
      final int _cursorIndexOfIsFinalApprover = _cursor.getColumnIndexOrThrow("isFinalApprover");
      final int _cursorIndexOfBoqStatus = _cursor.getColumnIndexOrThrow("boqStatus");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfNextApprover = _cursor.getColumnIndexOrThrow("nextApprover");
      final int _cursorIndexOfIsCheckMeasureInDraft = _cursor.getColumnIndexOrThrow("isCheckMeasureInDraft");
      final int _cursorIndexOfDraftMbReferenceNumber = _cursor.getColumnIndexOrThrow("draftMbReferenceNumber");
      final int _cursorIndexOfIsRecordedFromCloud = _cursor.getColumnIndexOrThrow("isRecordedFromCloud");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfPeriodOfWork = _cursor.getColumnIndexOrThrow("periodOfWork");
      final int _cursorIndexOfDateOfMeasurement = _cursor.getColumnIndexOrThrow("dateOfMeasurement");
      final MbookRecordingRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MbookRecordingRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMbRecordingId;
        _tmpMbRecordingId = _cursor.getString(_cursorIndexOfMbRecordingId);
        _result.setMbRecordingId(_tmpMbRecordingId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _result.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _result.setCreatedBy(_tmpCreatedBy);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _result.setUlbId(_tmpUlbId);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _result.setRecordingDate(_tmpRecordingDate);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _result.setGpsLocation(_tmpGpsLocation);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _result.setComments(_tmpComments);
        final String _tmpPreviousComments;
        _tmpPreviousComments = _cursor.getString(_cursorIndexOfPreviousComments);
        _result.setPreviousComments(_tmpPreviousComments);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _result.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _result.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _result.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _result.setContractorSignature(_tmpContractorSignature);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _result.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMbookId;
        _tmpMbookId = _cursor.getString(_cursorIndexOfMbookId);
        _result.setMbookId(_tmpMbookId);
        final String _tmpSenderFirstName;
        _tmpSenderFirstName = _cursor.getString(_cursorIndexOfSenderFirstName);
        _result.setSenderFirstName(_tmpSenderFirstName);
        final String _tmpSenderLastName;
        _tmpSenderLastName = _cursor.getString(_cursorIndexOfSenderLastName);
        _result.setSenderLastName(_tmpSenderLastName);
        final String _tmpSenderDesignation;
        _tmpSenderDesignation = _cursor.getString(_cursorIndexOfSenderDesignation);
        _result.setSenderDesignation(_tmpSenderDesignation);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _result.setContractorName(_tmpContractorName);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final int _tmpIsCheckMeasurement;
        _tmpIsCheckMeasurement = _cursor.getInt(_cursorIndexOfIsCheckMeasurement);
        _result.setIsCheckMeasurement(_tmpIsCheckMeasurement);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _result.setReadStatus(_tmpReadStatus);
        final int _tmpIsApproved;
        _tmpIsApproved = _cursor.getInt(_cursorIndexOfIsApproved);
        _result.setIsApproved(_tmpIsApproved);
        final int _tmpIsFinalApprover;
        _tmpIsFinalApprover = _cursor.getInt(_cursorIndexOfIsFinalApprover);
        _result.setIsFinalApprover(_tmpIsFinalApprover);
        final int _tmpBoqStatus;
        _tmpBoqStatus = _cursor.getInt(_cursorIndexOfBoqStatus);
        _result.setBoqStatus(_tmpBoqStatus);
        final int _tmpReadStatusSent;
        _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        _result.setReadStatusSent(_tmpReadStatusSent);
        final String _tmpNextApprover;
        _tmpNextApprover = _cursor.getString(_cursorIndexOfNextApprover);
        _result.setNextApprover(_tmpNextApprover);
        final int _tmpIsCheckMeasureInDraft;
        _tmpIsCheckMeasureInDraft = _cursor.getInt(_cursorIndexOfIsCheckMeasureInDraft);
        _result.setIsCheckMeasureInDraft(_tmpIsCheckMeasureInDraft);
        final String _tmpDraftMbReferenceNumber;
        _tmpDraftMbReferenceNumber = _cursor.getString(_cursorIndexOfDraftMbReferenceNumber);
        _result.setDraftMbReferenceNumber(_tmpDraftMbReferenceNumber);
        final int _tmpIsRecordedFromCloud;
        _tmpIsRecordedFromCloud = _cursor.getInt(_cursorIndexOfIsRecordedFromCloud);
        _result.setIsRecordedFromCloud(_tmpIsRecordedFromCloud);
        final float _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        _result.setCheckedPercentage(_tmpCheckedPercentage);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _result.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _result.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _result.setHierarchyOrder(_tmpHierarchyOrder);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _result.setFileNumber(_tmpFileNumber);
        final String _tmpPeriodOfWork;
        _tmpPeriodOfWork = _cursor.getString(_cursorIndexOfPeriodOfWork);
        _result.setPeriodOfWork(_tmpPeriodOfWork);
        final long _tmpDateOfMeasurement;
        _tmpDateOfMeasurement = _cursor.getLong(_cursorIndexOfDateOfMeasurement);
        _result.setDateOfMeasurement(_tmpDateOfMeasurement);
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
  public List<MbookRecordingRoomEntity> getMBookRecordingsBySyncStatus(int syncStatus) {
    final String _sql = "SELECT * FROM mbookRecording WHERE syncStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbRecordingId = _cursor.getColumnIndexOrThrow("mbRecordingId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfPreviousComments = _cursor.getColumnIndexOrThrow("previousComments");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMbookId = _cursor.getColumnIndexOrThrow("mbookId");
      final int _cursorIndexOfSenderFirstName = _cursor.getColumnIndexOrThrow("senderFirstName");
      final int _cursorIndexOfSenderLastName = _cursor.getColumnIndexOrThrow("senderLastName");
      final int _cursorIndexOfSenderDesignation = _cursor.getColumnIndexOrThrow("senderDesignation");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfIsCheckMeasurement = _cursor.getColumnIndexOrThrow("isCheckMeasurement");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfIsApproved = _cursor.getColumnIndexOrThrow("isApproved");
      final int _cursorIndexOfIsFinalApprover = _cursor.getColumnIndexOrThrow("isFinalApprover");
      final int _cursorIndexOfBoqStatus = _cursor.getColumnIndexOrThrow("boqStatus");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfNextApprover = _cursor.getColumnIndexOrThrow("nextApprover");
      final int _cursorIndexOfIsCheckMeasureInDraft = _cursor.getColumnIndexOrThrow("isCheckMeasureInDraft");
      final int _cursorIndexOfDraftMbReferenceNumber = _cursor.getColumnIndexOrThrow("draftMbReferenceNumber");
      final int _cursorIndexOfIsRecordedFromCloud = _cursor.getColumnIndexOrThrow("isRecordedFromCloud");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfPeriodOfWork = _cursor.getColumnIndexOrThrow("periodOfWork");
      final int _cursorIndexOfDateOfMeasurement = _cursor.getColumnIndexOrThrow("dateOfMeasurement");
      final List<MbookRecordingRoomEntity> _result = new ArrayList<MbookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MbookRecordingRoomEntity _item;
        _item = new MbookRecordingRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMbRecordingId;
        _tmpMbRecordingId = _cursor.getString(_cursorIndexOfMbRecordingId);
        _item.setMbRecordingId(_tmpMbRecordingId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _item.setRecordingDate(_tmpRecordingDate);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final String _tmpPreviousComments;
        _tmpPreviousComments = _cursor.getString(_cursorIndexOfPreviousComments);
        _item.setPreviousComments(_tmpPreviousComments);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _item.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMbookId;
        _tmpMbookId = _cursor.getString(_cursorIndexOfMbookId);
        _item.setMbookId(_tmpMbookId);
        final String _tmpSenderFirstName;
        _tmpSenderFirstName = _cursor.getString(_cursorIndexOfSenderFirstName);
        _item.setSenderFirstName(_tmpSenderFirstName);
        final String _tmpSenderLastName;
        _tmpSenderLastName = _cursor.getString(_cursorIndexOfSenderLastName);
        _item.setSenderLastName(_tmpSenderLastName);
        final String _tmpSenderDesignation;
        _tmpSenderDesignation = _cursor.getString(_cursorIndexOfSenderDesignation);
        _item.setSenderDesignation(_tmpSenderDesignation);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final int _tmpIsCheckMeasurement;
        _tmpIsCheckMeasurement = _cursor.getInt(_cursorIndexOfIsCheckMeasurement);
        _item.setIsCheckMeasurement(_tmpIsCheckMeasurement);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final int _tmpIsApproved;
        _tmpIsApproved = _cursor.getInt(_cursorIndexOfIsApproved);
        _item.setIsApproved(_tmpIsApproved);
        final int _tmpIsFinalApprover;
        _tmpIsFinalApprover = _cursor.getInt(_cursorIndexOfIsFinalApprover);
        _item.setIsFinalApprover(_tmpIsFinalApprover);
        final int _tmpBoqStatus;
        _tmpBoqStatus = _cursor.getInt(_cursorIndexOfBoqStatus);
        _item.setBoqStatus(_tmpBoqStatus);
        final int _tmpReadStatusSent;
        _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        _item.setReadStatusSent(_tmpReadStatusSent);
        final String _tmpNextApprover;
        _tmpNextApprover = _cursor.getString(_cursorIndexOfNextApprover);
        _item.setNextApprover(_tmpNextApprover);
        final int _tmpIsCheckMeasureInDraft;
        _tmpIsCheckMeasureInDraft = _cursor.getInt(_cursorIndexOfIsCheckMeasureInDraft);
        _item.setIsCheckMeasureInDraft(_tmpIsCheckMeasureInDraft);
        final String _tmpDraftMbReferenceNumber;
        _tmpDraftMbReferenceNumber = _cursor.getString(_cursorIndexOfDraftMbReferenceNumber);
        _item.setDraftMbReferenceNumber(_tmpDraftMbReferenceNumber);
        final int _tmpIsRecordedFromCloud;
        _tmpIsRecordedFromCloud = _cursor.getInt(_cursorIndexOfIsRecordedFromCloud);
        _item.setIsRecordedFromCloud(_tmpIsRecordedFromCloud);
        final float _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpPeriodOfWork;
        _tmpPeriodOfWork = _cursor.getString(_cursorIndexOfPeriodOfWork);
        _item.setPeriodOfWork(_tmpPeriodOfWork);
        final long _tmpDateOfMeasurement;
        _tmpDateOfMeasurement = _cursor.getLong(_cursorIndexOfDateOfMeasurement);
        _item.setDateOfMeasurement(_tmpDateOfMeasurement);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MbookRecordingRoomEntity> getRecordByDraftReferenceNumber(String referenceNumber) {
    final String _sql = "SELECT * FROM mbookRecording WHERE referenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbRecordingId = _cursor.getColumnIndexOrThrow("mbRecordingId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfPreviousComments = _cursor.getColumnIndexOrThrow("previousComments");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMbookId = _cursor.getColumnIndexOrThrow("mbookId");
      final int _cursorIndexOfSenderFirstName = _cursor.getColumnIndexOrThrow("senderFirstName");
      final int _cursorIndexOfSenderLastName = _cursor.getColumnIndexOrThrow("senderLastName");
      final int _cursorIndexOfSenderDesignation = _cursor.getColumnIndexOrThrow("senderDesignation");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfIsCheckMeasurement = _cursor.getColumnIndexOrThrow("isCheckMeasurement");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfIsApproved = _cursor.getColumnIndexOrThrow("isApproved");
      final int _cursorIndexOfIsFinalApprover = _cursor.getColumnIndexOrThrow("isFinalApprover");
      final int _cursorIndexOfBoqStatus = _cursor.getColumnIndexOrThrow("boqStatus");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfNextApprover = _cursor.getColumnIndexOrThrow("nextApprover");
      final int _cursorIndexOfIsCheckMeasureInDraft = _cursor.getColumnIndexOrThrow("isCheckMeasureInDraft");
      final int _cursorIndexOfDraftMbReferenceNumber = _cursor.getColumnIndexOrThrow("draftMbReferenceNumber");
      final int _cursorIndexOfIsRecordedFromCloud = _cursor.getColumnIndexOrThrow("isRecordedFromCloud");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfPeriodOfWork = _cursor.getColumnIndexOrThrow("periodOfWork");
      final int _cursorIndexOfDateOfMeasurement = _cursor.getColumnIndexOrThrow("dateOfMeasurement");
      final List<MbookRecordingRoomEntity> _result = new ArrayList<MbookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MbookRecordingRoomEntity _item;
        _item = new MbookRecordingRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMbRecordingId;
        _tmpMbRecordingId = _cursor.getString(_cursorIndexOfMbRecordingId);
        _item.setMbRecordingId(_tmpMbRecordingId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _item.setRecordingDate(_tmpRecordingDate);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final String _tmpPreviousComments;
        _tmpPreviousComments = _cursor.getString(_cursorIndexOfPreviousComments);
        _item.setPreviousComments(_tmpPreviousComments);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _item.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMbookId;
        _tmpMbookId = _cursor.getString(_cursorIndexOfMbookId);
        _item.setMbookId(_tmpMbookId);
        final String _tmpSenderFirstName;
        _tmpSenderFirstName = _cursor.getString(_cursorIndexOfSenderFirstName);
        _item.setSenderFirstName(_tmpSenderFirstName);
        final String _tmpSenderLastName;
        _tmpSenderLastName = _cursor.getString(_cursorIndexOfSenderLastName);
        _item.setSenderLastName(_tmpSenderLastName);
        final String _tmpSenderDesignation;
        _tmpSenderDesignation = _cursor.getString(_cursorIndexOfSenderDesignation);
        _item.setSenderDesignation(_tmpSenderDesignation);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final int _tmpIsCheckMeasurement;
        _tmpIsCheckMeasurement = _cursor.getInt(_cursorIndexOfIsCheckMeasurement);
        _item.setIsCheckMeasurement(_tmpIsCheckMeasurement);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final int _tmpIsApproved;
        _tmpIsApproved = _cursor.getInt(_cursorIndexOfIsApproved);
        _item.setIsApproved(_tmpIsApproved);
        final int _tmpIsFinalApprover;
        _tmpIsFinalApprover = _cursor.getInt(_cursorIndexOfIsFinalApprover);
        _item.setIsFinalApprover(_tmpIsFinalApprover);
        final int _tmpBoqStatus;
        _tmpBoqStatus = _cursor.getInt(_cursorIndexOfBoqStatus);
        _item.setBoqStatus(_tmpBoqStatus);
        final int _tmpReadStatusSent;
        _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        _item.setReadStatusSent(_tmpReadStatusSent);
        final String _tmpNextApprover;
        _tmpNextApprover = _cursor.getString(_cursorIndexOfNextApprover);
        _item.setNextApprover(_tmpNextApprover);
        final int _tmpIsCheckMeasureInDraft;
        _tmpIsCheckMeasureInDraft = _cursor.getInt(_cursorIndexOfIsCheckMeasureInDraft);
        _item.setIsCheckMeasureInDraft(_tmpIsCheckMeasureInDraft);
        final String _tmpDraftMbReferenceNumber;
        _tmpDraftMbReferenceNumber = _cursor.getString(_cursorIndexOfDraftMbReferenceNumber);
        _item.setDraftMbReferenceNumber(_tmpDraftMbReferenceNumber);
        final int _tmpIsRecordedFromCloud;
        _tmpIsRecordedFromCloud = _cursor.getInt(_cursorIndexOfIsRecordedFromCloud);
        _item.setIsRecordedFromCloud(_tmpIsRecordedFromCloud);
        final float _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpPeriodOfWork;
        _tmpPeriodOfWork = _cursor.getString(_cursorIndexOfPeriodOfWork);
        _item.setPeriodOfWork(_tmpPeriodOfWork);
        final long _tmpDateOfMeasurement;
        _tmpDateOfMeasurement = _cursor.getLong(_cursorIndexOfDateOfMeasurement);
        _item.setDateOfMeasurement(_tmpDateOfMeasurement);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MbookRecordingRoomEntity> getRecordsForDBUtils(int syncStatus, String employeeId) {
    final String _sql = "SELECT * FROM mbookRecording WHERE syncStatus = ? AND employeeId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbRecordingId = _cursor.getColumnIndexOrThrow("mbRecordingId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfPreviousComments = _cursor.getColumnIndexOrThrow("previousComments");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMbookId = _cursor.getColumnIndexOrThrow("mbookId");
      final int _cursorIndexOfSenderFirstName = _cursor.getColumnIndexOrThrow("senderFirstName");
      final int _cursorIndexOfSenderLastName = _cursor.getColumnIndexOrThrow("senderLastName");
      final int _cursorIndexOfSenderDesignation = _cursor.getColumnIndexOrThrow("senderDesignation");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfIsCheckMeasurement = _cursor.getColumnIndexOrThrow("isCheckMeasurement");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfIsApproved = _cursor.getColumnIndexOrThrow("isApproved");
      final int _cursorIndexOfIsFinalApprover = _cursor.getColumnIndexOrThrow("isFinalApprover");
      final int _cursorIndexOfBoqStatus = _cursor.getColumnIndexOrThrow("boqStatus");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfNextApprover = _cursor.getColumnIndexOrThrow("nextApprover");
      final int _cursorIndexOfIsCheckMeasureInDraft = _cursor.getColumnIndexOrThrow("isCheckMeasureInDraft");
      final int _cursorIndexOfDraftMbReferenceNumber = _cursor.getColumnIndexOrThrow("draftMbReferenceNumber");
      final int _cursorIndexOfIsRecordedFromCloud = _cursor.getColumnIndexOrThrow("isRecordedFromCloud");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfPeriodOfWork = _cursor.getColumnIndexOrThrow("periodOfWork");
      final int _cursorIndexOfDateOfMeasurement = _cursor.getColumnIndexOrThrow("dateOfMeasurement");
      final List<MbookRecordingRoomEntity> _result = new ArrayList<MbookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MbookRecordingRoomEntity _item;
        _item = new MbookRecordingRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMbRecordingId;
        _tmpMbRecordingId = _cursor.getString(_cursorIndexOfMbRecordingId);
        _item.setMbRecordingId(_tmpMbRecordingId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _item.setRecordingDate(_tmpRecordingDate);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final String _tmpPreviousComments;
        _tmpPreviousComments = _cursor.getString(_cursorIndexOfPreviousComments);
        _item.setPreviousComments(_tmpPreviousComments);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _item.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMbookId;
        _tmpMbookId = _cursor.getString(_cursorIndexOfMbookId);
        _item.setMbookId(_tmpMbookId);
        final String _tmpSenderFirstName;
        _tmpSenderFirstName = _cursor.getString(_cursorIndexOfSenderFirstName);
        _item.setSenderFirstName(_tmpSenderFirstName);
        final String _tmpSenderLastName;
        _tmpSenderLastName = _cursor.getString(_cursorIndexOfSenderLastName);
        _item.setSenderLastName(_tmpSenderLastName);
        final String _tmpSenderDesignation;
        _tmpSenderDesignation = _cursor.getString(_cursorIndexOfSenderDesignation);
        _item.setSenderDesignation(_tmpSenderDesignation);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final int _tmpIsCheckMeasurement;
        _tmpIsCheckMeasurement = _cursor.getInt(_cursorIndexOfIsCheckMeasurement);
        _item.setIsCheckMeasurement(_tmpIsCheckMeasurement);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final int _tmpIsApproved;
        _tmpIsApproved = _cursor.getInt(_cursorIndexOfIsApproved);
        _item.setIsApproved(_tmpIsApproved);
        final int _tmpIsFinalApprover;
        _tmpIsFinalApprover = _cursor.getInt(_cursorIndexOfIsFinalApprover);
        _item.setIsFinalApprover(_tmpIsFinalApprover);
        final int _tmpBoqStatus;
        _tmpBoqStatus = _cursor.getInt(_cursorIndexOfBoqStatus);
        _item.setBoqStatus(_tmpBoqStatus);
        final int _tmpReadStatusSent;
        _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        _item.setReadStatusSent(_tmpReadStatusSent);
        final String _tmpNextApprover;
        _tmpNextApprover = _cursor.getString(_cursorIndexOfNextApprover);
        _item.setNextApprover(_tmpNextApprover);
        final int _tmpIsCheckMeasureInDraft;
        _tmpIsCheckMeasureInDraft = _cursor.getInt(_cursorIndexOfIsCheckMeasureInDraft);
        _item.setIsCheckMeasureInDraft(_tmpIsCheckMeasureInDraft);
        final String _tmpDraftMbReferenceNumber;
        _tmpDraftMbReferenceNumber = _cursor.getString(_cursorIndexOfDraftMbReferenceNumber);
        _item.setDraftMbReferenceNumber(_tmpDraftMbReferenceNumber);
        final int _tmpIsRecordedFromCloud;
        _tmpIsRecordedFromCloud = _cursor.getInt(_cursorIndexOfIsRecordedFromCloud);
        _item.setIsRecordedFromCloud(_tmpIsRecordedFromCloud);
        final float _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final String _tmpPeriodOfWork;
        _tmpPeriodOfWork = _cursor.getString(_cursorIndexOfPeriodOfWork);
        _item.setPeriodOfWork(_tmpPeriodOfWork);
        final long _tmpDateOfMeasurement;
        _tmpDateOfMeasurement = _cursor.getLong(_cursorIndexOfDateOfMeasurement);
        _item.setDateOfMeasurement(_tmpDateOfMeasurement);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Long getUnreadCount(int syncPending, String employeeId, int inboxUnread, String winCode) {
    final String _sql = "SELECT COUNT(*) FROM mbookRecording WHERE syncStatus =? AND employeeId=? AND readStatus=? AND winCode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 4);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncPending);
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    _argIndex = 3;
    _statement.bindLong(_argIndex, inboxUnread);
    _argIndex = 4;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final Long _result;
      if(_cursor.moveToFirst()) {
        final Long _tmp;
        if (_cursor.isNull(0)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(0);
        }
        _result = _tmp;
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
  public List<String> getMBReferenceNumber(int readStatus, int readStatusSent, String employeeId) {
    final String _sql = "SELECT mbReferenceNumber FROM mbookRecording WHERE readStatus = ? AND employeeId = ? AND readStatusSent = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, readStatus);
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    _argIndex = 3;
    _statement.bindLong(_argIndex, readStatusSent);
    final Cursor _cursor = __db.query(_statement);
    try {
      final List<String> _result = new ArrayList<String>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final String _item;
        _item = _cursor.getString(0);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getReferenceNumberList(int syncStatus) {
    final String _sql = "SELECT referenceNumber FROM mbookRecording WHERE syncStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    final Cursor _cursor = __db.query(_statement);
    try {
      final List<String> _result = new ArrayList<String>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final String _item;
        _item = _cursor.getString(0);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
