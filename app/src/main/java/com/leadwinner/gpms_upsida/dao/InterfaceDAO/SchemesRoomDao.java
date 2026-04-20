package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.SchemeRoomEntity;

import java.util.List;

@Dao
public interface SchemesRoomDao {

    @Insert
    void insert(SchemeRoomEntity scheme);

    @Insert
    void insertAll(List<SchemeRoomEntity> scheme);

    @Update
    void update(SchemeRoomEntity scheme);

    @Query("SELECT * FROM scheme WHERE code = :schemeCode")
    SchemeRoomEntity getSchemeByCode(String schemeCode);

    @Query("SELECT * FROM scheme")
    List<SchemeRoomEntity> loadAllSchemes();

    @Query("DELETE FROM scheme")
    void deleteAllSchemes();
}
