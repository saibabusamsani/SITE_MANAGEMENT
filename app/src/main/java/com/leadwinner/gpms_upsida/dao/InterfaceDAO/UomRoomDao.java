package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.UomRoomEntity;

import java.util.List;

@Dao
public interface UomRoomDao {


    // Insert or update a UomRoomEntity
    @Insert
    void insertUoms(List<UomRoomEntity> uoms);

    @Insert
    void insertUom(UomRoomEntity uom);

    @Update
    void updateUom(UomRoomEntity uom);

    // Get all Uoms
    @Query("SELECT * FROM uoms")
    List<UomRoomEntity> getUomObjects();

    // Get Uom names as list of strings
    @Query("SELECT uomName FROM uoms")
    List<String> getUoms();

    // Get the number of fields for a given Uom name
    @Query("SELECT numberOfFields FROM uoms WHERE uomName = :uomName")
    int getNoOfFields(String uomName);

    // Check if the Uom has a diameter
    @Query("SELECT hasDiameter FROM uoms WHERE uomName = :uomName")
    boolean hasDiameter(String uomName);

    // Get the division factor for a given Uom name
    @Query("SELECT divisionFactor FROM uoms WHERE uomName = :uomName")
    double getDivisionFactor(String uomName);

    // Delete Uoms by name
    @Query("DELETE FROM uoms WHERE uomName = :uomName")
    void deleteUomsByName(String uomName);

    // Delete all Uoms
    @Delete
    void deleteUoms(UomRoomEntity uom);

    @Query("DELETE FROM uoms")
    void deleteAll();
}
