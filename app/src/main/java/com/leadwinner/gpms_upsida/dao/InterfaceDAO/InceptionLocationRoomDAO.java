package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.InceptionLocation;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationRoomEntity;

import java.util.List;
@Dao
public interface InceptionLocationRoomDAO {

    @Insert
    void insert(InceptionLocationRoomEntity location);

    @Insert
    void insertAll(List<InceptionLocationRoomEntity> locations);

    @Query("SELECT * FROM inceptionLocations WHERE referenceNumber = :referenceNumber")
    List<InceptionLocationRoomEntity> getLocationsByReferenceNumber(String referenceNumber);

    @Query("DELETE FROM inceptionLocations WHERE referenceNumber = :referenceNumber")
    void deleteLocationsByReferenceNumber(String referenceNumber);

    @Query("SELECT imageIdentificationReferenceNumber FROM inceptionLocations WHERE referenceNumber = :referenceNumber")
    List<String> getImageReferenceNumbers(String referenceNumber);

    @Query("DELETE FROM inceptionLocations WHERE referenceNumber = :referenceNumber")
    void deleteByReferenceNumber(String referenceNumber);

    @Query("UPDATE inceptionLocations SET referenceNumber = :winCode WHERE referenceNumber = :referenceNumber")
    void updateReferenceNumber(String referenceNumber, String winCode);
}
