package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MainCategoryDAO_Impl implements MainCategoryDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMainCategoryEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfMainCategoryEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public MainCategoryDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMainCategoryEntity = new EntityInsertionAdapter<MainCategoryEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `MainCategoryEntity`(`id`,`name`) VALUES (nullif(?, 0),?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MainCategoryEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
      }
    };
    this.__updateAdapterOfMainCategoryEntity = new EntityDeletionOrUpdateAdapter<MainCategoryEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ROLLBACK `MainCategoryEntity` SET `id` = ?,`name` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MainCategoryEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        stmt.bindLong(3, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from maincategoryentity";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<MainCategoryEntity> mainCategoryEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMainCategoryEntity.insert(mainCategoryEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(MainCategoryEntity mainCategoryEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMainCategoryEntity.insert(mainCategoryEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(MainCategoryEntity mainCategoryEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfMainCategoryEntity.handle(mainCategoryEntity);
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
  public List<MainCategoryEntity> getAll() {
    final String _sql = "select * from maincategoryentity";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final List<MainCategoryEntity> _result = new ArrayList<MainCategoryEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MainCategoryEntity _item;
        _item = new MainCategoryEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
