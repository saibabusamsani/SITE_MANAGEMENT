package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMeasurementRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialAdhocMeasurementRoomDAO_Impl implements PartialAdhocMeasurementRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialAdhocMeasurementRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMeasurementsByBoqMeasurementId;

  public PartialAdhocMeasurementRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialAdhocMeasurementRoomEntity = new EntityInsertionAdapter<PartialAdhocMeasurementRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialAdhocMeasurement`(`id`,`measurementId`,`boqMeasurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`breadth`,`height`,`description`,`measurementsOrder`,`measurementsQuantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialAdhocMeasurementRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMeasurementId());
        }
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getBoqMeasurementId());
        }
        stmt.bindLong(4, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getGpsLocation());
        }
        stmt.bindDouble(6, value.getNumbers());
        stmt.bindDouble(7, value.getLength());
        stmt.bindDouble(8, value.getBreadth());
        stmt.bindDouble(9, value.getHeight());
        if (value.getDescription() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getDescription());
        }
        stmt.bindLong(11, value.getMeasurementsOrder());
        stmt.bindDouble(12, value.getMeasurementsQuantity());
      }
    };
    this.__preparedStmtOfDeleteMeasurementsByBoqMeasurementId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialAdhocMeasurement WHERE boqMeasurementId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(PartialAdhocMeasurementRoomEntity measurement) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocMeasurementRoomEntity.insert(measurement);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<PartialAdhocMeasurementRoomEntity> measurements) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocMeasurementRoomEntity.insert(measurements);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteMeasurementsByBoqMeasurementId(String boqMeasurementId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMeasurementsByBoqMeasurementId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (boqMeasurementId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, boqMeasurementId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteMeasurementsByBoqMeasurementId.release(_stmt);
    }
  }

  @Override
  public List<PartialAdhocMeasurementRoomEntity> getMeasurementsByBoqMeasurementId(
      String boqMeasurementId) {
    final String _sql = "SELECT * FROM partialAdhocMeasurement WHERE boqMeasurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqMeasurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqMeasurementId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMeasurementId = _cursor.getColumnIndexOrThrow("measurementId");
      final int _cursorIndexOfBoqMeasurementId = _cursor.getColumnIndexOrThrow("boqMeasurementId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfNumbers = _cursor.getColumnIndexOrThrow("numbers");
      final int _cursorIndexOfLength = _cursor.getColumnIndexOrThrow("length");
      final int _cursorIndexOfBreadth = _cursor.getColumnIndexOrThrow("breadth");
      final int _cursorIndexOfHeight = _cursor.getColumnIndexOrThrow("height");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfMeasurementsOrder = _cursor.getColumnIndexOrThrow("measurementsOrder");
      final int _cursorIndexOfMeasurementsQuantity = _cursor.getColumnIndexOrThrow("measurementsQuantity");
      final List<PartialAdhocMeasurementRoomEntity> _result = new ArrayList<PartialAdhocMeasurementRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialAdhocMeasurementRoomEntity _item;
        _item = new PartialAdhocMeasurementRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMeasurementId;
        _tmpMeasurementId = _cursor.getString(_cursorIndexOfMeasurementId);
        _item.setMeasurementId(_tmpMeasurementId);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _item.setBoqMeasurementId(_tmpBoqMeasurementId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final double _tmpNumbers;
        _tmpNumbers = _cursor.getDouble(_cursorIndexOfNumbers);
        _item.setNumbers(_tmpNumbers);
        final double _tmpLength;
        _tmpLength = _cursor.getDouble(_cursorIndexOfLength);
        _item.setLength(_tmpLength);
        final double _tmpBreadth;
        _tmpBreadth = _cursor.getDouble(_cursorIndexOfBreadth);
        _item.setBreadth(_tmpBreadth);
        final double _tmpHeight;
        _tmpHeight = _cursor.getDouble(_cursorIndexOfHeight);
        _item.setHeight(_tmpHeight);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final int _tmpMeasurementsOrder;
        _tmpMeasurementsOrder = _cursor.getInt(_cursorIndexOfMeasurementsOrder);
        _item.setMeasurementsOrder(_tmpMeasurementsOrder);
        final double _tmpMeasurementsQuantity;
        _tmpMeasurementsQuantity = _cursor.getDouble(_cursorIndexOfMeasurementsQuantity);
        _item.setMeasurementsQuantity(_tmpMeasurementsQuantity);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
