package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.AreaEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AreaDAORoom_Impl implements AreaDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAreaEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteWorkAreas;

  public AreaDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAreaEntity = new EntityInsertionAdapter<AreaEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `WorkAreas`(`_id`,`work_id`,`area_key`,`area_value`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AreaEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkId());
        }
        if (value.getAreaKey() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getAreaKey());
        }
        if (value.getAreaValue() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getAreaValue());
        }
      }
    };
    this.__preparedStmtOfDeleteWorkAreas = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM WorkAreas";
        return _query;
      }
    };
  }

  @Override
  public void insertAreas(AreaEntity areaEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAreaEntity.insert(areaEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteWorkAreas() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteWorkAreas.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteWorkAreas.release(_stmt);
    }
  }

  @Override
  public List<String> getWorkId(String key, String value) {
    final String _sql = "SELECT work_id FROM WorkAreas WHERE area_key = ? AND area_value = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (key == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, key);
    }
    _argIndex = 2;
    if (value == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, value);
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
  public List<String> getAreaIdList(String workId) {
    final String _sql = "SELECT area_key FROM WorkAreas WHERE work_id = ?";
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
