package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.BoqMeasurementRoomEntity;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class BOQMeasurementDAONewRoom_Impl implements BOQMeasurementDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfBoqMeasurementRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfBoqMeasurementRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByMBookRecordingId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfUpdateNewBOQInfo;

  public BOQMeasurementDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBoqMeasurementRoomEntity = new EntityInsertionAdapter<BoqMeasurementRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `boqMeasurement`(`id`,`boqMeasurementId`,`mbookRecordingId`,`boqId`,`boqItemNumber`,`aliasName`,`uomId`,`uomName`,`boqItemDescription`,`measuredQuantity`,`deviationsAddition`,`deviationsDeduction`,`serialNo`,`isNewBOQ`,`referenceNumber`,`milestoneNumber`,`tempExecutedQuantity`,`checkedPercentage`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, BoqMeasurementRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqMeasurementId());
        }
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMbookRecordingId());
        }
        if (value.getBoqId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBoqId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getAliasName());
        }
        if (value.getUomId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindLong(7, value.getUomId());
        }
        if (value.getUomName() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getUomName());
        }
        if (value.getBoqItemDescription() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getBoqItemDescription());
        }
        stmt.bindDouble(10, value.getMeasuredQuantity());
        stmt.bindDouble(11, value.getDeviationsAddition());
        stmt.bindDouble(12, value.getDeviationsDeduction());
        if (value.getSerialNo() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindLong(13, value.getSerialNo());
        }
        if (value.getIsNewBOQ() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindLong(14, value.getIsNewBOQ());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getReferenceNumber());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getMilestoneNumber());
        }
        stmt.bindDouble(17, value.getTempExecutedQuantity());
        stmt.bindDouble(18, value.getCheckedPercentage());
      }
    };
    this.__updateAdapterOfBoqMeasurementRoomEntity = new EntityDeletionOrUpdateAdapter<BoqMeasurementRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `boqMeasurement` SET `id` = ?,`boqMeasurementId` = ?,`mbookRecordingId` = ?,`boqId` = ?,`boqItemNumber` = ?,`aliasName` = ?,`uomId` = ?,`uomName` = ?,`boqItemDescription` = ?,`measuredQuantity` = ?,`deviationsAddition` = ?,`deviationsDeduction` = ?,`serialNo` = ?,`isNewBOQ` = ?,`referenceNumber` = ?,`milestoneNumber` = ?,`tempExecutedQuantity` = ?,`checkedPercentage` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, BoqMeasurementRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqMeasurementId());
        }
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMbookRecordingId());
        }
        if (value.getBoqId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBoqId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getAliasName());
        }
        if (value.getUomId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindLong(7, value.getUomId());
        }
        if (value.getUomName() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getUomName());
        }
        if (value.getBoqItemDescription() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getBoqItemDescription());
        }
        stmt.bindDouble(10, value.getMeasuredQuantity());
        stmt.bindDouble(11, value.getDeviationsAddition());
        stmt.bindDouble(12, value.getDeviationsDeduction());
        if (value.getSerialNo() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindLong(13, value.getSerialNo());
        }
        if (value.getIsNewBOQ() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindLong(14, value.getIsNewBOQ());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getReferenceNumber());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getMilestoneNumber());
        }
        stmt.bindDouble(17, value.getTempExecutedQuantity());
        stmt.bindDouble(18, value.getCheckedPercentage());
        stmt.bindLong(19, value.getId());
      }
    };
    this.__preparedStmtOfDeleteByMBookRecordingId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM boqMeasurement WHERE mbookRecordingId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM boqMeasurement";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateNewBOQInfo = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE boqMeasurement SET boqId=?, boqItemNumber=? WHERE referenceNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(BoqMeasurementRoomEntity boqMeasurement) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfBoqMeasurementRoomEntity.insert(boqMeasurement);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<BoqMeasurementRoomEntity> boqMeasurements) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfBoqMeasurementRoomEntity.insert(boqMeasurements);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(BoqMeasurementRoomEntity boqMeasurement) {
    __db.beginTransaction();
    try {
      __updateAdapterOfBoqMeasurementRoomEntity.handle(boqMeasurement);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteByMBookRecordingId(String mbookRecordingId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByMBookRecordingId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (mbookRecordingId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbookRecordingId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByMBookRecordingId.release(_stmt);
    }
  }

  @Override
  public void deleteAll() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAll.release(_stmt);
    }
  }

  @Override
  public void updateNewBOQInfo(String boqId, String boqItemNumber, String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateNewBOQInfo.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (boqId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, boqId);
      }
      _argIndex = 2;
      if (boqItemNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, boqItemNumber);
      }
      _argIndex = 3;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateNewBOQInfo.release(_stmt);
    }
  }

  @Override
  public List<BoqMeasurementRoomEntity> loadAllByMBookRecordingId(String mbookRecordingId) {
    final String _sql = "SELECT * FROM boqMeasurement WHERE mbookRecordingId = ? ORDER BY serialNo ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbookRecordingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookRecordingId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfBoqMeasurementId = _cursor.getColumnIndexOrThrow("boqMeasurementId");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfBoqItemDescription = _cursor.getColumnIndexOrThrow("boqItemDescription");
      final int _cursorIndexOfMeasuredQuantity = _cursor.getColumnIndexOrThrow("measuredQuantity");
      final int _cursorIndexOfDeviationsAddition = _cursor.getColumnIndexOrThrow("deviationsAddition");
      final int _cursorIndexOfDeviationsDeduction = _cursor.getColumnIndexOrThrow("deviationsDeduction");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfIsNewBOQ = _cursor.getColumnIndexOrThrow("isNewBOQ");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfTempExecutedQuantity = _cursor.getColumnIndexOrThrow("tempExecutedQuantity");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final List<BoqMeasurementRoomEntity> _result = new ArrayList<BoqMeasurementRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final BoqMeasurementRoomEntity _item;
        _item = new BoqMeasurementRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _item.setBoqMeasurementId(_tmpBoqMeasurementId);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _item.setMbookRecordingId(_tmpMbookRecordingId);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _item.setBoqItemNumber(_tmpBoqItemNumber);
        final String _tmpAliasName;
        _tmpAliasName = _cursor.getString(_cursorIndexOfAliasName);
        _item.setAliasName(_tmpAliasName);
        final Integer _tmpUomId;
        if (_cursor.isNull(_cursorIndexOfUomId)) {
          _tmpUomId = null;
        } else {
          _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        }
        _item.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item.setUomName(_tmpUomName);
        final String _tmpBoqItemDescription;
        _tmpBoqItemDescription = _cursor.getString(_cursorIndexOfBoqItemDescription);
        _item.setBoqItemDescription(_tmpBoqItemDescription);
        final double _tmpMeasuredQuantity;
        _tmpMeasuredQuantity = _cursor.getDouble(_cursorIndexOfMeasuredQuantity);
        _item.setMeasuredQuantity(_tmpMeasuredQuantity);
        final double _tmpDeviationsAddition;
        _tmpDeviationsAddition = _cursor.getDouble(_cursorIndexOfDeviationsAddition);
        _item.setDeviationsAddition(_tmpDeviationsAddition);
        final double _tmpDeviationsDeduction;
        _tmpDeviationsDeduction = _cursor.getDouble(_cursorIndexOfDeviationsDeduction);
        _item.setDeviationsDeduction(_tmpDeviationsDeduction);
        final Integer _tmpSerialNo;
        if (_cursor.isNull(_cursorIndexOfSerialNo)) {
          _tmpSerialNo = null;
        } else {
          _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        }
        _item.setSerialNo(_tmpSerialNo);
        final Integer _tmpIsNewBOQ;
        if (_cursor.isNull(_cursorIndexOfIsNewBOQ)) {
          _tmpIsNewBOQ = null;
        } else {
          _tmpIsNewBOQ = _cursor.getInt(_cursorIndexOfIsNewBOQ);
        }
        _item.setIsNewBOQ(_tmpIsNewBOQ);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final double _tmpTempExecutedQuantity;
        _tmpTempExecutedQuantity = _cursor.getDouble(_cursorIndexOfTempExecutedQuantity);
        _item.setTempExecutedQuantity(_tmpTempExecutedQuantity);
        final double _tmpCheckedPercentage;
        _tmpCheckedPercentage = _cursor.getDouble(_cursorIndexOfCheckedPercentage);
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int isSyncedWithServer(String mbookRecordingId, String syncOutbox) {
    final String _sql = "SELECT COUNT(*) FROM boqMeasurement WHERE mbookRecordingId = ? AND boqId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (mbookRecordingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookRecordingId);
    }
    _argIndex = 2;
    if (syncOutbox == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, syncOutbox);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
