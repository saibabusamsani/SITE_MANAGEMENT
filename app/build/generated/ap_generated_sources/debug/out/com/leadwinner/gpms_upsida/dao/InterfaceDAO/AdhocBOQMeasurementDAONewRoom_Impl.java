package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.AdhocBOQMeasurementEntity;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class AdhocBOQMeasurementDAONewRoom_Impl implements AdhocBOQMeasurementDAONewRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfAdhocBOQMeasurementEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllBOQMeasurements;

  public AdhocBOQMeasurementDAONewRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAdhocBOQMeasurementEntity = new EntityInsertionAdapter<AdhocBOQMeasurementEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `adhocBOQMeasurement`(`_id`,`boqMeasurementId`,`boqId`,`boqName`,`mbookRecordingId`,`units`,`measuredQuantity`,`deviationsAddition`,`deductionQuantity`,`uomId`,`uomName`,`deviationsDeduction`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AdhocBOQMeasurementEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqMeasurementId());
        }
        if (value.getBoqId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getBoqId());
        }
        if (value.getBoqName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBoqName());
        }
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMbookRecordingId());
        }
        stmt.bindLong(6, value.getUnits());
        stmt.bindDouble(7, value.getMeasuredQuantity());
        stmt.bindDouble(8, value.getDeviationsAddition());
        stmt.bindDouble(9, value.getDeductionQuantity());
        stmt.bindLong(10, value.getUomId());
        if (value.getUomName() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getUomName());
        }
        stmt.bindDouble(12, value.getDeviationsDeduction());
      }
    };
    this.__preparedStmtOfDeleteAllBOQMeasurements = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM adhocBOQMeasurement";
        return _query;
      }
    };
  }

  @Override
  public void saveBOQMeasurement(AdhocBOQMeasurementEntity adhocBOQMeasurementEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfAdhocBOQMeasurementEntity.insert(adhocBOQMeasurementEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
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
  public List<AdhocBOQMeasurementEntity> loadBOQMeasurements(String mbookRecordingId) {
    final String _sql = "SELECT * FROM adhocBOQMeasurement WHERE mbookRecordingId = ?";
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
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfBoqName = _cursor.getColumnIndexOrThrow("boqName");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfMeasuredQuantity = _cursor.getColumnIndexOrThrow("measuredQuantity");
      final int _cursorIndexOfDeviationsAddition = _cursor.getColumnIndexOrThrow("deviationsAddition");
      final int _cursorIndexOfDeductionQuantity = _cursor.getColumnIndexOrThrow("deductionQuantity");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfDeviationsDeduction = _cursor.getColumnIndexOrThrow("deviationsDeduction");
      final List<AdhocBOQMeasurementEntity> _result = new ArrayList<AdhocBOQMeasurementEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final AdhocBOQMeasurementEntity _item;
        _item = new AdhocBOQMeasurementEntity();
        final Integer _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _item.setBoqMeasurementId(_tmpBoqMeasurementId);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final String _tmpBoqName;
        _tmpBoqName = _cursor.getString(_cursorIndexOfBoqName);
        _item.setBoqName(_tmpBoqName);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _item.setMbookRecordingId(_tmpMbookRecordingId);
        final int _tmpUnits;
        _tmpUnits = _cursor.getInt(_cursorIndexOfUnits);
        _item.setUnits(_tmpUnits);
        final float _tmpMeasuredQuantity;
        _tmpMeasuredQuantity = _cursor.getFloat(_cursorIndexOfMeasuredQuantity);
        _item.setMeasuredQuantity(_tmpMeasuredQuantity);
        final float _tmpDeviationsAddition;
        _tmpDeviationsAddition = _cursor.getFloat(_cursorIndexOfDeviationsAddition);
        _item.setDeviationsAddition(_tmpDeviationsAddition);
        final float _tmpDeductionQuantity;
        _tmpDeductionQuantity = _cursor.getFloat(_cursorIndexOfDeductionQuantity);
        _item.setDeductionQuantity(_tmpDeductionQuantity);
        final int _tmpUomId;
        _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        _item.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item.setUomName(_tmpUomName);
        final float _tmpDeviationsDeduction;
        _tmpDeviationsDeduction = _cursor.getFloat(_cursorIndexOfDeviationsDeduction);
        _item.setDeviationsDeduction(_tmpDeviationsDeduction);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
