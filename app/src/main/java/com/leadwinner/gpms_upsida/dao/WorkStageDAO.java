package com.leadwinner.gpms_upsida.dao;


import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.StageEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkStageEntity;

import java.util.ArrayList;
import java.util.List;

public class WorkStageDAO {
    // Save or update work stages
    public static void saveOrUpdateWorkStages(Context context, List<StageEntity> workStageList, long syncTime) {
        List<WorkStageEntity> workStageEntities = mapToRoomEntities(workStageList);

        if (syncTime == 0) {
            GPMSRoomDataBase.getDatabase(context).workStageRoomDao().insertAll(workStageEntities);  // Bulk insert all work stages
        } else {
            deleteAllWorkStages(context);
            GPMSRoomDataBase.getDatabase(context).workStageRoomDao().insertAll(workStageEntities);  // Bulk insert after deleting existing work stages
        }
    }

    // Delete all work stages
    public static void deleteAllWorkStages(Context context) {
        GPMSRoomDataBase.getDatabase(context).workStageRoomDao().deleteAll();  // Deletes all entries in the workStage table
    }

    // Load all work stages
    public static List<StageEntity> loadAllWorkStage(Context context, String winCode, List<Integer> stageIds) {
        List<WorkStageEntity> workStageEntities = GPMSRoomDataBase.getDatabase(context).workStageRoomDao().getAllWorkStages(stageIds);
        return mapToDomainEntities(context, workStageEntities, winCode);
    }

    // Get stage name by id
    public static String stageName(Context context, int stageId) {
        return GPMSRoomDataBase.getDatabase(context).workStageRoomDao().getStageName(stageId);
    }

    // Get work stage by ID
    public StageEntity getWorkStageById(Context context, int stageId) {
        WorkStageEntity workStageEntity = GPMSRoomDataBase.getDatabase(context).workStageRoomDao().getWorkStageById(stageId);
        return mapToDomainEntity(context, workStageEntity, null);
    }

    public static WorkStageEntity mapToRoomEntity(StageEntity stageEntity) {
        WorkStageEntity workStageEntity = new WorkStageEntity();
        workStageEntity.setId(stageEntity.getId());
        workStageEntity.setMainCategory(stageEntity.getMainCategory());
        workStageEntity.setStageorder(stageEntity.getStageorder());
        workStageEntity.setStageName(stageEntity.getStageName());
        return workStageEntity;
    }

    // Map from WorkStageEntity (Room) to StageEntity (non-Room)
    public static StageEntity mapToDomainEntity(Context context, WorkStageEntity workStageEntity, String winCode) {
        StageEntity stageEntity = new StageEntity();
        stageEntity.setId(workStageEntity.getId());
        stageEntity.setMainCategory(workStageEntity.getMainCategory());
        stageEntity.setStageorder(workStageEntity.getStageorder());
        stageEntity.setStageName(workStageEntity.getStageName());
        if (winCode != null) {
            stageEntity.setProgressPercentage(MilestoneDAO.avgOfMilestones(context, workStageEntity.getId(), winCode));
        }
        return stageEntity;
    }

    public static List<WorkStageEntity> mapToRoomEntities(List<StageEntity> stageEntities) {
        List<WorkStageEntity> workStageEntities = new ArrayList<>();
        for (StageEntity stageEntity : stageEntities) {
            workStageEntities.add(mapToRoomEntity(stageEntity));
        }
        return workStageEntities;
    }

    // Map list of WorkStageEntity to StageEntity
    public static List<StageEntity> mapToDomainEntities(Context context, List<WorkStageEntity> workStageEntities, String winCode) {
        List<StageEntity> stageEntities = new ArrayList<>();
        for (WorkStageEntity workStageEntity : workStageEntities) {
            stageEntities.add(mapToDomainEntity(context, workStageEntity, winCode));
        }
        return stageEntities;
    }
}
