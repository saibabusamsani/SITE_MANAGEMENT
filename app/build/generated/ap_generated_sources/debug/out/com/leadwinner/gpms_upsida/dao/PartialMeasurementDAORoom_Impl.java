package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialMeasurementEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialMeasurementDAORoom_Impl implements PartialMeasurementDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialMeasurementEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfPartialMeasurementEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMeasurementsByBoqMeasurementId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllPartialMeasurements;

  public PartialMeasurementDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialMeasurementEntity = new EntityInsertionAdapter<PartialMeasurementEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialMeasurement`(`_id`,`measurementId`,`id`,`boqMeasurementId`,`createdAt`,`gpsLocation`,`numbers`,`length`,`breadth`,`height`,`description`,`measurementsOrder`,`measurementsQuantity`,`colorCodeRefNumber`,`colorCoding`,`isNewRecord`,`hasComments`,`diameter`,`count`,`isCheckedForPercentage`,`lexpression`,`wexpression`,`hexpression`,`cexpression`,`nexpression`,`coefficient`,`isDeviation`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialMeasurementEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMeasurementId());
        }
        if (value.getId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getId());
        }
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBoqMeasurementId());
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
        stmt.bindDouble(13, value.getMeasurementsQuantity());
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
        stmt.bindLong(17, value.getHasComments());
        if (value.getDiameter() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getDiameter());
        }
        if (value.getCount() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getCount());
        }
        stmt.bindLong(20, value.getIsCheckedForPercentage());
        if (value.getLexpression() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getLexpression());
        }
        if (value.getWexpression() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getWexpression());
        }
        if (value.getHexpression() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getHexpression());
        }
        if (value.getCexpression() == null) {
          stmt.bindNull(24);
        } else {
          stmt.bindString(24, value.getCexpression());
        }
        if (value.getNexpression() == null) {
          stmt.bindNull(25);
        } else {
          stmt.bindString(25, value.getNexpression());
        }
        stmt.bindDouble(26, value.getCoefficient());
        stmt.bindLong(27, value.getIsDeviation());
      }
    };
    this.__updateAdapterOfPartialMeasurementEntity = new EntityDeletionOrUpdateAdapter<PartialMeasurementEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `partialMeasurement` SET `_id` = ?,`measurementId` = ?,`id` = ?,`boqMeasurementId` = ?,`createdAt` = ?,`gpsLocation` = ?,`numbers` = ?,`length` = ?,`breadth` = ?,`height` = ?,`description` = ?,`measurementsOrder` = ?,`measurementsQuantity` = ?,`colorCodeRefNumber` = ?,`colorCoding` = ?,`isNewRecord` = ?,`hasComments` = ?,`diameter` = ?,`count` = ?,`isCheckedForPercentage` = ?,`lexpression` = ?,`wexpression` = ?,`hexpression` = ?,`cexpression` = ?,`nexpression` = ?,`coefficient` = ?,`isDeviation` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialMeasurementEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMeasurementId());
        }
        if (value.getId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getId());
        }
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBoqMeasurementId());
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
        stmt.bindDouble(13, value.getMeasurementsQuantity());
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
        stmt.bindLong(17, value.getHasComments());
        if (value.getDiameter() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getDiameter());
        }
        if (value.getCount() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getCount());
        }
        stmt.bindLong(20, value.getIsCheckedForPercentage());
        if (value.getLexpression() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getLexpression());
        }
        if (value.getWexpression() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getWexpression());
        }
        if (value.getHexpression() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getHexpression());
        }
        if (value.getCexpression() == null) {
          stmt.bindNull(24);
        } else {
          stmt.bindString(24, value.getCexpression());
        }
        if (value.getNexpression() == null) {
          stmt.bindNull(25);
        } else {
          stmt.bindString(25, value.getNexpression());
        }
        stmt.bindDouble(26, value.getCoefficient());
        stmt.bindLong(27, value.getIsDeviation());
        stmt.bindLong(28, value.get_id());
      }
    };
    this.__preparedStmtOfDeleteMeasurementsByBoqMeasurementId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialMeasurement WHERE boqMeasurementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllPartialMeasurements = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialMeasurement";
        return _query;
      }
    };
  }

  @Override
  public void insertMeasurements(List<PartialMeasurementEntity> measurementList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialMeasurementEntity.insert(measurementList);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMeasurement(PartialMeasurementEntity measurement) {
    __db.beginTransaction();
    try {
      __updateAdapterOfPartialMeasurementEntity.handle(measurement);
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
  public void deleteAllPartialMeasurements() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllPartialMeasurements.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllPartialMeasurements.release(_stmt);
    }
  }

  @Override
  public List<PartialMeasurementEntity> loadMeasurements(String boqMeasurementId) {
    final String _sql = "SELECT * FROM partialMeasurement WHERE boqMeasurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqMeasurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqMeasurementId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfMeasurementId = _cursor.getColumnIndexOrThrow("measurementId");
      final int _cursorIndexOfId_1 = _cursor.getColumnIndexOrThrow("id");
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
      final int _cursorIndexOfHasComments = _cursor.getColumnIndexOrThrow("hasComments");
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
      final List<PartialMeasurementEntity> _result = new ArrayList<PartialMeasurementEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialMeasurementEntity _item;
        _item = new PartialMeasurementEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpMeasurementId;
        _tmpMeasurementId = _cursor.getString(_cursorIndexOfMeasurementId);
        _item.setMeasurementId(_tmpMeasurementId);
        final String _tmpId;
        _tmpId = _cursor.getString(_cursorIndexOfId_1);
        _item.setId(_tmpId);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _item.setBoqMeasurementId(_tmpBoqMeasurementId);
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
        final float _tmpMeasurementsQuantity;
        _tmpMeasurementsQuantity = _cursor.getFloat(_cursorIndexOfMeasurementsQuantity);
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
        final int _tmpHasComments;
        _tmpHasComments = _cursor.getInt(_cursorIndexOfHasComments);
        _item.setHasComments(_tmpHasComments);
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
        final float _tmpCoefficient;
        _tmpCoefficient = _cursor.getFloat(_cursorIndexOfCoefficient);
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

  @Override
  public List<String> getMeasurementIdsByBoqMeasurementId(String boqMeasurementId) {
    final String _sql = "SELECT measurementId FROM partialMeasurement WHERE boqMeasurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqMeasurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqMeasurementId);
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

  @Override
  public List<String> getMeasurementIdsByBoqIds(List<String> boqMeasurementsIdList) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT measurementId FROM partialMeasurement WHERE boqMeasurementId IN (");
    final int _inputSize = boqMeasurementsIdList.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : boqMeasurementsIdList) {
      if (_item == null) {
        _statement.bindNull(_argIndex);
      } else {
        _statement.bindString(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final List<String> _result = new ArrayList<String>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final String _item_1;
        _item_1 = _cursor.getString(0);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public void deleteMeasurementsByBoqIds(List<String> boqMeasurementsIdList) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("DELETE FROM partialMeasurement WHERE boqMeasurementId IN (");
    final int _inputSize = boqMeasurementsIdList.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
    int _argIndex = 1;
    for (String _item : boqMeasurementsIdList) {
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
