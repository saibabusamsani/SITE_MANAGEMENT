package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AdhocMBookRecordingDAONewRoom_Impl implements AdhocMBookRecordingDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAdhocMBookRecordingEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMBookRecordings;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSyncStatus;

  public AdhocMBookRecordingDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAdhocMBookRecordingEntity = new EntityInsertionAdapter<AdhocMBookRecordingEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `adhocMBookRecording`(`_id`,`workName`,`createdBy`,`createdAt`,`recordingDate`,`gpsLocation`,`employeeId`,`ulbId`,`syncStatus`,`contractorSignature`,`contractorName`,`engineerSignature`,`referenceNumber`,`comments`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AdhocMBookRecordingEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkName());
        }
        if (value.getCreatedBy() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getCreatedBy());
        }
        stmt.bindLong(4, value.getCreatedAt());
        stmt.bindLong(5, value.getRecordingDate());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getGpsLocation());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getEmployeeId());
        }
        if (value.getUlbId() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getUlbId());
        }
        stmt.bindLong(9, value.getSyncStatus());
        if (value.getContractorSignature() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getContractorSignature());
        }
        if (value.getContractorName() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getContractorName());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getEngineerSignature());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getReferenceNumber());
        }
        if (value.getComments() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getComments());
        }
      }
    };
    this.__preparedStmtOfDeleteAllMBookRecordings = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookRecording";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSyncStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE adhocMBookRecording SET syncStatus = ? WHERE referenceNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertBOQMeasurement(AdhocMBookRecordingEntity adhocMBookRecordingEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAdhocMBookRecordingEntity.insert(adhocMBookRecordingEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllMBookRecordings() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMBookRecordings.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMBookRecordings.release(_stmt);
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
  public List<MbookRecordingRoomEntity> loadAllMBookRecordings(int syncStatus) {
    final String _sql = "SELECT * FROM mbookRecording  WHERE syncStatus = ?";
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
  public List<AdhocMBookRecordingEntity> filteredMBookRecordings(int syncStatus,
      String employeeId) {
    final String _sql = "SELECT * FROM adhocMBookRecording  WHERE syncStatus = ? AND employeeId = ? ORDER BY createdAt DESC";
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
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final List<AdhocMBookRecordingEntity> _result = new ArrayList<AdhocMBookRecordingEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final AdhocMBookRecordingEntity _item;
        _item = new AdhocMBookRecordingEntity();
        final Integer _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpRecordingDate;
        _tmpRecordingDate = _cursor.getLong(_cursorIndexOfRecordingDate);
        _item.setRecordingDate(_tmpRecordingDate);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
