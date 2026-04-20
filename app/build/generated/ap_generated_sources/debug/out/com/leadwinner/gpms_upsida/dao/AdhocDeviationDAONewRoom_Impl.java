package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.AdhocDeviationEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AdhocDeviationDAONewRoom_Impl implements AdhocDeviationDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAdhocDeviationEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteDeviationsByMeasurementId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllDeviations;

  public AdhocDeviationDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAdhocDeviationEntity = new EntityInsertionAdapter<AdhocDeviationEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `adhocDeviation`(`id`,`deviationId`,`measurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`breadth`,`height`,`description`,`measurementsOrder`,`deviationQuantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AdhocDeviationEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getDeviationId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getDeviationId());
        }
        if (value.getMeasurementId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMeasurementId());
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
        stmt.bindDouble(12, value.getDeviationQuantity());
      }
    };
    this.__preparedStmtOfDeleteDeviationsByMeasurementId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM adhocDeviation WHERE measurementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllDeviations = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM adhocDeviation";
        return _query;
      }
    };
  }

  @Override
  public void insertDeviation(List<AdhocDeviationEntity> entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAdhocDeviationEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertDeviations(List<AdhocDeviationEntity> entities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAdhocDeviationEntity.insert(entities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteDeviationsByMeasurementId(String measurementId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteDeviationsByMeasurementId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (measurementId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, measurementId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteDeviationsByMeasurementId.release(_stmt);
    }
  }

  @Override
  public void deleteAllDeviations() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllDeviations.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllDeviations.release(_stmt);
    }
  }

  @Override
  public List<AdhocDeviationEntity> loadDeviationsByMeasurementId(String measurementId) {
    final String _sql = "SELECT * FROM adhocDeviation WHERE measurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (measurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, measurementId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfDeviationId = _cursor.getColumnIndexOrThrow("deviationId");
      final int _cursorIndexOfMeasurementId = _cursor.getColumnIndexOrThrow("measurementId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfNumbers = _cursor.getColumnIndexOrThrow("numbers");
      final int _cursorIndexOfLength = _cursor.getColumnIndexOrThrow("length");
      final int _cursorIndexOfBreadth = _cursor.getColumnIndexOrThrow("breadth");
      final int _cursorIndexOfHeight = _cursor.getColumnIndexOrThrow("height");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfMeasurementsOrder = _cursor.getColumnIndexOrThrow("measurementsOrder");
      final int _cursorIndexOfDeviationQuantity = _cursor.getColumnIndexOrThrow("deviationQuantity");
      final List<AdhocDeviationEntity> _result = new ArrayList<AdhocDeviationEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final AdhocDeviationEntity _item;
        _item = new AdhocDeviationEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpDeviationId;
        _tmpDeviationId = _cursor.getString(_cursorIndexOfDeviationId);
        _item.setDeviationId(_tmpDeviationId);
        final String _tmpMeasurementId;
        _tmpMeasurementId = _cursor.getString(_cursorIndexOfMeasurementId);
        _item.setMeasurementId(_tmpMeasurementId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final float _tmpNumbers;
        _tmpNumbers = _cursor.getFloat(_cursorIndexOfNumbers);
        _item.setNumbers(_tmpNumbers);
        final float _tmpLength;
        _tmpLength = _cursor.getFloat(_cursorIndexOfLength);
        _item.setLength(_tmpLength);
        final float _tmpBreadth;
        _tmpBreadth = _cursor.getFloat(_cursorIndexOfBreadth);
        _item.setBreadth(_tmpBreadth);
        final float _tmpHeight;
        _tmpHeight = _cursor.getFloat(_cursorIndexOfHeight);
        _item.setHeight(_tmpHeight);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final int _tmpMeasurementsOrder;
        _tmpMeasurementsOrder = _cursor.getInt(_cursorIndexOfMeasurementsOrder);
        _item.setMeasurementsOrder(_tmpMeasurementsOrder);
        final float _tmpDeviationQuantity;
        _tmpDeviationQuantity = _cursor.getFloat(_cursorIndexOfDeviationQuantity);
        _item.setDeviationQuantity(_tmpDeviationQuantity);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
