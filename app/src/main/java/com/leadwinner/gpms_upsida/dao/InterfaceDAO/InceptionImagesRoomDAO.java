package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.InceptionImagesRoomEntity;

import java.util.List;

@Dao
public interface InceptionImagesRoomDAO {

    @Insert
    void insert(InceptionImagesRoomEntity image);

    @Insert
    void insertAll(List<InceptionImagesRoomEntity> images);

    @Query("SELECT * FROM inceptionImages WHERE imageIdentificationReferenceNumber = :referenceNumber")
    List<InceptionImagesRoomEntity> getImagesByReferenceNumber(String referenceNumber);

    @Query("DELETE FROM inceptionImages WHERE imageIdentificationReferenceNumber = :referenceNumber")
    void deleteByReferenceNumber(String referenceNumber);

    @Query("SELECT imageFileName FROM inceptionImages WHERE imageIdentificationReferenceNumber = :imageIdentificationReferenceNumber")
    List<String> getImageFileNames(String imageIdentificationReferenceNumber);


}
