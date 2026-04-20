package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.AddedToWatchlistRoomEntity;

import java.util.List;

@Dao
public interface AddedToWatchlistRoomDao {

    @Insert
    void insert(AddedToWatchlistRoomEntity entity);

    @Insert
    void insertAll(List<AddedToWatchlistRoomEntity> entities);

    @Update
    void update(AddedToWatchlistRoomEntity entity);

    @Delete
    void delete(AddedToWatchlistRoomEntity entity);

    @Query("DELETE FROM addedToWatchlistDesg")
    void deleteAll();

    @Query("SELECT * FROM addedToWatchlistDesg WHERE workOrderId = :workOrderId AND employeeDesignationId = :employeeId LIMIT 1")
    AddedToWatchlistRoomEntity getAddedToWatchlist(String workOrderId, String employeeId);

    @Query("SELECT COUNT(*) FROM addedToWatchlistDesg WHERE workOrderId = :workOrderId AND employeeDesignationId = :employeeId")
    int isAddedToWatchlist(String workOrderId, String employeeId);

    @Query("SELECT * FROM addedToWatchlistDesg")
    List<AddedToWatchlistRoomEntity> getAll();

    @Query("DELETE FROM addedToWatchlistDesg WHERE workOrderId = :workOrderId")
    void deleteByWorkOrderId(String workOrderId);

}
