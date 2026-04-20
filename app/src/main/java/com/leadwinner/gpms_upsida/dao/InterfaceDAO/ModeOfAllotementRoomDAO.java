package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentRoomEntity;

import java.util.List;

@Dao
public interface ModeOfAllotementRoomDAO {

    // Insert a list of ModeOfAllotmentRoomEntity into the database
    @Insert
    void insertAll(List<ModeOfAllotmentRoomEntity> modeOfAllotmentEntities);

    // Insert or update a ModeOfAllotmentRoomEntity
    @Insert
    long insert(ModeOfAllotmentRoomEntity modeOfAllotmentEntity);

    @Update
    void update(ModeOfAllotmentRoomEntity modeOfAllotmentEntity);

    // Query for all ModeOfAllotmentEntities
    @Query("SELECT * FROM modeOfAllotment")
    List<ModeOfAllotmentRoomEntity> getAllModeOfAllotment();

    // Query for a ModeOfAllotmentRoomEntity by ID
    @Query("SELECT * FROM modeOfAllotment WHERE id = :id")
    ModeOfAllotmentRoomEntity getModeOfAllotmentById(int id);

    // Delete a ModeOfAllotmentRoomEntity
    @Delete
    void delete(ModeOfAllotmentRoomEntity modeOfAllotmentEntity);

    @Query("DELETE FROM modeOfAllotment")
    void deleteAll();
}
