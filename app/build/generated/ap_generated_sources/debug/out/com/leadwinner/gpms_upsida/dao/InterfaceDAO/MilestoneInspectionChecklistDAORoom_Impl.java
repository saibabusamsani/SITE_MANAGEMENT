package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionChecklistEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MilestoneInspectionChecklistDAORoom_Impl implements MilestoneInspectionChecklistDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMilestoneInspectionChecklistEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMilestoneInspectionChecklists;

  public MilestoneInspectionChecklistDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilestoneInspectionChecklistEntity = new EntityInsertionAdapter<MilestoneInspectionChecklistEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `milestoneInspectionChecklist`(`id`,`milestoneId`,`checkListId`,`checkListName`,`checkListStatus`) VALUES (?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneInspectionChecklistEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMilestoneId());
        }
        if (value.getCheckListId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getCheckListId());
        }
        if (value.getCheckListName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getCheckListName());
        }
        stmt.bindLong(5, value.getCheckListStatus());
      }
    };
    this.__preparedStmtOfDeleteAllMilestoneInspectionChecklists = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneInspectionChecklist";
        return _query;
      }
    };
  }

  @Override
  public void saveMilestoneInspectionChecklist(
      MilestoneInspectionChecklistEntity milestoneInspectionChecklistEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneInspectionChecklistEntity.insert(milestoneInspectionChecklistEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllMilestoneInspectionChecklists() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMilestoneInspectionChecklists.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMilestoneInspectionChecklists.release(_stmt);
    }
  }

  @Override
  public List<MilestoneInspectionChecklistEntity> loadMilestoneInspectionChecklist(
      String milestoneId) {
    final String _sql = "SELECT * FROM milestoneInspectionChecklist WHERE milestoneId = ?";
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
      final int _cursorIndexOfCheckListName = _cursor.getColumnIndexOrThrow("checkListName");
      final int _cursorIndexOfCheckListStatus = _cursor.getColumnIndexOrThrow("checkListStatus");
      final List<MilestoneInspectionChecklistEntity> _result = new ArrayList<MilestoneInspectionChecklistEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneInspectionChecklistEntity _item;
        _item = new MilestoneInspectionChecklistEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpCheckListId;
        _tmpCheckListId = _cursor.getString(_cursorIndexOfCheckListId);
        _item.setCheckListId(_tmpCheckListId);
        final String _tmpCheckListName;
        _tmpCheckListName = _cursor.getString(_cursorIndexOfCheckListName);
        _item.setCheckListName(_tmpCheckListName);
        final int _tmpCheckListStatus;
        _tmpCheckListStatus = _cursor.getInt(_cursorIndexOfCheckListStatus);
        _item.setCheckListStatus(_tmpCheckListStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
