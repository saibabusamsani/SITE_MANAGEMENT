package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MileStonesReadStatusEntity;
import com.leadwinner.gpms_upsida.dao.entity.MileStonesReadStatusRoomEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class MilestoneReadStatusDAO {

    public static void saveOrUpdateMilestones(Context context, List<MileStonesReadStatusEntity> mileStonesReadStatusEntities, long syncTime) {
        if (syncTime == 0) {
            List<MileStonesReadStatusRoomEntity> mileStonesReadStatusRoomList = new ArrayList<>();
            for (MileStonesReadStatusEntity entity : mileStonesReadStatusEntities) {
                MileStonesReadStatusRoomEntity values = milestonesToValues(entity);
                mileStonesReadStatusRoomList.add(values);
            }
            GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom().insertOrUpdate(mileStonesReadStatusRoomList);
            Log.w("MileStonesReadStatus", "MileStonesReadStatus Saved...");
        } else {
            for (MileStonesReadStatusEntity entity : mileStonesReadStatusEntities) {
                MileStonesReadStatusRoomEntity mileStonesReadStatusRoomEntity = GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom().
                        getMileStonesReadStatusById(entity.getId());
                if (mileStonesReadStatusRoomEntity != null) {
                    MileStonesReadStatusRoomEntity mileStonesReadStatusRoom = milestonesToValues(entity);
                    mileStonesReadStatusRoom.setMainMileStoneId(entity.getId());
                    GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom().updateMileStonesReadStatus(mileStonesReadStatusRoom);
                } else {
                    GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom().insertMileStonesReadStatus(milestonesToValues(entity));
                }
            }
        }
    }

    private static MileStonesReadStatusRoomEntity milestonesToValues(MileStonesReadStatusEntity entity) {
        MileStonesReadStatusRoomEntity values = new MileStonesReadStatusRoomEntity();
        values.setMainMileStoneId(entity.getId());
        values.setMileStoneId(entity.getRecordId());
        values.setWorkOrderId(entity.getWinCode());
        values.setEmployeeId(entity.getEmpConId());
        values.setReadStatus(entity.getReadStatus());
        if (entity.getReadStatus() == DBUtils.INBOX_READ) {
            values.setReadStatusSent(DBUtils.SYNC_SENT_ITEMS);
        }
        return values;
    }


    public static void changeReadStatus(Context context, String id) {
        if (Utils.getLoginDetails(context) != null) {
            String employeeId = SPHelper.getSP(context, "empDesgId");
            GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom()
                    .updateMileStonesReadStatusByEmployeeIdAndMileStoneId(DBUtils.INBOX_READ, employeeId, id);
        }
    }

    public static void changeReadStatusSent(Context context, String milestoneId) {
        GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom()
                .updateMileStonesReadStatusByMainMileStoneId(milestoneId, DBUtils.SYNC_SENT_ITEMS);
    }

    public static int getUnreadCount(Context context, String work_id) {
        if (Utils.getLoginDetails(context) != null) {
            String employeeId = SPHelper.getSP(context, "empDesgId");
            Integer count = GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom()
                    .getUnreadCount(employeeId, work_id, DBUtils.INBOX_UNREAD);
            if (count != null) {
                return count;
            } else {
                return 0;
            }

        } else {
            return 0;
        }
    }


    public static List<String> getMilestoneUnReadIds(Context context, String workId) {
        List<String> milestoneUnReadList;
        String employeeId = SPHelper.getSP(context, "empDesgId");
        milestoneUnReadList = GPMSRoomDataBase.getDatabase(context).milestoneReadStatusDAORoom()
                .getUnreadMilestoneIds(employeeId, workId, DBUtils.INBOX_UNREAD);
        if (milestoneUnReadList != null) {
            return milestoneUnReadList;
        } else {
            return Collections.emptyList();
        }
    }
/*
    public static List<String> getMilestoneUnReadIds(Cursor cursor, ContentResolver resolver) {
        if (cursor == null && cursor.getCount() == 0) {
            return Collections.emptyList();
        }
        List<String> milestonesList = new ArrayList<>(cursor.getCount());
        while (cursor.moveToNext()) {
            String milestoneId = cursor.getString(cursor.getColumnIndex(MileStonesReadStatus.MILESTONE_ID));
            milestonesList.add(milestoneId);
        }
        cursor.close();
        return milestonesList;
    }*/


//    public static String getMilestoneUnreadMainID(Context context, ContentResolver resolver, String milestoneId) {
//        String milestoneMainId = null;
//        if (Utils.getLoginDetails(context) != null) {
//            String employeeId = SPHelper.getSP(context, "empDesgId");
//
//            Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES_READ_STATUS,
//                    new String[]{MileStonesReadStatus.MILESTONE_ID},
//                    MileStonesReadStatus.EMP_ID + "=? and " + MileStonesReadStatus.MILESTONE_ID + "=?",
//                    new String[]{employeeId, milestoneId}, null);
//            if (cursor != null && cursor.getCount() > 0) {
//                Log.w("cursorcount", String.valueOf(cursor.getCount()));
//                cursor.moveToNext();
//                milestoneMainId = cursor.getString(cursor.getColumnIndex(MileStonesReadStatus.MILESTONE_ID));
//                Log.w("milestoneMainId", milestoneMainId);
//            }
//            if (cursor != null) {
//                cursor.close();
//            }
//        }
//        return milestoneMainId;
//    }

    /*public static String getMilestoneUnreadMainID(Context context, ContentResolver resolver, String milestoneId){
        String employeeId = Utils.getLoginDetails(context).getEmployeeId();
        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES_READ_STATUS,
                new String[]{MileStonesReadStatus.MAIN_ID},
                MileStonesReadStatus.EMP_ID + "=? and " + MileStonesReadStatus.MILESTONE_ID + "=?", new String[]{employeeId,milestoneId}, null);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();


        }
    }*/


}
