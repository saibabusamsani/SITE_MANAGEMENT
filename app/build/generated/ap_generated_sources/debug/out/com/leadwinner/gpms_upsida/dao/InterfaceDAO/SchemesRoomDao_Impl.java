package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.SchemeRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class SchemesRoomDao_Impl implements SchemesRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfSchemeRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfSchemeRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllSchemes;

  public SchemesRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSchemeRoomEntity = new EntityInsertionAdapter<SchemeRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `scheme`(`_id`,`schemeName`,`code`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, SchemeRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getSchemeName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getSchemeName());
        }
        if (value.getCode() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getCode());
        }
      }
    };
    this.__updateAdapterOfSchemeRoomEntity = new EntityDeletionOrUpdateAdapter<SchemeRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `scheme` SET `_id` = ?,`schemeName` = ?,`code` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, SchemeRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getSchemeName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getSchemeName());
        }
        if (value.getCode() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getCode());
        }
        stmt.bindLong(4, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllSchemes = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM scheme";
        return _query;
      }
    };
  }

  @Override
  public void insert(SchemeRoomEntity scheme) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfSchemeRoomEntity.insert(scheme);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<SchemeRoomEntity> scheme) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfSchemeRoomEntity.insert(scheme);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(SchemeRoomEntity scheme) {
    __db.beginTransaction();
    try {
      __updateAdapterOfSchemeRoomEntity.handle(scheme);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllSchemes() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllSchemes.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllSchemes.release(_stmt);
    }
  }

  @Override
  public SchemeRoomEntity getSchemeByCode(String schemeCode) {
    final String _sql = "SELECT * FROM scheme WHERE code = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (schemeCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, schemeCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfSchemeName = _cursor.getColumnIndexOrThrow("schemeName");
      final int _cursorIndexOfCode = _cursor.getColumnIndexOrThrow("code");
      final SchemeRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new SchemeRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpSchemeName;
        _tmpSchemeName = _cursor.getString(_cursorIndexOfSchemeName);
        _result.setSchemeName(_tmpSchemeName);
        final String _tmpCode;
        _tmpCode = _cursor.getString(_cursorIndexOfCode);
        _result.setCode(_tmpCode);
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
  public List<SchemeRoomEntity> loadAllSchemes() {
    final String _sql = "SELECT * FROM scheme";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfSchemeName = _cursor.getColumnIndexOrThrow("schemeName");
      final int _cursorIndexOfCode = _cursor.getColumnIndexOrThrow("code");
      final List<SchemeRoomEntity> _result = new ArrayList<SchemeRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final SchemeRoomEntity _item;
        _item = new SchemeRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpSchemeName;
        _tmpSchemeName = _cursor.getString(_cursorIndexOfSchemeName);
        _item.setSchemeName(_tmpSchemeName);
        final String _tmpCode;
        _tmpCode = _cursor.getString(_cursorIndexOfCode);
        _item.setCode(_tmpCode);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
