package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.IPWAListRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class IpwaListRoomDao_Impl implements IpwaListRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfIPWAListRoomEntity;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfIPWAListRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfIPWAListRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteIPWARecord;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public IpwaListRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfIPWAListRoomEntity = new EntityInsertionAdapter<IPWAListRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `ipwaList`(`id`,`workName`,`mainCategory`,`createdAt`,`description`,`referenceNumber`,`employeeId`,`winCode`,`inPrincipleWorkApprovalName`,`inPrincipleWorkApprovalNumber`,`inPrincipleWorkApprovalDate`,`isInPrincipleWorkApproved`,`inPrincipleWorkApprovalComment`,`nextApproverEmployeeId`,`currentStatus`,`currentApproverDesignation`,`currentApproverEmployeeName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, IPWAListRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkName());
        }
        if (value.getMainCategory() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMainCategory());
        }
        if (value.getCreatedAt() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getCreatedAt());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getDescription());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getReferenceNumber());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getEmployeeId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getWinCode());
        }
        if (value.getInPrincipleWorkApprovalName() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getInPrincipleWorkApprovalName());
        }
        if (value.getInPrincipleWorkApprovalNumber() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getInPrincipleWorkApprovalNumber());
        }
        stmt.bindLong(11, value.getInPrincipleWorkApprovalDate());
        stmt.bindLong(12, value.getIsInPrincipleWorkApproved());
        if (value.getInPrincipleWorkApprovalComment() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getInPrincipleWorkApprovalComment());
        }
        if (value.getNextApproverEmployeeId() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getNextApproverEmployeeId());
        }
        if (value.getCurrentStatus() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getCurrentStatus());
        }
        if (value.getCurrentApproverDesignation() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getCurrentApproverDesignation());
        }
        if (value.getCurrentApproverEmployeeName() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getCurrentApproverEmployeeName());
        }
      }
    };
    this.__deletionAdapterOfIPWAListRoomEntity = new EntityDeletionOrUpdateAdapter<IPWAListRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `ipwaList` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, IPWAListRoomEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfIPWAListRoomEntity = new EntityDeletionOrUpdateAdapter<IPWAListRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `ipwaList` SET `id` = ?,`workName` = ?,`mainCategory` = ?,`createdAt` = ?,`description` = ?,`referenceNumber` = ?,`employeeId` = ?,`winCode` = ?,`inPrincipleWorkApprovalName` = ?,`inPrincipleWorkApprovalNumber` = ?,`inPrincipleWorkApprovalDate` = ?,`isInPrincipleWorkApproved` = ?,`inPrincipleWorkApprovalComment` = ?,`nextApproverEmployeeId` = ?,`currentStatus` = ?,`currentApproverDesignation` = ?,`currentApproverEmployeeName` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, IPWAListRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkName());
        }
        if (value.getMainCategory() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMainCategory());
        }
        if (value.getCreatedAt() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getCreatedAt());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getDescription());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getReferenceNumber());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getEmployeeId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getWinCode());
        }
        if (value.getInPrincipleWorkApprovalName() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getInPrincipleWorkApprovalName());
        }
        if (value.getInPrincipleWorkApprovalNumber() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getInPrincipleWorkApprovalNumber());
        }
        stmt.bindLong(11, value.getInPrincipleWorkApprovalDate());
        stmt.bindLong(12, value.getIsInPrincipleWorkApproved());
        if (value.getInPrincipleWorkApprovalComment() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getInPrincipleWorkApprovalComment());
        }
        if (value.getNextApproverEmployeeId() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getNextApproverEmployeeId());
        }
        if (value.getCurrentStatus() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getCurrentStatus());
        }
        if (value.getCurrentApproverDesignation() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getCurrentApproverDesignation());
        }
        if (value.getCurrentApproverEmployeeName() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getCurrentApproverEmployeeName());
        }
        stmt.bindLong(18, value.getId());
      }
    };
    this.__preparedStmtOfDeleteIPWARecord = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM ipwaList WHERE winCode = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM ipwaList";
        return _query;
      }
    };
  }

  @Override
  public void insertIpwaList(IPWAListRoomEntity ipwaListEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfIPWAListRoomEntity.insert(ipwaListEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertIpwaList(List<IPWAListRoomEntity> ipwaListEntities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfIPWAListRoomEntity.insert(ipwaListEntities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteIpwaList(IPWAListRoomEntity ipwaListEntity) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfIPWAListRoomEntity.handle(ipwaListEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateIpwaList(IPWAListRoomEntity ipwaListEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfIPWAListRoomEntity.handle(ipwaListEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteIPWARecord(String winCode) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteIPWARecord.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (winCode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, winCode);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteIPWARecord.release(_stmt);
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
  public List<IPWAListRoomEntity> loadIPWAList(String empId) {
    final String _sql = "SELECT * FROM ipwaList WHERE nextApproverEmployeeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (empId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, empId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfInPrincipleWorkApprovalName = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalName");
      final int _cursorIndexOfInPrincipleWorkApprovalNumber = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalNumber");
      final int _cursorIndexOfInPrincipleWorkApprovalDate = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalDate");
      final int _cursorIndexOfIsInPrincipleWorkApproved = _cursor.getColumnIndexOrThrow("isInPrincipleWorkApproved");
      final int _cursorIndexOfInPrincipleWorkApprovalComment = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalComment");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
      final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
      final List<IPWAListRoomEntity> _result = new ArrayList<IPWAListRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final IPWAListRoomEntity _item;
        _item = new IPWAListRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item.setMainCategory(_tmpMainCategory);
        final String _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpInPrincipleWorkApprovalName;
        _tmpInPrincipleWorkApprovalName = _cursor.getString(_cursorIndexOfInPrincipleWorkApprovalName);
        _item.setInPrincipleWorkApprovalName(_tmpInPrincipleWorkApprovalName);
        final String _tmpInPrincipleWorkApprovalNumber;
        _tmpInPrincipleWorkApprovalNumber = _cursor.getString(_cursorIndexOfInPrincipleWorkApprovalNumber);
        _item.setInPrincipleWorkApprovalNumber(_tmpInPrincipleWorkApprovalNumber);
        final long _tmpInPrincipleWorkApprovalDate;
        _tmpInPrincipleWorkApprovalDate = _cursor.getLong(_cursorIndexOfInPrincipleWorkApprovalDate);
        _item.setInPrincipleWorkApprovalDate(_tmpInPrincipleWorkApprovalDate);
        final int _tmpIsInPrincipleWorkApproved;
        _tmpIsInPrincipleWorkApproved = _cursor.getInt(_cursorIndexOfIsInPrincipleWorkApproved);
        _item.setIsInPrincipleWorkApproved(_tmpIsInPrincipleWorkApproved);
        final String _tmpInPrincipleWorkApprovalComment;
        _tmpInPrincipleWorkApprovalComment = _cursor.getString(_cursorIndexOfInPrincipleWorkApprovalComment);
        _item.setInPrincipleWorkApprovalComment(_tmpInPrincipleWorkApprovalComment);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _item.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _item.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpCurrentApproverDesignation;
        _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
        _item.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
        final String _tmpCurrentApproverEmployeeName;
        _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
        _item.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public IPWAListRoomEntity loadIpwaByWinCode(String winCode) {
    final String _sql = "SELECT * FROM ipwaList WHERE winCode = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (winCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, winCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfInPrincipleWorkApprovalName = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalName");
      final int _cursorIndexOfInPrincipleWorkApprovalNumber = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalNumber");
      final int _cursorIndexOfInPrincipleWorkApprovalDate = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalDate");
      final int _cursorIndexOfIsInPrincipleWorkApproved = _cursor.getColumnIndexOrThrow("isInPrincipleWorkApproved");
      final int _cursorIndexOfInPrincipleWorkApprovalComment = _cursor.getColumnIndexOrThrow("inPrincipleWorkApprovalComment");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
      final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
      final IPWAListRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new IPWAListRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _result.setWorkName(_tmpWorkName);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _result.setMainCategory(_tmpMainCategory);
        final String _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _result.setDescription(_tmpDescription);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpInPrincipleWorkApprovalName;
        _tmpInPrincipleWorkApprovalName = _cursor.getString(_cursorIndexOfInPrincipleWorkApprovalName);
        _result.setInPrincipleWorkApprovalName(_tmpInPrincipleWorkApprovalName);
        final String _tmpInPrincipleWorkApprovalNumber;
        _tmpInPrincipleWorkApprovalNumber = _cursor.getString(_cursorIndexOfInPrincipleWorkApprovalNumber);
        _result.setInPrincipleWorkApprovalNumber(_tmpInPrincipleWorkApprovalNumber);
        final long _tmpInPrincipleWorkApprovalDate;
        _tmpInPrincipleWorkApprovalDate = _cursor.getLong(_cursorIndexOfInPrincipleWorkApprovalDate);
        _result.setInPrincipleWorkApprovalDate(_tmpInPrincipleWorkApprovalDate);
        final int _tmpIsInPrincipleWorkApproved;
        _tmpIsInPrincipleWorkApproved = _cursor.getInt(_cursorIndexOfIsInPrincipleWorkApproved);
        _result.setIsInPrincipleWorkApproved(_tmpIsInPrincipleWorkApproved);
        final String _tmpInPrincipleWorkApprovalComment;
        _tmpInPrincipleWorkApprovalComment = _cursor.getString(_cursorIndexOfInPrincipleWorkApprovalComment);
        _result.setInPrincipleWorkApprovalComment(_tmpInPrincipleWorkApprovalComment);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _result.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _result.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpCurrentApproverDesignation;
        _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
        _result.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
        final String _tmpCurrentApproverEmployeeName;
        _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
        _result.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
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
