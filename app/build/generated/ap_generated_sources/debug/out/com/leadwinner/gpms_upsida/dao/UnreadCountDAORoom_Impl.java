package com.leadwinner.gpms_upsida.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

@SuppressWarnings("unchecked")
public final class UnreadCountDAORoom_Impl implements UnreadCountDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfUnreadCountForAllEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfUnreadCountForAllEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateUnreadCountEstimates;

  private final SharedSQLiteStatement __preparedStmtOfDecrementLOACount;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public UnreadCountDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUnreadCountForAllEntity = new EntityInsertionAdapter<UnreadCountForAllEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `unreadCountAll`(`_id`,`employeeDesignationId`,`unreadEstimatesCount`,`unreadDetailedEstimatesCount`,`unreadProcurementsCount`,`unreadTsnCount`,`unreadAsnCount`,`unreadAuthorityCount`,`toBeGeneratedLOACount`,`unreadTESCount`,`unreadFBCount`,`unreadNominationCount`,`inprinciplesCount`,`asnOrGOsCount`,`loaCount`,`woCount`,`unreadRequisitionCount`,`inceptionCount`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UnreadCountForAllEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getEmployeeDesignationId());
        }
        stmt.bindLong(3, value.getUnreadEstimatesCount());
        stmt.bindLong(4, value.getUnreadDetailedEstimatesCount());
        stmt.bindLong(5, value.getUnreadProcurementsCount());
        stmt.bindLong(6, value.getUnreadTsnCount());
        stmt.bindLong(7, value.getUnreadAsnCount());
        stmt.bindLong(8, value.getUnreadAuthorityCount());
        stmt.bindLong(9, value.getToBeGeneratedLOACount());
        stmt.bindLong(10, value.getUnreadTESCount());
        stmt.bindLong(11, value.getUnreadFBCount());
        stmt.bindLong(12, value.getUnreadNominationCount());
        stmt.bindLong(13, value.getInprinciplesCount());
        stmt.bindLong(14, value.getAsnOrGOsCount());
        stmt.bindLong(15, value.getLoaCount());
        stmt.bindLong(16, value.getWoCount());
        stmt.bindLong(17, value.getUnreadRequisitionCount());
        stmt.bindLong(18, value.getInceptionCount());
      }
    };
    this.__updateAdapterOfUnreadCountForAllEntity = new EntityDeletionOrUpdateAdapter<UnreadCountForAllEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `unreadCountAll` SET `_id` = ?,`employeeDesignationId` = ?,`unreadEstimatesCount` = ?,`unreadDetailedEstimatesCount` = ?,`unreadProcurementsCount` = ?,`unreadTsnCount` = ?,`unreadAsnCount` = ?,`unreadAuthorityCount` = ?,`toBeGeneratedLOACount` = ?,`unreadTESCount` = ?,`unreadFBCount` = ?,`unreadNominationCount` = ?,`inprinciplesCount` = ?,`asnOrGOsCount` = ?,`loaCount` = ?,`woCount` = ?,`unreadRequisitionCount` = ?,`inceptionCount` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UnreadCountForAllEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getEmployeeDesignationId());
        }
        stmt.bindLong(3, value.getUnreadEstimatesCount());
        stmt.bindLong(4, value.getUnreadDetailedEstimatesCount());
        stmt.bindLong(5, value.getUnreadProcurementsCount());
        stmt.bindLong(6, value.getUnreadTsnCount());
        stmt.bindLong(7, value.getUnreadAsnCount());
        stmt.bindLong(8, value.getUnreadAuthorityCount());
        stmt.bindLong(9, value.getToBeGeneratedLOACount());
        stmt.bindLong(10, value.getUnreadTESCount());
        stmt.bindLong(11, value.getUnreadFBCount());
        stmt.bindLong(12, value.getUnreadNominationCount());
        stmt.bindLong(13, value.getInprinciplesCount());
        stmt.bindLong(14, value.getAsnOrGOsCount());
        stmt.bindLong(15, value.getLoaCount());
        stmt.bindLong(16, value.getWoCount());
        stmt.bindLong(17, value.getUnreadRequisitionCount());
        stmt.bindLong(18, value.getInceptionCount());
        stmt.bindLong(19, value.getId());
      }
    };
    this.__preparedStmtOfUpdateUnreadCountEstimates = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE unreadCountAll SET unreadEstimatesCount = ? WHERE employeeDesignationId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDecrementLOACount = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE unreadCountAll SET toBeGeneratedLOACount = toBeGeneratedLOACount - 1 WHERE employeeDesignationId = ? AND toBeGeneratedLOACount > 0";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM unreadCountAll";
        return _query;
      }
    };
  }

  @Override
  public void insert(UnreadCountForAllEntity entity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfUnreadCountForAllEntity.insert(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<UnreadCountForAllEntity> entities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfUnreadCountForAllEntity.insert(entities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(UnreadCountForAllEntity entity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfUnreadCountForAllEntity.handle(entity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateUnreadCountEstimates(String designationId, int count) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateUnreadCountEstimates.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, count);
      _argIndex = 2;
      if (designationId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, designationId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateUnreadCountEstimates.release(_stmt);
    }
  }

  @Override
  public void decrementLOACount(String designationId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDecrementLOACount.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (designationId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, designationId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDecrementLOACount.release(_stmt);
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
  public UnreadCountForAllEntity getUnreadCount(String designationId) {
    final String _sql = "SELECT * FROM unreadCountAll WHERE employeeDesignationId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (designationId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, designationId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfUnreadEstimatesCount = _cursor.getColumnIndexOrThrow("unreadEstimatesCount");
      final int _cursorIndexOfUnreadDetailedEstimatesCount = _cursor.getColumnIndexOrThrow("unreadDetailedEstimatesCount");
      final int _cursorIndexOfUnreadProcurementsCount = _cursor.getColumnIndexOrThrow("unreadProcurementsCount");
      final int _cursorIndexOfUnreadTsnCount = _cursor.getColumnIndexOrThrow("unreadTsnCount");
      final int _cursorIndexOfUnreadAsnCount = _cursor.getColumnIndexOrThrow("unreadAsnCount");
      final int _cursorIndexOfUnreadAuthorityCount = _cursor.getColumnIndexOrThrow("unreadAuthorityCount");
      final int _cursorIndexOfToBeGeneratedLOACount = _cursor.getColumnIndexOrThrow("toBeGeneratedLOACount");
      final int _cursorIndexOfUnreadTESCount = _cursor.getColumnIndexOrThrow("unreadTESCount");
      final int _cursorIndexOfUnreadFBCount = _cursor.getColumnIndexOrThrow("unreadFBCount");
      final int _cursorIndexOfUnreadNominationCount = _cursor.getColumnIndexOrThrow("unreadNominationCount");
      final int _cursorIndexOfInprinciplesCount = _cursor.getColumnIndexOrThrow("inprinciplesCount");
      final int _cursorIndexOfAsnOrGOsCount = _cursor.getColumnIndexOrThrow("asnOrGOsCount");
      final int _cursorIndexOfLoaCount = _cursor.getColumnIndexOrThrow("loaCount");
      final int _cursorIndexOfWoCount = _cursor.getColumnIndexOrThrow("woCount");
      final int _cursorIndexOfUnreadRequisitionCount = _cursor.getColumnIndexOrThrow("unreadRequisitionCount");
      final int _cursorIndexOfInceptionCount = _cursor.getColumnIndexOrThrow("inceptionCount");
      final UnreadCountForAllEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new UnreadCountForAllEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _result.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final int _tmpUnreadEstimatesCount;
        _tmpUnreadEstimatesCount = _cursor.getInt(_cursorIndexOfUnreadEstimatesCount);
        _result.setUnreadEstimatesCount(_tmpUnreadEstimatesCount);
        final int _tmpUnreadDetailedEstimatesCount;
        _tmpUnreadDetailedEstimatesCount = _cursor.getInt(_cursorIndexOfUnreadDetailedEstimatesCount);
        _result.setUnreadDetailedEstimatesCount(_tmpUnreadDetailedEstimatesCount);
        final int _tmpUnreadProcurementsCount;
        _tmpUnreadProcurementsCount = _cursor.getInt(_cursorIndexOfUnreadProcurementsCount);
        _result.setUnreadProcurementsCount(_tmpUnreadProcurementsCount);
        final int _tmpUnreadTsnCount;
        _tmpUnreadTsnCount = _cursor.getInt(_cursorIndexOfUnreadTsnCount);
        _result.setUnreadTsnCount(_tmpUnreadTsnCount);
        final int _tmpUnreadAsnCount;
        _tmpUnreadAsnCount = _cursor.getInt(_cursorIndexOfUnreadAsnCount);
        _result.setUnreadAsnCount(_tmpUnreadAsnCount);
        final int _tmpUnreadAuthorityCount;
        _tmpUnreadAuthorityCount = _cursor.getInt(_cursorIndexOfUnreadAuthorityCount);
        _result.setUnreadAuthorityCount(_tmpUnreadAuthorityCount);
        final int _tmpToBeGeneratedLOACount;
        _tmpToBeGeneratedLOACount = _cursor.getInt(_cursorIndexOfToBeGeneratedLOACount);
        _result.setToBeGeneratedLOACount(_tmpToBeGeneratedLOACount);
        final int _tmpUnreadTESCount;
        _tmpUnreadTESCount = _cursor.getInt(_cursorIndexOfUnreadTESCount);
        _result.setUnreadTESCount(_tmpUnreadTESCount);
        final int _tmpUnreadFBCount;
        _tmpUnreadFBCount = _cursor.getInt(_cursorIndexOfUnreadFBCount);
        _result.setUnreadFBCount(_tmpUnreadFBCount);
        final int _tmpUnreadNominationCount;
        _tmpUnreadNominationCount = _cursor.getInt(_cursorIndexOfUnreadNominationCount);
        _result.setUnreadNominationCount(_tmpUnreadNominationCount);
        final int _tmpInprinciplesCount;
        _tmpInprinciplesCount = _cursor.getInt(_cursorIndexOfInprinciplesCount);
        _result.setInprinciplesCount(_tmpInprinciplesCount);
        final int _tmpAsnOrGOsCount;
        _tmpAsnOrGOsCount = _cursor.getInt(_cursorIndexOfAsnOrGOsCount);
        _result.setAsnOrGOsCount(_tmpAsnOrGOsCount);
        final int _tmpLoaCount;
        _tmpLoaCount = _cursor.getInt(_cursorIndexOfLoaCount);
        _result.setLoaCount(_tmpLoaCount);
        final int _tmpWoCount;
        _tmpWoCount = _cursor.getInt(_cursorIndexOfWoCount);
        _result.setWoCount(_tmpWoCount);
        final int _tmpUnreadRequisitionCount;
        _tmpUnreadRequisitionCount = _cursor.getInt(_cursorIndexOfUnreadRequisitionCount);
        _result.setUnreadRequisitionCount(_tmpUnreadRequisitionCount);
        final int _tmpInceptionCount;
        _tmpInceptionCount = _cursor.getInt(_cursorIndexOfInceptionCount);
        _result.setInceptionCount(_tmpInceptionCount);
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
