package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.MbookImagesEntity;

import java.util.List;

@Dao
public interface MBookImagesDAONewRoom {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertImage(MbookImagesEntity mbookImagesEntity);

    @Query("SELECT * FROM mbookImages WHERE mbookRecordingId = :mbookId")
    List<MbookImagesEntity> getImagesByMBookId(String mbookId);

    @Query("DELETE FROM mbookImages WHERE mbookRecordingId = :mbookId")
    void deleteImagesByMBookId(String mbookId);

    @Query("DELETE FROM mbookImages")
    void deleteAllMBookImages();

    @Query("SELECT image FROM mbookImages WHERE mbookRecordingId = :mbookRecordingId")
    List<String> getImages(String mbookRecordingId);
}
