package com.leadwinner.gpms_upsida.dao.entity;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class WardDAO_Impl implements WardDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfWardEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfWardEntity;

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  public WardDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWardEntity = new EntityInsertionAdapter<WardEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `wardroomdata`(`WardId`,`Name`,`UlbId`,`totalWorks`,`localitiesCount`,`notStarted`,`inprogress`,`intialized`,`onhold`,`executedAmount`,`remainingAmount`,`approvedAmount`,`percentage`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WardEntity value) {
        if (value.getWardCode() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getWardCode());
        }
        if (value.getWardName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWardName());
        }
        if (value.getUlbCode() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getUlbCode());
        }
        stmt.bindLong(4, value.getTotalWorks());
        stmt.bindLong(5, value.getLocalitiesCount());
        stmt.bindLong(6, value.getNotStarted());
        stmt.bindLong(7, value.getInprogress());
        stmt.bindLong(8, value.getIntialized());
        stmt.bindLong(9, value.getOnhold());
        stmt.bindDouble(10, value.getExecutedAmount());
        stmt.bindDouble(11, value.getRemainingAmount());
        stmt.bindDouble(12, value.getApprovedAmount());
        stmt.bindDouble(13, value.getPercentage());
      }
    };
    this.__updateAdapterOfWardEntity = new EntityDeletionOrUpdateAdapter<WardEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `wardroomdata` SET `WardId` = ?,`Name` = ?,`UlbId` = ?,`totalWorks` = ?,`localitiesCount` = ?,`notStarted` = ?,`inprogress` = ?,`intialized` = ?,`onhold` = ?,`executedAmount` = ?,`remainingAmount` = ?,`approvedAmount` = ?,`percentage` = ? WHERE `WardId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WardEntity value) {
        if (value.getWardCode() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getWardCode());
        }
        if (value.getWardName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWardName());
        }
        if (value.getUlbCode() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getUlbCode());
        }
        stmt.bindLong(4, value.getTotalWorks());
        stmt.bindLong(5, value.getLocalitiesCount());
        stmt.bindLong(6, value.getNotStarted());
        stmt.bindLong(7, value.getInprogress());
        stmt.bindLong(8, value.getIntialized());
        stmt.bindLong(9, value.getOnhold());
        stmt.bindDouble(10, value.getExecutedAmount());
        stmt.bindDouble(11, value.getRemainingAmount());
        stmt.bindDouble(12, value.getApprovedAmount());
        stmt.bindDouble(13, value.getPercentage());
        if (value.getWardCode() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getWardCode());
        }
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from wardroomdata";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<WardEntity> wardRoomDataList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWardEntity.insert(wardRoomDataList);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(WardEntity wardRoomData) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWardEntity.insert(wardRoomData);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(WardEntity name) {
    __db.beginTransaction();
    try {
      __updateAdapterOfWardEntity.handle(name);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDelete.release(_stmt);
    }
  }

  @Override
  public List<WardEntity> getAll() {
    final String _sql = "select * from wardroomdata";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfWardCode = _cursor.getColumnIndexOrThrow("WardId");
      final int _cursorIndexOfWardName = _cursor.getColumnIndexOrThrow("Name");
      final int _cursorIndexOfUlbCode = _cursor.getColumnIndexOrThrow("UlbId");
      final int _cursorIndexOfTotalWorks = _cursor.getColumnIndexOrThrow("totalWorks");
      final int _cursorIndexOfLocalitiesCount = _cursor.getColumnIndexOrThrow("localitiesCount");
      final int _cursorIndexOfNotStarted = _cursor.getColumnIndexOrThrow("notStarted");
      final int _cursorIndexOfInprogress = _cursor.getColumnIndexOrThrow("inprogress");
      final int _cursorIndexOfIntialized = _cursor.getColumnIndexOrThrow("intialized");
      final int _cursorIndexOfOnhold = _cursor.getColumnIndexOrThrow("onhold");
      final int _cursorIndexOfExecutedAmount = _cursor.getColumnIndexOrThrow("executedAmount");
      final int _cursorIndexOfRemainingAmount = _cursor.getColumnIndexOrThrow("remainingAmount");
      final int _cursorIndexOfApprovedAmount = _cursor.getColumnIndexOrThrow("approvedAmount");
      final int _cursorIndexOfPercentage = _cursor.getColumnIndexOrThrow("percentage");
      final List<WardEntity> _result = new ArrayList<WardEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WardEntity _item;
        _item = new WardEntity();
        final String _tmpWardCode;
        _tmpWardCode = _cursor.getString(_cursorIndexOfWardCode);
        _item.setWardCode(_tmpWardCode);
        final String _tmpWardName;
        _tmpWardName = _cursor.getString(_cursorIndexOfWardName);
        _item.setWardName(_tmpWardName);
        final String _tmpUlbCode;
        _tmpUlbCode = _cursor.getString(_cursorIndexOfUlbCode);
        _item.setUlbCode(_tmpUlbCode);
        final int _tmpTotalWorks;
        _tmpTotalWorks = _cursor.getInt(_cursorIndexOfTotalWorks);
        _item.setTotalWorks(_tmpTotalWorks);
        final int _tmpLocalitiesCount;
        _tmpLocalitiesCount = _cursor.getInt(_cursorIndexOfLocalitiesCount);
        _item.setLocalitiesCount(_tmpLocalitiesCount);
        final int _tmpNotStarted;
        _tmpNotStarted = _cursor.getInt(_cursorIndexOfNotStarted);
        _item.setNotStarted(_tmpNotStarted);
        final int _tmpInprogress;
        _tmpInprogress = _cursor.getInt(_cursorIndexOfInprogress);
        _item.setInprogress(_tmpInprogress);
        final int _tmpIntialized;
        _tmpIntialized = _cursor.getInt(_cursorIndexOfIntialized);
        _item.setIntialized(_tmpIntialized);
        final int _tmpOnhold;
        _tmpOnhold = _cursor.getInt(_cursorIndexOfOnhold);
        _item.setOnhold(_tmpOnhold);
        final double _tmpExecutedAmount;
        _tmpExecutedAmount = _cursor.getDouble(_cursorIndexOfExecutedAmount);
        _item.setExecutedAmount(_tmpExecutedAmount);
        final double _tmpRemainingAmount;
        _tmpRemainingAmount = _cursor.getDouble(_cursorIndexOfRemainingAmount);
        _item.setRemainingAmount(_tmpRemainingAmount);
        final double _tmpApprovedAmount;
        _tmpApprovedAmount = _cursor.getDouble(_cursorIndexOfApprovedAmount);
        _item.setApprovedAmount(_tmpApprovedAmount);
        final float _tmpPercentage;
        _tmpPercentage = _cursor.getFloat(_cursorIndexOfPercentage);
        _item.setPercentage(_tmpPercentage);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
