package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MilestoneInspectionDAORoom_Impl implements MilestoneInspectionDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMilestoneInspectionRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllMilestoneInspections;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSyncStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldRecords;

  public MilestoneInspectionDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilestoneInspectionRoomEntity = new EntityInsertionAdapter<MilestoneInspectionRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `milestoneInspection`(`id`,`milestoneId`,`milestoneName`,`createdAt`,`createdBy`,`employeeId`,`gpsLocation`,`inspectionTime`,`workProgressPercentage`,`itemsDescription`,`defectsDescription`,`actionToBeTaken`,`contractorSignature`,`engineerSignature`,`referenceNumber`,`syncStatus`,`statusId`,`winCode`,`workName`,`contractorCode`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MilestoneInspectionRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMilestoneId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMilestoneId());
        }
        if (value.getMilestoneName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMilestoneName());
        }
        stmt.bindLong(4, value.getCreatedAt());
        if (value.getCreatedBy() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCreatedBy());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        if (value.getGpsLocation() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getGpsLocation());
        }
        stmt.bindLong(8, value.getInspectionTime());
        stmt.bindLong(9, value.getWorkProgressPercentage());
        if (value.getItemsDescription() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getItemsDescription());
        }
        if (value.getDefectsDescription() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getDefectsDescription());
        }
        if (value.getActionToBeTaken() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getActionToBeTaken());
        }
        if (value.getContractorSignature() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getContractorSignature());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getEngineerSignature());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getReferenceNumber());
        }
        stmt.bindLong(16, value.getSyncStatus());
        if (value.getStatusId() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getStatusId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getWinCode());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getWorkName());
        }
        if (value.getContractorCode() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getContractorCode());
        }
      }
    };
    this.__preparedStmtOfDeleteAllMilestoneInspections = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneInspection";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSyncStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE milestoneInspection SET syncStatus = ? WHERE referenceNumber = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldRecords = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM milestoneInspection WHERE syncStatus = ? AND createdAt <= ?";
        return _query;
      }
    };
  }

  @Override
  public void insertMilestoneInspection(MilestoneInspectionRoomEntity milestoneInspectionEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMilestoneInspectionRoomEntity.insert(milestoneInspectionEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllMilestoneInspections() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllMilestoneInspections.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllMilestoneInspections.release(_stmt);
    }
  }

  @Override
  public void updateSyncStatus(String referenceNumber, int syncStatus) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSyncStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateSyncStatus.release(_stmt);
    }
  }

  @Override
  public void deleteOldRecords(int syncStatus, long createdAt) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldRecords.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      _stmt.bindLong(_argIndex, createdAt);
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteOldRecords.release(_stmt);
    }
  }

  @Override
  public MilestoneInspectionRoomEntity getMilestoneInspectionWithDetails(String referenceNumber) {
    final String _sql = "SELECT * FROM milestoneInspection WHERE referenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (referenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, referenceNumber);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfInspectionTime = _cursor.getColumnIndexOrThrow("inspectionTime");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfItemsDescription = _cursor.getColumnIndexOrThrow("itemsDescription");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final MilestoneInspectionRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MilestoneInspectionRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _result.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _result.setMilestoneName(_tmpMilestoneName);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _result.setCreatedBy(_tmpCreatedBy);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _result.setGpsLocation(_tmpGpsLocation);
        final long _tmpInspectionTime;
        _tmpInspectionTime = _cursor.getLong(_cursorIndexOfInspectionTime);
        _result.setInspectionTime(_tmpInspectionTime);
        final int _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getInt(_cursorIndexOfWorkProgressPercentage);
        _result.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final String _tmpItemsDescription;
        _tmpItemsDescription = _cursor.getString(_cursorIndexOfItemsDescription);
        _result.setItemsDescription(_tmpItemsDescription);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _result.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _result.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _result.setContractorSignature(_tmpContractorSignature);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _result.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final String _tmpStatusId;
        _tmpStatusId = _cursor.getString(_cursorIndexOfStatusId);
        _result.setStatusId(_tmpStatusId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _result.setWorkName(_tmpWorkName);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _result.setContractorCode(_tmpContractorCode);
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
  public List<MilestoneInspectionRoomEntity> getMilestoneInspectionsBySyncStatus(int syncStatus) {
    final String _sql = "SELECT * FROM milestoneInspection WHERE syncStatus = ? ORDER BY createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfInspectionTime = _cursor.getColumnIndexOrThrow("inspectionTime");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfItemsDescription = _cursor.getColumnIndexOrThrow("itemsDescription");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final List<MilestoneInspectionRoomEntity> _result = new ArrayList<MilestoneInspectionRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneInspectionRoomEntity _item;
        _item = new MilestoneInspectionRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _item.setMilestoneName(_tmpMilestoneName);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final long _tmpInspectionTime;
        _tmpInspectionTime = _cursor.getLong(_cursorIndexOfInspectionTime);
        _item.setInspectionTime(_tmpInspectionTime);
        final int _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getInt(_cursorIndexOfWorkProgressPercentage);
        _item.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final String _tmpItemsDescription;
        _tmpItemsDescription = _cursor.getString(_cursorIndexOfItemsDescription);
        _item.setItemsDescription(_tmpItemsDescription);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpStatusId;
        _tmpStatusId = _cursor.getString(_cursorIndexOfStatusId);
        _item.setStatusId(_tmpStatusId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _item.setContractorCode(_tmpContractorCode);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MilestoneInspectionRoomEntity> loadAllMilestoneInspections() {
    final String _sql = "SELECT * FROM milestoneInspection";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfInspectionTime = _cursor.getColumnIndexOrThrow("inspectionTime");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfItemsDescription = _cursor.getColumnIndexOrThrow("itemsDescription");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final List<MilestoneInspectionRoomEntity> _result = new ArrayList<MilestoneInspectionRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneInspectionRoomEntity _item;
        _item = new MilestoneInspectionRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _item.setMilestoneName(_tmpMilestoneName);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final long _tmpInspectionTime;
        _tmpInspectionTime = _cursor.getLong(_cursorIndexOfInspectionTime);
        _item.setInspectionTime(_tmpInspectionTime);
        final int _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getInt(_cursorIndexOfWorkProgressPercentage);
        _item.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final String _tmpItemsDescription;
        _tmpItemsDescription = _cursor.getString(_cursorIndexOfItemsDescription);
        _item.setItemsDescription(_tmpItemsDescription);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpStatusId;
        _tmpStatusId = _cursor.getString(_cursorIndexOfStatusId);
        _item.setStatusId(_tmpStatusId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _item.setContractorCode(_tmpContractorCode);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MilestoneInspectionRoomEntity> getFilteredMilestones(int status, String employeeId) {
    final String _sql = "SELECT * FROM milestoneInspection WHERE syncStatus = ? AND employeeId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, status);
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfMilestoneId = _cursor.getColumnIndexOrThrow("milestoneId");
      final int _cursorIndexOfMilestoneName = _cursor.getColumnIndexOrThrow("milestoneName");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfCreatedBy = _cursor.getColumnIndexOrThrow("createdBy");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfInspectionTime = _cursor.getColumnIndexOrThrow("inspectionTime");
      final int _cursorIndexOfWorkProgressPercentage = _cursor.getColumnIndexOrThrow("workProgressPercentage");
      final int _cursorIndexOfItemsDescription = _cursor.getColumnIndexOrThrow("itemsDescription");
      final int _cursorIndexOfDefectsDescription = _cursor.getColumnIndexOrThrow("defectsDescription");
      final int _cursorIndexOfActionToBeTaken = _cursor.getColumnIndexOrThrow("actionToBeTaken");
      final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfStatusId = _cursor.getColumnIndexOrThrow("statusId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final List<MilestoneInspectionRoomEntity> _result = new ArrayList<MilestoneInspectionRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MilestoneInspectionRoomEntity _item;
        _item = new MilestoneInspectionRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpMilestoneId;
        _tmpMilestoneId = _cursor.getString(_cursorIndexOfMilestoneId);
        _item.setMilestoneId(_tmpMilestoneId);
        final String _tmpMilestoneName;
        _tmpMilestoneName = _cursor.getString(_cursorIndexOfMilestoneName);
        _item.setMilestoneName(_tmpMilestoneName);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpCreatedBy;
        _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
        _item.setCreatedBy(_tmpCreatedBy);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final long _tmpInspectionTime;
        _tmpInspectionTime = _cursor.getLong(_cursorIndexOfInspectionTime);
        _item.setInspectionTime(_tmpInspectionTime);
        final int _tmpWorkProgressPercentage;
        _tmpWorkProgressPercentage = _cursor.getInt(_cursorIndexOfWorkProgressPercentage);
        _item.setWorkProgressPercentage(_tmpWorkProgressPercentage);
        final String _tmpItemsDescription;
        _tmpItemsDescription = _cursor.getString(_cursorIndexOfItemsDescription);
        _item.setItemsDescription(_tmpItemsDescription);
        final String _tmpDefectsDescription;
        _tmpDefectsDescription = _cursor.getString(_cursorIndexOfDefectsDescription);
        _item.setDefectsDescription(_tmpDefectsDescription);
        final String _tmpActionToBeTaken;
        _tmpActionToBeTaken = _cursor.getString(_cursorIndexOfActionToBeTaken);
        _item.setActionToBeTaken(_tmpActionToBeTaken);
        final String _tmpContractorSignature;
        _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
        _item.setContractorSignature(_tmpContractorSignature);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final String _tmpStatusId;
        _tmpStatusId = _cursor.getString(_cursorIndexOfStatusId);
        _item.setStatusId(_tmpStatusId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _item.setContractorCode(_tmpContractorCode);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getReferenceNumberList(int syncStatus) {
    final String _sql = "SELECT referenceNumber FROM milestoneInspection WHERE syncStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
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
