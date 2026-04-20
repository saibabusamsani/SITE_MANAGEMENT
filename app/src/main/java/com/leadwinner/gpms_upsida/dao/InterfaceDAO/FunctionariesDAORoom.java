package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.FunctionaryRoomEntity;

import java.util.List;

@Dao
public interface FunctionariesDAORoom {
    @Insert
    void insertAll(List<FunctionaryRoomEntity> functionaries);

    // Insert or update a single functionary
    @Insert
    void insert(FunctionaryRoomEntity functionary);

    // Update functionaries
    @Update
    void update(FunctionaryRoomEntity functionary);

    // Get a specific functionary by Employee ID
    @Query("SELECT * FROM functionaries WHERE employeeId = :empId")
    FunctionaryRoomEntity getFunctionaryById(String empId);

    // Get all functionaries
    @Query("SELECT * FROM functionaries")
    List<FunctionaryRoomEntity> getAllFunctionaries();

    // Delete all functionaries
    @Query("DELETE FROM functionaries")
    void deleteAll();

    // Delete a specific functionary by ID
    @Query("DELETE FROM functionaries WHERE workId = :workId")
    void deleteById(String workId);

}
