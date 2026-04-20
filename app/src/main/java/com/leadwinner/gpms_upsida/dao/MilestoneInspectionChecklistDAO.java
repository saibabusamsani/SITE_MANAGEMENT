package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionChecklistEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class MilestoneInspectionChecklistDAO {

//    public static void saveMilestoneInspectionChecklist(ContentResolver resolver, String milestoneId, List<ChecklistEntity> checklist) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_CHECKLIST;
//        if (checklist != null && !checklist.isEmpty()) {
//            for (ChecklistEntity entity : checklist) {
//                ContentValues values = new ContentValues();
//                values.put(MilestoneInspectionChecklist.MILESTONE_ID, milestoneId);
//                values.put(MilestoneInspectionChecklist.CHECKLIST_ID, entity.getCheckListId());
//                values.put(MilestoneInspectionChecklist.CHECKLIST_NAME, entity.getName());
//                values.put(MilestoneInspectionChecklist.CHECKLIST_STATUS, entity.getStatus());
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<ChecklistEntity> loadMilestoneInspectionChecklist(String milestoneId, ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_CHECKLIST;
//        Cursor cursor = resolver.query(uri, null, MilestoneInspectionChecklist.MILESTONE_ID + "=?", new String[]{milestoneId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            List<ChecklistEntity> checklist = new ArrayList<>();
//            while (cursor.moveToNext()) {
//                ChecklistEntity entity = new ChecklistEntity();
//                entity.setCheckListId(cursor.getString(cursor.getColumnIndex(MilestoneInspectionChecklist.CHECKLIST_ID)));
//                entity.setName(cursor.getString(cursor.getColumnIndex(MilestoneInspectionChecklist.CHECKLIST_NAME)));
//                entity.setStatus(cursor.getInt(cursor.getColumnIndex(MilestoneInspectionChecklist.CHECKLIST_STATUS)));
//
//                checklist.add(entity);
//            }
//            return checklist;
//        }
//        cursor.close();
//        return null;
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deleteMilestoneInspectionCheckList(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_CHECKLIST;
//        resolver.delete(uri, null, null);
//    }

    public static void saveMilestoneInspectionChecklist(Context context, String milestoneId, List<ChecklistEntity> checklist) {
        if (checklist != null && !checklist.isEmpty()) {
            MilestoneInspectionChecklistDAORoom milestoneInspectionChecklistDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneInspectionChecklistDAORoom();
            for (ChecklistEntity entity : checklist) {
                MilestoneInspectionChecklistEntity milestoneInspectionChecklistEntity = new MilestoneInspectionChecklistEntity();
                milestoneInspectionChecklistEntity.setMilestoneId(milestoneId);
                milestoneInspectionChecklistEntity.setCheckListId(entity.getCheckListId());
                milestoneInspectionChecklistEntity.setCheckListName(entity.getName());
                milestoneInspectionChecklistEntity.setCheckListStatus(entity.getStatus());
                milestoneInspectionChecklistDAORoom.saveMilestoneInspectionChecklist(milestoneInspectionChecklistEntity);
            }
        }
    }

    public static List<ChecklistEntity> loadMilestoneInspectionChecklist(Context context, String milestoneId) {
        MilestoneInspectionChecklistDAORoom milestoneInspectionChecklistDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneInspectionChecklistDAORoom();
        List<MilestoneInspectionChecklistEntity> checklistEntities = milestoneInspectionChecklistDAORoom.loadMilestoneInspectionChecklist(milestoneId);

        if (checklistEntities != null && !checklistEntities.isEmpty()) {
            return convertToChecklistEntities(checklistEntities);
        }
        return new ArrayList<>();
    }

    private static List<ChecklistEntity> convertToChecklistEntities(List<MilestoneInspectionChecklistEntity> checklistEntities) {
        List<ChecklistEntity> checklist = new ArrayList<>();
        for (MilestoneInspectionChecklistEntity entity : checklistEntities) {
            ChecklistEntity checklistEntity = new ChecklistEntity();
            checklistEntity.setMilestoneId(entity.getMilestoneId());
            checklistEntity.setCheckListId(entity.getCheckListId());
            checklistEntity.setName(entity.getCheckListName());
            checklistEntity.setStatus(entity.getCheckListStatus());
            checklist.add(checklistEntity);
        }
        return checklist;
    }

    public static void deleteMilestoneInspectionCheckList(Context context) {
        MilestoneInspectionChecklistDAORoom milestoneInspectionChecklistDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneInspectionChecklistDAORoom();
        milestoneInspectionChecklistDAORoom.deleteAllMilestoneInspectionChecklists();
        Log.d("MilestoneInspectionDAO", "All milestone inspection checklists deleted.");
    }

}
