package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class QCChecklistDAORoom_Impl implements QCChecklistDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfQCChecklistRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfQCChecklistRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public QCChecklistDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQCChecklistRoomEntity = new EntityInsertionAdapter<QCChecklistRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `qcChecklist`(`_id`,`checkListId`,`name`,`typeOfWorkId`,`typeOfWorks`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, QCChecklistRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getCheckListId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getCheckListId());
        }
        if (value.getName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getName());
        }
        if (value.getTypeOfWorkId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getTypeOfWorkId());
        }
        if (value.getTypeOfWorks() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getTypeOfWorks());
        }
      }
    };
    this.__updateAdapterOfQCChecklistRoomEntity = new EntityDeletionOrUpdateAdapter<QCChecklistRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `qcChecklist` SET `_id` = ?,`checkListId` = ?,`name` = ?,`typeOfWorkId` = ?,`typeOfWorks` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, QCChecklistRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getCheckListId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getCheckListId());
        }
        if (value.getName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getName());
        }
        if (value.getTypeOfWorkId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getTypeOfWorkId());
        }
        if (value.getTypeOfWorks() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getTypeOfWorks());
        }
        stmt.bindLong(6, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM qcChecklist";
        return _query;
      }
    };
  }

  @Override
  public void insert(QCChecklistRoomEntity checkList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfQCChecklistRoomEntity.insert(checkList);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertBulk(List<QCChecklistRoomEntity> checkList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfQCChecklistRoomEntity.insert(checkList);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(QCChecklistRoomEntity checkListEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfQCChecklistRoomEntity.handle(checkListEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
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
  public List<QCChecklistRoomEntity> loadAllChecklistByTypeOfWorks(List<String> typeOfWorks) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM qcChecklist WHERE typeOfWorks IN (");
    final int _inputSize = typeOfWorks.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : typeOfWorks) {
      if (_item == null) {
        _statement.bindNull(_argIndex);
      } else {
        _statement.bindString(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfCheckListId = _cursor.getColumnIndexOrThrow("checkListId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfTypeOfWorkId = _cursor.getColumnIndexOrThrow("typeOfWorkId");
      final int _cursorIndexOfTypeOfWorks = _cursor.getColumnIndexOrThrow("typeOfWorks");
      final List<QCChecklistRoomEntity> _result = new ArrayList<QCChecklistRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCChecklistRoomEntity _item_1;
        _item_1 = new QCChecklistRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item_1.setId(_tmp_id);
        final String _tmpCheckListId;
        _tmpCheckListId = _cursor.getString(_cursorIndexOfCheckListId);
        _item_1.setCheckListId(_tmpCheckListId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item_1.setName(_tmpName);
        final String _tmpTypeOfWorkId;
        _tmpTypeOfWorkId = _cursor.getString(_cursorIndexOfTypeOfWorkId);
        _item_1.setTypeOfWorkId(_tmpTypeOfWorkId);
        final String _tmpTypeOfWorks;
        _tmpTypeOfWorks = _cursor.getString(_cursorIndexOfTypeOfWorks);
        _item_1.setTypeOfWorks(_tmpTypeOfWorks);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<QCChecklistRoomEntity> loadChecklistByWorkTypeId(String workTypeId) {
    final String _sql = "SELECT * FROM qcChecklist WHERE typeOfWorkId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workTypeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workTypeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfCheckListId = _cursor.getColumnIndexOrThrow("checkListId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfTypeOfWorkId = _cursor.getColumnIndexOrThrow("typeOfWorkId");
      final int _cursorIndexOfTypeOfWorks = _cursor.getColumnIndexOrThrow("typeOfWorks");
      final List<QCChecklistRoomEntity> _result = new ArrayList<QCChecklistRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final QCChecklistRoomEntity _item;
        _item = new QCChecklistRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmp_id);
        final String _tmpCheckListId;
        _tmpCheckListId = _cursor.getString(_cursorIndexOfCheckListId);
        _item.setCheckListId(_tmpCheckListId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final String _tmpTypeOfWorkId;
        _tmpTypeOfWorkId = _cursor.getString(_cursorIndexOfTypeOfWorkId);
        _item.setTypeOfWorkId(_tmpTypeOfWorkId);
        final String _tmpTypeOfWorks;
        _tmpTypeOfWorks = _cursor.getString(_cursorIndexOfTypeOfWorks);
        _item.setTypeOfWorks(_tmpTypeOfWorks);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public boolean isChecklistAvailable(List<String> typeOfWorks) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT EXISTS (SELECT 1 FROM qcChecklist WHERE typeOfWorks IN (");
    final int _inputSize = typeOfWorks.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append("))");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : typeOfWorks) {
      if (_item == null) {
        _statement.bindNull(_argIndex);
      } else {
        _statement.bindString(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final boolean _result;
      if(_cursor.moveToFirst()) {
        final int _tmp;
        _tmp = _cursor.getInt(0);
        _result = _tmp != 0;
      } else {
        _result = false;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public boolean isChecklistAvailableByWorkTypeId(String workTypeId) {
    final String _sql = "SELECT EXISTS (SELECT 1 FROM qcChecklist WHERE typeOfWorkId = ?)";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workTypeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workTypeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final boolean _result;
      if(_cursor.moveToFirst()) {
        final int _tmp;
        _tmp = _cursor.getInt(0);
        _result = _tmp != 0;
      } else {
        _result = false;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public QCChecklistRoomEntity findByName(String name) {
    final String _sql = "SELECT * FROM qcChecklist WHERE name = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfCheckListId = _cursor.getColumnIndexOrThrow("checkListId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfTypeOfWorkId = _cursor.getColumnIndexOrThrow("typeOfWorkId");
      final int _cursorIndexOfTypeOfWorks = _cursor.getColumnIndexOrThrow("typeOfWorks");
      final QCChecklistRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new QCChecklistRoomEntity();
        final long _tmp_id;
        _tmp_id = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmp_id);
        final String _tmpCheckListId;
        _tmpCheckListId = _cursor.getString(_cursorIndexOfCheckListId);
        _result.setCheckListId(_tmpCheckListId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _result.setName(_tmpName);
        final String _tmpTypeOfWorkId;
        _tmpTypeOfWorkId = _cursor.getString(_cursorIndexOfTypeOfWorkId);
        _result.setTypeOfWorkId(_tmpTypeOfWorkId);
        final String _tmpTypeOfWorks;
        _tmpTypeOfWorks = _cursor.getString(_cursorIndexOfTypeOfWorks);
        _result.setTypeOfWorks(_tmpTypeOfWorks);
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
