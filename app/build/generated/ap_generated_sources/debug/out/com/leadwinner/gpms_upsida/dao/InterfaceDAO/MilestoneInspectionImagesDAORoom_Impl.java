package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionImagesEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MilestoneInspectionImagesDAORoom_Impl implements MilestoneInspectionImagesDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMilestoneInspectionImagesEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMilestoneInspectionImages;

  public MilestoneInspectionImagesDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilestoneInspectionImagesEntity = new EntityInsertionAdapter<MilestoneInspectionImagesEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `milestoneInspectionImages`(`_id`,`milestoneId`,`imageFileName`,`imageType`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneInspectionImagesEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMilestoneId());
        }
        if (value.getImageFileName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getImageFileName());
        }
        stmt.bindLong(4, value.getImageType());
      }
    };
    this.__preparedStmtOfDeleteAllMilestoneInspectionImages = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneInspectionImages";
        return _query;
      }
    };
  }

  @Override
  public void saveMilestoneInspectionImages(MilestoneInspectionImagesEntity imageEntities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneInspectionImagesEntity.insert(imageEntities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllMilestoneInspectionImages() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMilestoneInspectionImages.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMilestoneInspectionImages.release(_stmt);
    }
  }

  @Override
  public List<String> getMilestoneInspectionImagesByType(String milestoneId, int type) {
    final String _sql = "SELECT imageFileName FROM milestoneInspectionImages WHERE milestoneId = ? AND imageType = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (milestoneId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneId);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, type);
    final Cursor _cursor = __db.query(_statement);
    try {
      final List<String> _result = new ArrayList<String>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final String _item;
        _item = _cursor.getString(0);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getImageFileName(String milestoneId) {
    final String _sql = "SELECT imageFileName FROM milestoneInspectionImages WHERE milestoneId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final List<String> _result = new ArrayList<String>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final String _item;
        _item = _cursor.getString(0);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
