package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocBOQMeasurementRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialAdhocBOQMeasurementRoomDAO_Impl implements PartialAdhocBOQMeasurementRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialAdhocBOQMeasurementRoomEntity;

  public PartialAdhocBOQMeasurementRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialAdhocBOQMeasurementRoomEntity = new EntityInsertionAdapter<PartialAdhocBOQMeasurementRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialAdhocBOQMeasurement`(`id`,`boqMeasurementId`,`mbookRecordingId`,`boqId`,`boqName`,`uomId`,`measuredQuantity`,`deviationsAddition`,`deviationsDeduction`,`uomName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialAdhocBOQMeasurementRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getBoqMeasurementId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqMeasurementId());
        }
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMbookRecordingId());
        }
        if (value.getBoqId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBoqId());
        }
        if (value.getBoqName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqName());
        }
        stmt.bindLong(6, value.getUomId());
        stmt.bindDouble(7, value.getMeasuredQuantity());
        stmt.bindDouble(8, value.getDeviationsAddition());
        stmt.bindDouble(9, value.getDeviationsDeduction());
        if (value.getUomName() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getUomName());
        }
      }
    };
  }

  @Override
  public void insert(PartialAdhocBOQMeasurementRoomEntity measurement) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocBOQMeasurementRoomEntity.insert(measurement);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<PartialAdhocBOQMeasurementRoomEntity> measurements) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocBOQMeasurementRoomEntity.insert(measurements);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<PartialAdhocBOQMeasurementRoomEntity> loadMeasurementsByRecordingId(
      String mbookRecordingId) {
    final String _sql = "SELECT * FROM partialAdhocBOQMeasurement WHERE mbookRecordingId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (mbookRecordingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, mbookRecordingId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfBoqMeasurementId = _cursor.getColumnIndexOrThrow("boqMeasurementId");
      final int _cursorIndexOfMbookRecordingId = _cursor.getColumnIndexOrThrow("mbookRecordingId");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfBoqName = _cursor.getColumnIndexOrThrow("boqName");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfMeasuredQuantity = _cursor.getColumnIndexOrThrow("measuredQuantity");
      final int _cursorIndexOfDeviationsAddition = _cursor.getColumnIndexOrThrow("deviationsAddition");
      final int _cursorIndexOfDeviationsDeduction = _cursor.getColumnIndexOrThrow("deviationsDeduction");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final List<PartialAdhocBOQMeasurementRoomEntity> _result = new ArrayList<PartialAdhocBOQMeasurementRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final PartialAdhocBOQMeasurementRoomEntity _item;
        _item = new PartialAdhocBOQMeasurementRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpBoqMeasurementId;
        _tmpBoqMeasurementId = _cursor.getString(_cursorIndexOfBoqMeasurementId);
        _item.setBoqMeasurementId(_tmpBoqMeasurementId);
        final String _tmpMbookRecordingId;
        _tmpMbookRecordingId = _cursor.getString(_cursorIndexOfMbookRecordingId);
        _item.setMbookRecordingId(_tmpMbookRecordingId);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final String _tmpBoqName;
        _tmpBoqName = _cursor.getString(_cursorIndexOfBoqName);
        _item.setBoqName(_tmpBoqName);
        final int _tmpUomId;
        _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        _item.setUomId(_tmpUomId);
        final double _tmpMeasuredQuantity;
        _tmpMeasuredQuantity = _cursor.getDouble(_cursorIndexOfMeasuredQuantity);
        _item.setMeasuredQuantity(_tmpMeasuredQuantity);
        final double _tmpDeviationsAddition;
        _tmpDeviationsAddition = _cursor.getDouble(_cursorIndexOfDeviationsAddition);
        _item.setDeviationsAddition(_tmpDeviationsAddition);
        final double _tmpDeviationsDeduction;
        _tmpDeviationsDeduction = _cursor.getDouble(_cursorIndexOfDeviationsDeduction);
        _item.setDeviationsDeduction(_tmpDeviationsDeduction);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item.setUomName(_tmpUomName);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
