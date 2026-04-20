package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.MBookHierarchyRoomEntity;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class MBookHierarchyRoomDAO_Impl implements MBookHierarchyRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfMBookHierarchyRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfMBookHierarchyRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMBookHierarchiesByWorkOrder;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public MBookHierarchyRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMBookHierarchyRoomEntity = new EntityInsertionAdapter<MBookHierarchyRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `mbookHierarcy`(`id`,`workOrderId`,`employeeDesignationId`,`hierarchyLevel`,`mbookReferenceNumber`,`hierarchyOrder`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MBookHierarchyRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkOrderId());
        }
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeDesignationId());
        }
        stmt.bindLong(4, value.getHierarchyLevel());
        if (value.getMbookReferenceNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMbookReferenceNumber());
        }
        stmt.bindLong(6, value.getHierarchyOrder());
      }
    };
    this.__updateAdapterOfMBookHierarchyRoomEntity = new EntityDeletionOrUpdateAdapter<MBookHierarchyRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `mbookHierarcy` SET `id` = ?,`workOrderId` = ?,`employeeDesignationId` = ?,`hierarchyLevel` = ?,`mbookReferenceNumber` = ?,`hierarchyOrder` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MBookHierarchyRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getWorkOrderId());
        }
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getEmployeeDesignationId());
        }
        stmt.bindLong(4, value.getHierarchyLevel());
        if (value.getMbookReferenceNumber() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getMbookReferenceNumber());
        }
        stmt.bindLong(6, value.getHierarchyOrder());
        stmt.bindLong(7, value.getId());
      }
    };
    this.__preparedStmtOfDeleteMBookHierarchiesByWorkOrder = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookHierarcy WHERE workOrderId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM mbookHierarcy";
        return _query;
      }
    };
  }

  @Override
  public void insertMBookHierarchies(List<MBookHierarchyRoomEntity> entities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMBookHierarchyRoomEntity.insert(entities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertMBookHierarchy(MBookHierarchyRoomEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfMBookHierarchyRoomEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMBookHierarchy(MBookHierarchyRoomEntity entity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfMBookHierarchyRoomEntity.handle(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteMBookHierarchiesByWorkOrder(String workOrderId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMBookHierarchiesByWorkOrder.acquire();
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
      __preparedStmtOfDeleteMBookHierarchiesByWorkOrder.release(_stmt);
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
  public int getHierarchyCountByWorkOrder(String workOrderId) {
    final String _sql = "SELECT COUNT(*) FROM mbookHierarcy WHERE workOrderId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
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
  public MBookHierarchyRoomEntity getHierarchyByLevel(String workOrderId, int hierarchyLevel) {
    final String _sql = "SELECT * FROM mbookHierarcy WHERE workOrderId = ? AND hierarchyLevel = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, hierarchyLevel);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final MBookHierarchyRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new MBookHierarchyRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _result.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _result.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _result.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _result.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _result.setHierarchyOrder(_tmpHierarchyOrder);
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
  public List<MBookHierarchyRoomEntity> getHierarchyByWorkOrderEmployeeAndLevel(String workOrderId,
      String employeeId, int hierarchyLevel) {
    final String _sql = "SELECT * FROM mbookHierarcy WHERE workOrderId = ? AND employeeDesignationId = ? AND hierarchyLevel = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    _argIndex = 3;
    _statement.bindLong(_argIndex, hierarchyLevel);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final List<MBookHierarchyRoomEntity> _result = new ArrayList<MBookHierarchyRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MBookHierarchyRoomEntity _item;
        _item = new MBookHierarchyRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _item.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getHierarchyCountByLevel(String workOrderId, int hierarchyLevel) {
    final String _sql = "SELECT COUNT(*) FROM mbookHierarcy WHERE workOrderId = ? AND hierarchyLevel = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, hierarchyLevel);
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
  public List<MBookHierarchyRoomEntity> getHierarchyByOrderAndLevel(String workOrderId,
      int hierarchyOrder, int hierarchyLevel) {
    final String _sql = "SELECT * FROM mbookHierarcy WHERE workOrderId = ? AND hierarchyOrder = ? AND hierarchyLevel = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, hierarchyOrder);
    _argIndex = 3;
    _statement.bindLong(_argIndex, hierarchyLevel);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final List<MBookHierarchyRoomEntity> _result = new ArrayList<MBookHierarchyRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MBookHierarchyRoomEntity _item;
        _item = new MBookHierarchyRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _item.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<MBookHierarchyRoomEntity> getHierarchiesByWorkOrderAndEmployee(String workOrderId,
      String employeeId) {
    final String _sql = "SELECT * FROM mbookHierarcy WHERE workOrderId = ? AND employeeDesignationId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    _argIndex = 2;
    if (employeeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, employeeId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfHierarchyLevel = _cursor.getColumnIndexOrThrow("hierarchyLevel");
      final int _cursorIndexOfMbookReferenceNumber = _cursor.getColumnIndexOrThrow("mbookReferenceNumber");
      final int _cursorIndexOfHierarchyOrder = _cursor.getColumnIndexOrThrow("hierarchyOrder");
      final List<MBookHierarchyRoomEntity> _result = new ArrayList<MBookHierarchyRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final MBookHierarchyRoomEntity _item;
        _item = new MBookHierarchyRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpWorkOrderId;
        _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
        _item.setWorkOrderId(_tmpWorkOrderId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _item.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final int _tmpHierarchyLevel;
        _tmpHierarchyLevel = _cursor.getInt(_cursorIndexOfHierarchyLevel);
        _item.setHierarchyLevel(_tmpHierarchyLevel);
        final String _tmpMbookReferenceNumber;
        _tmpMbookReferenceNumber = _cursor.getString(_cursorIndexOfMbookReferenceNumber);
        _item.setMbookReferenceNumber(_tmpMbookReferenceNumber);
        final int _tmpHierarchyOrder;
        _tmpHierarchyOrder = _cursor.getInt(_cursorIndexOfHierarchyOrder);
        _item.setHierarchyOrder(_tmpHierarchyOrder);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Long countByWorkOrderId(String workOrderId) {
    final String _sql = "SELECT COUNT(*) FROM mbookHierarcy WHERE workOrderId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (workOrderId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, workOrderId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final Long _result;
      if(_cursor.moveToFirst()) {
        final Long _tmp;
        if (_cursor.isNull(0)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(0);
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
}
