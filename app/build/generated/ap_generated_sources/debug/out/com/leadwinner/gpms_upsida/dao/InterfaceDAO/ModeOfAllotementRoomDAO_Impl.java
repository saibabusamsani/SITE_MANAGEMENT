package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class ModeOfAllotementRoomDAO_Impl implements ModeOfAllotementRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfModeOfAllotmentRoomEntity;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfModeOfAllotmentRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfModeOfAllotmentRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public ModeOfAllotementRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfModeOfAllotmentRoomEntity = new EntityInsertionAdapter<ModeOfAllotmentRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `modeOfAllotment`(`_id`,`name`,`id`,`type`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ModeOfAllotmentRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        stmt.bindLong(3, value.getAllotmentId());
        stmt.bindLong(4, value.getType());
      }
    };
    this.__deletionAdapterOfModeOfAllotmentRoomEntity = new EntityDeletionOrUpdateAdapter<ModeOfAllotmentRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `modeOfAllotment` WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ModeOfAllotmentRoomEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfModeOfAllotmentRoomEntity = new EntityDeletionOrUpdateAdapter<ModeOfAllotmentRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `modeOfAllotment` SET `_id` = ?,`name` = ?,`id` = ?,`type` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ModeOfAllotmentRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        stmt.bindLong(3, value.getAllotmentId());
        stmt.bindLong(4, value.getType());
        stmt.bindLong(5, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM modeOfAllotment";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<ModeOfAllotmentRoomEntity> modeOfAllotmentEntities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfModeOfAllotmentRoomEntity.insert(modeOfAllotmentEntities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insert(ModeOfAllotmentRoomEntity modeOfAllotmentEntity) {
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfModeOfAllotmentRoomEntity.insertAndReturnId(modeOfAllotmentEntity);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(ModeOfAllotmentRoomEntity modeOfAllotmentEntity) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfModeOfAllotmentRoomEntity.handle(modeOfAllotmentEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(ModeOfAllotmentRoomEntity modeOfAllotmentEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfModeOfAllotmentRoomEntity.handle(modeOfAllotmentEntity);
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
  public List<ModeOfAllotmentRoomEntity> getAllModeOfAllotment() {
    final String _sql = "SELECT * FROM modeOfAllotment";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfAllotmentId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfType = _cursor.getColumnIndexOrThrow("type");
      final List<ModeOfAllotmentRoomEntity> _result = new ArrayList<ModeOfAllotmentRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final ModeOfAllotmentRoomEntity _item;
        _item = new ModeOfAllotmentRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final int _tmpAllotmentId;
        _tmpAllotmentId = _cursor.getInt(_cursorIndexOfAllotmentId);
        _item.setAllotmentId(_tmpAllotmentId);
        final int _tmpType;
        _tmpType = _cursor.getInt(_cursorIndexOfType);
        _item.setType(_tmpType);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public ModeOfAllotmentRoomEntity getModeOfAllotmentById(int id) {
    final String _sql = "SELECT * FROM modeOfAllotment WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfAllotmentId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfType = _cursor.getColumnIndexOrThrow("type");
      final ModeOfAllotmentRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new ModeOfAllotmentRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _result.setName(_tmpName);
        final int _tmpAllotmentId;
        _tmpAllotmentId = _cursor.getInt(_cursorIndexOfAllotmentId);
        _result.setAllotmentId(_tmpAllotmentId);
        final int _tmpType;
        _tmpType = _cursor.getInt(_cursorIndexOfType);
        _result.setType(_tmpType);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
