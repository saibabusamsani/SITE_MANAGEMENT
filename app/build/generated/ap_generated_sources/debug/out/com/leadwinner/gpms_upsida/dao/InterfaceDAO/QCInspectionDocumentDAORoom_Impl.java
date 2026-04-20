package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class QCInspectionDocumentDAORoom_Impl implements QCInspectionDocumentDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfQCInspectionDocumentEntity;

  public QCInspectionDocumentDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQCInspectionDocumentEntity = new EntityInsertionAdapter<QCInspectionDocumentEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `qcInspectionDocument`(`_id`,`inspectionId`,`name`,`fileExtension`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, QCInspectionDocumentEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getInspectionId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getInspectionId());
        }
        if (value.getName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getName());
        }
        if (value.getFileExtension() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getFileExtension());
        }
      }
    };
  }

  @Override
  public void saveInspectionDocument(QCInspectionDocumentEntity documentEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfQCInspectionDocumentEntity.insert(documentEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<QCInspectionDocumentEntity> loadInspectionDocument(String inspectionId) {
    final String _sql = "SELECT * FROM qcInspectionDocument WHERE inspectionId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (inspectionId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, inspectionId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfInspectionId = _cursor.getColumnIndexOrThrow("inspectionId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfFileExtension = _cursor.getColumnIndexOrThrow("fileExtension");
      final List<QCInspectionDocumentEntity> _result = new ArrayList<QCInspectionDocumentEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCInspectionDocumentEntity _item;
        _item = new QCInspectionDocumentEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpInspectionId;
        _tmpInspectionId = _cursor.getString(_cursorIndexOfInspectionId);
        _item.setInspectionId(_tmpInspectionId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final String _tmpFileExtension;
        _tmpFileExtension = _cursor.getString(_cursorIndexOfFileExtension);
        _item.setFileExtension(_tmpFileExtension);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
