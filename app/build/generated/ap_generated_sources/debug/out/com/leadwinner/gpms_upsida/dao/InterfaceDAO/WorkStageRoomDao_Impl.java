package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.WorkStageEntity;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class WorkStageRoomDao_Impl implements WorkStageRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfWorkStageEntity;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfWorkStageEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfWorkStageEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public WorkStageRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorkStageEntity = new EntityInsertionAdapter<WorkStageEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `workStage`(`_id`,`id`,`mainCategory`,`stageorder`,`stageName`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkStageEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getId());
        if (value.getMainCategory() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMainCategory());
        }
        stmt.bindLong(4, value.getStageorder());
        if (value.getStageName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getStageName());
        }
      }
    };
    this.__deletionAdapterOfWorkStageEntity = new EntityDeletionOrUpdateAdapter<WorkStageEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `workStage` WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkStageEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfWorkStageEntity = new EntityDeletionOrUpdateAdapter<WorkStageEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `workStage` SET `_id` = ?,`id` = ?,`mainCategory` = ?,`stageorder` = ?,`stageName` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkStageEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getId());
        if (value.getMainCategory() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMainCategory());
        }
        stmt.bindLong(4, value.getStageorder());
        if (value.getStageName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getStageName());
        }
        stmt.bindLong(6, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM workStage";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<WorkStageEntity> workStages) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkStageEntity.insert(workStages);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(WorkStageEntity workStage) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkStageEntity.insert(workStage);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(WorkStageEntity workStage) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfWorkStageEntity.handle(workStage);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(WorkStageEntity workStage) {
    __db.beginTransaction();
    try {
      __updateAdapterOfWorkStageEntity.handle(workStage);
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
  public WorkStageEntity getWorkStageById(int id) {
    final String _sql = "SELECT * FROM workStage WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfId_1 = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfStageorder = _cursor.getColumnIndexOrThrow("stageorder");
      final int _cursorIndexOfStageName = _cursor.getColumnIndexOrThrow("stageName");
      final WorkStageEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new WorkStageEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmp_id);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId_1);
        _result.setId(_tmpId);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _result.setMainCategory(_tmpMainCategory);
        final int _tmpStageorder;
        _tmpStageorder = _cursor.getInt(_cursorIndexOfStageorder);
        _result.setStageorder(_tmpStageorder);
        final String _tmpStageName;
        _tmpStageName = _cursor.getString(_cursorIndexOfStageName);
        _result.setStageName(_tmpStageName);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<WorkStageEntity> getAllWorkStages(List<Integer> stageIds) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM workStage WHERE id IN (");
    final int _inputSize = stageIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (Integer _item : stageIds) {
      if (_item == null) {
        _statement.bindNull(_argIndex);
      } else {
        _statement.bindLong(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfId_1 = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfStageorder = _cursor.getColumnIndexOrThrow("stageorder");
      final int _cursorIndexOfStageName = _cursor.getColumnIndexOrThrow("stageName");
      final List<WorkStageEntity> _result = new ArrayList<WorkStageEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkStageEntity _item_1;
        _item_1 = new WorkStageEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item_1.setId(_tmp_id);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId_1);
        _item_1.setId(_tmpId);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item_1.setMainCategory(_tmpMainCategory);
        final int _tmpStageorder;
        _tmpStageorder = _cursor.getInt(_cursorIndexOfStageorder);
        _item_1.setStageorder(_tmpStageorder);
        final String _tmpStageName;
        _tmpStageName = _cursor.getString(_cursorIndexOfStageName);
        _item_1.setStageName(_tmpStageName);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getStageName(int stageId) {
    final String _sql = "SELECT stageName FROM workStage WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, stageId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final String _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getString(0);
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
