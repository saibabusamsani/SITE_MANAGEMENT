package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialMBookImageRoomEntity;

import java.util.List;

@Dao
public interface PartialMBookImagesRoomDAONew {

    @Insert
    void insert(PartialMBookImageRoomEntity partialMBookImageRoomEntity);

    @Query("DELETE FROM partialMBookImages WHERE mbookRecordingId = :mbookId AND employeeId = :employeeId")
    void delete(String mbookId, String employeeId);

    @Query("SELECT * FROM partialMBookImages WHERE mbookRecordingId = :mbookId AND employeeId = :employeeId")
    List<PartialMBookImageRoomEntity> getPartialMBookImages(String mbookId, String employeeId);

    @Query("DELETE FROM partialMBookImages")
    void deleteAll();

    @Query("DELETE FROM partialMBookImages WHERE mbookRecordingId = :mbookId")
    void deleteByMBookId(String mbookId);

}
