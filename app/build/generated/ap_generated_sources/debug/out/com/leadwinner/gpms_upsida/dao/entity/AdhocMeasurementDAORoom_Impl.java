package com.leadwinner.gpms_upsida.dao.entity;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AdhocMeasurementDAORoom_Impl implements AdhocMeasurementDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAdhocMeasurementEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMeasurements;

  public AdhocMeasurementDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAdhocMeasurementEntity = new EntityInsertionAdapter<AdhocMeasurementEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `adhocMeasurement`(`id`,`measurementId`,`boqMeasurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`count`,`breadth`,`diameter`,`height`,`description`,`measurementsOrder`,`measurementsQuantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AdhocMeasurementEntity value) {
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
        stmt.bindDouble(8, value.getCount());
        stmt.bindDouble(9, value.getBreadth());
        stmt.bindDouble(10, value.getDiameter());
        stmt.bindDouble(11, value.getHeight());
        if (value.getDescription() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getDescription());
        }
        stmt.bindLong(13, value.getMeasurementsOrder());
        stmt.bindDouble(14, value.getMeasurementsQuantity());
      }
    };
    this.__preparedStmtOfDeleteAllMeasurements = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM adhocMeasurement";
        return _query;
      }
    };
  }

  @Override
  public void insertMeasurement(AdhocMeasurementEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAdhocMeasurementEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllMeasurements() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMeasurements.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMeasurements.release(_stmt);
    }
  }

  @Override
  public List<AdhocMeasurementEntity> loadMeasurementsByBoqMeasurementId(String boqMeasurementId) {
    final String _sql = "SELECT * FROM adhocMeasurement WHERE boqMeasurementId = ?";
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
      final int _cursorIndexOfCount = _cursor.getColumnIndexOrThrow("count");
      final int _cursorIndexOfBreadth = _cursor.getColumnIndexOrThrow("breadth");
      final int _cursorIndexOfDiameter = _cursor.getColumnIndexOrThrow("diameter");
      final int _cursorIndexOfHeight = _cursor.getColumnIndexOrThrow("height");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfMeasurementsOrder = _cursor.getColumnIndexOrThrow("measurementsOrder");
      final int _cursorIndexOfMeasurementsQuantity = _cursor.getColumnIndexOrThrow("measurementsQuantity");
      final List<AdhocMeasurementEntity> _result = new ArrayList<AdhocMeasurementEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final AdhocMeasurementEntity _item;
        _item = new AdhocMeasurementEntity();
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
        final double _tmpCount;
        _tmpCount = _cursor.getDouble(_cursorIndexOfCount);
        _item.setCount(_tmpCount);
        final double _tmpBreadth;
        _tmpBreadth = _cursor.getDouble(_cursorIndexOfBreadth);
        _item.setBreadth(_tmpBreadth);
        final double _tmpDiameter;
        _tmpDiameter = _cursor.getDouble(_cursorIndexOfDiameter);
        _item.setDiameter(_tmpDiameter);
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
