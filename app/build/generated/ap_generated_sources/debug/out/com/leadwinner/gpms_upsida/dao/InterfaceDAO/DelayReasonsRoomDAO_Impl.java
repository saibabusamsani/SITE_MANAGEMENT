package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class DelayReasonsRoomDAO_Impl implements DelayReasonsRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfDelayReasonListEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteDelayReasons;

  public DelayReasonsRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDelayReasonListEntity = new EntityInsertionAdapter<DelayReasonListEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR IGNORE INTO `DelayReasonListEntity`(`id`,`delayReasonsId`,`delayReasonsName`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, DelayReasonListEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getDelayReasonsId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getDelayReasonsId());
        }
        if (value.getDelayReasonsName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDelayReasonsName());
        }
      }
    };
    this.__preparedStmtOfDeleteDelayReasons = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM delayreasonlistentity";
        return _query;
      }
    };
  }

  @Override
  public void saveDelayReasons(List<DelayReasonListEntity> delayReasonListEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfDelayReasonListEntity.insert(delayReasonListEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteDelayReasons() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteDelayReasons.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteDelayReasons.release(_stmt);
    }
  }

  @Override
  public List<DelayReasonListEntity> getDelayReasons() {
    final String _sql = "SELECT * FROM DelayReasonListEntity";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.beginTransaction();
    try {
      final Cursor _cursor = __db.query(_statement);
      try {
        final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
        final int _cursorIndexOfDelayReasonsId = _cursor.getColumnIndexOrThrow("delayReasonsId");
        final int _cursorIndexOfDelayReasonsName = _cursor.getColumnIndexOrThrow("delayReasonsName");
        final List<DelayReasonListEntity> _result = new ArrayList<DelayReasonListEntity>(_cursor.getCount());
        while(_cursor.moveToNext()) {
          final DelayReasonListEntity _item;
          _item = new DelayReasonListEntity();
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          _item.setId(_tmpId);
          final String _tmpDelayReasonsId;
          _tmpDelayReasonsId = _cursor.getString(_cursorIndexOfDelayReasonsId);
          _item.setDelayReasonsId(_tmpDelayReasonsId);
          final String _tmpDelayReasonsName;
          _tmpDelayReasonsName = _cursor.getString(_cursorIndexOfDelayReasonsName);
          _item.setDelayReasonsName(_tmpDelayReasonsName);
          _result.add(_item);
        }
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }
}
