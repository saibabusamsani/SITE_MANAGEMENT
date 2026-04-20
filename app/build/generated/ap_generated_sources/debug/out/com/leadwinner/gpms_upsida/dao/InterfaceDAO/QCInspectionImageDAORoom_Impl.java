package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionImageEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class QCInspectionImageDAORoom_Impl implements QCInspectionImageDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfQCInspectionImageEntity;

  public QCInspectionImageDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQCInspectionImageEntity = new EntityInsertionAdapter<QCInspectionImageEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `qcInspectionImage`(`_id`,`inspectionId`,`createdAt`,`gpsLocation`,`image`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, QCInspectionImageEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getInspectionId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getInspectionId());
        }
        stmt.bindLong(3, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsLocation());
        }
        if (value.getImage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImage());
        }
      }
    };
  }

  @Override
  public void saveQCInspectionImage(QCInspectionImageEntity qcInspectionImageEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfQCInspectionImageEntity.insert(qcInspectionImageEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<QCInspectionImageEntity> loadQCInspectionImage(String referenceNumber) {
    final String _sql = "SELECT * FROM qcInspectionImage WHERE inspectionId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfInspectionId = _cursor.getColumnIndexOrThrow("inspectionId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfImage = _cursor.getColumnIndexOrThrow("image");
      final List<QCInspectionImageEntity> _result = new ArrayList<QCInspectionImageEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCInspectionImageEntity _item;
        _item = new QCInspectionImageEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpInspectionId;
        _tmpInspectionId = _cursor.getString(_cursorIndexOfInspectionId);
        _item.setInspectionId(_tmpInspectionId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpImage;
        _tmpImage = _cursor.getString(_cursorIndexOfImage);
        _item.setImage(_tmpImage);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
