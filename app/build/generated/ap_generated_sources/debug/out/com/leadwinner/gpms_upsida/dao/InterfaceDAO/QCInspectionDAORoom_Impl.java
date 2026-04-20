package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class QCInspectionDAORoom_Impl implements QCInspectionDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfQCInspectionEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteQCInspectionByReference;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSyncStatus;

  public QCInspectionDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQCInspectionEntity = new EntityInsertionAdapter<QCInspectionEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `qcInspection`(`_id`,`name`,`testType`,`status`,`createdAt`,`inspectedAt`,`createdBy`,`gpsLocation`,`employeeId`,`referenceNumber`,`winCode`,`workOrderId`,`chainageNumber`,`frequencyTest`,`remarks`,`fileExtension`,`inspectorSignature`,`contractorSignature`,`currentApproverEmployeeId`,`nextApproverEmployeeId`,`currentStatus`,`comments`,`syncStatus`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, QCInspectionEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getTestType() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getTestType());
        }
        stmt.bindLong(4, value.getStatus());
        stmt.bindLong(5, value.getCreatedAt());
        stmt.bindLong(6, value.getInspectedAt());
        if (value.getCreatedBy() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getCreatedBy());
        }
        if (value.getGpsLocation() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getGpsLocation());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getEmployeeId());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getReferenceNumber());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getWinCode());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getWorkOrderId());
        }
        if (value.getChainageNumber() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getChainageNumber());
        }
        if (value.getFrequencyTest() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getFrequencyTest());
        }
        if (value.getRemarks() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getRemarks());
        }
        if (value.getFileExtension() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getFileExtension());
        }
        if (value.getInspectorSignature() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getInspectorSignature());
        }
        if (value.getContractorSignature() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getContractorSignature());
        }
        if (value.getCurrentApproverEmployeeId() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getCurrentApproverEmployeeId());
        }
        if (value.getNextApproverEmployeeId() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getNextApproverEmployeeId());
        }
        if (value.getCurrentStatus() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getCurrentStatus());
        }
        if (value.getComments() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getComments());
        }
        stmt.bindLong(23, value.getSyncStatus());
      }
    };
    this.__preparedStmtOfDeleteQCInspectionByReference = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM qcInspection WHERE referenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSyncStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE qcInspection SET syncStatus = ? WHERE referenceNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void saveQCInspection(QCInspectionEntity qcInspection) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfQCInspectionEntity.insert(qcInspection);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteQCInspectionByReference(String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteQCInspectionByReference.acquire();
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
      __preparedStmtOfDeleteQCInspectionByReference.release(_stmt);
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
  public List<QCInspectionEntity> loadAllQCInspections(int syncStatus) {
    final String _sql = "SELECT * FROM qcInspection  WHERE syncStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfTestType = _cursor.getColumnIndexOrThrow("testType");
      final int _cursorIndexOfStatus = _cursor.getColumnIndexOrThrow("status");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfInspectedAt = _cursor.getColumnIndexOrThrow("inspectedAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfChainageNumber = _cursor.getColumnIndexOrThrow("chainageNumber");
      final int _cursorIndexOfFrequencyTest = _cursor.getColumnIndexOrThrow("frequencyTest");
      final int _cursorIndexOfRemarks = _cursor.getColumnIndexOrThrow("remarks");
      final int _cursorIndexOfFileExtension = _cursor.getColumnIndexOrThrow("fileExtension");
      final int _cursorIndexOfInspectorSignature = _cursor.getColumnIndexOrThrow("inspectorSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final List<QCInspectionEntity> _result = new ArrayList<QCInspectionEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCInspectionEntity _item;
        _item = new QCInspectionEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final String _tmpTestType;
        _tmpTestType = _cursor.getString(_cursorIndexOfTestType);
        _item.setTestType(_tmpTestType);
        final int _tmpStatus;
        _tmpStatus = _cursor.getInt(_cursorIndexOfStatus);
        _item.setStatus(_tmpStatus);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpInspectedAt;
        _tmpInspectedAt = _cursor.getLong(_cursorIndexOfInspectedAt);
        _item.setInspectedAt(_tmpInspectedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpChainageNumber;
        _tmpChainageNumber = _cursor.getString(_cursorIndexOfChainageNumber);
        _item.setChainageNumber(_tmpChainageNumber);
        final String _tmpFrequencyTest;
        _tmpFrequencyTest = _cursor.getString(_cursorIndexOfFrequencyTest);
        _item.setFrequencyTest(_tmpFrequencyTest);
        final String _tmpRemarks;
        _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
        _item.setRemarks(_tmpRemarks);
        final String _tmpFileExtension;
        _tmpFileExtension = _cursor.getString(_cursorIndexOfFileExtension);
        _item.setFileExtension(_tmpFileExtension);
        final String _tmpInspectorSignature;
        _tmpInspectorSignature = _cursor.getString(_cursorIndexOfInspectorSignature);
        _item.setInspectorSignature(_tmpInspectorSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _item.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _item.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _item.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public QCInspectionEntity getQCInspectionByReference(String referenceNumber) {
    final String _sql = "SELECT * FROM qcInspection WHERE referenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfTestType = _cursor.getColumnIndexOrThrow("testType");
      final int _cursorIndexOfStatus = _cursor.getColumnIndexOrThrow("status");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfInspectedAt = _cursor.getColumnIndexOrThrow("inspectedAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfChainageNumber = _cursor.getColumnIndexOrThrow("chainageNumber");
      final int _cursorIndexOfFrequencyTest = _cursor.getColumnIndexOrThrow("frequencyTest");
      final int _cursorIndexOfRemarks = _cursor.getColumnIndexOrThrow("remarks");
      final int _cursorIndexOfFileExtension = _cursor.getColumnIndexOrThrow("fileExtension");
      final int _cursorIndexOfInspectorSignature = _cursor.getColumnIndexOrThrow("inspectorSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final QCInspectionEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new QCInspectionEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _result.setName(_tmpName);
        final String _tmpTestType;
        _tmpTestType = _cursor.getString(_cursorIndexOfTestType);
        _result.setTestType(_tmpTestType);
        final int _tmpStatus;
        _tmpStatus = _cursor.getInt(_cursorIndexOfStatus);
        _result.setStatus(_tmpStatus);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final long _tmpInspectedAt;
        _tmpInspectedAt = _cursor.getLong(_cursorIndexOfInspectedAt);
        _result.setInspectedAt(_tmpInspectedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _result.setCreatedBy(_tmpCreatedBy);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _result.setGpsLocation(_tmpGpsLocation);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpChainageNumber;
        _tmpChainageNumber = _cursor.getString(_cursorIndexOfChainageNumber);
        _result.setChainageNumber(_tmpChainageNumber);
        final String _tmpFrequencyTest;
        _tmpFrequencyTest = _cursor.getString(_cursorIndexOfFrequencyTest);
        _result.setFrequencyTest(_tmpFrequencyTest);
        final String _tmpRemarks;
        _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
        _result.setRemarks(_tmpRemarks);
        final String _tmpFileExtension;
        _tmpFileExtension = _cursor.getString(_cursorIndexOfFileExtension);
        _result.setFileExtension(_tmpFileExtension);
        final String _tmpInspectorSignature;
        _tmpInspectorSignature = _cursor.getString(_cursorIndexOfInspectorSignature);
        _result.setInspectorSignature(_tmpInspectorSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _result.setContractorSignature(_tmpContractorSignature);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _result.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _result.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _result.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _result.setComments(_tmpComments);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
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
  public List<QCInspectionEntity> filteredQCInspections(int syncStatus, String employeeId) {
    final String _sql = "SELECT * FROM qcInspection  WHERE syncStatus = ? AND employeeId = ? ORDER BY createdAt DESC";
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
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfTestType = _cursor.getColumnIndexOrThrow("testType");
      final int _cursorIndexOfStatus = _cursor.getColumnIndexOrThrow("status");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfInspectedAt = _cursor.getColumnIndexOrThrow("inspectedAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfChainageNumber = _cursor.getColumnIndexOrThrow("chainageNumber");
      final int _cursorIndexOfFrequencyTest = _cursor.getColumnIndexOrThrow("frequencyTest");
      final int _cursorIndexOfRemarks = _cursor.getColumnIndexOrThrow("remarks");
      final int _cursorIndexOfFileExtension = _cursor.getColumnIndexOrThrow("fileExtension");
      final int _cursorIndexOfInspectorSignature = _cursor.getColumnIndexOrThrow("inspectorSignature");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final List<QCInspectionEntity> _result = new ArrayList<QCInspectionEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCInspectionEntity _item;
        _item = new QCInspectionEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final String _tmpTestType;
        _tmpTestType = _cursor.getString(_cursorIndexOfTestType);
        _item.setTestType(_tmpTestType);
        final int _tmpStatus;
        _tmpStatus = _cursor.getInt(_cursorIndexOfStatus);
        _item.setStatus(_tmpStatus);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpInspectedAt;
        _tmpInspectedAt = _cursor.getLong(_cursorIndexOfInspectedAt);
        _item.setInspectedAt(_tmpInspectedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpChainageNumber;
        _tmpChainageNumber = _cursor.getString(_cursorIndexOfChainageNumber);
        _item.setChainageNumber(_tmpChainageNumber);
        final String _tmpFrequencyTest;
        _tmpFrequencyTest = _cursor.getString(_cursorIndexOfFrequencyTest);
        _item.setFrequencyTest(_tmpFrequencyTest);
        final String _tmpRemarks;
        _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
        _item.setRemarks(_tmpRemarks);
        final String _tmpFileExtension;
        _tmpFileExtension = _cursor.getString(_cursorIndexOfFileExtension);
        _item.setFileExtension(_tmpFileExtension);
        final String _tmpInspectorSignature;
        _tmpInspectorSignature = _cursor.getString(_cursorIndexOfInspectorSignature);
        _item.setInspectorSignature(_tmpInspectorSignature);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _item.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _item.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _item.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
