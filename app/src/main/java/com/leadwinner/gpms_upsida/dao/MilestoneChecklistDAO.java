package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneChecklistDaoRoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneChecklistEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class MilestoneChecklistDAO {

//    public static void saveMilestoneChecklist(ContentResolver resolver, String milestoneId, List<String> checklistId) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_CHECKLIST;
//        for (String id : checklistId) {
//            ContentValues values = new ContentValues();
//            values.put(MilestoneChecklist.MILESTONE_ID, milestoneId);
//            values.put(MilestoneChecklist.CHECKLIST_ID, id);
//            resolver.insert(uri, values);
//        }
//    }
    public static void saveMilestoneChecklist(Context context, String milestoneId, List<String> checklistIds) {
        MilestoneChecklistDaoRoom dao = GPMSRoomDataBase.getDatabase(context).milestoneChecklistDaoRoom();
        for (String checklistId : checklistIds) {
            MilestoneChecklistEntity checklist = new MilestoneChecklistEntity();
            checklist.setMilestoneId(Integer.parseInt(milestoneId));
            checklist.setCheckListId(Integer.parseInt(checklistId));
            dao.insertMilestoneChecklist(checklist);
        }
    }

//    public static void updateMilestoneChecklist(ContentResolver resolver, String milestoneId, List<String> checklistId) {
//
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_CHECKLIST;
//        resolver.delete(uri, MilestoneChecklist.MILESTONE_ID + "=?", new String[]{milestoneId});
//        for (String id : checklistId) {
//            ContentValues values = new ContentValues();
//            values.put(MilestoneChecklist.MILESTONE_ID, milestoneId);
//            values.put(MilestoneChecklist.CHECKLIST_ID, id);
//            resolver.insert(uri, values);
//        }
//    }
    public static void updateMilestoneChecklist(Context context, String milestoneId, List<String> checklistIds) {
        MilestoneChecklistDaoRoom dao = GPMSRoomDataBase.getDatabase(context).milestoneChecklistDaoRoom();

        // Delete existing records for the milestone ID
        dao.deleteMilestoneChecklistByMilestoneId(milestoneId);

        // Insert new records
        for (String checklistId : checklistIds) {
            MilestoneChecklistEntity checklist = new MilestoneChecklistEntity();
            checklist.setMilestoneId(Integer.parseInt(milestoneId));
            checklist.setCheckListId(Integer.parseInt(checklistId));
            dao.insertMilestoneChecklist(checklist);
        }
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteMilestonesCheckList(Context context) {
        MilestoneChecklistDaoRoom dao = GPMSRoomDataBase.getDatabase(context).milestoneChecklistDaoRoom();
        dao.deleteAllMilestoneChecklists();


    }
}
