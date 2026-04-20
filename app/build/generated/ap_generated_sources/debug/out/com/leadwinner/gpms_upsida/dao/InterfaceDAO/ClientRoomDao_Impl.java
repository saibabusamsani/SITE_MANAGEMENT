package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.entity.ClientRoomEntity;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class ClientRoomDao_Impl implements ClientRoomDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfClientRoomEntity;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfClientRoomEntity;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfClientRoomEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllClients;

  public ClientRoomDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfClientRoomEntity = new EntityInsertionAdapter<ClientRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `client`(`id`,`clientCode`,`clientName`,`abbreviation`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ClientRoomEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getClientCode());
        if (value.getClientName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getClientName());
        }
        if (value.getAbbreviation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getAbbreviation());
        }
      }
    };
    this.__deletionAdapterOfClientRoomEntity = new EntityDeletionOrUpdateAdapter<ClientRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `client` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ClientRoomEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfClientRoomEntity = new EntityDeletionOrUpdateAdapter<ClientRoomEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `client` SET `id` = ?,`clientCode` = ?,`clientName` = ?,`abbreviation` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ClientRoomEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getClientCode());
        if (value.getClientName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getClientName());
        }
        if (value.getAbbreviation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getAbbreviation());
        }
        stmt.bindLong(5, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllClients = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM client";
        return _query;
      }
    };
  }

  @Override
  public void insert(ClientRoomEntity client) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfClientRoomEntity.insert(client);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(List<ClientRoomEntity> client) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfClientRoomEntity.insert(client);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(ClientRoomEntity client) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfClientRoomEntity.handle(client);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(ClientRoomEntity client) {
    __db.beginTransaction();
    try {
      __updateAdapterOfClientRoomEntity.handle(client);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllClients() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllClients.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllClients.release(_stmt);
    }
  }

  @Override
  public List<ClientRoomEntity> loadAllClients() {
    final String _sql = "SELECT * FROM client";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfAbbreviation = _cursor.getColumnIndexOrThrow("abbreviation");
      final List<ClientRoomEntity> _result = new ArrayList<ClientRoomEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final ClientRoomEntity _item;
        _item = new ClientRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpClientCode;
        _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
        _item.setClientCode(_tmpClientCode);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _item.setClientName(_tmpClientName);
        final String _tmpAbbreviation;
        _tmpAbbreviation = _cursor.getString(_cursorIndexOfAbbreviation);
        _item.setAbbreviation(_tmpAbbreviation);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public ClientRoomEntity getClientByCode(int clientCode) {
    final String _sql = "SELECT * FROM client WHERE clientCode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, clientCode);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfAbbreviation = _cursor.getColumnIndexOrThrow("abbreviation");
      final ClientRoomEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new ClientRoomEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final int _tmpClientCode;
        _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
        _result.setClientCode(_tmpClientCode);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _result.setClientName(_tmpClientName);
        final String _tmpAbbreviation;
        _tmpAbbreviation = _cursor.getString(_cursorIndexOfAbbreviation);
        _result.setAbbreviation(_tmpAbbreviation);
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
