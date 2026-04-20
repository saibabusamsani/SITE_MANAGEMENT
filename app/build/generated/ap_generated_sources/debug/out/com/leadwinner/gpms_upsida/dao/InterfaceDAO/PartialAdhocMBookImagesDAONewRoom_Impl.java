package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialAdhocMBookImagesDAONewRoom_Impl implements PartialAdhocMBookImagesDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialAdhocMBookImagesRoomEntity;

  public PartialAdhocMBookImagesDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialAdhocMBookImagesRoomEntity = new EntityInsertionAdapter<PartialAdhocMBookImagesRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `partialAdhocMBookImages`(`id`,`mbookRecordingId`,`createdAt`,`gpsLocation`,`image`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialAdhocMBookImagesRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMbookRecordingId());
        }
        stmt.bindLong(3, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsLocation());
        }
        if (value.getImage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImage());
        }
      }
    };
  }

  @Override
  public void insertPartialMBookImages(PartialAdhocMBookImagesRoomEntity partialImages) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocMBookImagesRoomEntity.insert(partialImages);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<PartialAdhocMBookImagesRoomEntity> loadPartialAdhocMBookImages(String mbookId) {
    final String _sql = "SELECT * FROM partialAdhocMBookImages WHERE mbookRecordingId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbookId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfImage = _cursor.getColumnIndexOrThrow("image");
      final List<PartialAdhocMBookImagesRoomEntity> _result = new ArrayList<PartialAdhocMBookImagesRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialAdhocMBookImagesRoomEntity _item;
        _item = new PartialAdhocMBookImagesRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _item.setMbookRecordingId(_tmpMbookRecordingId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpImage;
        _tmpImage = _cursor.getString(_cursorIndexOfImage);
        _item.setImage(_tmpImage);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
