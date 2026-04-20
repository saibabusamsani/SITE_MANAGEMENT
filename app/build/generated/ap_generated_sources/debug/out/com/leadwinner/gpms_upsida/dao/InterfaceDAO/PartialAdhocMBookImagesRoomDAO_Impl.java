package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

@SuppressWarnings("unchecked")
public final class PartialAdhocMBookImagesRoomDAO_Impl implements PartialAdhocMBookImagesRoomDAO {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfPartialAdhocMBookImagesRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByRecordingId;

  public PartialAdhocMBookImagesRoomDAO_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartialAdhocMBookImagesRoomEntity = new EntityInsertionAdapter<PartialAdhocMBookImagesRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `partialAdhocMBookImages`(`id`,`mbookRecordingId`,`createdAt`,`gpsLocation`,`image`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, PartialAdhocMBookImagesRoomEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getMbookRecordingId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getMbookRecordingId());
        }
        stmt.bindLong(3, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsLocation());
        }
        if (value.getImage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImage());
        }
      }
    };
    this.__preparedStmtOfDeleteByRecordingId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM partialAdhocMBookImages WHERE mbookRecordingId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<PartialAdhocMBookImagesRoomEntity> images) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocMBookImagesRoomEntity.insert(images);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(PartialAdhocMBookImagesRoomEntity image) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfPartialAdhocMBookImagesRoomEntity.insert(image);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteByRecordingId(String mbookRecordingId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByRecordingId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (mbookRecordingId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, mbookRecordingId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteByRecordingId.release(_stmt);
    }
  }
}
