package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.WorkStageEntity;

import java.util.List;

@Dao
public interface WorkStageRoomDao {
    // Insert a list of WorkStageEntity into the database (bulk insert)
    @Insert
    void insertAll(List<WorkStageEntity> workStages);

    // Insert a single WorkStageEntity into the database
    @Insert
    void insert(WorkStageEntity workStage);

    // Update an existing WorkStageEntity in the database
    @Update
    void update(WorkStageEntity workStage);

    // Delete a specific WorkStageEntity
    @Delete
    void delete(WorkStageEntity workStage);

    // Delete all WorkStageEntity records from the database
    @Query("DELETE FROM workStage")
    void deleteAll();

    // Get a specific WorkStageEntity by its ID
    @Query("SELECT * FROM workStage WHERE id = :id LIMIT 1")
    WorkStageEntity getWorkStageById(int id);

    // Get all WorkStageEntity records
    @Query("SELECT * FROM workStage WHERE id IN (:stageIds)")
    List<WorkStageEntity> getAllWorkStages(List<Integer> stageIds);

    // Get the stage name of a specific work stage by its ID
    @Query("SELECT stageName FROM workStage WHERE id = :stageId")
    String getStageName(int stageId);
}
