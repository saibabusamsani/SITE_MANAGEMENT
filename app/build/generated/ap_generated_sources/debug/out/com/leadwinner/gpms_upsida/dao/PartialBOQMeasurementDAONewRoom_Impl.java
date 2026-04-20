package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialBOQMeasurementEntity;
import java.lang.Float;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialBOQMeasurementDAONewRoom_Impl implements PartialBOQMeasurementDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialBOQMeasurementEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMeasurementsByBoqMeasurementId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteBOQMeasurementById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllBOQMeasurements;

  public PartialBOQMeasurementDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialBOQMeasurementEntity = new EntityInsertionAdapter<PartialBOQMeasurementEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialBOQMeasurement`(`_id`,`boqMeasurementId`,`id`,`mbookRecordingId`,`boqId`,`boqItemNumber`,`aliasName`,`uomId`,`uomName`,`boqItemDescription`,`measuredQuantity`,`deviationsAddition`,`deviationsDeduction`,`isMeasured`,`serialNo`,`isNewBOQ`,`referenceNumber`,`milestoneNumber`,`checkedPercentage`,`units`,`approvedQuantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialBOQMeasurementEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqMeasurementId());
        }
        if (value.getId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getId());
        }
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getMbookRecordingId());
        }
        if (value.getBoqId() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getAliasName());
        }
        if (value.getUomId() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindLong(8, value.getUomId());
        }
        if (value.getUomName() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getUomName());
        }
        if (value.getBoqItemDescription() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getBoqItemDescription());
        }
        if (value.getMeasuredQuantity() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindDouble(11, value.getMeasuredQuantity());
        }
        if (value.getDeviationsAddition() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindDouble(12, value.getDeviationsAddition());
        }
        if (value.getDeviationsDeduction() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindDouble(13, value.getDeviationsDeduction());
        }
        if (value.getIsMeasured() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindLong(14, value.getIsMeasured());
        }
        if (value.getSerialNo() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindLong(15, value.getSerialNo());
        }
        if (value.getIsNewBOQ() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindLong(16, value.getIsNewBOQ());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getReferenceNumber());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getMilestoneNumber());
        }
        if (value.getCheckedPercentage() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindDouble(19, value.getCheckedPercentage());
        }
        if (value.getUnits() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindLong(20, value.getUnits());
        }
        if (value.getApprovedQuantity() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindLong(21, value.getApprovedQuantity());
        }
      }
    };
    this.__preparedStmtOfDeleteMeasurementsByBoqMeasurementId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialBOQMeasurement WHERE mbookRecordingId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteBOQMeasurementById = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialBOQMeasurement WHERE mbookRecordingId = ? AND boqMeasurementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllBOQMeasurements = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialBOQMeasurement";
        return _query;
      }
    };
  }

  @Override
  public void insertMeasurement(PartialBOQMeasurementEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialBOQMeasurementEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteMeasurementsByBoqMeasurementId(String mbookRecordingId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMeasurementsByBoqMeasurementId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (mbookRecordingId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbookRecordingId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteMeasurementsByBoqMeasurementId.release(_stmt);
    }
  }

  @Override
  public void deleteBOQMeasurementById(String mbookRecordingId, String boqMeasurementId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteBOQMeasurementById.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (mbookRecordingId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbookRecordingId);
      }
      _argIndex = 2;
      if (boqMeasurementId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, boqMeasurementId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteBOQMeasurementById.release(_stmt);
    }
  }

  @Override
  public void deleteAllBOQMeasurements() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllBOQMeasurements.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllBOQMeasurements.release(_stmt);
    }
  }

  @Override
  public List<String> getBoqMeasurementIdsByMbookRecordingId(String mbookRecordingId) {
    final String _sql = "SELECT boqMeasurementId FROM partialBOQMeasurement WHERE mbookRecordingId = ?";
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

  @Override
  public List<PartialBOQMeasurementEntity> getBOQMeasurementsByMbookRecordingId(
      String mbookRecordingId) {
    final String _sql = "SELECT * FROM partialBOQMeasurement WHERE mbookRecordingId = ? ORDER BY serialNo ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbookRecordingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookRecordingId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqMeasurementId = _cursor.getColumnIndexOrThrow("boqMeasurementId");
      final int _cursorIndexOfId_1 = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfBoqItemDescription = _cursor.getColumnIndexOrThrow("boqItemDescription");
      final int _cursorIndexOfMeasuredQuantity = _cursor.getColumnIndexOrThrow("measuredQuantity");
      final int _cursorIndexOfDeviationsAddition = _cursor.getColumnIndexOrThrow("deviationsAddition");
      final int _cursorIndexOfDeviationsDeduction = _cursor.getColumnIndexOrThrow("deviationsDeduction");
      final int _cursorIndexOfIsMeasured = _cursor.getColumnIndexOrThrow("isMeasured");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfIsNewBOQ = _cursor.getColumnIndexOrThrow("isNewBOQ");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final List<PartialBOQMeasurementEntity> _result = new ArrayList<PartialBOQMeasurementEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialBOQMeasurementEntity _item;
        _item = new PartialBOQMeasurementEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _item.setBoqMeasurementId(_tmpBoqMeasurementId);
        final String _tmpId;
        _tmpId = _cursor.getString(_cursorIndexOfId_1);
        _item.setId(_tmpId);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _item.setMbookRecordingId(_tmpMbookRecordingId);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _item.setBoqItemNumber(_tmpBoqItemNumber);
        final String _tmpAliasName;
        _tmpAliasName = _cursor.getString(_cursorIndexOfAliasName);
        _item.setAliasName(_tmpAliasName);
        final Integer _tmpUomId;
        if (_cursor.isNull(_cursorIndexOfUomId)) {
          _tmpUomId = null;
        } else {
          _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        }
        _item.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item.setUomName(_tmpUomName);
        final String _tmpBoqItemDescription;
        _tmpBoqItemDescription = _cursor.getString(_cursorIndexOfBoqItemDescription);
        _item.setBoqItemDescription(_tmpBoqItemDescription);
        final Float _tmpMeasuredQuantity;
        if (_cursor.isNull(_cursorIndexOfMeasuredQuantity)) {
          _tmpMeasuredQuantity = null;
        } else {
          _tmpMeasuredQuantity = _cursor.getFloat(_cursorIndexOfMeasuredQuantity);
        }
        _item.setMeasuredQuantity(_tmpMeasuredQuantity);
        final Float _tmpDeviationsAddition;
        if (_cursor.isNull(_cursorIndexOfDeviationsAddition)) {
          _tmpDeviationsAddition = null;
        } else {
          _tmpDeviationsAddition = _cursor.getFloat(_cursorIndexOfDeviationsAddition);
        }
        _item.setDeviationsAddition(_tmpDeviationsAddition);
        final Float _tmpDeviationsDeduction;
        if (_cursor.isNull(_cursorIndexOfDeviationsDeduction)) {
          _tmpDeviationsDeduction = null;
        } else {
          _tmpDeviationsDeduction = _cursor.getFloat(_cursorIndexOfDeviationsDeduction);
        }
        _item.setDeviationsDeduction(_tmpDeviationsDeduction);
        final Integer _tmpIsMeasured;
        if (_cursor.isNull(_cursorIndexOfIsMeasured)) {
          _tmpIsMeasured = null;
        } else {
          _tmpIsMeasured = _cursor.getInt(_cursorIndexOfIsMeasured);
        }
        _item.setIsMeasured(_tmpIsMeasured);
        final Integer _tmpSerialNo;
        if (_cursor.isNull(_cursorIndexOfSerialNo)) {
          _tmpSerialNo = null;
        } else {
          _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        }
        _item.setSerialNo(_tmpSerialNo);
        final Integer _tmpIsNewBOQ;
        if (_cursor.isNull(_cursorIndexOfIsNewBOQ)) {
          _tmpIsNewBOQ = null;
        } else {
          _tmpIsNewBOQ = _cursor.getInt(_cursorIndexOfIsNewBOQ);
        }
        _item.setIsNewBOQ(_tmpIsNewBOQ);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final Float _tmpCheckedPercentage;
        if (_cursor.isNull(_cursorIndexOfCheckedPercentage)) {
          _tmpCheckedPercentage = null;
        } else {
          _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        }
        _item.setCheckedPercentage(_tmpCheckedPercentage);
        final Integer _tmpUnits;
        if (_cursor.isNull(_cursorIndexOfUnits)) {
          _tmpUnits = null;
        } else {
          _tmpUnits = _cursor.getInt(_cursorIndexOfUnits);
        }
        _item.setUnits(_tmpUnits);
        final Integer _tmpApprovedQuantity;
        if (_cursor.isNull(_cursorIndexOfApprovedQuantity)) {
          _tmpApprovedQuantity = null;
        } else {
          _tmpApprovedQuantity = _cursor.getInt(_cursorIndexOfApprovedQuantity);
        }
        _item.setApprovedQuantity(_tmpApprovedQuantity);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public PartialBOQMeasurementEntity getBOQMeasurementById(String mbookRecordingId,
      String boqMeasurementId) {
    final String _sql = "SELECT * FROM partialBOQMeasurement WHERE mbookRecordingId = ? AND boqMeasurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (mbookRecordingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookRecordingId);
    }
    _argIndex = 2;
    if (boqMeasurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqMeasurementId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqMeasurementId = _cursor.getColumnIndexOrThrow("boqMeasurementId");
      final int _cursorIndexOfId_1 = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfBoqItemDescription = _cursor.getColumnIndexOrThrow("boqItemDescription");
      final int _cursorIndexOfMeasuredQuantity = _cursor.getColumnIndexOrThrow("measuredQuantity");
      final int _cursorIndexOfDeviationsAddition = _cursor.getColumnIndexOrThrow("deviationsAddition");
      final int _cursorIndexOfDeviationsDeduction = _cursor.getColumnIndexOrThrow("deviationsDeduction");
      final int _cursorIndexOfIsMeasured = _cursor.getColumnIndexOrThrow("isMeasured");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfIsNewBOQ = _cursor.getColumnIndexOrThrow("isNewBOQ");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfCheckedPercentage = _cursor.getColumnIndexOrThrow("checkedPercentage");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final PartialBOQMeasurementEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new PartialBOQMeasurementEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _result.set_id(_tmp_id);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _result.setBoqMeasurementId(_tmpBoqMeasurementId);
        final String _tmpId;
        _tmpId = _cursor.getString(_cursorIndexOfId_1);
        _result.setId(_tmpId);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _result.setMbookRecordingId(_tmpMbookRecordingId);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _result.setBoqId(_tmpBoqId);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _result.setBoqItemNumber(_tmpBoqItemNumber);
        final String _tmpAliasName;
        _tmpAliasName = _cursor.getString(_cursorIndexOfAliasName);
        _result.setAliasName(_tmpAliasName);
        final Integer _tmpUomId;
        if (_cursor.isNull(_cursorIndexOfUomId)) {
          _tmpUomId = null;
        } else {
          _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        }
        _result.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _result.setUomName(_tmpUomName);
        final String _tmpBoqItemDescription;
        _tmpBoqItemDescription = _cursor.getString(_cursorIndexOfBoqItemDescription);
        _result.setBoqItemDescription(_tmpBoqItemDescription);
        final Float _tmpMeasuredQuantity;
        if (_cursor.isNull(_cursorIndexOfMeasuredQuantity)) {
          _tmpMeasuredQuantity = null;
        } else {
          _tmpMeasuredQuantity = _cursor.getFloat(_cursorIndexOfMeasuredQuantity);
        }
        _result.setMeasuredQuantity(_tmpMeasuredQuantity);
        final Float _tmpDeviationsAddition;
        if (_cursor.isNull(_cursorIndexOfDeviationsAddition)) {
          _tmpDeviationsAddition = null;
        } else {
          _tmpDeviationsAddition = _cursor.getFloat(_cursorIndexOfDeviationsAddition);
        }
        _result.setDeviationsAddition(_tmpDeviationsAddition);
        final Float _tmpDeviationsDeduction;
        if (_cursor.isNull(_cursorIndexOfDeviationsDeduction)) {
          _tmpDeviationsDeduction = null;
        } else {
          _tmpDeviationsDeduction = _cursor.getFloat(_cursorIndexOfDeviationsDeduction);
        }
        _result.setDeviationsDeduction(_tmpDeviationsDeduction);
        final Integer _tmpIsMeasured;
        if (_cursor.isNull(_cursorIndexOfIsMeasured)) {
          _tmpIsMeasured = null;
        } else {
          _tmpIsMeasured = _cursor.getInt(_cursorIndexOfIsMeasured);
        }
        _result.setIsMeasured(_tmpIsMeasured);
        final Integer _tmpSerialNo;
        if (_cursor.isNull(_cursorIndexOfSerialNo)) {
          _tmpSerialNo = null;
        } else {
          _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        }
        _result.setSerialNo(_tmpSerialNo);
        final Integer _tmpIsNewBOQ;
        if (_cursor.isNull(_cursorIndexOfIsNewBOQ)) {
          _tmpIsNewBOQ = null;
        } else {
          _tmpIsNewBOQ = _cursor.getInt(_cursorIndexOfIsNewBOQ);
        }
        _result.setIsNewBOQ(_tmpIsNewBOQ);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _result.setMilestoneNumber(_tmpMilestoneNumber);
        final Float _tmpCheckedPercentage;
        if (_cursor.isNull(_cursorIndexOfCheckedPercentage)) {
          _tmpCheckedPercentage = null;
        } else {
          _tmpCheckedPercentage = _cursor.getFloat(_cursorIndexOfCheckedPercentage);
        }
        _result.setCheckedPercentage(_tmpCheckedPercentage);
        final Integer _tmpUnits;
        if (_cursor.isNull(_cursorIndexOfUnits)) {
          _tmpUnits = null;
        } else {
          _tmpUnits = _cursor.getInt(_cursorIndexOfUnits);
        }
        _result.setUnits(_tmpUnits);
        final Integer _tmpApprovedQuantity;
        if (_cursor.isNull(_cursorIndexOfApprovedQuantity)) {
          _tmpApprovedQuantity = null;
        } else {
          _tmpApprovedQuantity = _cursor.getInt(_cursorIndexOfApprovedQuantity);
        }
        _result.setApprovedQuantity(_tmpApprovedQuantity);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
