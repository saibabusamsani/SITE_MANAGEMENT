package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.DPREntityHelper;
import com.leadwinner.gpms_upsida.dao.TypeConvetors.ArrayListToStringTypeConvetor;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@SuppressWarnings("unchecked")
public final class FieldReportRoomDAO_Impl implements FieldReportRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfDPRFormEntity;

  private final ArrayListToStringTypeConvetor __arrayListToStringTypeConvetor = new ArrayListToStringTypeConvetor();

  private final EntityInsertionAdapter __insertionAdapterOfDPRImageEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteDprRecords;

  private final SharedSQLiteStatement __preparedStmtOfUpdate;

  public FieldReportRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDPRFormEntity = new EntityInsertionAdapter<DPRFormEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `DPRFormEntity`(`winCodeNumber`,`createdAt`,`modifiedAt`,`workOrderId`,`winCode`,`gpsAddress`,`gpsLocation`,`contractorSignature`,`engineerEmployeeName`,`signature`,`contractorCode`,`dprImages`,`employeeId`,`isFromEngineer`,`dprReferenceNumber`,`dprImagesAsString`,`engineerSignature`,`physicalStatus`,`delayReasons`,`delayReasonsName`,`delayReasonsId`,`dprStatus`,`status`,`comments`,`nextApproverEmployeeId`,`nextApproverEmployeeName`,`nextApproverDesignation`,`createdByEmployeeName`,`createdByEmployeeDesignation`,`contractorName`,`contractorSignatureResult`,`sender`,`workName`,`estimatedAmount`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, DPRFormEntity value) {
        if (value.getWinCodeNumber() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindLong(1, value.getWinCodeNumber());
        }
        stmt.bindLong(2, value.getCreatedAt());
        stmt.bindLong(3, value.getModifiedAt());
        if (value.getWorkOrderId() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getWorkOrderId());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getWinCode());
        }
        if (value.getGpsAddress() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getGpsAddress());
        }
        if (value.getGpsLocation() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getGpsLocation());
        }
        if (value.getContractorSignature() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getContractorSignature());
        }
        if (value.getEngineerEmployeeName() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getEngineerEmployeeName());
        }
        if (value.getSignature() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getSignature());
        }
        if (value.getContractorCode() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getContractorCode());
        }
        final String _tmp;
        _tmp = __arrayListToStringTypeConvetor.getString(value.getDprImages());
        if (_tmp == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, _tmp);
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getEmployeeId());
        }
        final int _tmp_1;
        _tmp_1 = value.isFromEngineer() ? 1 : 0;
        stmt.bindLong(14, _tmp_1);
        if (value.getDprReferenceNumber() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getDprReferenceNumber());
        }
        if (value.getDprImagesAsString() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getDprImagesAsString());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getEngineerSignature());
        }
        if (value.getPhysicalStatus() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getPhysicalStatus());
        }
        if (value.getDelayReasons() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getDelayReasons());
        }
        if (value.getDelayReasonsName() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getDelayReasonsName());
        }
        if (value.getDelayReasonsId() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getDelayReasonsId());
        }
        if (value.getDprStatus() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getDprStatus());
        }
        if (value.getStatus() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getStatus());
        }
        if (value.getComments() == null) {
          stmt.bindNull(24);
        } else {
          stmt.bindString(24, value.getComments());
        }
        if (value.getNextApproverEmployeeId() == null) {
          stmt.bindNull(25);
        } else {
          stmt.bindString(25, value.getNextApproverEmployeeId());
        }
        if (value.getNextApproverEmployeeName() == null) {
          stmt.bindNull(26);
        } else {
          stmt.bindString(26, value.getNextApproverEmployeeName());
        }
        if (value.getNextApproverDesignation() == null) {
          stmt.bindNull(27);
        } else {
          stmt.bindString(27, value.getNextApproverDesignation());
        }
        if (value.getCreatedByEmployeeName() == null) {
          stmt.bindNull(28);
        } else {
          stmt.bindString(28, value.getCreatedByEmployeeName());
        }
        if (value.getCreatedByEmployeeDesignation() == null) {
          stmt.bindNull(29);
        } else {
          stmt.bindString(29, value.getCreatedByEmployeeDesignation());
        }
        if (value.getContractorName() == null) {
          stmt.bindNull(30);
        } else {
          stmt.bindString(30, value.getContractorName());
        }
        if (value.getContractorSignatureResult() == null) {
          stmt.bindNull(31);
        } else {
          stmt.bindString(31, value.getContractorSignatureResult());
        }
        if (value.getSender() == null) {
          stmt.bindNull(32);
        } else {
          stmt.bindString(32, value.getSender());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(33);
        } else {
          stmt.bindString(33, value.getWorkName());
        }
        stmt.bindDouble(34, value.getEstimatedAmount());
      }
    };
    this.__insertionAdapterOfDPRImageEntity = new EntityInsertionAdapter<DPRImageEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `DPRImageEntity`(`id`,`createdAt`,`gpsLocation`,`gpsAddress`,`image`,`employeeId`,`contractorId`,`locationId`,`dprId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, DPRImageEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getGpsLocation());
        }
        if (value.getGpsAddress() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsAddress());
        }
        if (value.getImage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImage());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmployeeId());
        }
        if (value.getContractorId() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getContractorId());
        }
        stmt.bindLong(8, value.getLocationId());
        if (value.getDprId() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindLong(9, value.getDprId());
        }
      }
    };
    this.__preparedStmtOfDeleteDprRecords = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM DPRFormEntity";
        return _query;
      }
    };
    this.__preparedStmtOfUpdate = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "update DPRFormEntity set status=? where dprReferenceNumber=?";
        return _query;
      }
    };
  }

  @Override
  public Long saveFR(DPRFormEntity dprFormEntities) {
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfDPRFormEntity.insertAndReturnId(dprFormEntities);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void saveFrImages(List<DPRImageEntity> imageEntities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfDPRImageEntity.insert(imageEntities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteDprRecords() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteDprRecords.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteDprRecords.release(_stmt);
    }
  }

  @Override
  public void update(int syncStatus, String referanceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdate.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      if (referanceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referanceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdate.release(_stmt);
    }
  }

  @Override
  public List<DPREntityHelper> getDprData(String status) {
    final String _sql = "SELECT * FROM DPRFormEntity where status=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (status == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, status);
    }
    __db.beginTransaction();
    try {
      final Cursor _cursor = __db.query(_statement);
      try {
        final ArrayMap<Long, ArrayList<DPRImageEntity>> _collectionImageEntities = new ArrayMap<Long, ArrayList<DPRImageEntity>>();
        final int _cursorIndexOfWinCodeNumber = _cursor.getColumnIndexOrThrow("winCodeNumber");
        final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
        final int _cursorIndexOfModifiedAt = _cursor.getColumnIndexOrThrow("modifiedAt");
        final int _cursorIndexOfWorkOrderId = _cursor.getColumnIndexOrThrow("workOrderId");
        final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
        final int _cursorIndexOfGpsAddress = _cursor.getColumnIndexOrThrow("gpsAddress");
        final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
        final int _cursorIndexOfContractorSignature = _cursor.getColumnIndexOrThrow("contractorSignature");
        final int _cursorIndexOfEngineerEmployeeName = _cursor.getColumnIndexOrThrow("engineerEmployeeName");
        final int _cursorIndexOfSignature = _cursor.getColumnIndexOrThrow("signature");
        final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
        final int _cursorIndexOfDprImages = _cursor.getColumnIndexOrThrow("dprImages");
        final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
        final int _cursorIndexOfIsFromEngineer = _cursor.getColumnIndexOrThrow("isFromEngineer");
        final int _cursorIndexOfDprReferenceNumber = _cursor.getColumnIndexOrThrow("dprReferenceNumber");
        final int _cursorIndexOfDprImagesAsString = _cursor.getColumnIndexOrThrow("dprImagesAsString");
        final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
        final int _cursorIndexOfPhysicalStatus = _cursor.getColumnIndexOrThrow("physicalStatus");
        final int _cursorIndexOfDelayReasons = _cursor.getColumnIndexOrThrow("delayReasons");
        final int _cursorIndexOfDelayReasonsName = _cursor.getColumnIndexOrThrow("delayReasonsName");
        final int _cursorIndexOfDelayReasonsId = _cursor.getColumnIndexOrThrow("delayReasonsId");
        final int _cursorIndexOfDprStatus = _cursor.getColumnIndexOrThrow("dprStatus");
        final int _cursorIndexOfStatus = _cursor.getColumnIndexOrThrow("status");
        final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
        final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
        final int _cursorIndexOfNextApproverEmployeeName = _cursor.getColumnIndexOrThrow("nextApproverEmployeeName");
        final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
        final int _cursorIndexOfCreatedByEmployeeName = _cursor.getColumnIndexOrThrow("createdByEmployeeName");
        final int _cursorIndexOfCreatedByEmployeeDesignation = _cursor.getColumnIndexOrThrow("createdByEmployeeDesignation");
        final int _cursorIndexOfContractorName = _cursor.getColumnIndexOrThrow("contractorName");
        final int _cursorIndexOfContractorSignatureResult = _cursor.getColumnIndexOrThrow("contractorSignatureResult");
        final int _cursorIndexOfSender = _cursor.getColumnIndexOrThrow("sender");
        final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
        final int _cursorIndexOfEstimatedAmount = _cursor.getColumnIndexOrThrow("estimatedAmount");
        final List<DPREntityHelper> _result = new ArrayList<DPREntityHelper>(_cursor.getCount());
        while(_cursor.moveToNext()) {
          final DPREntityHelper _item;
          final DPRFormEntity _tmpDprFormEntity;
          if (! (_cursor.isNull(_cursorIndexOfWinCodeNumber) && _cursor.isNull(_cursorIndexOfCreatedAt) && _cursor.isNull(_cursorIndexOfModifiedAt) && _cursor.isNull(_cursorIndexOfWorkOrderId) && _cursor.isNull(_cursorIndexOfWinCode) && _cursor.isNull(_cursorIndexOfGpsAddress) && _cursor.isNull(_cursorIndexOfGpsLocation) && _cursor.isNull(_cursorIndexOfContractorSignature) && _cursor.isNull(_cursorIndexOfEngineerEmployeeName) && _cursor.isNull(_cursorIndexOfSignature) && _cursor.isNull(_cursorIndexOfContractorCode) && _cursor.isNull(_cursorIndexOfDprImages) && _cursor.isNull(_cursorIndexOfEmployeeId) && _cursor.isNull(_cursorIndexOfIsFromEngineer) && _cursor.isNull(_cursorIndexOfDprReferenceNumber) && _cursor.isNull(_cursorIndexOfDprImagesAsString) && _cursor.isNull(_cursorIndexOfEngineerSignature) && _cursor.isNull(_cursorIndexOfPhysicalStatus) && _cursor.isNull(_cursorIndexOfDelayReasons) && _cursor.isNull(_cursorIndexOfDelayReasonsName) && _cursor.isNull(_cursorIndexOfDelayReasonsId) && _cursor.isNull(_cursorIndexOfDprStatus) && _cursor.isNull(_cursorIndexOfStatus) && _cursor.isNull(_cursorIndexOfComments) && _cursor.isNull(_cursorIndexOfNextApproverEmployeeId) && _cursor.isNull(_cursorIndexOfNextApproverEmployeeName) && _cursor.isNull(_cursorIndexOfNextApproverDesignation) && _cursor.isNull(_cursorIndexOfCreatedByEmployeeName) && _cursor.isNull(_cursorIndexOfCreatedByEmployeeDesignation) && _cursor.isNull(_cursorIndexOfContractorName) && _cursor.isNull(_cursorIndexOfContractorSignatureResult) && _cursor.isNull(_cursorIndexOfSender) && _cursor.isNull(_cursorIndexOfWorkName) && _cursor.isNull(_cursorIndexOfEstimatedAmount))) {
            _tmpDprFormEntity = new DPRFormEntity();
            final Long _tmpWinCodeNumber;
            if (_cursor.isNull(_cursorIndexOfWinCodeNumber)) {
              _tmpWinCodeNumber = null;
            } else {
              _tmpWinCodeNumber = _cursor.getLong(_cursorIndexOfWinCodeNumber);
            }
            _tmpDprFormEntity.setWinCodeNumber(_tmpWinCodeNumber);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _tmpDprFormEntity.setCreatedAt(_tmpCreatedAt);
            final long _tmpModifiedAt;
            _tmpModifiedAt = _cursor.getLong(_cursorIndexOfModifiedAt);
            _tmpDprFormEntity.setModifiedAt(_tmpModifiedAt);
            final String _tmpWorkOrderId;
            _tmpWorkOrderId = _cursor.getString(_cursorIndexOfWorkOrderId);
            _tmpDprFormEntity.setWorkOrderId(_tmpWorkOrderId);
            final String _tmpWinCode;
            _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
            _tmpDprFormEntity.setWinCode(_tmpWinCode);
            final String _tmpGpsAddress;
            _tmpGpsAddress = _cursor.getString(_cursorIndexOfGpsAddress);
            _tmpDprFormEntity.setGpsAddress(_tmpGpsAddress);
            final String _tmpGpsLocation;
            _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
            _tmpDprFormEntity.setGpsLocation(_tmpGpsLocation);
            final String _tmpContractorSignature;
            _tmpContractorSignature = _cursor.getString(_cursorIndexOfContractorSignature);
            _tmpDprFormEntity.setContractorSignature(_tmpContractorSignature);
            final String _tmpEngineerEmployeeName;
            _tmpEngineerEmployeeName = _cursor.getString(_cursorIndexOfEngineerEmployeeName);
            _tmpDprFormEntity.setEngineerEmployeeName(_tmpEngineerEmployeeName);
            final String _tmpSignature;
            _tmpSignature = _cursor.getString(_cursorIndexOfSignature);
            _tmpDprFormEntity.setSignature(_tmpSignature);
            final String _tmpContractorCode;
            _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
            _tmpDprFormEntity.setContractorCode(_tmpContractorCode);
            final List<String> _tmpDprImages;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfDprImages);
            _tmpDprImages = __arrayListToStringTypeConvetor.getList(_tmp);
            _tmpDprFormEntity.setDprImages(_tmpDprImages);
            final String _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            _tmpDprFormEntity.setEmployeeId(_tmpEmployeeId);
            final boolean _tmpIsFromEngineer;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFromEngineer);
            _tmpIsFromEngineer = _tmp_1 != 0;
            _tmpDprFormEntity.setFromEngineer(_tmpIsFromEngineer);
            final String _tmpDprReferenceNumber;
            _tmpDprReferenceNumber = _cursor.getString(_cursorIndexOfDprReferenceNumber);
            _tmpDprFormEntity.setDprReferenceNumber(_tmpDprReferenceNumber);
            final String _tmpDprImagesAsString;
            _tmpDprImagesAsString = _cursor.getString(_cursorIndexOfDprImagesAsString);
            _tmpDprFormEntity.setDprImagesAsString(_tmpDprImagesAsString);
            final String _tmpEngineerSignature;
            _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
            _tmpDprFormEntity.setEngineerSignature(_tmpEngineerSignature);
            final String _tmpPhysicalStatus;
            _tmpPhysicalStatus = _cursor.getString(_cursorIndexOfPhysicalStatus);
            _tmpDprFormEntity.setPhysicalStatus(_tmpPhysicalStatus);
            final String _tmpDelayReasons;
            _tmpDelayReasons = _cursor.getString(_cursorIndexOfDelayReasons);
            _tmpDprFormEntity.setDelayReasons(_tmpDelayReasons);
            final String _tmpDelayReasonsName;
            _tmpDelayReasonsName = _cursor.getString(_cursorIndexOfDelayReasonsName);
            _tmpDprFormEntity.setDelayReasonsName(_tmpDelayReasonsName);
            final String _tmpDelayReasonsId;
            _tmpDelayReasonsId = _cursor.getString(_cursorIndexOfDelayReasonsId);
            _tmpDprFormEntity.setDelayReasonsId(_tmpDelayReasonsId);
            final String _tmpDprStatus;
            _tmpDprStatus = _cursor.getString(_cursorIndexOfDprStatus);
            _tmpDprFormEntity.setDprStatus(_tmpDprStatus);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            _tmpDprFormEntity.setStatus(_tmpStatus);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            _tmpDprFormEntity.setComments(_tmpComments);
            final String _tmpNextApproverEmployeeId;
            _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
            _tmpDprFormEntity.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
            final String _tmpNextApproverEmployeeName;
            _tmpNextApproverEmployeeName = _cursor.getString(_cursorIndexOfNextApproverEmployeeName);
            _tmpDprFormEntity.setNextApproverEmployeeName(_tmpNextApproverEmployeeName);
            final String _tmpNextApproverDesignation;
            _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
            _tmpDprFormEntity.setNextApproverDesignation(_tmpNextApproverDesignation);
            final String _tmpCreatedByEmployeeName;
            _tmpCreatedByEmployeeName = _cursor.getString(_cursorIndexOfCreatedByEmployeeName);
            _tmpDprFormEntity.setCreatedByEmployeeName(_tmpCreatedByEmployeeName);
            final String _tmpCreatedByEmployeeDesignation;
            _tmpCreatedByEmployeeDesignation = _cursor.getString(_cursorIndexOfCreatedByEmployeeDesignation);
            _tmpDprFormEntity.setCreatedByEmployeeDesignation(_tmpCreatedByEmployeeDesignation);
            final String _tmpContractorName;
            _tmpContractorName = _cursor.getString(_cursorIndexOfContractorName);
            _tmpDprFormEntity.setContractorName(_tmpContractorName);
            final String _tmpContractorSignatureResult;
            _tmpContractorSignatureResult = _cursor.getString(_cursorIndexOfContractorSignatureResult);
            _tmpDprFormEntity.setContractorSignatureResult(_tmpContractorSignatureResult);
            final String _tmpSender;
            _tmpSender = _cursor.getString(_cursorIndexOfSender);
            _tmpDprFormEntity.setSender(_tmpSender);
            final String _tmpWorkName;
            _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
            _tmpDprFormEntity.setWorkName(_tmpWorkName);
            final double _tmpEstimatedAmount;
            _tmpEstimatedAmount = _cursor.getDouble(_cursorIndexOfEstimatedAmount);
            _tmpDprFormEntity.setEstimatedAmount(_tmpEstimatedAmount);
          }  else  {
            _tmpDprFormEntity = null;
          }
          _item = new DPREntityHelper();
          if (!_cursor.isNull(_cursorIndexOfWinCodeNumber)) {
            final Long _tmpKey = _cursor.getLong(_cursorIndexOfWinCodeNumber);
            ArrayList<DPRImageEntity> _tmpCollection = _collectionImageEntities.get(_tmpKey);
            if(_tmpCollection == null) {
              _tmpCollection = new ArrayList<DPRImageEntity>();
              _collectionImageEntities.put(_tmpKey, _tmpCollection);
            }
            _item.setImageEntities(_tmpCollection);
          }
          _item.setDprFormEntity(_tmpDprFormEntity);
          _result.add(_item);
        }
        __fetchRelationshipDPRImageEntityAscomLeadwinnerGpmsUpsidaDaoEntityDPRImageEntity(_collectionImageEntities);
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }

  private void __fetchRelationshipDPRImageEntityAscomLeadwinnerGpmsUpsidaDaoEntityDPRImageEntity(
      final ArrayMap<Long, ArrayList<DPRImageEntity>> _map) {
    final Set<Long> __mapKeySet = _map.keySet();
    if (__mapKeySet.isEmpty()) {
      return;
    }
    // check if the size is too big, if so divide;
    if(_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      ArrayMap<Long, ArrayList<DPRImageEntity>> _tmpInnerMap = new ArrayMap<Long, ArrayList<DPRImageEntity>>(androidx.room.RoomDatabase.MAX_BIND_PARAMETER_CNT);
      int _mapIndex = 0;
      int _tmpIndex = 0;
      final int _limit = _map.size();
      while(_mapIndex < _limit) {
        _tmpInnerMap.put(_map.keyAt(_mapIndex), _map.valueAt(_mapIndex));
        _mapIndex++;
        _tmpIndex++;
        if(_tmpIndex == RoomDatabase.MAX_BIND_PARAMETER_CNT) {
          __fetchRelationshipDPRImageEntityAscomLeadwinnerGpmsUpsidaDaoEntityDPRImageEntity(_tmpInnerMap);
          _tmpInnerMap = new ArrayMap<Long, ArrayList<DPRImageEntity>>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
          _tmpIndex = 0;
        }
      }
      if(_tmpIndex > 0) {
        __fetchRelationshipDPRImageEntityAscomLeadwinnerGpmsUpsidaDaoEntityDPRImageEntity(_tmpInnerMap);
      }
      return;
    }
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`createdAt`,`gpsLocation`,`gpsAddress`,`image`,`employeeId`,`contractorId`,`locationId`,`dprId` FROM `DPRImageEntity` WHERE `dprId` IN (");
    final int _inputSize = __mapKeySet.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (Long _item : __mapKeySet) {
      if (_item == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindLong(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_stmt);
    try {
      final int _itemKeyIndex = _cursor.getColumnIndex("dprId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfGpsAddress = _cursor.getColumnIndexOrThrow("gpsAddress");
      final int _cursorIndexOfImage = _cursor.getColumnIndexOrThrow("image");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfContractorId = _cursor.getColumnIndexOrThrow("contractorId");
      final int _cursorIndexOfLocationId = _cursor.getColumnIndexOrThrow("locationId");
      final int _cursorIndexOfDprId = _cursor.getColumnIndexOrThrow("dprId");
      while(_cursor.moveToNext()) {
        if (!_cursor.isNull(_itemKeyIndex)) {
          final Long _tmpKey = _cursor.getLong(_itemKeyIndex);
          ArrayList<DPRImageEntity> _tmpCollection = _map.get(_tmpKey);
          if (_tmpCollection != null) {
            final DPRImageEntity _item_1;
            _item_1 = new DPRImageEntity();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item_1.setId(_tmpId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item_1.setCreatedAt(_tmpCreatedAt);
            final String _tmpGpsLocation;
            _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
            _item_1.setGpsLocation(_tmpGpsLocation);
            final String _tmpGpsAddress;
            _tmpGpsAddress = _cursor.getString(_cursorIndexOfGpsAddress);
            _item_1.setGpsAddress(_tmpGpsAddress);
            final String _tmpImage;
            _tmpImage = _cursor.getString(_cursorIndexOfImage);
            _item_1.setImage(_tmpImage);
            final String _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            _item_1.setEmployeeId(_tmpEmployeeId);
            final String _tmpContractorId;
            _tmpContractorId = _cursor.getString(_cursorIndexOfContractorId);
            _item_1.setContractorId(_tmpContractorId);
            final int _tmpLocationId;
            _tmpLocationId = _cursor.getInt(_cursorIndexOfLocationId);
            _item_1.setLocationId(_tmpLocationId);
            final Long _tmpDprId;
            if (_cursor.isNull(_cursorIndexOfDprId)) {
              _tmpDprId = null;
            } else {
              _tmpDprId = _cursor.getLong(_cursorIndexOfDprId);
            }
            _item_1.setDprId(_tmpDprId);
            _tmpCollection.add(_item_1);
          }
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
