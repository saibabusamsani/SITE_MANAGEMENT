package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialDeviationEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialDeviationDAONewRoom_Impl implements PartialDeviationDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialDeviationEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteDeviationsByMeasurementId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllDeviations;

  public PartialDeviationDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialDeviationEntity = new EntityInsertionAdapter<PartialDeviationEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialDeviation`(`_id`,`id`,`deviationId`,`measurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`breadth`,`height`,`description`,`measurementsOrder`,`deviationQuantity`,`colorCodeRefNumber`,`colorCoding`,`isNewRecord`,`diameter`,`count`,`lexpression`,`wexpression`,`hexpression`,`cexpression`,`nexpression`,`coefficient`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialDeviationEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getId());
        }
        if (value.getDeviationId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDeviationId());
        }
        if (value.getMeasurementId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getMeasurementId());
        }
        stmt.bindLong(5, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getGpsLocation());
        }
        stmt.bindDouble(7, value.getNumbers());
        stmt.bindDouble(8, value.getLength());
        stmt.bindDouble(9, value.getBreadth());
        stmt.bindDouble(10, value.getHeight());
        if (value.getDescription() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getDescription());
        }
        stmt.bindLong(12, value.getMeasurementsOrder());
        stmt.bindDouble(13, value.getDeviationQuantity());
        if (value.getColorCodeRefNumber() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getColorCodeRefNumber());
        }
        if (value.getColorCoding() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getColorCoding());
        }
        stmt.bindLong(16, value.getIsNewRecord());
        if (value.getDiameter() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getDiameter());
        }
        if (value.getCount() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getCount());
        }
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
      }
    };
    this.__preparedStmtOfDeleteDeviationsByMeasurementId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialDeviation WHERE measurementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllDeviations = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialDeviation";
        return _query;
      }
    };
  }

  @Override
  public void insertDeviations(List<PartialDeviationEntity> deviations) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialDeviationEntity.insert(deviations);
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
  public List<PartialDeviationEntity> loadDeviationsByMeasurementId(String measurementId) {
    final String _sql = "SELECT * FROM partialDeviation WHERE measurementId = ?";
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
      final int _cursorIndexOfId_1 = _cursor.getColumnIndexOrThrow("id");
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
      final int _cursorIndexOfColorCodeRefNumber = _cursor.getColumnIndexOrThrow("colorCodeRefNumber");
      final int _cursorIndexOfColorCoding = _cursor.getColumnIndexOrThrow("colorCoding");
      final int _cursorIndexOfIsNewRecord = _cursor.getColumnIndexOrThrow("isNewRecord");
      final int _cursorIndexOfDiameter = _cursor.getColumnIndexOrThrow("diameter");
      final int _cursorIndexOfCount = _cursor.getColumnIndexOrThrow("count");
      final int _cursorIndexOfLexpression = _cursor.getColumnIndexOrThrow("lexpression");
      final int _cursorIndexOfWexpression = _cursor.getColumnIndexOrThrow("wexpression");
      final int _cursorIndexOfHexpression = _cursor.getColumnIndexOrThrow("hexpression");
      final int _cursorIndexOfCexpression = _cursor.getColumnIndexOrThrow("cexpression");
      final int _cursorIndexOfNexpression = _cursor.getColumnIndexOrThrow("nexpression");
      final int _cursorIndexOfCoefficient = _cursor.getColumnIndexOrThrow("coefficient");
      final List<PartialDeviationEntity> _result = new ArrayList<PartialDeviationEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialDeviationEntity _item;
        _item = new PartialDeviationEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpId;
        _tmpId = _cursor.getString(_cursorIndexOfId_1);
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
        final float _tmpCoefficient;
        _tmpCoefficient = _cursor.getFloat(_cursorIndexOfCoefficient);
        _item.setCoefficient(_tmpCoefficient);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public void deleteDeviationsByMeasurementIds(List<String> measurementIds) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("DELETE FROM partialDeviation WHERE measurementId IN (");
    final int _inputSize = measurementIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
    int _argIndex = 1;
    for (String _item : measurementIds) {
      if (_item == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, _item);
      }
      _argIndex ++;
    }
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }
}
