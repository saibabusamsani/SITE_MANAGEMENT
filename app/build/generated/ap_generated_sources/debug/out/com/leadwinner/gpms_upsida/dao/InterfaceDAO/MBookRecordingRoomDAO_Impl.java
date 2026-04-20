package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookRecordingRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MBookRecordingRoomDAO_Impl implements MBookRecordingRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialAdhocMBookRecordingRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMBookRecordings;

  public MBookRecordingRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialAdhocMBookRecordingRoomEntity = new EntityInsertionAdapter<PartialAdhocMBookRecordingRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialAdhocMBookRecording`(`id`,`ulbId`,`workName`,`recordingDate`,`createdAt`,`employeeId`,`gpsLocation`,`comments`,`referenceNumber`,`engineerSignature`,`contractorName`,`contractorSignature`,`syncStatus`,`createdBy`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialAdhocMBookRecordingRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getUlbId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getUlbId());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWorkName());
        }
        stmt.bindLong(4, value.getRecordingDate());
        stmt.bindLong(5, value.getCreatedAt());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        if (value.getGpsLocation() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getGpsLocation());
        }
        if (value.getComments() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getComments());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getReferenceNumber());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getEngineerSignature());
        }
        if (value.getContractorName() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getContractorName());
        }
        if (value.getContractorSignature() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getContractorSignature());
        }
        stmt.bindLong(13, value.getSyncStatus());
        if (value.getCreatedBy() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getCreatedBy());
        }
      }
    };
    this.__preparedStmtOfDeleteAllMBookRecordings = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialAdhocMBookRecording";
        return _query;
      }
    };
  }

  @Override
  public void insertMBookRecording(PartialAdhocMBookRecordingRoomEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocMBookRecordingRoomEntity.insert(entity);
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
  public List<PartialAdhocMBookRecordingRoomEntity> loadAllMBookRecordings() {
    final String _sql = "SELECT * FROM partialAdhocMBookRecording";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final List<PartialAdhocMBookRecordingRoomEntity> _result = new ArrayList<PartialAdhocMBookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialAdhocMBookRecordingRoomEntity _item;
        _item = new PartialAdhocMBookRecordingRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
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
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public PartialAdhocMBookRecordingRoomEntity loadSingleMBookRecording(String referenceNumber) {
    final String _sql = "SELECT * FROM partialAdhocMBookRecording WHERE referenceNumber = ?";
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
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final PartialAdhocMBookRecordingRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new PartialAdhocMBookRecordingRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _result.setUlbId(_tmpUlbId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _result.setWorkName(_tmpWorkName);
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
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _result.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _result.setContractorName(_tmpContractorName);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _result.setContractorSignature(_tmpContractorSignature);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _result.setCreatedBy(_tmpCreatedBy);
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
  public List<PartialAdhocMBookRecordingRoomEntity> getFilteredData(int syncStatus,
      String employeeId) {
    final String _sql = "SELECT * FROM partialAdhocMBookRecording WHERE syncStatus = ? AND employeeId = ? ORDER BY createdAt DESC";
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
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfRecordingDate = _cursor.getColumnIndexOrThrow("recordingDate");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final List<PartialAdhocMBookRecordingRoomEntity> _result = new ArrayList<PartialAdhocMBookRecordingRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialAdhocMBookRecordingRoomEntity _item;
        _item = new PartialAdhocMBookRecordingRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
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
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpContractorName;
        _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
        _item.setContractorName(_tmpContractorName);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
