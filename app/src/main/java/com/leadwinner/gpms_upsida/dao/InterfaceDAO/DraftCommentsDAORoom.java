package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;

import java.util.List;

@Dao
public interface DraftCommentsDAORoom {
    // Insert a single comment
    @Insert
    void insert(DraftCommentsEntity draftComment);

    @Query("SELECT * FROM draftComments WHERE measurementId = :measurementId")
    List<DraftCommentsEntity> loadComments(String measurementId);

    @Query("DELETE FROM draftComments WHERE measurementId = :measurementId")
    void deleteComments(String measurementId);

    @Query("DELETE FROM draftComments")
    void deleteAll();
}
