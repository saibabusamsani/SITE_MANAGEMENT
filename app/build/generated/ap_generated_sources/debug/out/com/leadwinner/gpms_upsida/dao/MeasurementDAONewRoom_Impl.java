package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MeasurementDAONewRoom_Impl implements MeasurementDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMeasurementRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMeasurementsByMeasurementId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public MeasurementDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMeasurementRoomEntity = new EntityInsertionAdapter<MeasurementRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `measurement`(`_id`,`measurementId`,`boqMeasurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`breadth`,`height`,`description`,`measurementsOrder`,`measurementsQuantity`,`colorCodeRefNumber`,`colorCoding`,`isNewRecord`,`diameter`,`count`,`isCheckedForPercentage`,`lexpression`,`wexpression`,`hexpression`,`cexpression`,`nexpression`,`coefficient`,`isDeviation`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MeasurementRoomEntity value) {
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
        if (value.getColorCodeRefNumber() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getColorCodeRefNumber());
        }
        if (value.getColorCoding() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getColorCoding());
        }
        stmt.bindLong(15, value.getIsNewRecord());
        if (value.getDiameter() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getDiameter());
        }
        if (value.getCount() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getCount());
        }
        stmt.bindLong(18, value.getIsCheckedForPercentage());
        if (value.getLexpression() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getLexpression());
        }
        if (value.getWexpression() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getWexpression());
        }
        if (value.getHexpression() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getHexpression());
        }
        if (value.getCexpression() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getCexpression());
        }
        if (value.getNexpression() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getNexpression());
        }
        stmt.bindDouble(24, value.getCoefficient());
        stmt.bindLong(25, value.getIsDeviation());
      }
    };
    this.__preparedStmtOfDeleteMeasurementsByMeasurementId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM measurement WHERE measurementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM measurement";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<MeasurementRoomEntity> measurements) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMeasurementRoomEntity.insert(measurements);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(MeasurementRoomEntity measurement) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMeasurementRoomEntity.insert(measurement);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteMeasurementsByMeasurementId(String boqMeasurementId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMeasurementsByMeasurementId.acquire();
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
      __preparedStmtOfDeleteMeasurementsByMeasurementId.release(_stmt);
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
  public List<MeasurementRoomEntity> loadMeasurementsByBoqMeasurementId(String measurementId) {
    final String _sql = "SELECT * FROM measurement WHERE boqMeasurementId = ?";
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
      final int _cursorIndexOfColorCodeRefNumber = _cursor.getColumnIndexOrThrow("colorCodeRefNumber");
      final int _cursorIndexOfColorCoding = _cursor.getColumnIndexOrThrow("colorCoding");
      final int _cursorIndexOfIsNewRecord = _cursor.getColumnIndexOrThrow("isNewRecord");
      final int _cursorIndexOfDiameter = _cursor.getColumnIndexOrThrow("diameter");
      final int _cursorIndexOfCount = _cursor.getColumnIndexOrThrow("count");
      final int _cursorIndexOfIsCheckedForPercentage = _cursor.getColumnIndexOrThrow("isCheckedForPercentage");
      final int _cursorIndexOfLexpression = _cursor.getColumnIndexOrThrow("lexpression");
      final int _cursorIndexOfWexpression = _cursor.getColumnIndexOrThrow("wexpression");
      final int _cursorIndexOfHexpression = _cursor.getColumnIndexOrThrow("hexpression");
      final int _cursorIndexOfCexpression = _cursor.getColumnIndexOrThrow("cexpression");
      final int _cursorIndexOfNexpression = _cursor.getColumnIndexOrThrow("nexpression");
      final int _cursorIndexOfCoefficient = _cursor.getColumnIndexOrThrow("coefficient");
      final int _cursorIndexOfIsDeviation = _cursor.getColumnIndexOrThrow("isDeviation");
      final List<MeasurementRoomEntity> _result = new ArrayList<MeasurementRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MeasurementRoomEntity _item;
        _item = new MeasurementRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmp_id);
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
        final String _tmpColorCodeRefNumber;
        _tmpColorCodeRefNumber = _cursor.getString(_cursorIndexOfColorCodeRefNumber);
        _item.setColorCodeRefNumber(_tmpColorCodeRefNumber);
        final String _tmpColorCoding;
        _tmpColorCoding = _cursor.getString(_cursorIndexOfColorCoding);
        _item.setColorCoding(_tmpColorCoding);
        final int _tmpIsNewRecord;
        _tmpIsNewRecord = _cursor.getInt(_cursorIndexOfIsNewRecord);
        _item.setIsNewRecord(_tmpIsNewRecord);
        final String _tmpDiameter;
        _tmpDiameter = _cursor.getString(_cursorIndexOfDiameter);
        _item.setDiameter(_tmpDiameter);
        final String _tmpCount;
        _tmpCount = _cursor.getString(_cursorIndexOfCount);
        _item.setCount(_tmpCount);
        final int _tmpIsCheckedForPercentage;
        _tmpIsCheckedForPercentage = _cursor.getInt(_cursorIndexOfIsCheckedForPercentage);
        _item.setIsCheckedForPercentage(_tmpIsCheckedForPercentage);
        final String _tmpLexpression;
        _tmpLexpression = _cursor.getString(_cursorIndexOfLexpression);
        _item.setLexpression(_tmpLexpression);
        final String _tmpWexpression;
        _tmpWexpression = _cursor.getString(_cursorIndexOfWexpression);
        _item.setWexpression(_tmpWexpression);
        final String _tmpHexpression;
        _tmpHexpression = _cursor.getString(_cursorIndexOfHexpression);
        _item.setHexpression(_tmpHexpression);
        final String _tmpCexpression;
        _tmpCexpression = _cursor.getString(_cursorIndexOfCexpression);
        _item.setCexpression(_tmpCexpression);
        final String _tmpNexpression;
        _tmpNexpression = _cursor.getString(_cursorIndexOfNexpression);
        _item.setNexpression(_tmpNexpression);
        final double _tmpCoefficient;
        _tmpCoefficient = _cursor.getDouble(_cursorIndexOfCoefficient);
        _item.setCoefficient(_tmpCoefficient);
        final int _tmpIsDeviation;
        _tmpIsDeviation = _cursor.getInt(_cursorIndexOfIsDeviation);
        _item.setIsDeviation(_tmpIsDeviation);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
