package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.ClientRoomEntity;

import java.util.List;
@Dao
public interface ClientRoomDao {


    @Insert
    void insert(ClientRoomEntity client);

    @Insert
    void insertAll(List<ClientRoomEntity> client);

    @Update
    void update(ClientRoomEntity client);

    @Query("SELECT * FROM client")
    List<ClientRoomEntity> loadAllClients();

    @Query("SELECT * FROM client WHERE clientCode = :clientCode")
    ClientRoomEntity getClientByCode(int clientCode);

    @Query("DELETE FROM client")
    void deleteAllClients();

    @Delete
    void delete(ClientRoomEntity client);

}
