package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity;

import java.util.List;

@Dao
public interface PartialAdhocMBookImagesDAONewRoom {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertPartialMBookImages(PartialAdhocMBookImagesRoomEntity partialImages);

    @Query("SELECT * FROM partialAdhocMBookImages WHERE mbookRecordingId = :mbookId")
    List<PartialAdhocMBookImagesRoomEntity> loadPartialAdhocMBookImages(String mbookId);
}
