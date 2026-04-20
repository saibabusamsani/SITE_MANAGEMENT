package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.AddedToWatchlistRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AddedToWatchlistRoomDao_Impl implements AddedToWatchlistRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAddedToWatchlistRoomEntity;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfAddedToWatchlistRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfAddedToWatchlistRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWorkOrderId;

  public AddedToWatchlistRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAddedToWatchlistRoomEntity = new EntityInsertionAdapter<AddedToWatchlistRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `addedToWatchlistDesg`(`_id`,`workOrderId`,`employeeDesignationId`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AddedToWatchlistRoomEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkOrderId());
        }
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeDesignationId());
        }
      }
    };
    this.__deletionAdapterOfAddedToWatchlistRoomEntity = new EntityDeletionOrUpdateAdapter<AddedToWatchlistRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `addedToWatchlistDesg` WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AddedToWatchlistRoomEntity value) {
        stmt.bindLong(1, value.get_id());
      }
    };
    this.__updateAdapterOfAddedToWatchlistRoomEntity = new EntityDeletionOrUpdateAdapter<AddedToWatchlistRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `addedToWatchlistDesg` SET `_id` = ?,`workOrderId` = ?,`employeeDesignationId` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AddedToWatchlistRoomEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkOrderId());
        }
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeDesignationId());
        }
        stmt.bindLong(4, value.get_id());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM addedToWatchlistDesg";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByWorkOrderId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM addedToWatchlistDesg WHERE workOrderId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(AddedToWatchlistRoomEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAddedToWatchlistRoomEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<AddedToWatchlistRoomEntity> entities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAddedToWatchlistRoomEntity.insert(entities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(AddedToWatchlistRoomEntity entity) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfAddedToWatchlistRoomEntity.handle(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(AddedToWatchlistRoomEntity entity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfAddedToWatchlistRoomEntity.handle(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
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
  public AddedToWatchlistRoomEntity getAddedToWatchlist(String workOrderId, String employeeId) {
    final String _sql = "SELECT * FROM addedToWatchlistDesg WHERE workOrderId = ? AND employeeDesignationId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final AddedToWatchlistRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new AddedToWatchlistRoomEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _result.set_id(_tmp_id);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _result.setEmployeeDesignationId(_tmpEmployeeDesignationId);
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
  public int isAddedToWatchlist(String workOrderId, String employeeId) {
    final String _sql = "SELECT COUNT(*) FROM addedToWatchlistDesg WHERE workOrderId = ? AND employeeDesignationId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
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

  @Override
  public List<AddedToWatchlistRoomEntity> getAll() {
    final String _sql = "SELECT * FROM addedToWatchlistDesg";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final List<AddedToWatchlistRoomEntity> _result = new ArrayList<AddedToWatchlistRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final AddedToWatchlistRoomEntity _item;
        _item = new AddedToWatchlistRoomEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _item.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
