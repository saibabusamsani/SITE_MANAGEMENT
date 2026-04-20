package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class RequisitionDAORoom_Impl implements RequisitionDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfRequisitionRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfUpdateInceptionStatus;

  public RequisitionDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRequisitionRoomEntity = new EntityInsertionAdapter<RequisitionRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `requisition`(`_id`,`ulbCode`,`requisitionDate`,`memoNumber`,`clientName`,`ulbName`,`winCode`,`workName`,`isInceptionCreated`,`mainCategory`,`scheme`,`schemeCode`,`fileNumber`,`requisitionDescription`,`typeOfWorks`,`department`,`recommendedBy`,`natureOfWork`,`ward`,`areas`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, RequisitionRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getUlbCode() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getUlbCode());
        }
        stmt.bindLong(3, value.getRequisitionDate());
        if (value.getMemoNumber() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getMemoNumber());
        }
        if (value.getClientName() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getClientName());
        }
        if (value.getUlbName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getUlbName());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getWinCode());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getWorkName());
        }
        stmt.bindLong(9, value.getIsInceptionCreated());
        if (value.getMainCategory() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getMainCategory());
        }
        if (value.getScheme() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getScheme());
        }
        if (value.getSchemeCode() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getSchemeCode());
        }
        if (value.getFileNumber() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getFileNumber());
        }
        if (value.getRequisitionDescription() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getRequisitionDescription());
        }
        if (value.getTypeOfWorks() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getTypeOfWorks());
        }
        if (value.getDepartment() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getDepartment());
        }
        if (value.getRecommendedBy() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getRecommendedBy());
        }
        if (value.getNatureOfWork() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getNatureOfWork());
        }
        if (value.getWard() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getWard());
        }
        if (value.getAreas() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getAreas());
        }
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM requisition";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateInceptionStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE requisition SET isInceptionCreated = ? WHERE winCode = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<RequisitionRoomEntity> requisitions) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfRequisitionRoomEntity.insert(requisitions);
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
  public void updateInceptionStatus(String winCode, int isInceptionCreated) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateInceptionStatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, isInceptionCreated);
      _argIndex = 2;
      if (winCode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, winCode);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateInceptionStatus.release(_stmt);
    }
  }

  @Override
  public List<RequisitionRoomEntity> loadRequisitionsByWorkIds(List<String> workIds) {
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM requisition WHERE winCode IN (");
    final int _inputSize = workIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(") ORDER BY requisitionDate DESC");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : workIds) {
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
      final int _cursorIndexOfUlbCode = _cursor.getColumnIndexOrThrow("ulbCode");
      final int _cursorIndexOfRequisitionDate = _cursor.getColumnIndexOrThrow("requisitionDate");
      final int _cursorIndexOfMemoNumber = _cursor.getColumnIndexOrThrow("memoNumber");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfIsInceptionCreated = _cursor.getColumnIndexOrThrow("isInceptionCreated");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfRequisitionDescription = _cursor.getColumnIndexOrThrow("requisitionDescription");
      final int _cursorIndexOfTypeOfWorks = _cursor.getColumnIndexOrThrow("typeOfWorks");
      final int _cursorIndexOfDepartment = _cursor.getColumnIndexOrThrow("department");
      final int _cursorIndexOfRecommendedBy = _cursor.getColumnIndexOrThrow("recommendedBy");
      final int _cursorIndexOfNatureOfWork = _cursor.getColumnIndexOrThrow("natureOfWork");
      final int _cursorIndexOfWard = _cursor.getColumnIndexOrThrow("ward");
      final int _cursorIndexOfAreas = _cursor.getColumnIndexOrThrow("areas");
      final List<RequisitionRoomEntity> _result = new ArrayList<RequisitionRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final RequisitionRoomEntity _item_1;
        _item_1 = new RequisitionRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item_1.setId(_tmpId);
        final String _tmpUlbCode;
        _tmpUlbCode = _cursor.getString(_cursorIndexOfUlbCode);
        _item_1.setUlbCode(_tmpUlbCode);
        final long _tmpRequisitionDate;
        _tmpRequisitionDate = _cursor.getLong(_cursorIndexOfRequisitionDate);
        _item_1.setRequisitionDate(_tmpRequisitionDate);
        final String _tmpMemoNumber;
        _tmpMemoNumber = _cursor.getString(_cursorIndexOfMemoNumber);
        _item_1.setMemoNumber(_tmpMemoNumber);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _item_1.setClientName(_tmpClientName);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _item_1.setUlbName(_tmpUlbName);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item_1.setWinCode(_tmpWinCode);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item_1.setWorkName(_tmpWorkName);
        final int _tmpIsInceptionCreated;
        _tmpIsInceptionCreated = _cursor.getInt(_cursorIndexOfIsInceptionCreated);
        _item_1.setIsInceptionCreated(_tmpIsInceptionCreated);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item_1.setMainCategory(_tmpMainCategory);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item_1.setScheme(_tmpScheme);
        final String _tmpSchemeCode;
        _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
        _item_1.setSchemeCode(_tmpSchemeCode);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item_1.setFileNumber(_tmpFileNumber);
        final String _tmpRequisitionDescription;
        _tmpRequisitionDescription = _cursor.getString(_cursorIndexOfRequisitionDescription);
        _item_1.setRequisitionDescription(_tmpRequisitionDescription);
        final String _tmpTypeOfWorks;
        _tmpTypeOfWorks = _cursor.getString(_cursorIndexOfTypeOfWorks);
        _item_1.setTypeOfWorks(_tmpTypeOfWorks);
        final String _tmpDepartment;
        _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
        _item_1.setDepartment(_tmpDepartment);
        final String _tmpRecommendedBy;
        _tmpRecommendedBy = _cursor.getString(_cursorIndexOfRecommendedBy);
        _item_1.setRecommendedBy(_tmpRecommendedBy);
        final String _tmpNatureOfWork;
        _tmpNatureOfWork = _cursor.getString(_cursorIndexOfNatureOfWork);
        _item_1.setNatureOfWork(_tmpNatureOfWork);
        final String _tmpWard;
        _tmpWard = _cursor.getString(_cursorIndexOfWard);
        _item_1.setWard(_tmpWard);
        final String _tmpAreas;
        _tmpAreas = _cursor.getString(_cursorIndexOfAreas);
        _item_1.setAreas(_tmpAreas);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
