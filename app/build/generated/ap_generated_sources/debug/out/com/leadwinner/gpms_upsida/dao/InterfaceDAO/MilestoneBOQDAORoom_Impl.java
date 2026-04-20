package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneBoqQuantityEntity;
import java.lang.Float;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MilestoneBOQDAORoom_Impl implements MilestoneBOQDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMilestoneBoqQuantityEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public MilestoneBOQDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilestoneBoqQuantityEntity = new EntityInsertionAdapter<MilestoneBoqQuantityEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `milestoneBOQs`(`id`,`milestoneNumber`,`milestoneName`,`winCode`,`boqItemNumber`,`milestoneBOQApprovedQuantity`,`etlExecutedQty`,`executedQuantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneBoqQuantityEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMilestoneNumber());
        }
        if (value.getMilestoneName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMilestoneName());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWinCode());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqItemNumber());
        }
        stmt.bindDouble(6, value.getApprovedQuantity());
        stmt.bindDouble(7, value.getEtlExecutedQty());
        stmt.bindDouble(8, value.getExecutedQuantity());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneBOQs";
        return _query;
      }
    };
  }

  @Override
  public void insertMilestoneBOQ(MilestoneBoqQuantityEntity milestoneBoqQuantityEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneBoqQuantityEntity.insert(milestoneBoqQuantityEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertMilestoneBOQList(
      List<MilestoneBoqQuantityEntity> milestoneBoqQuantityEntityList) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneBoqQuantityEntity.insert(milestoneBoqQuantityEntityList);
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
  public List<String> loadMilestoneBoqs(String milestoneNumber) {
    final String _sql = "SELECT boqItemNumber FROM milestoneBOQs WHERE milestoneNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneNumber);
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

  @Override
  public List<MilestoneBoqQuantityEntity> loadMilestoneListUsingBoqID(String boqItemNumber) {
    final String _sql = "SELECT * FROM milestoneBOQs WHERE boqItemNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("milestoneBOQApprovedQuantity");
      final int _cursorIndexOfEtlExecutedQty = _cursor.getColumnIndexOrThrow("etlExecutedQty");
      final int _cursorIndexOfExecutedQuantity = _cursor.getColumnIndexOrThrow("executedQuantity");
      final List<MilestoneBoqQuantityEntity> _result = new ArrayList<MilestoneBoqQuantityEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneBoqQuantityEntity _item;
        _item = new MilestoneBoqQuantityEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _item.setMilestoneName(_tmpMilestoneName);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _item.setBoqItemNumber(_tmpBoqItemNumber);
        final float _tmpApprovedQuantity;
        _tmpApprovedQuantity = _cursor.getFloat(_cursorIndexOfApprovedQuantity);
        _item.setApprovedQuantity(_tmpApprovedQuantity);
        final float _tmpEtlExecutedQty;
        _tmpEtlExecutedQty = _cursor.getFloat(_cursorIndexOfEtlExecutedQty);
        _item.setEtlExecutedQty(_tmpEtlExecutedQty);
        final float _tmpExecutedQuantity;
        _tmpExecutedQuantity = _cursor.getFloat(_cursorIndexOfExecutedQuantity);
        _item.setExecutedQuantity(_tmpExecutedQuantity);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Float loadBOQQuantity(String boqItemNumber) {
    final String _sql = "SELECT milestoneBoqApprovedQuantity FROM milestoneBOQs WHERE boqItemNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final Float _result;
      if(_cursor.moveToFirst()) {
        if (_cursor.isNull(0)) {
          _result = null;
        } else {
          _result = _cursor.getFloat(0);
        }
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
  public Float getEtlExecutedQuantity(String boqItemNumber) {
    final String _sql = "SELECT etlExecutedQty FROM milestoneBOQs WHERE boqItemNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final Float _result;
      if(_cursor.moveToFirst()) {
        if (_cursor.isNull(0)) {
          _result = null;
        } else {
          _result = _cursor.getFloat(0);
        }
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
  public Float getExecutedQuantity(String boqItemNumber) {
    final String _sql = "SELECT executedQuantity FROM milestoneBOQs WHERE boqItemNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final Float _result;
      if(_cursor.moveToFirst()) {
        if (_cursor.isNull(0)) {
          _result = null;
        } else {
          _result = _cursor.getFloat(0);
        }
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
  public String loadMilestoneName(String milestoneNumber) {
    final String _sql = "SELECT milestoneName FROM milestoneBOQs WHERE milestoneNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneNumber);
    }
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
