package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.UnapprovedRoomBOQ;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class UnapprovedBOQRoomDAO_Impl implements UnapprovedBOQRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfUnapprovedRoomBOQ;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfUnapprovedRoomBOQ;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfUnapprovedRoomBOQ;

  private final SharedSQLiteStatement __preparedStmtOfDeleteBOQByItemNumber;

  private final SharedSQLiteStatement __preparedStmtOfDeleteBasedOnSyncStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByWorkOrderId;

  public UnapprovedBOQRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUnapprovedRoomBOQ = new EntityInsertionAdapter<UnapprovedRoomBOQ>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `unapprovedBOQ`(`_id`,`boqId`,`employeeId`,`serialNo`,`createdBy`,`workOrderId`,`boqItemNumber`,`aliasName`,`itemDescription`,`uomId`,`uomName`,`approvedQuantity`,`approvedRate`,`units`,`nextApproverId`,`approvedAmount`,`createdAt`,`gpsLocation`,`referenceNumber`,`syncStatus`,`milestoneId`,`milestoneNumber`,`comments`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UnapprovedRoomBOQ value) {
        stmt.bindLong(1, value.get_id());
        if (value.getBoqId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeId());
        }
        stmt.bindLong(4, value.getSerialNo());
        if (value.getCreatedBy() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCreatedBy());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getWorkOrderId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getAliasName());
        }
        if (value.getItemDescription() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getItemDescription());
        }
        stmt.bindLong(10, value.getUomId());
        if (value.getUomName() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getUomName());
        }
        stmt.bindDouble(12, value.getApprovedQuantity());
        stmt.bindDouble(13, value.getApprovedRate());
        stmt.bindLong(14, value.getUnits());
        if (value.getNextApproverId() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getNextApproverId());
        }
        stmt.bindDouble(16, value.getApprovedAmount());
        stmt.bindLong(17, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getGpsLocation());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getReferenceNumber());
        }
        stmt.bindLong(20, value.getSyncStatus());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getMilestoneId());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getMilestoneNumber());
        }
        if (value.getComments() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getComments());
        }
      }
    };
    this.__deletionAdapterOfUnapprovedRoomBOQ = new EntityDeletionOrUpdateAdapter<UnapprovedRoomBOQ>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `unapprovedBOQ` WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UnapprovedRoomBOQ value) {
        stmt.bindLong(1, value.get_id());
      }
    };
    this.__updateAdapterOfUnapprovedRoomBOQ = new EntityDeletionOrUpdateAdapter<UnapprovedRoomBOQ>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `unapprovedBOQ` SET `_id` = ?,`boqId` = ?,`employeeId` = ?,`serialNo` = ?,`createdBy` = ?,`workOrderId` = ?,`boqItemNumber` = ?,`aliasName` = ?,`itemDescription` = ?,`uomId` = ?,`uomName` = ?,`approvedQuantity` = ?,`approvedRate` = ?,`units` = ?,`nextApproverId` = ?,`approvedAmount` = ?,`createdAt` = ?,`gpsLocation` = ?,`referenceNumber` = ?,`syncStatus` = ?,`milestoneId` = ?,`milestoneNumber` = ?,`comments` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UnapprovedRoomBOQ value) {
        stmt.bindLong(1, value.get_id());
        if (value.getBoqId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBoqId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeId());
        }
        stmt.bindLong(4, value.getSerialNo());
        if (value.getCreatedBy() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCreatedBy());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getWorkOrderId());
        }
        if (value.getBoqItemNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getBoqItemNumber());
        }
        if (value.getAliasName() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getAliasName());
        }
        if (value.getItemDescription() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getItemDescription());
        }
        stmt.bindLong(10, value.getUomId());
        if (value.getUomName() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getUomName());
        }
        stmt.bindDouble(12, value.getApprovedQuantity());
        stmt.bindDouble(13, value.getApprovedRate());
        stmt.bindLong(14, value.getUnits());
        if (value.getNextApproverId() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getNextApproverId());
        }
        stmt.bindDouble(16, value.getApprovedAmount());
        stmt.bindLong(17, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getGpsLocation());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getReferenceNumber());
        }
        stmt.bindLong(20, value.getSyncStatus());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getMilestoneId());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getMilestoneNumber());
        }
        if (value.getComments() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getComments());
        }
        stmt.bindLong(24, value.get_id());
      }
    };
    this.__preparedStmtOfDeleteBOQByItemNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM unapprovedBOQ WHERE boqItemNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteBasedOnSyncStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM unapprovedBOQ WHERE syncStatus != ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByWorkOrderId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM unapprovedBOQ WHERE workOrderId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertBOQ(UnapprovedRoomBOQ boqEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfUnapprovedRoomBOQ.insert(boqEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteBOQ(UnapprovedRoomBOQ boqEntity) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfUnapprovedRoomBOQ.handle(boqEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateBOQ(UnapprovedRoomBOQ boqEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfUnapprovedRoomBOQ.handle(boqEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteBOQByItemNumber(String boqItemNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteBOQByItemNumber.acquire();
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
      __preparedStmtOfDeleteBOQByItemNumber.release(_stmt);
    }
  }

  @Override
  public void deleteBasedOnSyncStatus(int syncOutbox) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteBasedOnSyncStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncOutbox);
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteBasedOnSyncStatus.release(_stmt);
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
  public UnapprovedRoomBOQ getBOQByItemNumber(String boqItemNumber) {
    final String _sql = "SELECT * FROM unapprovedBOQ WHERE boqItemNumber = ?";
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
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfNextApproverId = _cursor.getColumnIndexOrThrow("nextApproverId");
      final int _cursorIndexOfApprovedAmount = _cursor.getColumnIndexOrThrow("approvedAmount");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final UnapprovedRoomBOQ _result;
      if(_cursor.moveToFirst()) {
        _result = new UnapprovedRoomBOQ();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _result.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _result.setBoqId(_tmpBoqId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _result.setSerialNo(_tmpSerialNo);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _result.setCreatedBy(_tmpCreatedBy);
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
        final String _tmpNextApproverId;
        _tmpNextApproverId = _cursor.getString(_cursorIndexOfNextApproverId);
        _result.setNextApproverId(_tmpNextApproverId);
        final double _tmpApprovedAmount;
        _tmpApprovedAmount = _cursor.getDouble(_cursorIndexOfApprovedAmount);
        _result.setApprovedAmount(_tmpApprovedAmount);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _result.setGpsLocation(_tmpGpsLocation);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _result.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _result.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _result.setComments(_tmpComments);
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
  public List<UnapprovedRoomBOQ> getAllBOQs() {
    final String _sql = "SELECT * FROM unapprovedBOQ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfNextApproverId = _cursor.getColumnIndexOrThrow("nextApproverId");
      final int _cursorIndexOfApprovedAmount = _cursor.getColumnIndexOrThrow("approvedAmount");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final List<UnapprovedRoomBOQ> _result = new ArrayList<UnapprovedRoomBOQ>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final UnapprovedRoomBOQ _item;
        _item = new UnapprovedRoomBOQ();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _item.setSerialNo(_tmpSerialNo);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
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
        final String _tmpNextApproverId;
        _tmpNextApproverId = _cursor.getString(_cursorIndexOfNextApproverId);
        _item.setNextApproverId(_tmpNextApproverId);
        final double _tmpApprovedAmount;
        _tmpApprovedAmount = _cursor.getDouble(_cursorIndexOfApprovedAmount);
        _item.setApprovedAmount(_tmpApprovedAmount);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public String getBOQIdByReference(String referenceNumber) {
    final String _sql = "SELECT boqItemNumber FROM unapprovedBOQ WHERE referenceNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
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
  public UnapprovedRoomBOQ getBOQByItemNumberAndBOQId(String boqItemNumber, String id,
      String referenceNumber) {
    final String _sql = "SELECT * FROM unapprovedBOQ WHERE boqItemNumber = ? AND boqId = ? AND referenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (boqItemNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, boqItemNumber);
    }
    _argIndex = 2;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    _argIndex = 3;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfNextApproverId = _cursor.getColumnIndexOrThrow("nextApproverId");
      final int _cursorIndexOfApprovedAmount = _cursor.getColumnIndexOrThrow("approvedAmount");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final UnapprovedRoomBOQ _result;
      if(_cursor.moveToFirst()) {
        _result = new UnapprovedRoomBOQ();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _result.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _result.setBoqId(_tmpBoqId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _result.setSerialNo(_tmpSerialNo);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _result.setCreatedBy(_tmpCreatedBy);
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
        final String _tmpNextApproverId;
        _tmpNextApproverId = _cursor.getString(_cursorIndexOfNextApproverId);
        _result.setNextApproverId(_tmpNextApproverId);
        final double _tmpApprovedAmount;
        _tmpApprovedAmount = _cursor.getDouble(_cursorIndexOfApprovedAmount);
        _result.setApprovedAmount(_tmpApprovedAmount);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _result.setGpsLocation(_tmpGpsLocation);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _result.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _result.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _result.setComments(_tmpComments);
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
  public List<UnapprovedRoomBOQ> filteredUnApprovedBOQ(int syncStatus, String employeeId) {
    final String _sql = "SELECT * FROM unapprovedBOQ WHERE syncStatus = ? AND employeeId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfBoqId = _cursor.getColumnIndexOrThrow("boqId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfSerialNo = _cursor.getColumnIndexOrThrow("serialNo");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfBoqItemNumber = _cursor.getColumnIndexOrThrow("boqItemNumber");
      final int _cursorIndexOfAliasName = _cursor.getColumnIndexOrThrow("aliasName");
      final int _cursorIndexOfItemDescription = _cursor.getColumnIndexOrThrow("itemDescription");
      final int _cursorIndexOfUomId = _cursor.getColumnIndexOrThrow("uomId");
      final int _cursorIndexOfUomName = _cursor.getColumnIndexOrThrow("uomName");
      final int _cursorIndexOfApprovedQuantity = _cursor.getColumnIndexOrThrow("approvedQuantity");
      final int _cursorIndexOfApprovedRate = _cursor.getColumnIndexOrThrow("approvedRate");
      final int _cursorIndexOfUnits = _cursor.getColumnIndexOrThrow("units");
      final int _cursorIndexOfNextApproverId = _cursor.getColumnIndexOrThrow("nextApproverId");
      final int _cursorIndexOfApprovedAmount = _cursor.getColumnIndexOrThrow("approvedAmount");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final List<UnapprovedRoomBOQ> _result = new ArrayList<UnapprovedRoomBOQ>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final UnapprovedRoomBOQ _item;
        _item = new UnapprovedRoomBOQ();
        final int _tmp_id;
        _tmp_id = _cursor.getInt(_cursorIndexOfId);
        _item.set_id(_tmp_id);
        final String _tmpBoqId;
        _tmpBoqId = _cursor.getString(_cursorIndexOfBoqId);
        _item.setBoqId(_tmpBoqId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final int _tmpSerialNo;
        _tmpSerialNo = _cursor.getInt(_cursorIndexOfSerialNo);
        _item.setSerialNo(_tmpSerialNo);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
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
        final String _tmpNextApproverId;
        _tmpNextApproverId = _cursor.getString(_cursorIndexOfNextApproverId);
        _item.setNextApproverId(_tmpNextApproverId);
        final double _tmpApprovedAmount;
        _tmpApprovedAmount = _cursor.getDouble(_cursorIndexOfApprovedAmount);
        _item.setApprovedAmount(_tmpApprovedAmount);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public void deleteBOQsByItemNumbers(List<String> boqItemNumbers) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("DELETE FROM unapprovedBOQ WHERE boqItemNumber IN (");
    final int _inputSize = boqItemNumbers.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
    int _argIndex = 1;
    for (String _item : boqItemNumbers) {
      if (_item == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, _item);
      }
      _argIndex ++;
    }
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }
}
