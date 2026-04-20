package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionChecklistEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class QCInspectionChecklistDAORoom_Impl implements QCInspectionChecklistDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfQCInspectionChecklistEntity;

  public QCInspectionChecklistDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQCInspectionChecklistEntity = new EntityInsertionAdapter<QCInspectionChecklistEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `qcInspectionChecklist`(`_id`,`inspectionId`,`question`,`status`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, QCInspectionChecklistEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getInspectionId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getInspectionId());
        }
        if (value.getQuestion() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getQuestion());
        }
        stmt.bindLong(4, value.getStatus());
      }
    };
  }

  @Override
  public void saveInspectionChecklist(QCInspectionChecklistEntity checklists) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfQCInspectionChecklistEntity.insert(checklists);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<QCInspectionChecklistEntity> loadInspectionChecklist(String inspectionId) {
    final String _sql = "SELECT * FROM qcInspectionChecklist WHERE inspectionId = ?";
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
      final int _cursorIndexOfQuestion = _cursor.getColumnIndexOrThrow("question");
      final int _cursorIndexOfStatus = _cursor.getColumnIndexOrThrow("status");
      final List<QCInspectionChecklistEntity> _result = new ArrayList<QCInspectionChecklistEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCInspectionChecklistEntity _item;
        _item = new QCInspectionChecklistEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpInspectionId;
        _tmpInspectionId = _cursor.getString(_cursorIndexOfInspectionId);
        _item.setInspectionId(_tmpInspectionId);
        final String _tmpQuestion;
        _tmpQuestion = _cursor.getString(_cursorIndexOfQuestion);
        _item.setQuestion(_tmpQuestion);
        final int _tmpStatus;
        _tmpStatus = _cursor.getInt(_cursorIndexOfStatus);
        _item.setStatus(_tmpStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
