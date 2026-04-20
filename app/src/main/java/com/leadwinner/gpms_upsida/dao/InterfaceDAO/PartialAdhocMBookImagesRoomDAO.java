package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity;

import java.util.List;

@Dao
public interface PartialAdhocMBookImagesRoomDAO {
    @Insert
    void insertAll(List<PartialAdhocMBookImagesRoomEntity> images);

    @Insert
    void insert(PartialAdhocMBookImagesRoomEntity image);

    @Query("DELETE FROM partialAdhocMBookImages WHERE mbookRecordingId = :mbookRecordingId")
    void deleteByRecordingId(String mbookRecordingId);


}
