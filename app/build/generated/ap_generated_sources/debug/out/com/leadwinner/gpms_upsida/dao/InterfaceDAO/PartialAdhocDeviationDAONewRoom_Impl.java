package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocDeviationRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialAdhocDeviationDAONewRoom_Impl implements PartialAdhocDeviationDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialAdhocDeviationRoomEntity;

  public PartialAdhocDeviationDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialAdhocDeviationRoomEntity = new EntityInsertionAdapter<PartialAdhocDeviationRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialAdhocDeviation`(`_id`,`deviationId`,`measurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`breadth`,`height`,`description`,`measurementsOrder`,`deviationQuantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialAdhocDeviationRoomEntity value) {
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
  }

  @Override
  public void insertDeviation(PartialAdhocDeviationRoomEntity deviationEntityNew) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocDeviationRoomEntity.insert(deviationEntityNew);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<PartialAdhocDeviationRoomEntity> getDeviationsByMeasurementId(String measurementId) {
    final String _sql = "SELECT * FROM partialAdhocDeviation WHERE measurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (measurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, measurementId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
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
      final List<PartialAdhocDeviationRoomEntity> _result = new ArrayList<PartialAdhocDeviationRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialAdhocDeviationRoomEntity _item;
        _item = new PartialAdhocDeviationRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmp_id);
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
        final double _tmpDeviationQuantity;
        _tmpDeviationQuantity = _cursor.getDouble(_cursorIndexOfDeviationQuantity);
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
