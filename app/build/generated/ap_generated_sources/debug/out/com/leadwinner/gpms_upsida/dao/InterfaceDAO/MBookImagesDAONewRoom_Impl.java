package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MbookImagesEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MBookImagesDAONewRoom_Impl implements MBookImagesDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMbookImagesEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteImagesByMBookId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMBookImages;

  public MBookImagesDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMbookImagesEntity = new EntityInsertionAdapter<MbookImagesEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `mbookImages`(`_id`,`createdAt`,`gpsLocation`,`gpsAddress`,`image`,`employeeId`,`mbookRecordingId`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MbookImagesEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getGpsLocation());
        }
        if (value.getGpsAddress() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsAddress());
        }
        if (value.getImage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImage());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getMbookRecordingId());
        }
      }
    };
    this.__preparedStmtOfDeleteImagesByMBookId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookImages WHERE mbookRecordingId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllMBookImages = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookImages";
        return _query;
      }
    };
  }

  @Override
  public void insertImage(MbookImagesEntity mbookImagesEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMbookImagesEntity.insert(mbookImagesEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteImagesByMBookId(String mbookId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteImagesByMBookId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (mbookId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbookId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteImagesByMBookId.release(_stmt);
    }
  }

  @Override
  public void deleteAllMBookImages() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMBookImages.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMBookImages.release(_stmt);
    }
  }

  @Override
  public List<MbookImagesEntity> getImagesByMBookId(String mbookId) {
    final String _sql = "SELECT * FROM mbookImages WHERE mbookRecordingId = ?";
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
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfGpsAddress = _cursor.getColumnIndexOrThrow("gpsAddress");
      final int _cursorIndexOfImage = _cursor.getColumnIndexOrThrow("image");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final List<MbookImagesEntity> _result = new ArrayList<MbookImagesEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MbookImagesEntity _item;
        _item = new MbookImagesEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpGpsAddress;
        _tmpGpsAddress = _cursor.getString(_cursorIndexOfGpsAddress);
        _item.setGpsAddress(_tmpGpsAddress);
        final String _tmpImage;
        _tmpImage = _cursor.getString(_cursorIndexOfImage);
        _item.setImage(_tmpImage);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _item.setMbookRecordingId(_tmpMbookRecordingId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getImages(String mbookRecordingId) {
    final String _sql = "SELECT image FROM mbookImages WHERE mbookRecordingId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbookRecordingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookRecordingId);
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
