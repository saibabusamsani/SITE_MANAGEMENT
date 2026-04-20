package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.InceptionImagesRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class InceptionImagesRoomDAO_Impl implements InceptionImagesRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfInceptionImagesRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByReferenceNumber;

  public InceptionImagesRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfInceptionImagesRoomEntity = new EntityInsertionAdapter<InceptionImagesRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `inceptionImages`(`id`,`imageIdentificationReferenceNumber`,`imageFileName`,`imageFileNameInStorage`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, InceptionImagesRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getImageIdentificationReferenceNumber() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getImageIdentificationReferenceNumber());
        }
        if (value.getImageFileName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getImageFileName());
        }
        if (value.getImageFileNameInStorage() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getImageFileNameInStorage());
        }
      }
    };
    this.__preparedStmtOfDeleteByReferenceNumber = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM inceptionImages WHERE imageIdentificationReferenceNumber = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(InceptionImagesRoomEntity image) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfInceptionImagesRoomEntity.insert(image);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<InceptionImagesRoomEntity> images) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfInceptionImagesRoomEntity.insert(images);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteByReferenceNumber(String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByReferenceNumber.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByReferenceNumber.release(_stmt);
    }
  }

  @Override
  public List<InceptionImagesRoomEntity> getImagesByReferenceNumber(String referenceNumber) {
    final String _sql = "SELECT * FROM inceptionImages WHERE imageIdentificationReferenceNumber = ?";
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
      final int _cursorIndexOfImageIdentificationReferenceNumber = _cursor.getColumnIndexOrThrow("imageIdentificationReferenceNumber");
      final int _cursorIndexOfImageFileName = _cursor.getColumnIndexOrThrow("imageFileName");
      final int _cursorIndexOfImageFileNameInStorage = _cursor.getColumnIndexOrThrow("imageFileNameInStorage");
      final List<InceptionImagesRoomEntity> _result = new ArrayList<InceptionImagesRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final InceptionImagesRoomEntity _item;
        _item = new InceptionImagesRoomEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpImageIdentificationReferenceNumber;
        _tmpImageIdentificationReferenceNumber = _cursor.getString(_cursorIndexOfImageIdentificationReferenceNumber);
        _item.setImageIdentificationReferenceNumber(_tmpImageIdentificationReferenceNumber);
        final String _tmpImageFileName;
        _tmpImageFileName = _cursor.getString(_cursorIndexOfImageFileName);
        _item.setImageFileName(_tmpImageFileName);
        final String _tmpImageFileNameInStorage;
        _tmpImageFileNameInStorage = _cursor.getString(_cursorIndexOfImageFileNameInStorage);
        _item.setImageFileNameInStorage(_tmpImageFileNameInStorage);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<String> getImageFileNames(String imageIdentificationReferenceNumber) {
    final String _sql = "SELECT imageFileName FROM inceptionImages WHERE imageIdentificationReferenceNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (imageIdentificationReferenceNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, imageIdentificationReferenceNumber);
    }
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
