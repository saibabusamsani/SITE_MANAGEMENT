package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionFunctinariesEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class RequisitionFunctinariesDAORoom_Impl implements RequisitionFunctinariesDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfRequisitionFunctinariesEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteFunctionaries;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public RequisitionFunctinariesDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRequisitionFunctinariesEntity = new EntityInsertionAdapter<RequisitionFunctinariesEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `requisitionFunctinaries`(`_id`,`winCode`,`employeeId`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, RequisitionFunctinariesEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWinCode() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWinCode());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeId());
        }
      }
    };
    this.__preparedStmtOfDeleteFunctionaries = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM requisitionFunctinaries WHERE winCode = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM requisitionFunctinaries";
        return _query;
      }
    };
  }

  @Override
  public void insertFunctionaries(List<RequisitionFunctinariesEntity> entities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfRequisitionFunctinariesEntity.insert(entities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteFunctionaries(String winCode) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteFunctionaries.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (winCode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, winCode);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteFunctionaries.release(_stmt);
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
  public List<String> getWorkIdsByEmployeeId(String employeeId) {
    final String _sql = "SELECT winCode FROM requisitionFunctinaries WHERE employeeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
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
  public List<String> getFunctionariesByWinCode(String winCode) {
    final String _sql = "SELECT employeeId FROM requisitionFunctinaries WHERE winCode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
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
