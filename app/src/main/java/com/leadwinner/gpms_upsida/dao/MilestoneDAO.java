package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MileStoneDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class MilestoneDAO {

    public static void saveOrUpdateMilestones(Context context, List<MilestoneEntity> milestonesList, long syncTime) {
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();


        if (syncTime == 0) {
            // Insert all milestones
            milestoneDao.insertMilestones(milestonesList);

            // Process related data
            for (MilestoneEntity entity : milestonesList) {
                if (entity.getCheckListIds() != null && !entity.getCheckListIds().isEmpty()) {
                    MilestoneChecklistDAO.saveMilestoneChecklist(context, entity.getMilestoneNumber(), entity.getCheckListIds());
                }
            }

            MilestoneBOQDAO.saveOrUpdateMilestone(context, milestonesList, syncTime);

        } else {
            for (MilestoneEntity entity : milestonesList) {
                boolean exists = milestoneDao.milestoneExists(entity.getMilestoneNumber()) > 0;

                if (exists) {
                    // Update milestone
                    milestoneDao.updateMilestones(List.of(entity));

                    if (entity.getCheckListIds() != null && !entity.getCheckListIds().isEmpty()) {
                        MilestoneChecklistDAO.updateMilestoneChecklist(context, entity.getMilestoneNumber(), entity.getCheckListIds());
                    }

                    Log.w("MilestoneDAO", "Milestone Updated...");
                } else {
                    // Insert milestone
                    milestoneDao.insertMilestones(List.of(entity));

                    if (entity.getCheckListIds() != null && !entity.getCheckListIds().isEmpty()) {
                        MilestoneChecklistDAO.saveMilestoneChecklist(context, entity.getMilestoneNumber(), entity.getCheckListIds());
                    }

                    Log.w("MilestoneDAO", "Milestone Saved...");
                }
            }

            MilestoneBOQDAO.saveOrUpdateMilestone(context, milestonesList, syncTime);
        }
    }

//    public static void saveOrUpdateMilestones(ContentResolver resolver, List<MilestoneEntity> milestonesList, long syncTime) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONES;
//        if (syncTime == 0) {
//            List<ContentValues> valuesArray = new ArrayList<>();
//            for (MilestoneEntity entity : milestonesList) {
//                ContentValues values = milestonesToValues(entity);
//                valuesArray.add(values);
//                if (entity.getCheckListIds() != null && !entity.getCheckListIds().isEmpty()) {
//                   // MilestoneChecklistDAO.saveMilestoneChecklist(resolver, entity.getMilestoneNumber(), entity.getCheckListIds());
//                }
//            }
//            ContentValues[] values = valuesArray.toArray(new ContentValues[milestonesList.size()]);
//            resolver.bulkInsert(uri, values);
//            MilestoneBOQDAO.saveOrUpdateMilestone(resolver,milestonesList,syncTime);
//
//        } else {
//            for (MilestoneEntity entity : milestonesList) {
//                Log.w("MilestoneDAO", "milestonesList : " + milestonesList);
//                Cursor cursor = resolver.query(uri, null, Milestone.MILESTONE_NUMBER + "=?", new String[]{entity.getMilestoneNumber()}, null);
//                if (cursor != null && cursor.getCount() > 0) {
//                    resolver.update(uri, milestonesToValues(entity), Milestone.MILESTONE_NUMBER + "=?", new String[]{entity.getMilestoneNumber()});
//                    if (entity.getCheckListIds() != null && !entity.getCheckListIds().isEmpty()) {
//                        MilestoneChecklistDAO.updateMilestoneChecklist(resolver, entity.getMilestoneNumber(), entity.getCheckListIds());
//                    }
//                    Log.w("MilestoneDAO", "Milestone Updated...");
//                } else {
//                    resolver.insert(uri, milestonesToValues(entity));
//                    if (entity.getCheckListIds() != null && !entity.getCheckListIds().isEmpty()) {
//                        MilestoneChecklistDAO.saveMilestoneChecklist(resolver, entity.getMilestoneNumber(), entity.getCheckListIds());
//                    }
//
//                    Log.w("MilestoneDAO", "Milestone Saved...");
//                }
//                cursor.close();
//            }
//            MilestoneBOQDAO.saveOrUpdateMilestone(resolver,milestonesList,syncTime);
//
//        }
//
//
//    }

    public static void updateInitialMilestoneInspectionStatus(Context context, String milestoneId) {
//        ContentValues values = new ContentValues();
//        values.put(Milestone.IS_INSPECTION_COMPLETED, DBUtils.BOOLEAN_TRUE);
//        resolver.update(OperationsProvider.CONTENT_URI_MILESTONES, values,
//                Milestone.MILESTONE_NUMBER + "=?", new String[]{milestoneId});
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();
        milestoneDao.updateInitialMilestoneInspectionStatus(Integer.parseInt(milestoneId));
        Log.w("MilestoneDAO", "Initial milestone inspection status updated...");
    }

//    private static ContentValues milestonesToValues(MilestoneEntity entity) {
//        ContentValues values = new ContentValues();
//        values.put(Milestone.MILESTONE_ID, entity.getId());
//        values.put(Milestone.WORK_ORDER_ID, entity.getWorkOrderId());
//        values.put(Milestone.MILESTONE_NUMBER, entity.getMilestoneNumber());
//        values.put(Milestone.MILESTONE_NAME, entity.getMilestoneName());
//        values.put(Milestone.DESCRIPTION, entity.getDescription());
//        values.put(Milestone.WEIGHTAGE_PERCENTAGE, entity.getWeightagePercentage());
//        values.put(Milestone.PROGRESS_PERCENTAGE, entity.getProgressPercentage());
//        values.put(Milestone.START_DATE, entity.getStartDate());
//        values.put(Milestone.END_DATE, entity.getEndDate());
//        values.put(Milestone.MILESTONE_TYPE, entity.getMilestoneType());
//        values.put(Milestone.MILESTONE_READ_STATUS,entity.getMileStoneReadStatus());
//        if (entity.isInspectionCompleted()) {
//            values.put(Milestone.IS_INSPECTION_COMPLETED, DBUtils.BOOLEAN_TRUE);
//        } else {
//            values.put(Milestone.IS_INSPECTION_COMPLETED, DBUtils.BOOLEAN_FALSE);
//        }
//        if(entity.getMileStoneReadStatus() == 0){
//            values.put(MBookRecordingNew.READ_STATUS_SENT, DBUtils.SYNC_PENDING);
//        }else {
//            values.put(MBookRecordingNew.READ_STATUS_SENT, DBUtils.SYNC_SENT_ITEMS);
//        }
//        values.put(Milestone.MILESTONE_STATUS, entity.getMilestoneStatus());
//        values.put(Milestone.STAGE_ID, entity.getStageId());
//        return values;
//    }

    public static List<MilestoneEntity> loadAllMilestones(Context context,String wincode) {
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();
        //        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//        List<MilestoneEntity> milestonesList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            MilestoneEntity entity = new MilestoneEntity();
//            entity.setId(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_ID)));
//            entity.setWorkOrderId(cursor.getString(cursor.getColumnIndex(Milestone.WORK_ORDER_ID)));
//            entity.setMilestoneNumber(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_NUMBER)));
//            entity.setMilestoneName(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_NAME)));
//            entity.setDescription(cursor.getString(cursor.getColumnIndex(Milestone.DESCRIPTION)));
//            entity.setWeightagePercentage(cursor.getFloat(cursor.getColumnIndex(Milestone.WEIGHTAGE_PERCENTAGE)));
//            entity.setProgressPercentage(cursor.getFloat(cursor.getColumnIndex(Milestone.PROGRESS_PERCENTAGE)));
//          /*  entity.setChecklist(MilestoneChecklistDAO.loadChecklist(cursor.getString(cursor.
//                    getColumnIndex(Milestone.MILESTONE_ID)), resolver));*/
//            entity.setStartDate(cursor.getLong(cursor.getColumnIndex(Milestone.START_DATE)));
//            entity.setEndDate(cursor.getLong(cursor.getColumnIndex(Milestone.END_DATE)));
//            entity.setMilestoneType(cursor.getInt(cursor.getColumnIndex(Milestone.MILESTONE_TYPE)));
//            entity.setMileStoneReadStatus(cursor.getInt(cursor.getColumnIndex(Milestone.MILESTONE_READ_STATUS)));
//            if (cursor.getInt(cursor.getColumnIndex(Milestone.IS_INSPECTION_COMPLETED)) == DBUtils.BOOLEAN_TRUE) {
//                entity.setIsInspectionCompleted(true);
//            } else {
//                entity.setIsInspectionCompleted(false);
//            }
//            entity.setMilestoneStatus(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_STATUS)));
//            entity.setStageId(cursor.getInt(cursor.getColumnIndex(Milestone.STAGE_ID)));
//            milestonesList.add(entity);
//        }
//        cursor.close();
        return milestoneDao.loadMilestonesByWorkOrderId(wincode);
    }
    public static MilestoneEntity loadSignleMilestone(Context context,String winCode,String milestoneNumber) {
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();

//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES, null,
//                Milestone.WORK_ORDER_ID + "=? and "+Milestone.MILESTONE_NUMBER+"=?", new String[]{winCode,milestoneNumber}, null);
//        MilestoneEntity entity = new MilestoneEntity();
//
//        if (cursor != null && cursor.getCount()>0) {
//            cursor.moveToFirst();
//            entity.setId(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_ID)));
//            entity.setWorkOrderId(cursor.getString(cursor.getColumnIndex(Milestone.WORK_ORDER_ID)));
//            entity.setMilestoneNumber(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_NUMBER)));
//            entity.setMilestoneName(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_NAME)));
//            entity.setDescription(cursor.getString(cursor.getColumnIndex(Milestone.DESCRIPTION)));
//            entity.setWeightagePercentage(cursor.getFloat(cursor.getColumnIndex(Milestone.WEIGHTAGE_PERCENTAGE)));
//            entity.setProgressPercentage(cursor.getFloat(cursor.getColumnIndex(Milestone.PROGRESS_PERCENTAGE)));
//          /*  entity.setChecklist(MilestoneChecklistDAO.loadChecklist(cursor.getString(cursor.
//                    getColumnIndex(Milestone.MILESTONE_ID)), resolver));*/
//            entity.setStartDate(cursor.getLong(cursor.getColumnIndex(Milestone.START_DATE)));
//            entity.setEndDate(cursor.getLong(cursor.getColumnIndex(Milestone.END_DATE)));
//            entity.setMilestoneType(cursor.getInt(cursor.getColumnIndex(Milestone.MILESTONE_TYPE)));
//            entity.setMileStoneReadStatus(cursor.getInt(cursor.getColumnIndex(Milestone.MILESTONE_READ_STATUS)));
//            if (cursor.getInt(cursor.getColumnIndex(Milestone.IS_INSPECTION_COMPLETED)) == DBUtils.BOOLEAN_TRUE) {
//                entity.setIsInspectionCompleted(true);
//            } else {
//                entity.setIsInspectionCompleted(false);
//            }
//            entity.setMilestoneStatus(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_STATUS)));
//            entity.setStageId(cursor.getInt(cursor.getColumnIndex(Milestone.STAGE_ID)));
//        }
//
//        cursor.close();

        return milestoneDao.loadSingleMilestone(winCode,milestoneNumber);
    }


    /**
     * Fetches milestones id and name from the db for a particular work except Work Initilisation Milestone
     *
     * @param workId   Id of the work for which milestones are fetched
     * @param resolver ContentResolver
     * @return List of milestones containing id and name
     */
    public static List<MilestoneEntity> loadMilestonesForBOQMapping(Context context,String workId) {
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();

//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES,
//                null, Milestone.WORK_ORDER_ID + "=? AND " + Milestone.MILESTONE_TYPE + "!=?",
//                new String[]{workId, "" + Utils.MILESTONE_INITIATION}, null);
//
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//
//        List<MilestoneEntity> milestonesList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            MilestoneEntity entity = new MilestoneEntity();
//            entity.setId(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_ID)));
//            entity.setMilestoneName(cursor.getString(cursor.getColumnIndex(Milestone.MILESTONE_NAME)));
//            entity.setStageId(cursor.getInt(cursor.getColumnIndex(Milestone.STAGE_ID)));
//
//            milestonesList.add(entity);
//        }
//        cursor.close();
        return milestoneDao.loadMilestonesForBOQMapping(workId,Utils.MILESTONE_INITIATION);
    }
    public static double avgOfMilestones(Context context,int stageId,String winCode){
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();


//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES,
//                new String[]{"AVG("+Milestone.PROGRESS_PERCENTAGE+")AS avg"}, Milestone.STAGE_ID + "=? and "+Milestone.WORK_ORDER_ID + "=?",new String[]{""+stageId,winCode}, null);
//        cursor.moveToFirst();

//        Log.i("avgMileStone123", DatabaseUtils.dumpCursorToString(cursor));
        double avg=Utils.roundTwoDecimalsBigDec(milestoneDao.avgOfMilestones(stageId,winCode));
        return avg;
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteMilestones(Context context) {
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();

        milestoneDao.deleteAllMilestones();
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteMilestone(Context context, String workId) {
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();

        milestoneDao.deleteMilestone(workId);
    }

    public static String getWorkId(Context context, String milestoneId) {
        String workId = null;
        MileStoneDAORoom milestoneDao = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom();

        milestoneDao.getWorkId(milestoneId);
        return workId;
    }
    public static List <Integer>  getStageIds(Context context, String winCode) {
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES,
//                new String[]{Milestone.STAGE_ID}, Milestone.WORK_ORDER_ID + "=?", new String[]{winCode}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//           while (cursor.moveToNext()){
//               stageIds.add(cursor.getString(cursor.getColumnIndex(Milestone.STAGE_ID)));
//           }
//        }
//        cursor.close();
        return GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom().getStageIds(winCode);
    }

}
