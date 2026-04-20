package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.UomEntity;
import com.leadwinner.gpms_upsida.dao.entity.UomRoomEntity;

import java.util.ArrayList;
import java.util.List;

public class UomDAO {
    // Save UOMs
    public static void saveUOMS(Context context, List<UomEntity> uoms) {
        List<UomRoomEntity> uomRoomEntities = mapToRoomEntities(uoms);
        GPMSRoomDataBase.getDatabase(context).uomRoomDao().insertUoms(uomRoomEntities);
        Log.w("UomDAO", "UOMs saved successfully");
    }

    // Get all UOM names
    public static List<String> getUoms(Context context) {
        return GPMSRoomDataBase.getDatabase(context).uomRoomDao().getUoms();
    }

    // Get number of fields for a given UOM
    public static int getNoOfFields(Context context, String uomName) {
        return GPMSRoomDataBase.getDatabase(context).uomRoomDao().getNoOfFields(uomName);
    }

    // Check if a UOM has diameter
    public static boolean hasDiameter(Context context, String uomName) {
        return GPMSRoomDataBase.getDatabase(context).uomRoomDao().hasDiameter(uomName);
    }

    // Get the division factor for a UOM
    public static double getDivisionFactor(Context context, String uomName) {
        return GPMSRoomDataBase.getDatabase(context).uomRoomDao().getDivisionFactor(uomName);
    }

    // Get all UOM objects
    public static List<UomEntity> getUomObjects(Context context) {
        return mapToDomainEntities(GPMSRoomDataBase.getDatabase(context).uomRoomDao().getUomObjects());
    }

    // Delete UOMs by name
    public static void deleteUomsByName(Context context, String uomName) {
        GPMSRoomDataBase.getDatabase(context).uomRoomDao().deleteUomsByName(uomName);
        Log.w("UomDAO", "Deleted UOMs with name: " + uomName);
    }

    public static UomEntity fromUomRoomEntityToUomEntity(UomRoomEntity roomEntity) {
        UomEntity entity = new UomEntity();
        entity.setId(roomEntity.getUomId());
        entity.setDivisionFactor(roomEntity.getDivisionFactor());
        entity.setNumberOfFields(roomEntity.getNumberOfFields());
        entity.setUomName(roomEntity.getUomName());
        entity.setHasDiameter(roomEntity.isHasDiameter());
        entity.setUomAliasName(roomEntity.getUomAliasName());
        return entity;
    }

    public static UomRoomEntity fromUomEntityToUomRoomEntity(UomEntity entity) {
        UomRoomEntity roomEntity = new UomRoomEntity();
        roomEntity.setUomId(entity.getId());
        roomEntity.setDivisionFactor(entity.getDivisionFactor());
        roomEntity.setNumberOfFields(entity.getNumberOfFields());
        roomEntity.setUomName(entity.getUomName());
        roomEntity.setHasDiameter(entity.isHasDiameter());
        roomEntity.setUomAliasName(entity.getUomAliasName());
        return roomEntity;
    }

    public static List<UomRoomEntity> mapToRoomEntities(List<UomEntity> uomEntities) {
        List<UomRoomEntity> uomRoomEntities = new ArrayList<>();
        for (UomEntity entity : uomEntities) {
            uomRoomEntities.add(fromUomEntityToUomRoomEntity(entity));
        }
        return uomRoomEntities;
    }

    // Map list of UomRoomEntity to UomEntity
    public static List<UomEntity> mapToDomainEntities(List<UomRoomEntity> uomRoomEntities) {
        List<UomEntity> uomEntities = new ArrayList<>();
        for (UomRoomEntity entity : uomRoomEntities) {
            uomEntities.add(fromUomRoomEntityToUomEntity(entity));
        }
        return uomEntities;
    }
}

