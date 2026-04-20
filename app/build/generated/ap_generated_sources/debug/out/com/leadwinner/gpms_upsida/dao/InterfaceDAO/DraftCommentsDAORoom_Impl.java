package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class DraftCommentsDAORoom_Impl implements DraftCommentsDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfDraftCommentsEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteComments;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public DraftCommentsDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDraftCommentsEntity = new EntityInsertionAdapter<DraftCommentsEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `draftComments`(`id`,`comment`,`mbReferenceNumber`,`measurementId`,`createdBy`,`employeeName`,`designationName`,`createdAt`,`mbRecordBOQMeasurementId`,`replay`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, DraftCommentsEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getComment() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getComment());
        }
        if (value.getMbReferenceNumber() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMbReferenceNumber());
        }
        if (value.getMeasurementId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getMeasurementId());
        }
        if (value.getCreatedBy() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCreatedBy());
        }
        if (value.getEmployeeName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeName());
        }
        if (value.getDesignationName() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getDesignationName());
        }
        stmt.bindLong(8, value.getCreatedAt());
        if (value.getMbRecordBOQMeasurementId() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getMbRecordBOQMeasurementId());
        }
        if (value.getReplay() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getReplay());
        }
      }
    };
    this.__preparedStmtOfDeleteComments = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM draftComments WHERE measurementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM draftComments";
        return _query;
      }
    };
  }

  @Override
  public void insert(DraftCommentsEntity draftComment) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfDraftCommentsEntity.insert(draftComment);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteComments(String measurementId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteComments.acquire();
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
      __preparedStmtOfDeleteComments.release(_stmt);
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
  public List<DraftCommentsEntity> loadComments(String measurementId) {
    final String _sql = "SELECT * FROM draftComments WHERE measurementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (measurementId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, measurementId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfComment = _cursor.getColumnIndexOrThrow("comment");
      final int _cursorIndexOfMbReferenceNumber = _cursor.getColumnIndexOrThrow("mbReferenceNumber");
      final int _cursorIndexOfMeasurementId = _cursor.getColumnIndexOrThrow("measurementId");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
      final int _cursorIndexOfDesignationName = _cursor.getColumnIndexOrThrow("designationName");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfMbRecordBOQMeasurementId = _cursor.getColumnIndexOrThrow("mbRecordBOQMeasurementId");
      final int _cursorIndexOfReplay = _cursor.getColumnIndexOrThrow("replay");
      final List<DraftCommentsEntity> _result = new ArrayList<DraftCommentsEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final DraftCommentsEntity _item;
        _item = new DraftCommentsEntity();
        final Integer _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpComment;
        _tmpComment = _cursor.getString(_cursorIndexOfComment);
        _item.setComment(_tmpComment);
        final String _tmpMbReferenceNumber;
        _tmpMbReferenceNumber = _cursor.getString(_cursorIndexOfMbReferenceNumber);
        _item.setMbReferenceNumber(_tmpMbReferenceNumber);
        final String _tmpMeasurementId;
        _tmpMeasurementId = _cursor.getString(_cursorIndexOfMeasurementId);
        _item.setMeasurementId(_tmpMeasurementId);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpEmployeeName;
        _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
        _item.setEmployeeName(_tmpEmployeeName);
        final String _tmpDesignationName;
        _tmpDesignationName = _cursor.getString(_cursorIndexOfDesignationName);
        _item.setDesignationName(_tmpDesignationName);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpMbRecordBOQMeasurementId;
        _tmpMbRecordBOQMeasurementId = _cursor.getString(_cursorIndexOfMbRecordBOQMeasurementId);
        _item.setMbRecordBOQMeasurementId(_tmpMbRecordBOQMeasurementId);
        final String _tmpReplay;
        _tmpReplay = _cursor.getString(_cursorIndexOfReplay);
        _item.setReplay(_tmpReplay);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
