package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.ContractorRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

@SuppressWarnings("unchecked")
public final class ContractorRoomDAO_Impl implements ContractorRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfContractorRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfContractorRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllContractors;

  public ContractorRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfContractorRoomEntity = new EntityInsertionAdapter<ContractorRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `contractor`(`_id`,`contractorCode`,`name`,`address`,`email`,`mobileNumber`,`panNumber`,`tinNumber`,`aadharNumber`,`registrationNumber`,`description`,`deleted`,`code`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ContractorRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getContractorCode() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getContractorCode());
        }
        if (value.getName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getName());
        }
        if (value.getAddress() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getAddress());
        }
        if (value.getEmail() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEmail());
        }
        if (value.getMobileNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getMobileNumber());
        }
        if (value.getPanNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getPanNumber());
        }
        if (value.getTinNumber() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getTinNumber());
        }
        if (value.getAadharNumber() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getAadharNumber());
        }
        if (value.getRegistrationNumber() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getRegistrationNumber());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getDescription());
        }
        final int _tmp;
        _tmp = value.isDeleted() ? 1 : 0;
        stmt.bindLong(12, _tmp);
        if (value.getCode() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getCode());
        }
      }
    };
    this.__updateAdapterOfContractorRoomEntity = new EntityDeletionOrUpdateAdapter<ContractorRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `contractor` SET `_id` = ?,`contractorCode` = ?,`name` = ?,`address` = ?,`email` = ?,`mobileNumber` = ?,`panNumber` = ?,`tinNumber` = ?,`aadharNumber` = ?,`registrationNumber` = ?,`description` = ?,`deleted` = ?,`code` = ? WHERE `_id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ContractorRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getContractorCode() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getContractorCode());
        }
        if (value.getName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getName());
        }
        if (value.getAddress() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getAddress());
        }
        if (value.getEmail() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEmail());
        }
        if (value.getMobileNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getMobileNumber());
        }
        if (value.getPanNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getPanNumber());
        }
        if (value.getTinNumber() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getTinNumber());
        }
        if (value.getAadharNumber() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getAadharNumber());
        }
        if (value.getRegistrationNumber() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getRegistrationNumber());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getDescription());
        }
        final int _tmp;
        _tmp = value.isDeleted() ? 1 : 0;
        stmt.bindLong(12, _tmp);
        if (value.getCode() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getCode());
        }
        stmt.bindLong(14, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllContractors = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM contractor";
        return _query;
      }
    };
  }

  @Override
  public void insertContractors(List<ContractorRoomEntity> contractor) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfContractorRoomEntity.insert(contractor);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertContractor(ContractorRoomEntity contractor) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfContractorRoomEntity.insert(contractor);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateContractor(ContractorRoomEntity contractor) {
    __db.beginTransaction();
    try {
      __updateAdapterOfContractorRoomEntity.handle(contractor);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllContractors() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllContractors.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllContractors.release(_stmt);
    }
  }

  @Override
  public ContractorRoomEntity loadContractorInfo(String contractorCode) {
    final String _sql = "SELECT * FROM contractor WHERE code = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (contractorCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, contractorCode);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("_id");
      final int _cursorIndexOfContractorCode = _cursor.getColumnIndexOrThrow("contractorCode");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfAddress = _cursor.getColumnIndexOrThrow("address");
      final int _cursorIndexOfEmail = _cursor.getColumnIndexOrThrow("email");
      final int _cursorIndexOfMobileNumber = _cursor.getColumnIndexOrThrow("mobileNumber");
      final int _cursorIndexOfPanNumber = _cursor.getColumnIndexOrThrow("panNumber");
      final int _cursorIndexOfTinNumber = _cursor.getColumnIndexOrThrow("tinNumber");
      final int _cursorIndexOfAadharNumber = _cursor.getColumnIndexOrThrow("aadharNumber");
      final int _cursorIndexOfRegistrationNumber = _cursor.getColumnIndexOrThrow("registrationNumber");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfDeleted = _cursor.getColumnIndexOrThrow("deleted");
      final int _cursorIndexOfCode = _cursor.getColumnIndexOrThrow("code");
      final ContractorRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new ContractorRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpContractorCode;
        _tmpContractorCode = _cursor.getString(_cursorIndexOfContractorCode);
        _result.setContractorCode(_tmpContractorCode);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _result.setName(_tmpName);
        final String _tmpAddress;
        _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        _result.setAddress(_tmpAddress);
        final String _tmpEmail;
        _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
        _result.setEmail(_tmpEmail);
        final String _tmpMobileNumber;
        _tmpMobileNumber = _cursor.getString(_cursorIndexOfMobileNumber);
        _result.setMobileNumber(_tmpMobileNumber);
        final String _tmpPanNumber;
        _tmpPanNumber = _cursor.getString(_cursorIndexOfPanNumber);
        _result.setPanNumber(_tmpPanNumber);
        final String _tmpTinNumber;
        _tmpTinNumber = _cursor.getString(_cursorIndexOfTinNumber);
        _result.setTinNumber(_tmpTinNumber);
        final String _tmpAadharNumber;
        _tmpAadharNumber = _cursor.getString(_cursorIndexOfAadharNumber);
        _result.setAadharNumber(_tmpAadharNumber);
        final String _tmpRegistrationNumber;
        _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber);
        _result.setRegistrationNumber(_tmpRegistrationNumber);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _result.setDescription(_tmpDescription);
        final boolean _tmpDeleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfDeleted);
        _tmpDeleted = _tmp != 0;
        _result.setDeleted(_tmpDeleted);
        final String _tmpCode;
        _tmpCode = _cursor.getString(_cursorIndexOfCode);
        _result.setCode(_tmpCode);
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
  public String loadContractorName(String contractorCode) {
    final String _sql = "SELECT name FROM contractor WHERE code = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (contractorCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, contractorCode);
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
}
