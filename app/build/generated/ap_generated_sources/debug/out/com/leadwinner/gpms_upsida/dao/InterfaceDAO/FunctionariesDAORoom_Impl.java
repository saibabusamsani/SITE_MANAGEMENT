package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.FunctionaryRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class FunctionariesDAORoom_Impl implements FunctionariesDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfFunctionaryRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfFunctionaryRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public FunctionariesDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFunctionaryRoomEntity = new EntityInsertionAdapter<FunctionaryRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `functionaries`(`_id`,`workId`,`employeeId`,`firstName`,`lastName`,`designation`,`phoneNumber`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, FunctionaryRoomEntity value) {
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
        if (value.getFirstName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getFirstName());
        }
        if (value.getLastName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getLastName());
        }
        if (value.getDesignation() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getDesignation());
        }
        if (value.getPhoneNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getPhoneNumber());
        }
      }
    };
    this.__updateAdapterOfFunctionaryRoomEntity = new EntityDeletionOrUpdateAdapter<FunctionaryRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `functionaries` SET `_id` = ?,`workId` = ?,`employeeId` = ?,`firstName` = ?,`lastName` = ?,`designation` = ?,`phoneNumber` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, FunctionaryRoomEntity value) {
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
        if (value.getFirstName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getFirstName());
        }
        if (value.getLastName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getLastName());
        }
        if (value.getDesignation() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getDesignation());
        }
        if (value.getPhoneNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getPhoneNumber());
        }
        stmt.bindLong(8, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM functionaries";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM functionaries WHERE workId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<FunctionaryRoomEntity> functionaries) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfFunctionaryRoomEntity.insert(functionaries);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(FunctionaryRoomEntity functionary) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfFunctionaryRoomEntity.insert(functionary);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(FunctionaryRoomEntity functionary) {
    __db.beginTransaction();
    try {
      __updateAdapterOfFunctionaryRoomEntity.handle(functionary);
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
  public void deleteById(String workId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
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
      __preparedStmtOfDeleteById.release(_stmt);
    }
  }

  @Override
  public FunctionaryRoomEntity getFunctionaryById(String empId) {
    final String _sql = "SELECT * FROM functionaries WHERE employeeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (empId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, empId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
      final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
      final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
      final int _cursorIndexOfPhoneNumber = _cursor.getColumnIndexOrThrow("phoneNumber");
      final FunctionaryRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new FunctionaryRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmp_id);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _result.setWorkId(_tmpWorkId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final String _tmpFirstName;
        _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
        _result.setFirstName(_tmpFirstName);
        final String _tmpLastName;
        _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
        _result.setLastName(_tmpLastName);
        final String _tmpDesignation;
        _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
        _result.setDesignation(_tmpDesignation);
        final String _tmpPhoneNumber;
        _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
        _result.setPhoneNumber(_tmpPhoneNumber);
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
  public List<FunctionaryRoomEntity> getAllFunctionaries() {
    final String _sql = "SELECT * FROM functionaries";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfWorkId = _cursor.getColumnIndexOrThrow("workId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
      final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
      final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
      final int _cursorIndexOfPhoneNumber = _cursor.getColumnIndexOrThrow("phoneNumber");
      final List<FunctionaryRoomEntity> _result = new ArrayList<FunctionaryRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final FunctionaryRoomEntity _item;
        _item = new FunctionaryRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmp_id);
        final String _tmpWorkId;
        _tmpWorkId = _cursor.getString(_cursorIndexOfWorkId);
        _item.setWorkId(_tmpWorkId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpFirstName;
        _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
        _item.setFirstName(_tmpFirstName);
        final String _tmpLastName;
        _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
        _item.setLastName(_tmpLastName);
        final String _tmpDesignation;
        _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
        _item.setDesignation(_tmpDesignation);
        final String _tmpPhoneNumber;
        _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
        _item.setPhoneNumber(_tmpPhoneNumber);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
