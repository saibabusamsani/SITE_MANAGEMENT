package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneChecklistEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MilestoneChecklistDaoRoom_Impl implements MilestoneChecklistDaoRoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMilestoneChecklistEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfMilestoneChecklistEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMilestoneChecklistByMilestoneId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMilestoneChecklists;

  public MilestoneChecklistDaoRoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilestoneChecklistEntity = new EntityInsertionAdapter<MilestoneChecklistEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `milestoneChecklist`(`id`,`milestoneId`,`checkListId`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneChecklistEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getMilestoneId());
        stmt.bindLong(3, value.getCheckListId());
      }
    };
    this.__updateAdapterOfMilestoneChecklistEntity = new EntityDeletionOrUpdateAdapter<MilestoneChecklistEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `milestoneChecklist` SET `id` = ?,`milestoneId` = ?,`checkListId` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneChecklistEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getMilestoneId());
        stmt.bindLong(3, value.getCheckListId());
        stmt.bindLong(4, value.getId());
      }
    };
    this.__preparedStmtOfDeleteMilestoneChecklistByMilestoneId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneChecklist WHERE milestoneId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllMilestoneChecklists = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneChecklist";
        return _query;
      }
    };
  }

  @Override
  public void insertMilestoneChecklist(MilestoneChecklistEntity milestoneChecklist) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneChecklistEntity.insert(milestoneChecklist);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertMilestoneChecklists(List<MilestoneChecklistEntity> milestoneChecklists) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneChecklistEntity.insert(milestoneChecklists);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMilestoneChecklist(MilestoneChecklistEntity milestoneChecklist) {
    __db.beginTransaction();
    try {
      __updateAdapterOfMilestoneChecklistEntity.handle(milestoneChecklist);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteMilestoneChecklistByMilestoneId(String milestoneId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMilestoneChecklistByMilestoneId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (milestoneId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, milestoneId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteMilestoneChecklistByMilestoneId.release(_stmt);
    }
  }

  @Override
  public void deleteAllMilestoneChecklists() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMilestoneChecklists.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMilestoneChecklists.release(_stmt);
    }
  }

  @Override
  public List<MilestoneChecklistEntity> getAllMilestoneChecklists() {
    final String _sql = "SELECT * FROM milestoneChecklist";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfCheckListId = _cursor.getColumnIndexOrThrow("checkListId");
      final List<MilestoneChecklistEntity> _result = new ArrayList<MilestoneChecklistEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneChecklistEntity _item;
        _item = new MilestoneChecklistEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getInt(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final int _tmpCheckListId;
        _tmpCheckListId = _cursor.getInt(_cursorIndexOfCheckListId);
        _item.setCheckListId(_tmpCheckListId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MilestoneChecklistEntity> getChecklistsByMilestoneId(String milestoneId) {
    final String _sql = "SELECT * FROM milestoneChecklist WHERE milestoneId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfCheckListId = _cursor.getColumnIndexOrThrow("checkListId");
      final List<MilestoneChecklistEntity> _result = new ArrayList<MilestoneChecklistEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneChecklistEntity _item;
        _item = new MilestoneChecklistEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getInt(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final int _tmpCheckListId;
        _tmpCheckListId = _cursor.getInt(_cursorIndexOfCheckListId);
        _item.setCheckListId(_tmpCheckListId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
