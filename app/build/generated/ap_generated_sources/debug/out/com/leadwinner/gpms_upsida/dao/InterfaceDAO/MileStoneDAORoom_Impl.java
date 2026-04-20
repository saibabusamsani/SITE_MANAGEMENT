package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import java.lang.Double;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MileStoneDAORoom_Impl implements MileStoneDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMilestoneEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfMilestoneEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateInitialMilestoneInspectionStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMilestone;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMilestones;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  public MileStoneDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilestoneEntity = new EntityInsertionAdapter<MilestoneEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `milestone`(`_id`,`milestoneId`,`workOrderId`,`winCode`,`milestoneNumber`,`milestoneName`,`description`,`weightagePercentage`,`progressPercentage`,`startDate`,`endDate`,`milestoneType`,`isInspectionCompleted`,`mileStoneReadStatus`,`readStatusSent`,`milestoneStatus`,`stageId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMilestoneId());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWorkOrderId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWinCode());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMilestoneNumber());
        }
        if (value.getMilestoneName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getMilestoneName());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getDescription());
        }
        stmt.bindDouble(8, value.getWeightagePercentage());
        stmt.bindDouble(9, value.getProgressPercentage());
        stmt.bindLong(10, value.getStartDate());
        stmt.bindLong(11, value.getEndDate());
        stmt.bindLong(12, value.getMilestoneType());
        final int _tmp;
        _tmp = value.isInspectionCompleted() ? 1 : 0;
        stmt.bindLong(13, _tmp);
        stmt.bindLong(14, value.getMileStoneReadStatus());
        stmt.bindLong(15, value.getReadStatus());
        if (value.getMilestoneStatus() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getMilestoneStatus());
        }
        stmt.bindLong(17, value.getStageId());
      }
    };
    this.__updateAdapterOfMilestoneEntity = new EntityDeletionOrUpdateAdapter<MilestoneEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `milestone` SET `_id` = ?,`milestoneId` = ?,`workOrderId` = ?,`winCode` = ?,`milestoneNumber` = ?,`milestoneName` = ?,`description` = ?,`weightagePercentage` = ?,`progressPercentage` = ?,`startDate` = ?,`endDate` = ?,`milestoneType` = ?,`isInspectionCompleted` = ?,`mileStoneReadStatus` = ?,`readStatusSent` = ?,`milestoneStatus` = ?,`stageId` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMilestoneId());
        }
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getWorkOrderId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWinCode());
        }
        if (value.getMilestoneNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMilestoneNumber());
        }
        if (value.getMilestoneName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getMilestoneName());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getDescription());
        }
        stmt.bindDouble(8, value.getWeightagePercentage());
        stmt.bindDouble(9, value.getProgressPercentage());
        stmt.bindLong(10, value.getStartDate());
        stmt.bindLong(11, value.getEndDate());
        stmt.bindLong(12, value.getMilestoneType());
        final int _tmp;
        _tmp = value.isInspectionCompleted() ? 1 : 0;
        stmt.bindLong(13, _tmp);
        stmt.bindLong(14, value.getMileStoneReadStatus());
        stmt.bindLong(15, value.getReadStatus());
        if (value.getMilestoneStatus() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getMilestoneStatus());
        }
        stmt.bindLong(17, value.getStageId());
        stmt.bindLong(18, value.getId());
      }
    };
    this.__preparedStmtOfUpdateInitialMilestoneInspectionStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE milestone SET isInspectionCompleted = 1 WHERE milestoneNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteMilestone = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestone WHERE winCode = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllMilestones = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestone";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE milestone SET progressPercentage = ?, isInspectionCompleted = ? WHERE milestoneId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertMilestones(List<MilestoneEntity> milestones) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneEntity.insert(milestones);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMilestones(List<MilestoneEntity> milestones) {
    __db.beginTransaction();
    try {
      __updateAdapterOfMilestoneEntity.handleMultiple(milestones);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateInitialMilestoneInspectionStatus(int milestoneNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateInitialMilestoneInspectionStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, milestoneNumber);
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateInitialMilestoneInspectionStatus.release(_stmt);
    }
  }

  @Override
  public void deleteMilestone(String workId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMilestone.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (workId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, workId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteMilestone.release(_stmt);
    }
  }

  @Override
  public void deleteAllMilestones() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMilestones.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMilestones.release(_stmt);
    }
  }

  @Override
  public void updateStatus(float progressPercentage, boolean isInspectionCompleted,
      String milestoneId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindDouble(_argIndex, progressPercentage);
      _argIndex = 2;
      final int _tmp;
      _tmp = isInspectionCompleted ? 1 : 0;
      _stmt.bindLong(_argIndex, _tmp);
      _argIndex = 3;
      if (milestoneId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, milestoneId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateStatus.release(_stmt);
    }
  }

  @Override
  public MilestoneEntity getMilestoneByNumber(String milestoneNumber) {
    final String _sql = "SELECT * FROM milestone WHERE milestoneNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfWeightagePercentage = _cursor.getColumnIndexOrThrow("weightagePercentage");
      final int _cursorIndexOfProgressPercentage = _cursor.getColumnIndexOrThrow("progressPercentage");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfMilestoneType = _cursor.getColumnIndexOrThrow("milestoneType");
      final int _cursorIndexOfIsInspectionCompleted = _cursor.getColumnIndexOrThrow("isInspectionCompleted");
      final int _cursorIndexOfMileStoneReadStatus = _cursor.getColumnIndexOrThrow("mileStoneReadStatus");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfMilestoneStatus = _cursor.getColumnIndexOrThrow("milestoneStatus");
      final int _cursorIndexOfStageId = _cursor.getColumnIndexOrThrow("stageId");
      final MilestoneEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MilestoneEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _result.setMilestoneId(_tmpMilestoneId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _result.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _result.setMilestoneName(_tmpMilestoneName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _result.setDescription(_tmpDescription);
        final float _tmpWeightagePercentage;
        _tmpWeightagePercentage = _cursor.getFloat(_cursorIndexOfWeightagePercentage);
        _result.setWeightagePercentage(_tmpWeightagePercentage);
        final float _tmpProgressPercentage;
        _tmpProgressPercentage = _cursor.getFloat(_cursorIndexOfProgressPercentage);
        _result.setProgressPercentage(_tmpProgressPercentage);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _result.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _result.setEndDate(_tmpEndDate);
        final int _tmpMilestoneType;
        _tmpMilestoneType = _cursor.getInt(_cursorIndexOfMilestoneType);
        _result.setMilestoneType(_tmpMilestoneType);
        final boolean _tmpIsInspectionCompleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInspectionCompleted);
        _tmpIsInspectionCompleted = _tmp != 0;
        _result.setInspectionCompleted(_tmpIsInspectionCompleted);
        final int _tmpMileStoneReadStatus;
        _tmpMileStoneReadStatus = _cursor.getInt(_cursorIndexOfMileStoneReadStatus);
        _result.setMileStoneReadStatus(_tmpMileStoneReadStatus);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _result.setReadStatus(_tmpReadStatus);
        final String _tmpMilestoneStatus;
        _tmpMilestoneStatus = _cursor.getString(_cursorIndexOfMilestoneStatus);
        _result.setMilestoneStatus(_tmpMilestoneStatus);
        final int _tmpStageId;
        _tmpStageId = _cursor.getInt(_cursorIndexOfStageId);
        _result.setStageId(_tmpStageId);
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
  public int milestoneExists(String milestoneNumber) {
    final String _sql = "SELECT COUNT(*) FROM milestone WHERE milestoneNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MilestoneEntity> loadMilestonesByWorkOrderId(String winCode) {
    final String _sql = "SELECT * FROM milestone WHERE winCode = ? ORDER BY startDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfWeightagePercentage = _cursor.getColumnIndexOrThrow("weightagePercentage");
      final int _cursorIndexOfProgressPercentage = _cursor.getColumnIndexOrThrow("progressPercentage");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfMilestoneType = _cursor.getColumnIndexOrThrow("milestoneType");
      final int _cursorIndexOfIsInspectionCompleted = _cursor.getColumnIndexOrThrow("isInspectionCompleted");
      final int _cursorIndexOfMileStoneReadStatus = _cursor.getColumnIndexOrThrow("mileStoneReadStatus");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfMilestoneStatus = _cursor.getColumnIndexOrThrow("milestoneStatus");
      final int _cursorIndexOfStageId = _cursor.getColumnIndexOrThrow("stageId");
      final List<MilestoneEntity> _result = new ArrayList<MilestoneEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneEntity _item;
        _item = new MilestoneEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _item.setMilestoneName(_tmpMilestoneName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final float _tmpWeightagePercentage;
        _tmpWeightagePercentage = _cursor.getFloat(_cursorIndexOfWeightagePercentage);
        _item.setWeightagePercentage(_tmpWeightagePercentage);
        final float _tmpProgressPercentage;
        _tmpProgressPercentage = _cursor.getFloat(_cursorIndexOfProgressPercentage);
        _item.setProgressPercentage(_tmpProgressPercentage);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _item.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _item.setEndDate(_tmpEndDate);
        final int _tmpMilestoneType;
        _tmpMilestoneType = _cursor.getInt(_cursorIndexOfMilestoneType);
        _item.setMilestoneType(_tmpMilestoneType);
        final boolean _tmpIsInspectionCompleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInspectionCompleted);
        _tmpIsInspectionCompleted = _tmp != 0;
        _item.setInspectionCompleted(_tmpIsInspectionCompleted);
        final int _tmpMileStoneReadStatus;
        _tmpMileStoneReadStatus = _cursor.getInt(_cursorIndexOfMileStoneReadStatus);
        _item.setMileStoneReadStatus(_tmpMileStoneReadStatus);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final String _tmpMilestoneStatus;
        _tmpMilestoneStatus = _cursor.getString(_cursorIndexOfMilestoneStatus);
        _item.setMilestoneStatus(_tmpMilestoneStatus);
        final int _tmpStageId;
        _tmpStageId = _cursor.getInt(_cursorIndexOfStageId);
        _item.setStageId(_tmpStageId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public MilestoneEntity loadSingleMilestone(String winCode, String milestoneNumber) {
    final String _sql = "SELECT * FROM milestone WHERE winCode = ? AND milestoneNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
    }
    _argIndex = 2;
    if (milestoneNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfWeightagePercentage = _cursor.getColumnIndexOrThrow("weightagePercentage");
      final int _cursorIndexOfProgressPercentage = _cursor.getColumnIndexOrThrow("progressPercentage");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfMilestoneType = _cursor.getColumnIndexOrThrow("milestoneType");
      final int _cursorIndexOfIsInspectionCompleted = _cursor.getColumnIndexOrThrow("isInspectionCompleted");
      final int _cursorIndexOfMileStoneReadStatus = _cursor.getColumnIndexOrThrow("mileStoneReadStatus");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfMilestoneStatus = _cursor.getColumnIndexOrThrow("milestoneStatus");
      final int _cursorIndexOfStageId = _cursor.getColumnIndexOrThrow("stageId");
      final MilestoneEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MilestoneEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _result.setMilestoneId(_tmpMilestoneId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _result.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _result.setMilestoneName(_tmpMilestoneName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _result.setDescription(_tmpDescription);
        final float _tmpWeightagePercentage;
        _tmpWeightagePercentage = _cursor.getFloat(_cursorIndexOfWeightagePercentage);
        _result.setWeightagePercentage(_tmpWeightagePercentage);
        final float _tmpProgressPercentage;
        _tmpProgressPercentage = _cursor.getFloat(_cursorIndexOfProgressPercentage);
        _result.setProgressPercentage(_tmpProgressPercentage);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _result.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _result.setEndDate(_tmpEndDate);
        final int _tmpMilestoneType;
        _tmpMilestoneType = _cursor.getInt(_cursorIndexOfMilestoneType);
        _result.setMilestoneType(_tmpMilestoneType);
        final boolean _tmpIsInspectionCompleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInspectionCompleted);
        _tmpIsInspectionCompleted = _tmp != 0;
        _result.setInspectionCompleted(_tmpIsInspectionCompleted);
        final int _tmpMileStoneReadStatus;
        _tmpMileStoneReadStatus = _cursor.getInt(_cursorIndexOfMileStoneReadStatus);
        _result.setMileStoneReadStatus(_tmpMileStoneReadStatus);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _result.setReadStatus(_tmpReadStatus);
        final String _tmpMilestoneStatus;
        _tmpMilestoneStatus = _cursor.getString(_cursorIndexOfMilestoneStatus);
        _result.setMilestoneStatus(_tmpMilestoneStatus);
        final int _tmpStageId;
        _tmpStageId = _cursor.getInt(_cursorIndexOfStageId);
        _result.setStageId(_tmpStageId);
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
  public List<MilestoneEntity> loadMilestonesForBOQMapping(String workId,
      int milestoneInitiationType) {
    final String _sql = "SELECT * FROM milestone WHERE winCode = ? AND milestoneType != ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workId);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, milestoneInitiationType);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfMilestoneNumber = _cursor.getColumnIndexOrThrow("milestoneNumber");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfWeightagePercentage = _cursor.getColumnIndexOrThrow("weightagePercentage");
      final int _cursorIndexOfProgressPercentage = _cursor.getColumnIndexOrThrow("progressPercentage");
      final int _cursorIndexOfStartDate = _cursor.getColumnIndexOrThrow("startDate");
      final int _cursorIndexOfEndDate = _cursor.getColumnIndexOrThrow("endDate");
      final int _cursorIndexOfMilestoneType = _cursor.getColumnIndexOrThrow("milestoneType");
      final int _cursorIndexOfIsInspectionCompleted = _cursor.getColumnIndexOrThrow("isInspectionCompleted");
      final int _cursorIndexOfMileStoneReadStatus = _cursor.getColumnIndexOrThrow("mileStoneReadStatus");
      final int _cursorIndexOfReadStatus = _cursor.getColumnIndexOrThrow("readStatusSent");
      final int _cursorIndexOfMilestoneStatus = _cursor.getColumnIndexOrThrow("milestoneStatus");
      final int _cursorIndexOfStageId = _cursor.getColumnIndexOrThrow("stageId");
      final List<MilestoneEntity> _result = new ArrayList<MilestoneEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneEntity _item;
        _item = new MilestoneEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpMilestoneNumber;
        _tmpMilestoneNumber = _cursor.getString(_cursorIndexOfMilestoneNumber);
        _item.setMilestoneNumber(_tmpMilestoneNumber);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _item.setMilestoneName(_tmpMilestoneName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final float _tmpWeightagePercentage;
        _tmpWeightagePercentage = _cursor.getFloat(_cursorIndexOfWeightagePercentage);
        _item.setWeightagePercentage(_tmpWeightagePercentage);
        final float _tmpProgressPercentage;
        _tmpProgressPercentage = _cursor.getFloat(_cursorIndexOfProgressPercentage);
        _item.setProgressPercentage(_tmpProgressPercentage);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _item.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _item.setEndDate(_tmpEndDate);
        final int _tmpMilestoneType;
        _tmpMilestoneType = _cursor.getInt(_cursorIndexOfMilestoneType);
        _item.setMilestoneType(_tmpMilestoneType);
        final boolean _tmpIsInspectionCompleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInspectionCompleted);
        _tmpIsInspectionCompleted = _tmp != 0;
        _item.setInspectionCompleted(_tmpIsInspectionCompleted);
        final int _tmpMileStoneReadStatus;
        _tmpMileStoneReadStatus = _cursor.getInt(_cursorIndexOfMileStoneReadStatus);
        _item.setMileStoneReadStatus(_tmpMileStoneReadStatus);
        final int _tmpReadStatus;
        _tmpReadStatus = _cursor.getInt(_cursorIndexOfReadStatus);
        _item.setReadStatus(_tmpReadStatus);
        final String _tmpMilestoneStatus;
        _tmpMilestoneStatus = _cursor.getString(_cursorIndexOfMilestoneStatus);
        _item.setMilestoneStatus(_tmpMilestoneStatus);
        final int _tmpStageId;
        _tmpStageId = _cursor.getInt(_cursorIndexOfStageId);
        _item.setStageId(_tmpStageId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Double avgOfMilestones(int stageId, String winCode) {
    final String _sql = "SELECT AVG(progressPercentage) FROM milestone WHERE stageId = ? AND winCode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, stageId);
    _argIndex = 2;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final Double _result;
      if(_cursor.moveToFirst()) {
        final Double _tmp;
        if (_cursor.isNull(0)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getDouble(0);
        }
        _result = _tmp;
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
  public String getWorkId(String milestoneId) {
    final String _sql = "SELECT winCode FROM milestone WHERE milestoneId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (milestoneId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, milestoneId);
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
  public List<Integer> getStageIds(String winCode) {
    final String _sql = "SELECT stageId FROM milestone WHERE winCode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final List<Integer> _result = new ArrayList<Integer>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Integer _item;
        if (_cursor.isNull(0)) {
          _item = null;
        } else {
          _item = _cursor.getInt(0);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
