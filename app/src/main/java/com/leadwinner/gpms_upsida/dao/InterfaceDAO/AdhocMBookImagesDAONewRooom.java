package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookImagesEntity;

import java.util.List;

@Dao
public interface AdhocMBookImagesDAONewRooom {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveMBookImages(AdhocMBookImagesEntity images);

    @Query("SELECT * FROM adhocMBookImages WHERE mbookRecordingId = :mbookId")
    List<AdhocMBookImagesEntity> loadMBookImages(String mbookId);

    @Query("DELETE FROM adhocMBookImages")
    void deleteAllMbookImages();
}
