package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface WardDAO {
    @Query("select * from wardroomdata")
    List<WardEntity> getAll();

    @Insert
    void insertAll(List<WardEntity> wardRoomDataList);

    @Insert
    void insert(WardEntity wardRoomData);
    @Update
    void update(WardEntity name);

    @Query("delete from wardroomdata")
    void delete();
}
