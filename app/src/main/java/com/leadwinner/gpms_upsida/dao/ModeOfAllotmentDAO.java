package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentEntity;
import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentRoomEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class ModeOfAllotmentDAO {


    // Method to save or update the Mode of Allotment entities
    public static void saveModeOfAllotment(Context context, List<ModeOfAllotmentEntity> modeOfAllotmentEntities, long syncTime) {
        List<ModeOfAllotmentRoomEntity> modeOfAllotmentRoomEntities = mapToRoomEntities(modeOfAllotmentEntities);
        if (syncTime == 0) {
            // Inserting all entities at once
            GPMSRoomDataBase.getDatabase(context).modeOfAllotementRoomDAO().insertAll(modeOfAllotmentRoomEntities);
        } else {
            // Update or insert each entity
            for (ModeOfAllotmentRoomEntity entity : modeOfAllotmentRoomEntities) {
                ModeOfAllotmentRoomEntity existingEntity = GPMSRoomDataBase.getDatabase(context).modeOfAllotementRoomDAO().getModeOfAllotmentById(entity.getAllotmentId());
                if (existingEntity != null) {
                    // Update the existing entity
                    GPMSRoomDataBase.getDatabase(context).modeOfAllotementRoomDAO().update(entity);
                } else {
                    // Insert new entity
                    GPMSRoomDataBase.getDatabase(context).modeOfAllotementRoomDAO().insert(entity);
                }
            }
        }
    }


    public static List<ModeOfAllotmentRoomEntity> mapToRoomEntities(List<ModeOfAllotmentEntity> modeOfAllotmentEntities) {
        List<ModeOfAllotmentRoomEntity> roomEntities = new ArrayList<>();

        for (ModeOfAllotmentEntity entity : modeOfAllotmentEntities) {
            ModeOfAllotmentRoomEntity roomEntity = new ModeOfAllotmentRoomEntity();
            roomEntity.setAllotmentId(entity.getId());     // Copy ID
            roomEntity.setName(entity.getName()); // Copy Name
            roomEntity.setType(entity.getType()); // Copy Type

            roomEntities.add(roomEntity);
        }

        return roomEntities;
    }

    public static List<ModeOfAllotmentEntity> mapToResponseEntities(List<ModeOfAllotmentRoomEntity> modeOfAllotmentEntities) {
        List<ModeOfAllotmentEntity> roomEntities = new ArrayList<>();

        for (ModeOfAllotmentRoomEntity entity : modeOfAllotmentEntities) {
            ModeOfAllotmentEntity roomEntity = new ModeOfAllotmentEntity();
            roomEntity.setId(entity.getAllotmentId());     // Copy ID
            roomEntity.setName(entity.getName()); // Copy Name
            roomEntity.setType(entity.getType()); // Copy Type

            roomEntities.add(roomEntity);
        }

        return roomEntities;
    }

    // Method to load all Mode of Allotment entities
    public static List<ModeOfAllotmentEntity> loadAllModeOfAllotmentEntity(Context context) {
        List<ModeOfAllotmentRoomEntity> modeOfAllotmentRoomEntities = GPMSRoomDataBase.getDatabase(context).modeOfAllotementRoomDAO().getAllModeOfAllotment();
        return mapToResponseEntities(modeOfAllotmentRoomEntities);
    }

    // Method to get a Mode of Allotment by ID
    public String getModeOfAllotment(Context context, int id) {
        try {
            ModeOfAllotmentRoomEntity modeOfAllotmentRoomEntity = GPMSRoomDataBase.getDatabase(context).modeOfAllotementRoomDAO().getModeOfAllotmentById(id);
            return modeOfAllotmentRoomEntity.getName();
        } catch (NumberFormatException e) {
            Log.e(Utils.EXCEPTION, "Invalid ID format: " + e.toString());
            return null;
        }
    }
}

