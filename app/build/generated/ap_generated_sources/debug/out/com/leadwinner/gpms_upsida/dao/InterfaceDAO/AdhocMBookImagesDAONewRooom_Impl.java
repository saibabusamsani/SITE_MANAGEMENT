package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookImagesEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AdhocMBookImagesDAONewRooom_Impl implements AdhocMBookImagesDAONewRooom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAdhocMBookImagesEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMbookImages;

  public AdhocMBookImagesDAONewRooom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAdhocMBookImagesEntity = new EntityInsertionAdapter<AdhocMBookImagesEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `adhocMBookImages`(`_id`,`mbookRecordingId`,`createdAt`,`gpsLocation`,`image`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AdhocMBookImagesEntity value) {
        stmt.bindLong(1, value.get_id());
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
    this.__preparedStmtOfDeleteAllMbookImages = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM adhocMBookImages";
        return _query;
      }
    };
  }

  @Override
  public void saveMBookImages(AdhocMBookImagesEntity images) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAdhocMBookImagesEntity.insert(images);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllMbookImages() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMbookImages.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMbookImages.release(_stmt);
    }
  }

  @Override
  public List<AdhocMBookImagesEntity> loadMBookImages(String mbookId) {
    final String _sql = "SELECT * FROM adhocMBookImages WHERE mbookRecordingId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbookId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfImage = _cursor.getColumnIndexOrThrow("image");
      final List<AdhocMBookImagesEntity> _result = new ArrayList<AdhocMBookImagesEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final AdhocMBookImagesEntity _item;
        _item = new AdhocMBookImagesEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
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
