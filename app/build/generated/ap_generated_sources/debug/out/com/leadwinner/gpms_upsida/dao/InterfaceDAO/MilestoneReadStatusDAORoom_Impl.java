package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MileStonesReadStatusRoomEntity;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MilestoneReadStatusDAORoom_Impl implements MilestoneReadStatusDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMileStonesReadStatusRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfMileStonesReadStatusRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateMileStonesReadStatusByEmployeeIdAndMileStoneId;

  private final SharedSQLiteStatement __preparedStmtOfUpdateMileStonesReadStatusByMainMileStoneId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWorkOrderId;

  public MilestoneReadStatusDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMileStonesReadStatusRoomEntity = new EntityInsertionAdapter<MileStonesReadStatusRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `mileStonesReadStatus`(`id`,`mainMileStoneId`,`readStatus`,`workOrderId`,`mileStoneId`,`employeeId`,`readStatusSent`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MileStonesReadStatusRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMainMileStoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMainMileStoneId());
        }
        if (value.getReadStatus() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindLong(3, value.getReadStatus());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkOrderId());
        }
        if (value.getMileStoneId() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMileStoneId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        if (value.getReadStatusSent() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindLong(7, value.getReadStatusSent());
        }
      }
    };
    this.__updateAdapterOfMileStonesReadStatusRoomEntity = new EntityDeletionOrUpdateAdapter<MileStonesReadStatusRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `mileStonesReadStatus` SET `id` = ?,`mainMileStoneId` = ?,`readStatus` = ?,`workOrderId` = ?,`mileStoneId` = ?,`employeeId` = ?,`readStatusSent` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MileStonesReadStatusRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMainMileStoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMainMileStoneId());
        }
        if (value.getReadStatus() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindLong(3, value.getReadStatus());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkOrderId());
        }
        if (value.getMileStoneId() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMileStoneId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        if (value.getReadStatusSent() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindLong(7, value.getReadStatusSent());
        }
        stmt.bindLong(8, value.getId());
      }
    };
    this.__preparedStmtOfUpdateMileStonesReadStatusByEmployeeIdAndMileStoneId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mileStonesReadStatus SET readStatus = ? WHERE employeeId = ? AND mileStoneId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateMileStonesReadStatusByMainMileStoneId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE mileStonesReadStatus SET readStatusSent = ? WHERE mainMileStoneId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mileStonesReadStatus";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByWorkOrderId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mileStonesReadStatus WHERE workOrderId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertOrUpdate(List<MileStonesReadStatusRoomEntity> mileStonesReadStatusEntities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMileStonesReadStatusRoomEntity.insert(mileStonesReadStatusEntities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertMileStonesReadStatus(
      MileStonesReadStatusRoomEntity mileStonesReadStatusEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMileStonesReadStatusRoomEntity.insert(mileStonesReadStatusEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMileStonesReadStatus(
      MileStonesReadStatusRoomEntity mileStonesReadStatusEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfMileStonesReadStatusRoomEntity.handle(mileStonesReadStatusEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMileStonesReadStatusByEmployeeIdAndMileStoneId(int readStatus,
      String employeeId, String mileStoneId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateMileStonesReadStatusByEmployeeIdAndMileStoneId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, readStatus);
      _argIndex = 2;
      if (employeeId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, employeeId);
      }
      _argIndex = 3;
      if (mileStoneId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mileStoneId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateMileStonesReadStatusByEmployeeIdAndMileStoneId.release(_stmt);
    }
  }

  @Override
  public void updateMileStonesReadStatusByMainMileStoneId(String mainMileStoneId,
      int readStatusSent) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateMileStonesReadStatusByMainMileStoneId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, readStatusSent);
      _argIndex = 2;
      if (mainMileStoneId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mainMileStoneId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateMileStonesReadStatusByMainMileStoneId.release(_stmt);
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
  public void deleteByWorkOrderId(String workOrderId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByWorkOrderId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (workOrderId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workOrderId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByWorkOrderId.release(_stmt);
    }
  }

  @Override
  public MileStonesReadStatusRoomEntity getMileStonesReadStatusById(String id) {
    final String _sql = "SELECT * FROM mileStonesReadStatus WHERE mainMileStoneId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMainMileStoneId = _cursor.getColumnIndexOrThrow("mainMileStoneId");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfMileStoneId = _cursor.getColumnIndexOrThrow("mileStoneId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final MileStonesReadStatusRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MileStonesReadStatusRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMainMileStoneId;
        _tmpMainMileStoneId = _cursor.getString(_cursorIndexOfMainMileStoneId);
        _result.setMainMileStoneId(_tmpMainMileStoneId);
        final Integer _tmpReadStatus;
        if (_cursor.isNull(_cursorIndexOfReadStatus)) {
          _tmpReadStatus = null;
        } else {
          _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        }
        _result.setReadStatus(_tmpReadStatus);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpMileStoneId;
        _tmpMileStoneId = _cursor.getString(_cursorIndexOfMileStoneId);
        _result.setMileStoneId(_tmpMileStoneId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final Integer _tmpReadStatusSent;
        if (_cursor.isNull(_cursorIndexOfReadStatusSent)) {
          _tmpReadStatusSent = null;
        } else {
          _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        }
        _result.setReadStatusSent(_tmpReadStatusSent);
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
  public MileStonesReadStatusRoomEntity getMileStonesReadStatusByIdAndEmployee(String id,
      String employeeId) {
    final String _sql = "SELECT * FROM mileStonesReadStatus WHERE mainMileStoneId = ? AND employeeId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMainMileStoneId = _cursor.getColumnIndexOrThrow("mainMileStoneId");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfMileStoneId = _cursor.getColumnIndexOrThrow("mileStoneId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final MileStonesReadStatusRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MileStonesReadStatusRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMainMileStoneId;
        _tmpMainMileStoneId = _cursor.getString(_cursorIndexOfMainMileStoneId);
        _result.setMainMileStoneId(_tmpMainMileStoneId);
        final Integer _tmpReadStatus;
        if (_cursor.isNull(_cursorIndexOfReadStatus)) {
          _tmpReadStatus = null;
        } else {
          _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        }
        _result.setReadStatus(_tmpReadStatus);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpMileStoneId;
        _tmpMileStoneId = _cursor.getString(_cursorIndexOfMileStoneId);
        _result.setMileStoneId(_tmpMileStoneId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final Integer _tmpReadStatusSent;
        if (_cursor.isNull(_cursorIndexOfReadStatusSent)) {
          _tmpReadStatusSent = null;
        } else {
          _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        }
        _result.setReadStatusSent(_tmpReadStatusSent);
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
  public Integer getUnreadCount(String employeeId, String workId, int readStatus) {
    final String _sql = "SELECT COUNT(*) FROM mileStonesReadStatus WHERE employeeId = ? AND workOrderId = ? AND readStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    _argIndex = 2;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    _argIndex = 3;
    _statement.bindLong(_argIndex, readStatus);
    final Cursor _cursor = __db.query(_statement);
    try {
      final Integer _result;
      if(_cursor.moveToFirst()) {
        final Integer _tmp;
        if (_cursor.isNull(0)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getInt(0);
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
  public List<String> getUnreadMilestoneIds(String employeeId, String workId, int readStatus) {
    final String _sql = "SELECT mileStoneId FROM mileStonesReadStatus WHERE employeeId = ? AND workOrderId = ? AND readStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    _argIndex = 2;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    _argIndex = 3;
    _statement.bindLong(_argIndex, readStatus);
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
  public MileStonesReadStatusRoomEntity getMilestoneReadStatusByEmployeeAndMilestone(
      String employeeId, String milestoneId) {
    final String _sql = "SELECT * FROM mileStonesReadStatus WHERE employeeId = ? AND mileStoneId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    _argIndex = 2;
    if (milestoneId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMainMileStoneId = _cursor.getColumnIndexOrThrow("mainMileStoneId");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatus");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfMileStoneId = _cursor.getColumnIndexOrThrow("mileStoneId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfReadStatusSent = _cursor.getColumnIndexOrThrow("readStatusSent");
      final MileStonesReadStatusRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MileStonesReadStatusRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMainMileStoneId;
        _tmpMainMileStoneId = _cursor.getString(_cursorIndexOfMainMileStoneId);
        _result.setMainMileStoneId(_tmpMainMileStoneId);
        final Integer _tmpReadStatus;
        if (_cursor.isNull(_cursorIndexOfReadStatus)) {
          _tmpReadStatus = null;
        } else {
          _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        }
        _result.setReadStatus(_tmpReadStatus);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpMileStoneId;
        _tmpMileStoneId = _cursor.getString(_cursorIndexOfMileStoneId);
        _result.setMileStoneId(_tmpMileStoneId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final Integer _tmpReadStatusSent;
        if (_cursor.isNull(_cursorIndexOfReadStatusSent)) {
          _tmpReadStatusSent = null;
        } else {
          _tmpReadStatusSent = _cursor.getInt(_cursorIndexOfReadStatusSent);
        }
        _result.setReadStatusSent(_tmpReadStatusSent);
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
  public List<String> getMainMileStoneIdList(int readStatus, int readStatusSent) {
    final String _sql = "SELECT mainMileStoneId FROM mileStonesReadStatus WHERE readStatus = ? AND readStatusSent = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, readStatus);
    _argIndex = 2;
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
}
