package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.SchemeRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.SchemesListEntity;

import java.util.ArrayList;
import java.util.List;

public class SchemesDAO {


    public static void saveOrUpdateScheme(Context context, List<SchemesListEntity> schemeList, long syncTime) {
        if (syncTime == 0) {
            insertSchemes(context, schemeList);
        } else {
            for (SchemesListEntity scheme : schemeList) {
                SchemeRoomEntity existingScheme = GPMSRoomDataBase.getDatabase(context).schemesRoomDao().getSchemeByCode(scheme.getCode());
                if (existingScheme != null) {
                    GPMSRoomDataBase.getDatabase(context).schemesRoomDao().update(fromSchemesListEntityToSchemeRoomEntity(scheme));
                } else {
                    GPMSRoomDataBase.getDatabase(context).schemesRoomDao().insert(fromSchemesListEntityToSchemeRoomEntity(scheme));
                }
            }
        }
    }

    public static void insertSchemes(Context context, List<SchemesListEntity> schemeList) {
        GPMSRoomDataBase.getDatabase(context).schemesRoomDao().insertAll(fromSchemesListEntityListToSchemeRoomEntityList(schemeList));
    }

    public static List<SchemesListEntity> loadAllSchemes(Context context) {
        return fromSchemeRoomEntityListToSchemesListEntityList(GPMSRoomDataBase.getDatabase(context).schemesRoomDao().loadAllSchemes());
    }

    public static String getSchemeName(Context context, String schemeCode) {
        SchemesListEntity scheme = fromSchemeRoomEntityToSchemesListEntity(GPMSRoomDataBase.getDatabase(context).schemesRoomDao().getSchemeByCode(schemeCode));
        return (scheme != null) ? scheme.getName() : "";
    }

    public static void deleteAllSchemes(Context context) {
        GPMSRoomDataBase.getDatabase(context).schemesRoomDao().deleteAllSchemes();
    }

    // Convert single SchemesListEntity to SchemeRoomEntity
    public static SchemeRoomEntity fromSchemesListEntityToSchemeRoomEntity(SchemesListEntity listEntity) {
        SchemeRoomEntity roomEntity = new SchemeRoomEntity();
        roomEntity.setSchemeName(listEntity.getName());  // Map name to schemeName
        roomEntity.setCode(listEntity.getCode());        // Map code
        return roomEntity;
    }

    // Convert list of SchemesListEntity to list of SchemeRoomEntity
    public static List<SchemeRoomEntity> fromSchemesListEntityListToSchemeRoomEntityList(List<SchemesListEntity> listEntities) {
        List<SchemeRoomEntity> roomEntities = new ArrayList<>();
        for (SchemesListEntity listEntity : listEntities) {
            roomEntities.add(fromSchemesListEntityToSchemeRoomEntity(listEntity));
        }
        return roomEntities;
    }

    // Convert single SchemeRoomEntity to SchemesListEntity
    public static SchemesListEntity fromSchemeRoomEntityToSchemesListEntity(SchemeRoomEntity roomEntity) {
        SchemesListEntity listEntity = new SchemesListEntity();
        listEntity.setName(roomEntity.getSchemeName());   // Map schemeName to name
        listEntity.setCode(roomEntity.getCode());         // Map code
        return listEntity;
    }

    // Convert list of SchemeRoomEntity to list of SchemesListEntity
    public static List<SchemesListEntity> fromSchemeRoomEntityListToSchemesListEntityList(List<SchemeRoomEntity> roomEntities) {
        List<SchemesListEntity> listEntities = new ArrayList<>();
        for (SchemeRoomEntity roomEntity : roomEntities) {
            listEntities.add(fromSchemeRoomEntityToSchemesListEntity(roomEntity));
        }
        return listEntities;
    }

}
