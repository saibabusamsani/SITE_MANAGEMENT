package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class InceptionLocationRoomDAO_Impl implements InceptionLocationRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfInceptionLocationRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteLocationsByReferenceNumber;

  private final SharedSQLiteStatement __preparedStmtOfUpdateReferenceNumber;

  public InceptionLocationRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfInceptionLocationRoomEntity = new EntityInsertionAdapter<InceptionLocationRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `inceptionLocations`(`id`,`referenceNumber`,`imageIdentificationReferenceNumber`,`accuracy`,`sequence`,`createdAt`,`gpsLocation`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, InceptionLocationRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getReferenceNumber());
        }
        if (value.getImageIdentificationReferenceNumber() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getImageIdentificationReferenceNumber());
        }
        if (value.getAccuracy() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getAccuracy());
        }
        stmt.bindLong(5, value.getSequence());
        stmt.bindLong(6, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getGpsLocation());
        }
      }
    };
    this.__preparedStmtOfDeleteLocationsByReferenceNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM inceptionLocations WHERE referenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateReferenceNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE inceptionLocations SET referenceNumber = ? WHERE referenceNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(InceptionLocationRoomEntity location) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfInceptionLocationRoomEntity.insert(location);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<InceptionLocationRoomEntity> locations) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfInceptionLocationRoomEntity.insert(locations);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteLocationsByReferenceNumber(String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteLocationsByReferenceNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteLocationsByReferenceNumber.release(_stmt);
    }
  }

  @Override
  public void deleteByReferenceNumber(String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteLocationsByReferenceNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteLocationsByReferenceNumber.release(_stmt);
    }
  }

  @Override
  public void updateReferenceNumber(String referenceNumber, String winCode) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateReferenceNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (winCode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, winCode);
      }
      _argIndex = 2;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateReferenceNumber.release(_stmt);
    }
  }

  @Override
  public List<InceptionLocationRoomEntity> getLocationsByReferenceNumber(String referenceNumber) {
    final String _sql = "SELECT * FROM inceptionLocations WHERE referenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfImageIdentificationReferenceNumber = _cursor.getColumnIndexOrThrow("imageIdentificationReferenceNumber");
      final int _cursorIndexOfAccuracy = _cursor.getColumnIndexOrThrow("accuracy");
      final int _cursorIndexOfSequence = _cursor.getColumnIndexOrThrow("sequence");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final List<InceptionLocationRoomEntity> _result = new ArrayList<InceptionLocationRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final InceptionLocationRoomEntity _item;
        _item = new InceptionLocationRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpImageIdentificationReferenceNumber;
        _tmpImageIdentificationReferenceNumber = _cursor.getString(_cursorIndexOfImageIdentificationReferenceNumber);
        _item.setImageIdentificationReferenceNumber(_tmpImageIdentificationReferenceNumber);
        final String _tmpAccuracy;
        _tmpAccuracy = _cursor.getString(_cursorIndexOfAccuracy);
        _item.setAccuracy(_tmpAccuracy);
        final int _tmpSequence;
        _tmpSequence = _cursor.getInt(_cursorIndexOfSequence);
        _item.setSequence(_tmpSequence);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getImageReferenceNumbers(String referenceNumber) {
    final String _sql = "SELECT imageIdentificationReferenceNumber FROM inceptionLocations WHERE referenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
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
