package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class ULBDAORoom_Impl implements ULBDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfULBEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfULBEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTotalWorkCount;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public ULBDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfULBEntity = new EntityInsertionAdapter<ULBEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `ulbEmpDesignation`(`_id`,`ulbId`,`specialType`,`employeeDesignationId`,`empUlbDesignationId`,`employeeId`,`designationId`,`hasAERole`,`designationName`,`designationAcronym`,`ulbCode`,`ulbName`,`ulbGradeId`,`ulbMagnitude`,`ulbGradeName`,`districtName`,`noOfWorksInProgress`,`totalWorks`,`activeStatus`,`fromDate`,`toDate`,`latitude`,`longitude`,`percentage`,`numberOfWards`,`numberOfWorks`,`boundaryLatLng`,`name`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ULBEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getUlbId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getUlbId());
        }
        stmt.bindLong(3, value.getSpecialType());
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getEmployeeDesignationId());
        }
        if (value.getEmpUlbDesignationId() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEmpUlbDesignationId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        stmt.bindLong(7, value.getDesignationId());
        stmt.bindLong(8, value.getHasAERole());
        if (value.getDesignationName() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getDesignationName());
        }
        if (value.getDesignationAcronym() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getDesignationAcronym());
        }
        if (value.getUlbCode() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getUlbCode());
        }
        if (value.getUlbName() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getUlbName());
        }
        stmt.bindLong(13, value.getUlbGradeId());
        if (value.getUlbMagnitude() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getUlbMagnitude());
        }
        if (value.getUlbGradeName() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getUlbGradeName());
        }
        if (value.getDistrictName() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getDistrictName());
        }
        stmt.bindLong(17, value.getNoOfWorksInProgress());
        stmt.bindLong(18, value.getTotalWorks());
        final int _tmp;
        _tmp = value.isActiveStatus() ? 1 : 0;
        stmt.bindLong(19, _tmp);
        stmt.bindLong(20, value.getFromDate());
        stmt.bindLong(21, value.getToDate());
        if (value.getLatitude() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getLatitude());
        }
        if (value.getLongitude() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getLongitude());
        }
        stmt.bindDouble(24, value.getPercentage());
        stmt.bindLong(25, value.getNumberOfWards());
        stmt.bindLong(26, value.getNumberOfWorks());
        if (value.getBoundaryLatLng() == null) {
          stmt.bindNull(27);
        } else {
          stmt.bindString(27, value.getBoundaryLatLng());
        }
        if (value.getName() == null) {
          stmt.bindNull(28);
        } else {
          stmt.bindString(28, value.getName());
        }
      }
    };
    this.__updateAdapterOfULBEntity = new EntityDeletionOrUpdateAdapter<ULBEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `ulbEmpDesignation` SET `_id` = ?,`ulbId` = ?,`specialType` = ?,`employeeDesignationId` = ?,`empUlbDesignationId` = ?,`employeeId` = ?,`designationId` = ?,`hasAERole` = ?,`designationName` = ?,`designationAcronym` = ?,`ulbCode` = ?,`ulbName` = ?,`ulbGradeId` = ?,`ulbMagnitude` = ?,`ulbGradeName` = ?,`districtName` = ?,`noOfWorksInProgress` = ?,`totalWorks` = ?,`activeStatus` = ?,`fromDate` = ?,`toDate` = ?,`latitude` = ?,`longitude` = ?,`percentage` = ?,`numberOfWards` = ?,`numberOfWorks` = ?,`boundaryLatLng` = ?,`name` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ULBEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getUlbId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getUlbId());
        }
        stmt.bindLong(3, value.getSpecialType());
        if (value.getEmployeeDesignationId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getEmployeeDesignationId());
        }
        if (value.getEmpUlbDesignationId() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEmpUlbDesignationId());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        stmt.bindLong(7, value.getDesignationId());
        stmt.bindLong(8, value.getHasAERole());
        if (value.getDesignationName() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getDesignationName());
        }
        if (value.getDesignationAcronym() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getDesignationAcronym());
        }
        if (value.getUlbCode() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getUlbCode());
        }
        if (value.getUlbName() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getUlbName());
        }
        stmt.bindLong(13, value.getUlbGradeId());
        if (value.getUlbMagnitude() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getUlbMagnitude());
        }
        if (value.getUlbGradeName() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getUlbGradeName());
        }
        if (value.getDistrictName() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getDistrictName());
        }
        stmt.bindLong(17, value.getNoOfWorksInProgress());
        stmt.bindLong(18, value.getTotalWorks());
        final int _tmp;
        _tmp = value.isActiveStatus() ? 1 : 0;
        stmt.bindLong(19, _tmp);
        stmt.bindLong(20, value.getFromDate());
        stmt.bindLong(21, value.getToDate());
        if (value.getLatitude() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getLatitude());
        }
        if (value.getLongitude() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getLongitude());
        }
        stmt.bindDouble(24, value.getPercentage());
        stmt.bindLong(25, value.getNumberOfWards());
        stmt.bindLong(26, value.getNumberOfWorks());
        if (value.getBoundaryLatLng() == null) {
          stmt.bindNull(27);
        } else {
          stmt.bindString(27, value.getBoundaryLatLng());
        }
        if (value.getName() == null) {
          stmt.bindNull(28);
        } else {
          stmt.bindString(28, value.getName());
        }
        stmt.bindLong(29, value.getId());
      }
    };
    this.__preparedStmtOfUpdateTotalWorkCount = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE ulbEmpDesignation SET totalWorks = ?  WHERE employeeDesignationId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM ulbEmpDesignation";
        return _query;
      }
    };
  }

  @Override
  public long insert(ULBEntity ulbEntity) {
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfULBEntity.insertAndReturnId(ulbEntity);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(ULBEntity ulbEntity) {
    __db.beginTransaction();
    try {
      __updateAdapterOfULBEntity.handle(ulbEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateTotalWorkCount(int totalWorks, String designationId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTotalWorkCount.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, totalWorks);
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
      __preparedStmtOfUpdateTotalWorkCount.release(_stmt);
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
  public int countByEmpUlbDesignationId(String designationId) {
    final String _sql = "SELECT COUNT(*) FROM ulbEmpDesignation WHERE employeeDesignationId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (designationId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, designationId);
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
  public List<ULBEntity> loadAllULBs() {
    final String _sql = "SELECT * FROM ulbEmpDesignation";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfSpecialType = _cursor.getColumnIndexOrThrow("specialType");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfEmpUlbDesignationId = _cursor.getColumnIndexOrThrow("empUlbDesignationId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfDesignationId = _cursor.getColumnIndexOrThrow("designationId");
      final int _cursorIndexOfHasAERole = _cursor.getColumnIndexOrThrow("hasAERole");
      final int _cursorIndexOfDesignationName = _cursor.getColumnIndexOrThrow("designationName");
      final int _cursorIndexOfDesignationAcronym = _cursor.getColumnIndexOrThrow("designationAcronym");
      final int _cursorIndexOfUlbCode = _cursor.getColumnIndexOrThrow("ulbCode");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfUlbGradeId = _cursor.getColumnIndexOrThrow("ulbGradeId");
      final int _cursorIndexOfUlbMagnitude = _cursor.getColumnIndexOrThrow("ulbMagnitude");
      final int _cursorIndexOfUlbGradeName = _cursor.getColumnIndexOrThrow("ulbGradeName");
      final int _cursorIndexOfDistrictName = _cursor.getColumnIndexOrThrow("districtName");
      final int _cursorIndexOfNoOfWorksInProgress = _cursor.getColumnIndexOrThrow("noOfWorksInProgress");
      final int _cursorIndexOfTotalWorks = _cursor.getColumnIndexOrThrow("totalWorks");
      final int _cursorIndexOfActiveStatus = _cursor.getColumnIndexOrThrow("activeStatus");
      final int _cursorIndexOfFromDate = _cursor.getColumnIndexOrThrow("fromDate");
      final int _cursorIndexOfToDate = _cursor.getColumnIndexOrThrow("toDate");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfPercentage = _cursor.getColumnIndexOrThrow("percentage");
      final int _cursorIndexOfNumberOfWards = _cursor.getColumnIndexOrThrow("numberOfWards");
      final int _cursorIndexOfNumberOfWorks = _cursor.getColumnIndexOrThrow("numberOfWorks");
      final int _cursorIndexOfBoundaryLatLng = _cursor.getColumnIndexOrThrow("boundaryLatLng");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final List<ULBEntity> _result = new ArrayList<ULBEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final ULBEntity _item;
        _item = new ULBEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final int _tmpSpecialType;
        _tmpSpecialType = _cursor.getInt(_cursorIndexOfSpecialType);
        _item.setSpecialType(_tmpSpecialType);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _item.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final String _tmpEmpUlbDesignationId;
        _tmpEmpUlbDesignationId = _cursor.getString(_cursorIndexOfEmpUlbDesignationId);
        _item.setEmpUlbDesignationId(_tmpEmpUlbDesignationId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final int _tmpDesignationId;
        _tmpDesignationId = _cursor.getInt(_cursorIndexOfDesignationId);
        _item.setDesignationId(_tmpDesignationId);
        final int _tmpHasAERole;
        _tmpHasAERole = _cursor.getInt(_cursorIndexOfHasAERole);
        _item.setHasAERole(_tmpHasAERole);
        final String _tmpDesignationName;
        _tmpDesignationName = _cursor.getString(_cursorIndexOfDesignationName);
        _item.setDesignationName(_tmpDesignationName);
        final String _tmpDesignationAcronym;
        _tmpDesignationAcronym = _cursor.getString(_cursorIndexOfDesignationAcronym);
        _item.setDesignationAcronym(_tmpDesignationAcronym);
        final String _tmpUlbCode;
        _tmpUlbCode = _cursor.getString(_cursorIndexOfUlbCode);
        _item.setUlbCode(_tmpUlbCode);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _item.setUlbName(_tmpUlbName);
        final int _tmpUlbGradeId;
        _tmpUlbGradeId = _cursor.getInt(_cursorIndexOfUlbGradeId);
        _item.setUlbGradeId(_tmpUlbGradeId);
        final String _tmpUlbMagnitude;
        _tmpUlbMagnitude = _cursor.getString(_cursorIndexOfUlbMagnitude);
        _item.setUlbMagnitude(_tmpUlbMagnitude);
        final String _tmpUlbGradeName;
        _tmpUlbGradeName = _cursor.getString(_cursorIndexOfUlbGradeName);
        _item.setUlbGradeName(_tmpUlbGradeName);
        final String _tmpDistrictName;
        _tmpDistrictName = _cursor.getString(_cursorIndexOfDistrictName);
        _item.setDistrictName(_tmpDistrictName);
        final int _tmpNoOfWorksInProgress;
        _tmpNoOfWorksInProgress = _cursor.getInt(_cursorIndexOfNoOfWorksInProgress);
        _item.setNoOfWorksInProgress(_tmpNoOfWorksInProgress);
        final int _tmpTotalWorks;
        _tmpTotalWorks = _cursor.getInt(_cursorIndexOfTotalWorks);
        _item.setTotalWorks(_tmpTotalWorks);
        final boolean _tmpActiveStatus;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfActiveStatus);
        _tmpActiveStatus = _tmp != 0;
        _item.setActiveStatus(_tmpActiveStatus);
        final long _tmpFromDate;
        _tmpFromDate = _cursor.getLong(_cursorIndexOfFromDate);
        _item.setFromDate(_tmpFromDate);
        final long _tmpToDate;
        _tmpToDate = _cursor.getLong(_cursorIndexOfToDate);
        _item.setToDate(_tmpToDate);
        final String _tmpLatitude;
        _tmpLatitude = _cursor.getString(_cursorIndexOfLatitude);
        _item.setLatitude(_tmpLatitude);
        final String _tmpLongitude;
        _tmpLongitude = _cursor.getString(_cursorIndexOfLongitude);
        _item.setLongitude(_tmpLongitude);
        final double _tmpPercentage;
        _tmpPercentage = _cursor.getDouble(_cursorIndexOfPercentage);
        _item.setPercentage(_tmpPercentage);
        final int _tmpNumberOfWards;
        _tmpNumberOfWards = _cursor.getInt(_cursorIndexOfNumberOfWards);
        _item.setNumberOfWards(_tmpNumberOfWards);
        final int _tmpNumberOfWorks;
        _tmpNumberOfWorks = _cursor.getInt(_cursorIndexOfNumberOfWorks);
        _item.setNumberOfWorks(_tmpNumberOfWorks);
        final String _tmpBoundaryLatLng;
        _tmpBoundaryLatLng = _cursor.getString(_cursorIndexOfBoundaryLatLng);
        _item.setBoundaryLatLng(_tmpBoundaryLatLng);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public ULBEntity getULBByCode(String ulbId) {
    final String _sql = "SELECT * FROM ulbEmpDesignation WHERE ulbCode = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (ulbId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, ulbId);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfSpecialType = _cursor.getColumnIndexOrThrow("specialType");
      final int _cursorIndexOfEmployeeDesignationId = _cursor.getColumnIndexOrThrow("employeeDesignationId");
      final int _cursorIndexOfEmpUlbDesignationId = _cursor.getColumnIndexOrThrow("empUlbDesignationId");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfDesignationId = _cursor.getColumnIndexOrThrow("designationId");
      final int _cursorIndexOfHasAERole = _cursor.getColumnIndexOrThrow("hasAERole");
      final int _cursorIndexOfDesignationName = _cursor.getColumnIndexOrThrow("designationName");
      final int _cursorIndexOfDesignationAcronym = _cursor.getColumnIndexOrThrow("designationAcronym");
      final int _cursorIndexOfUlbCode = _cursor.getColumnIndexOrThrow("ulbCode");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfUlbGradeId = _cursor.getColumnIndexOrThrow("ulbGradeId");
      final int _cursorIndexOfUlbMagnitude = _cursor.getColumnIndexOrThrow("ulbMagnitude");
      final int _cursorIndexOfUlbGradeName = _cursor.getColumnIndexOrThrow("ulbGradeName");
      final int _cursorIndexOfDistrictName = _cursor.getColumnIndexOrThrow("districtName");
      final int _cursorIndexOfNoOfWorksInProgress = _cursor.getColumnIndexOrThrow("noOfWorksInProgress");
      final int _cursorIndexOfTotalWorks = _cursor.getColumnIndexOrThrow("totalWorks");
      final int _cursorIndexOfActiveStatus = _cursor.getColumnIndexOrThrow("activeStatus");
      final int _cursorIndexOfFromDate = _cursor.getColumnIndexOrThrow("fromDate");
      final int _cursorIndexOfToDate = _cursor.getColumnIndexOrThrow("toDate");
      final int _cursorIndexOfLatitude = _cursor.getColumnIndexOrThrow("latitude");
      final int _cursorIndexOfLongitude = _cursor.getColumnIndexOrThrow("longitude");
      final int _cursorIndexOfPercentage = _cursor.getColumnIndexOrThrow("percentage");
      final int _cursorIndexOfNumberOfWards = _cursor.getColumnIndexOrThrow("numberOfWards");
      final int _cursorIndexOfNumberOfWorks = _cursor.getColumnIndexOrThrow("numberOfWorks");
      final int _cursorIndexOfBoundaryLatLng = _cursor.getColumnIndexOrThrow("boundaryLatLng");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final ULBEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new ULBEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _result.setUlbId(_tmpUlbId);
        final int _tmpSpecialType;
        _tmpSpecialType = _cursor.getInt(_cursorIndexOfSpecialType);
        _result.setSpecialType(_tmpSpecialType);
        final String _tmpEmployeeDesignationId;
        _tmpEmployeeDesignationId = _cursor.getString(_cursorIndexOfEmployeeDesignationId);
        _result.setEmployeeDesignationId(_tmpEmployeeDesignationId);
        final String _tmpEmpUlbDesignationId;
        _tmpEmpUlbDesignationId = _cursor.getString(_cursorIndexOfEmpUlbDesignationId);
        _result.setEmpUlbDesignationId(_tmpEmpUlbDesignationId);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final int _tmpDesignationId;
        _tmpDesignationId = _cursor.getInt(_cursorIndexOfDesignationId);
        _result.setDesignationId(_tmpDesignationId);
        final int _tmpHasAERole;
        _tmpHasAERole = _cursor.getInt(_cursorIndexOfHasAERole);
        _result.setHasAERole(_tmpHasAERole);
        final String _tmpDesignationName;
        _tmpDesignationName = _cursor.getString(_cursorIndexOfDesignationName);
        _result.setDesignationName(_tmpDesignationName);
        final String _tmpDesignationAcronym;
        _tmpDesignationAcronym = _cursor.getString(_cursorIndexOfDesignationAcronym);
        _result.setDesignationAcronym(_tmpDesignationAcronym);
        final String _tmpUlbCode;
        _tmpUlbCode = _cursor.getString(_cursorIndexOfUlbCode);
        _result.setUlbCode(_tmpUlbCode);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _result.setUlbName(_tmpUlbName);
        final int _tmpUlbGradeId;
        _tmpUlbGradeId = _cursor.getInt(_cursorIndexOfUlbGradeId);
        _result.setUlbGradeId(_tmpUlbGradeId);
        final String _tmpUlbMagnitude;
        _tmpUlbMagnitude = _cursor.getString(_cursorIndexOfUlbMagnitude);
        _result.setUlbMagnitude(_tmpUlbMagnitude);
        final String _tmpUlbGradeName;
        _tmpUlbGradeName = _cursor.getString(_cursorIndexOfUlbGradeName);
        _result.setUlbGradeName(_tmpUlbGradeName);
        final String _tmpDistrictName;
        _tmpDistrictName = _cursor.getString(_cursorIndexOfDistrictName);
        _result.setDistrictName(_tmpDistrictName);
        final int _tmpNoOfWorksInProgress;
        _tmpNoOfWorksInProgress = _cursor.getInt(_cursorIndexOfNoOfWorksInProgress);
        _result.setNoOfWorksInProgress(_tmpNoOfWorksInProgress);
        final int _tmpTotalWorks;
        _tmpTotalWorks = _cursor.getInt(_cursorIndexOfTotalWorks);
        _result.setTotalWorks(_tmpTotalWorks);
        final boolean _tmpActiveStatus;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfActiveStatus);
        _tmpActiveStatus = _tmp != 0;
        _result.setActiveStatus(_tmpActiveStatus);
        final long _tmpFromDate;
        _tmpFromDate = _cursor.getLong(_cursorIndexOfFromDate);
        _result.setFromDate(_tmpFromDate);
        final long _tmpToDate;
        _tmpToDate = _cursor.getLong(_cursorIndexOfToDate);
        _result.setToDate(_tmpToDate);
        final String _tmpLatitude;
        _tmpLatitude = _cursor.getString(_cursorIndexOfLatitude);
        _result.setLatitude(_tmpLatitude);
        final String _tmpLongitude;
        _tmpLongitude = _cursor.getString(_cursorIndexOfLongitude);
        _result.setLongitude(_tmpLongitude);
        final double _tmpPercentage;
        _tmpPercentage = _cursor.getDouble(_cursorIndexOfPercentage);
        _result.setPercentage(_tmpPercentage);
        final int _tmpNumberOfWards;
        _tmpNumberOfWards = _cursor.getInt(_cursorIndexOfNumberOfWards);
        _result.setNumberOfWards(_tmpNumberOfWards);
        final int _tmpNumberOfWorks;
        _tmpNumberOfWorks = _cursor.getInt(_cursorIndexOfNumberOfWorks);
        _result.setNumberOfWorks(_tmpNumberOfWorks);
        final String _tmpBoundaryLatLng;
        _tmpBoundaryLatLng = _cursor.getString(_cursorIndexOfBoundaryLatLng);
        _result.setBoundaryLatLng(_tmpBoundaryLatLng);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _result.setName(_tmpName);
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
