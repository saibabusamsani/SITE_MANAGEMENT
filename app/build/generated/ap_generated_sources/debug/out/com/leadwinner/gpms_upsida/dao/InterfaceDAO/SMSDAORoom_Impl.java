package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.SMSRoomEntity;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class SMSDAORoom_Impl implements SMSDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfSMSRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfSMSRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllSMS;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSyncStatus;

  public SMSDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSMSRoomEntity = new EntityInsertionAdapter<SMSRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `sms`(`_id`,`workOrderId`,`winCode`,`message`,`createdAt`,`messageReferenceNumber`,`deliveryStatus`,`deliveredAt`,`syncStatus`,`employeeId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, SMSRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkOrderId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWinCode());
        }
        if (value.getMessage() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getMessage());
        }
        stmt.bindLong(5, value.getCreatedAt());
        if (value.getMessageReferenceNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getMessageReferenceNumber());
        }
        stmt.bindLong(7, value.getDeliveryStatus());
        if (value.getDeliveredAt() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindLong(8, value.getDeliveredAt());
        }
        stmt.bindLong(9, value.getSyncStatus());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getEmployeeId());
        }
      }
    };
    this.__updateAdapterOfSMSRoomEntity = new EntityDeletionOrUpdateAdapter<SMSRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `sms` SET `_id` = ?,`workOrderId` = ?,`winCode` = ?,`message` = ?,`createdAt` = ?,`messageReferenceNumber` = ?,`deliveryStatus` = ?,`deliveredAt` = ?,`syncStatus` = ?,`employeeId` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, SMSRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkOrderId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWinCode());
        }
        if (value.getMessage() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getMessage());
        }
        stmt.bindLong(5, value.getCreatedAt());
        if (value.getMessageReferenceNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getMessageReferenceNumber());
        }
        stmt.bindLong(7, value.getDeliveryStatus());
        if (value.getDeliveredAt() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindLong(8, value.getDeliveredAt());
        }
        stmt.bindLong(9, value.getSyncStatus());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getEmployeeId());
        }
        stmt.bindLong(11, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllSMS = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM sms";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSyncStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE sms SET syncStatus = ? WHERE messageReferenceNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertSMS(SMSRoomEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfSMSRoomEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int updateSMS(SMSRoomEntity smsEntity) {
    int _total = 0;
    __db.beginTransaction();
    try {
      _total +=__updateAdapterOfSMSRoomEntity.handle(smsEntity);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllSMS() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllSMS.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllSMS.release(_stmt);
    }
  }

  @Override
  public void updateSyncStatus(String messageReferenceNumber, int syncStatus) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSyncStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      if (messageReferenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, messageReferenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateSyncStatus.release(_stmt);
    }
  }

  @Override
  public SMSRoomEntity getSMS(String referenceNumber, String empId) {
    final String _sql = "SELECT * FROM sms WHERE messageReferenceNumber = ? AND employeeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    _argIndex = 2;
    if (empId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, empId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMessage = _cursor.getColumnIndexOrThrow("message");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfMessageReferenceNumber = _cursor.getColumnIndexOrThrow("messageReferenceNumber");
      final int _cursorIndexOfDeliveryStatus = _cursor.getColumnIndexOrThrow("deliveryStatus");
      final int _cursorIndexOfDeliveredAt = _cursor.getColumnIndexOrThrow("deliveredAt");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final SMSRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new SMSRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmp_id);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpMessage;
        _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
        _result.setMessage(_tmpMessage);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpMessageReferenceNumber;
        _tmpMessageReferenceNumber = _cursor.getString(_cursorIndexOfMessageReferenceNumber);
        _result.setMessageReferenceNumber(_tmpMessageReferenceNumber);
        final int _tmpDeliveryStatus;
        _tmpDeliveryStatus = _cursor.getInt(_cursorIndexOfDeliveryStatus);
        _result.setDeliveryStatus(_tmpDeliveryStatus);
        final Long _tmpDeliveredAt;
        if (_cursor.isNull(_cursorIndexOfDeliveredAt)) {
          _tmpDeliveredAt = null;
        } else {
          _tmpDeliveredAt = _cursor.getLong(_cursorIndexOfDeliveredAt);
        }
        _result.setDeliveredAt(_tmpDeliveredAt);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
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
  public List<SMSRoomEntity> getSMSByWinCodeAndEmployeeId() {
    final String _sql = "SELECT * FROM sms";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMessage = _cursor.getColumnIndexOrThrow("message");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfMessageReferenceNumber = _cursor.getColumnIndexOrThrow("messageReferenceNumber");
      final int _cursorIndexOfDeliveryStatus = _cursor.getColumnIndexOrThrow("deliveryStatus");
      final int _cursorIndexOfDeliveredAt = _cursor.getColumnIndexOrThrow("deliveredAt");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final List<SMSRoomEntity> _result = new ArrayList<SMSRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final SMSRoomEntity _item;
        _item = new SMSRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmp_id);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMessage;
        _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
        _item.setMessage(_tmpMessage);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpMessageReferenceNumber;
        _tmpMessageReferenceNumber = _cursor.getString(_cursorIndexOfMessageReferenceNumber);
        _item.setMessageReferenceNumber(_tmpMessageReferenceNumber);
        final int _tmpDeliveryStatus;
        _tmpDeliveryStatus = _cursor.getInt(_cursorIndexOfDeliveryStatus);
        _item.setDeliveryStatus(_tmpDeliveryStatus);
        final Long _tmpDeliveredAt;
        if (_cursor.isNull(_cursorIndexOfDeliveredAt)) {
          _tmpDeliveredAt = null;
        } else {
          _tmpDeliveredAt = _cursor.getLong(_cursorIndexOfDeliveredAt);
        }
        _item.setDeliveredAt(_tmpDeliveredAt);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
