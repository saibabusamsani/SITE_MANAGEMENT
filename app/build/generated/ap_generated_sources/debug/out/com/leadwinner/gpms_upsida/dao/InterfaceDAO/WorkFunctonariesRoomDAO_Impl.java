package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.WorkFunctinariesRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class WorkFunctonariesRoomDAO_Impl implements WorkFunctonariesRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfWorkFunctinariesRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfWorkFunctinariesRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllWorkFunctionaries;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWorkIdAndEmployeeId;

  public WorkFunctonariesRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorkFunctinariesRoomEntity = new EntityInsertionAdapter<WorkFunctinariesRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `workFunctinaries`(`_id`,`workId`,`employee_id`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkFunctinariesRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeId());
        }
      }
    };
    this.__updateAdapterOfWorkFunctinariesRoomEntity = new EntityDeletionOrUpdateAdapter<WorkFunctinariesRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `workFunctinaries` SET `_id` = ?,`workId` = ?,`employee_id` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkFunctinariesRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeId());
        }
        stmt.bindLong(4, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllWorkFunctionaries = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM workFunctinaries";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByWorkIdAndEmployeeId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM workFunctinaries WHERE workId = ? AND employee_id = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertFunctionaries(List<WorkFunctinariesRoomEntity> functionariesList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkFunctinariesRoomEntity.insert(functionariesList);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertFunctionary(WorkFunctinariesRoomEntity functionariesList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkFunctinariesRoomEntity.insert(functionariesList);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateFunctionary(WorkFunctinariesRoomEntity functionary) {
    __db.beginTransaction();
    try {
      __updateAdapterOfWorkFunctinariesRoomEntity.handle(functionary);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllWorkFunctionaries() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllWorkFunctionaries.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllWorkFunctionaries.release(_stmt);
    }
  }

  @Override
  public void deleteByWorkIdAndEmployeeId(String workId, String employee_id) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByWorkIdAndEmployeeId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (workId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workId);
      }
      _argIndex = 2;
      if (employee_id == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, employee_id);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByWorkIdAndEmployeeId.release(_stmt);
    }
  }

  @Override
  public WorkFunctinariesRoomEntity findByWorkIdAndEmployeeId(String workId, String employee_id) {
    final String _sql = "SELECT * FROM workFunctinaries WHERE workId = ? AND employee_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    _argIndex = 2;
    if (employee_id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employee_id);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employee_id");
      final WorkFunctinariesRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new WorkFunctinariesRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmp_id);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _result.setWorkId(_tmpWorkId);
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
  public int getULBCount() {
    final String _sql = "SELECT COUNT(*) FROM workFunctinaries";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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
  public List<String> getWorkIdsByEmployeeId(String empId) {
    final String _sql = "SELECT workId FROM workFunctinaries WHERE employee_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (empId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, empId);
    }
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
  public List<String> getEmployeeIdsByWorkId(String workId) {
    final String _sql = "SELECT employee_id FROM workFunctinaries WHERE workId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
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
