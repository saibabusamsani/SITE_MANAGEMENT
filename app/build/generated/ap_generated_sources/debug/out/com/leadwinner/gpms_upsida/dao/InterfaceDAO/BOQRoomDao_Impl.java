package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.BOQRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class BOQRoomDao_Impl implements BOQRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfBOQRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfBOQRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWorkOrderId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByBoqItemNumber;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public BOQRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBOQRoomEntity = new EntityInsertionAdapter<BOQRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `boq`(`_id`,`boqId`,`serialNo`,`workOrderId`,`boqItemNumber`,`aliasName`,`itemDescription`,`isSOR`,`uomId`,`uomName`,`approvedQuantity`,`approvedRate`,`units`,`isNewBOQ`,`milestoneId`,`milestoneNumber`,`executedAmount`,`executedQuantity`,`tempExecutedQuantity`,`employeeId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, BOQRoomEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getBoqId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqId());
        }
        stmt.bindLong(3, value.getSerialNo());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkOrderId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getAliasName());
        }
        if (value.getItemDescription() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getItemDescription());
        }
        final int _tmp;
        _tmp = value.isSOR() ? 1 : 0;
        stmt.bindLong(8, _tmp);
        stmt.bindLong(9, value.getUomId());
        if (value.getUomName() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getUomName());
        }
        stmt.bindDouble(11, value.getApprovedQuantity());
        stmt.bindDouble(12, value.getApprovedRate());
        stmt.bindLong(13, value.getUnits());
        final int _tmp_1;
        _tmp_1 = value.isNewBOQ() ? 1 : 0;
        stmt.bindLong(14, _tmp_1);
        if (value.getMilestoneId() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getMilestoneId());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getMilestoneNumber());
        }
        stmt.bindDouble(17, value.getExecutedAmount());
        stmt.bindDouble(18, value.getExecutedQuantity());
        stmt.bindDouble(19, value.getTempExecutedQuantity());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getEmployeeId());
        }
      }
    };
    this.__updateAdapterOfBOQRoomEntity = new EntityDeletionOrUpdateAdapter<BOQRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `boq` SET `_id` = ?,`boqId` = ?,`serialNo` = ?,`workOrderId` = ?,`boqItemNumber` = ?,`aliasName` = ?,`itemDescription` = ?,`isSOR` = ?,`uomId` = ?,`uomName` = ?,`approvedQuantity` = ?,`approvedRate` = ?,`units` = ?,`isNewBOQ` = ?,`milestoneId` = ?,`milestoneNumber` = ?,`executedAmount` = ?,`executedQuantity` = ?,`tempExecutedQuantity` = ?,`employeeId` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, BOQRoomEntity value) {
        stmt.bindLong(1, value.get_id());
        if (value.getBoqId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqId());
        }
        stmt.bindLong(3, value.getSerialNo());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkOrderId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getAliasName());
        }
        if (value.getItemDescription() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getItemDescription());
        }
        final int _tmp;
        _tmp = value.isSOR() ? 1 : 0;
        stmt.bindLong(8, _tmp);
        stmt.bindLong(9, value.getUomId());
        if (value.getUomName() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getUomName());
        }
        stmt.bindDouble(11, value.getApprovedQuantity());
        stmt.bindDouble(12, value.getApprovedRate());
        stmt.bindLong(13, value.getUnits());
        final int _tmp_1;
        _tmp_1 = value.isNewBOQ() ? 1 : 0;
        stmt.bindLong(14, _tmp_1);
        if (value.getMilestoneId() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getMilestoneId());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getMilestoneNumber());
        }
        stmt.bindDouble(17, value.getExecutedAmount());
        stmt.bindDouble(18, value.getExecutedQuantity());
        stmt.bindDouble(19, value.getTempExecutedQuantity());
        if (value.getEmployeeId() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getEmployeeId());
        }
        stmt.bindLong(21, value.get_id());
      }
    };
    this.__preparedStmtOfDeleteByWorkOrderId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM boq WHERE workOrderId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByBoqItemNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM boq WHERE boqItemNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM boq";
        return _query;
      }
    };
  }

  @Override
  public void insert(BOQRoomEntity boq) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfBOQRoomEntity.insert(boq);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(BOQRoomEntity boq) {
    __db.beginTransaction();
    try {
      __updateAdapterOfBOQRoomEntity.handle(boq);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteByWorkOrderId(String workOrderId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByWorkOrderId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (workOrderId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workOrderId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByWorkOrderId.release(_stmt);
    }
  }

  @Override
  public void deleteByBoqItemNumber(String boqItemNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByBoqItemNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (boqItemNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, boqItemNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByBoqItemNumber.release(_stmt);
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
  public BOQRoomEntity findByBoqItemNumber(String boqItemNumber) {
    final String _sql = "SELECT * FROM boq WHERE boqItemNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfIsSOR = _cursor.getColumnIndexOrThrow("isSOR");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfIsNewBOQ = _cursor.getColumnIndexOrThrow("isNewBOQ");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfExecutedAmount = _cursor.getColumnIndexOrThrow("executedAmount");
      final int _cursorIndexOfExecutedQuantity = _cursor.getColumnIndexOrThrow("executedQuantity");
      final int _cursorIndexOfTempExecutedQuantity = _cursor.getColumnIndexOrThrow("tempExecutedQuantity");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final BOQRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new BOQRoomEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _result.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _result.setBoqId(_tmpBoqId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _result.setSerialNo(_tmpSerialNo);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _result.setBoqItemNumber(_tmpBoqItemNumber);
        final String _tmpAliasName;
        _tmpAliasName = _cursor.getString(_cursorIndexOfAliasName);
        _result.setAliasName(_tmpAliasName);
        final String _tmpItemDescription;
        _tmpItemDescription = _cursor.getString(_cursorIndexOfItemDescription);
        _result.setItemDescription(_tmpItemDescription);
        final boolean _tmpIsSOR;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsSOR);
        _tmpIsSOR = _tmp != 0;
        _result.setIsSOR(_tmpIsSOR);
        final int _tmpUomId;
        _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        _result.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _result.setUomName(_tmpUomName);
        final float _tmpApprovedQuantity;
        _tmpApprovedQuantity = _cursor.getFloat(_cursorIndexOfApprovedQuantity);
        _result.setApprovedQuantity(_tmpApprovedQuantity);
        final double _tmpApprovedRate;
        _tmpApprovedRate = _cursor.getDouble(_cursorIndexOfApprovedRate);
        _result.setApprovedRate(_tmpApprovedRate);
        final int _tmpUnits;
        _tmpUnits = _cursor.getInt(_cursorIndexOfUnits);
        _result.setUnits(_tmpUnits);
        final boolean _tmpIsNewBOQ;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsNewBOQ);
        _tmpIsNewBOQ = _tmp_1 != 0;
        _result.setIsNewBOQ(_tmpIsNewBOQ);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _result.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _result.setMilestoneNumber(_tmpMilestoneNumber);
        final double _tmpExecutedAmount;
        _tmpExecutedAmount = _cursor.getDouble(_cursorIndexOfExecutedAmount);
        _result.setExecutedAmount(_tmpExecutedAmount);
        final float _tmpExecutedQuantity;
        _tmpExecutedQuantity = _cursor.getFloat(_cursorIndexOfExecutedQuantity);
        _result.setExecutedQuantity(_tmpExecutedQuantity);
        final float _tmpTempExecutedQuantity;
        _tmpTempExecutedQuantity = _cursor.getFloat(_cursorIndexOfTempExecutedQuantity);
        _result.setTempExecutedQuantity(_tmpTempExecutedQuantity);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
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
  public List<BOQRoomEntity> loadAllBOQs(String workOrderId) {
    final String _sql = "SELECT * FROM boq WHERE workOrderId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfIsSOR = _cursor.getColumnIndexOrThrow("isSOR");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfIsNewBOQ = _cursor.getColumnIndexOrThrow("isNewBOQ");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfExecutedAmount = _cursor.getColumnIndexOrThrow("executedAmount");
      final int _cursorIndexOfExecutedQuantity = _cursor.getColumnIndexOrThrow("executedQuantity");
      final int _cursorIndexOfTempExecutedQuantity = _cursor.getColumnIndexOrThrow("tempExecutedQuantity");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final List<BOQRoomEntity> _result = new ArrayList<BOQRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final BOQRoomEntity _item;
        _item = new BOQRoomEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _item.setSerialNo(_tmpSerialNo);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _item.setBoqItemNumber(_tmpBoqItemNumber);
        final String _tmpAliasName;
        _tmpAliasName = _cursor.getString(_cursorIndexOfAliasName);
        _item.setAliasName(_tmpAliasName);
        final String _tmpItemDescription;
        _tmpItemDescription = _cursor.getString(_cursorIndexOfItemDescription);
        _item.setItemDescription(_tmpItemDescription);
        final boolean _tmpIsSOR;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsSOR);
        _tmpIsSOR = _tmp != 0;
        _item.setIsSOR(_tmpIsSOR);
        final int _tmpUomId;
        _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        _item.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item.setUomName(_tmpUomName);
        final float _tmpApprovedQuantity;
        _tmpApprovedQuantity = _cursor.getFloat(_cursorIndexOfApprovedQuantity);
        _item.setApprovedQuantity(_tmpApprovedQuantity);
        final double _tmpApprovedRate;
        _tmpApprovedRate = _cursor.getDouble(_cursorIndexOfApprovedRate);
        _item.setApprovedRate(_tmpApprovedRate);
        final int _tmpUnits;
        _tmpUnits = _cursor.getInt(_cursorIndexOfUnits);
        _item.setUnits(_tmpUnits);
        final boolean _tmpIsNewBOQ;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsNewBOQ);
        _tmpIsNewBOQ = _tmp_1 != 0;
        _item.setIsNewBOQ(_tmpIsNewBOQ);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final double _tmpExecutedAmount;
        _tmpExecutedAmount = _cursor.getDouble(_cursorIndexOfExecutedAmount);
        _item.setExecutedAmount(_tmpExecutedAmount);
        final float _tmpExecutedQuantity;
        _tmpExecutedQuantity = _cursor.getFloat(_cursorIndexOfExecutedQuantity);
        _item.setExecutedQuantity(_tmpExecutedQuantity);
        final float _tmpTempExecutedQuantity;
        _tmpTempExecutedQuantity = _cursor.getFloat(_cursorIndexOfTempExecutedQuantity);
        _item.setTempExecutedQuantity(_tmpTempExecutedQuantity);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getUOMTypeByBoqItemNumber(String boqItemNumber) {
    final String _sql = "SELECT uomName FROM boq WHERE boqItemNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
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

  @Override
  public boolean isNewBoqById(String boqId) {
    final String _sql = "SELECT isNewBoq FROM boq WHERE boqId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (boqId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqId);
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
  public List<BOQRoomEntity> getBoqsByItemNumbers(List<String> boqItemNumbers) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM boq WHERE boqItemNumber IN (");
    final int _inputSize = boqItemNumbers.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : boqItemNumbers) {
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
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfIsSOR = _cursor.getColumnIndexOrThrow("isSOR");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfIsNewBOQ = _cursor.getColumnIndexOrThrow("isNewBOQ");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfExecutedAmount = _cursor.getColumnIndexOrThrow("executedAmount");
      final int _cursorIndexOfExecutedQuantity = _cursor.getColumnIndexOrThrow("executedQuantity");
      final int _cursorIndexOfTempExecutedQuantity = _cursor.getColumnIndexOrThrow("tempExecutedQuantity");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final List<BOQRoomEntity> _result = new ArrayList<BOQRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final BOQRoomEntity _item_1;
        _item_1 = new BOQRoomEntity();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item_1.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item_1.setBoqId(_tmpBoqId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _item_1.setSerialNo(_tmpSerialNo);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item_1.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpBoqItemNumber;
        _tmpBoqItemNumber = _cursor.getString(_cursorIndexOfBoqItemNumber);
        _item_1.setBoqItemNumber(_tmpBoqItemNumber);
        final String _tmpAliasName;
        _tmpAliasName = _cursor.getString(_cursorIndexOfAliasName);
        _item_1.setAliasName(_tmpAliasName);
        final String _tmpItemDescription;
        _tmpItemDescription = _cursor.getString(_cursorIndexOfItemDescription);
        _item_1.setItemDescription(_tmpItemDescription);
        final boolean _tmpIsSOR;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsSOR);
        _tmpIsSOR = _tmp != 0;
        _item_1.setIsSOR(_tmpIsSOR);
        final int _tmpUomId;
        _tmpUomId = _cursor.getInt(_cursorIndexOfUomId);
        _item_1.setUomId(_tmpUomId);
        final String _tmpUomName;
        _tmpUomName = _cursor.getString(_cursorIndexOfUomName);
        _item_1.setUomName(_tmpUomName);
        final float _tmpApprovedQuantity;
        _tmpApprovedQuantity = _cursor.getFloat(_cursorIndexOfApprovedQuantity);
        _item_1.setApprovedQuantity(_tmpApprovedQuantity);
        final double _tmpApprovedRate;
        _tmpApprovedRate = _cursor.getDouble(_cursorIndexOfApprovedRate);
        _item_1.setApprovedRate(_tmpApprovedRate);
        final int _tmpUnits;
        _tmpUnits = _cursor.getInt(_cursorIndexOfUnits);
        _item_1.setUnits(_tmpUnits);
        final boolean _tmpIsNewBOQ;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsNewBOQ);
        _tmpIsNewBOQ = _tmp_1 != 0;
        _item_1.setIsNewBOQ(_tmpIsNewBOQ);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item_1.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item_1.setMilestoneNumber(_tmpMilestoneNumber);
        final double _tmpExecutedAmount;
        _tmpExecutedAmount = _cursor.getDouble(_cursorIndexOfExecutedAmount);
        _item_1.setExecutedAmount(_tmpExecutedAmount);
        final float _tmpExecutedQuantity;
        _tmpExecutedQuantity = _cursor.getFloat(_cursorIndexOfExecutedQuantity);
        _item_1.setExecutedQuantity(_tmpExecutedQuantity);
        final float _tmpTempExecutedQuantity;
        _tmpTempExecutedQuantity = _cursor.getFloat(_cursorIndexOfTempExecutedQuantity);
        _item_1.setTempExecutedQuantity(_tmpTempExecutedQuantity);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item_1.setEmployeeId(_tmpEmployeeId);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
