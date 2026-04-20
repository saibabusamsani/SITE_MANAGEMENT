package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.UomRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class UomRoomDao_Impl implements UomRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfUomRoomEntity;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfUomRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfUomRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUomsByName;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public UomRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUomRoomEntity = new EntityInsertionAdapter<UomRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `uoms`(`_id`,`id`,`numberOfFields`,`hasDiameter`,`uomName`,`uomAliasName`,`divisionFactor`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UomRoomEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getUomId());
        stmt.bindLong(3, value.getNumberOfFields());
        final int _tmp;
        _tmp = value.isHasDiameter() ? 1 : 0;
        stmt.bindLong(4, _tmp);
        if (value.getUomName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getUomName());
        }
        if (value.getUomAliasName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getUomAliasName());
        }
        stmt.bindDouble(7, value.getDivisionFactor());
      }
    };
    this.__deletionAdapterOfUomRoomEntity = new EntityDeletionOrUpdateAdapter<UomRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `uoms` WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UomRoomEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfUomRoomEntity = new EntityDeletionOrUpdateAdapter<UomRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `uoms` SET `_id` = ?,`id` = ?,`numberOfFields` = ?,`hasDiameter` = ?,`uomName` = ?,`uomAliasName` = ?,`divisionFactor` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UomRoomEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getUomId());
        stmt.bindLong(3, value.getNumberOfFields());
        final int _tmp;
        _tmp = value.isHasDiameter() ? 1 : 0;
        stmt.bindLong(4, _tmp);
        if (value.getUomName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getUomName());
        }
        if (value.getUomAliasName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getUomAliasName());
        }
        stmt.bindDouble(7, value.getDivisionFactor());
        stmt.bindLong(8, value.getId());
      }
    };
    this.__preparedStmtOfDeleteUomsByName = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM uoms WHERE uomName = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM uoms";
        return _query;
      }
    };
  }

  @Override
  public void insertUoms(List<UomRoomEntity> uoms) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfUomRoomEntity.insert(uoms);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertUom(UomRoomEntity uom) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfUomRoomEntity.insert(uom);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteUoms(UomRoomEntity uom) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfUomRoomEntity.handle(uom);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateUom(UomRoomEntity uom) {
    __db.beginTransaction();
    try {
      __updateAdapterOfUomRoomEntity.handle(uom);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteUomsByName(String uomName) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUomsByName.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (uomName == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, uomName);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteUomsByName.release(_stmt);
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
  public List<UomRoomEntity> getUomObjects() {
    final String _sql = "SELECT * FROM uoms";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfNumberOfFields = _cursor.getColumnIndexOrThrow("numberOfFields");
      final int _cursorIndexOfHasDiameter = _cursor.getColumnIndexOrThrow("hasDiameter");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfUomAliasName = _cursor.getColumnIndexOrThrow("uomAliasName");
      final int _cursorIndexOfDivisionFactor = _cursor.getColumnIndexOrThrow("divisionFactor");
      final List<UomRoomEntity> _result = new ArrayList<UomRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final UomRoomEntity _item;
        _item = new UomRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpUomId;
        _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        _item.setUomId(_tmpUomId);
        final int _tmpNumberOfFields;
        _tmpNumberOfFields = _cursor.getInt(_cursorIndexOfNumberOfFields);
        _item.setNumberOfFields(_tmpNumberOfFields);
        final boolean _tmpHasDiameter;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfHasDiameter);
        _tmpHasDiameter = _tmp != 0;
        _item.setHasDiameter(_tmpHasDiameter);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item.setUomName(_tmpUomName);
        final String _tmpUomAliasName;
        _tmpUomAliasName = _cursor.getString(_cursorIndexOfUomAliasName);
        _item.setUomAliasName(_tmpUomAliasName);
        final double _tmpDivisionFactor;
        _tmpDivisionFactor = _cursor.getDouble(_cursorIndexOfDivisionFactor);
        _item.setDivisionFactor(_tmpDivisionFactor);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getUoms() {
    final String _sql = "SELECT uomName FROM uoms";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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
  public int getNoOfFields(String uomName) {
    final String _sql = "SELECT numberOfFields FROM uoms WHERE uomName = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uomName == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uomName);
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
  public boolean hasDiameter(String uomName) {
    final String _sql = "SELECT hasDiameter FROM uoms WHERE uomName = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uomName == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uomName);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final boolean _result;
      if(_cursor.moveToFirst()) {
        final int _tmp;
        _tmp = _cursor.getInt(0);
        _result = _tmp != 0;
      } else {
        _result = false;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public double getDivisionFactor(String uomName) {
    final String _sql = "SELECT divisionFactor FROM uoms WHERE uomName = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uomName == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uomName);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final double _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getDouble(0);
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
