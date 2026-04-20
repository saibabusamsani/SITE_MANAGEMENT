package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MileStoneDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneBOQDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneChecklistDaoRoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneBoqQuantityEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.util.ArrayList;
import java.util.List;

public class MilestoneBOQDAO {

//    public static void saveOrUpdateMilestone(ContentResolver resolver, List<MilestoneEntity> milestoneBoqList, long syncTime) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONEBOQ;
//        Log.w("MilestoneBOQSListDAO2", "milestone before Save...");
//        int count=0;
//        if (syncTime == 0) {
//            List<ContentValues> valuesArray = new ArrayList<>();
//            for (MilestoneEntity entity : milestoneBoqList) {
//                if (entity.getBoqsWithQuantities() != null && !entity.getBoqsWithQuantities().isEmpty()) {
//                    for (int i = 0; i < entity.getBoqItemNumbers().size(); i++) {
//                        ContentValues values = milestoneBoqsListToValues(entity.getMilestoneNumber(),entity.getMilestoneName(), entity.getWorkOrderId(),
//                                entity.getBoqsWithQuantities().get(i),entity.getBoqItemNumbers().get(i));
//                        valuesArray.add(values);
//                        count++;
//                    }
//                }
//            }
//            ContentValues[] values = valuesArray.toArray(new ContentValues[count]);
//            Log.w("MilestoneBOQSvalues",values.toString());
//            resolver.bulkInsert(uri, values);
//            Log.w("MilestoneBOQSListDAO2", "Milestone after Save...");
//        } else {
//            for (MilestoneEntity entity : milestoneBoqList) {
//                if (entity.getBoqItemNumbers() != null && !entity.getBoqItemNumbers().isEmpty()) {
//
//                    for (int i = 0; i < entity.getBoqItemNumbers().size(); i++) {
//
//                        resolver.insert(uri, milestoneBoqsListToValues(entity.getMilestoneNumber(),entity.getMilestoneName(), entity.getWorkOrderId(),
//                                entity.getBoqsWithQuantities().get(i),entity.getBoqItemNumbers().get(i)));
//                    }
//                }
//                Log.w("MilestoneListDAO", "ward Saved..." + milestoneBoqList.size());
//
//            }
//        }
//    }
    public static void saveOrUpdateMilestone(Context context,List<MilestoneEntity> milestones, long syncTime) {
        MilestoneBOQDAORoom milestoneBOQDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneBOQDAORoom();

//        if (syncTime == 0) {
            for (MilestoneEntity milestoneEntity : milestones) {


                if (milestoneEntity.getBoqItemNumbers() != null && !milestoneEntity.getBoqItemNumbers().isEmpty()) {

                    for (int i = 0; i < milestoneEntity.getBoqItemNumbers().size(); i++) {
                        MilestoneBoqQuantityEntity milestoneBoqQuantityEntity = getMilestoneBoqQuantityEntity(milestoneEntity, i);
                        milestoneBOQDAORoom.insertMilestoneBOQ(milestoneBoqQuantityEntity);
                    }
                }
            //    Log.w("MilestoneListDAO", "ward Saved..." + milestoneBoqList.size());

//            }

               

 }

    }

    @NonNull
    private static MilestoneBoqQuantityEntity getMilestoneBoqQuantityEntity(MilestoneEntity milestoneEntity, int i) {
        MilestoneBoqQuantityEntity milestoneBoqQuantityEntity= new MilestoneBoqQuantityEntity();
        milestoneBoqQuantityEntity.setMilestoneNumber(milestoneEntity.getMilestoneNumber());
        milestoneBoqQuantityEntity.setMilestoneName(milestoneEntity.getMilestoneName());
        milestoneBoqQuantityEntity.setWinCode(milestoneEntity.getWorkOrderId());
        milestoneBoqQuantityEntity.setBoqItemNumber(milestoneEntity.getBoqItemNumbers().get(i));
        milestoneBoqQuantityEntity.setExecutedQuantity(milestoneEntity.getBoqsWithQuantities().get(i).getExecutedQuantity());
        milestoneBoqQuantityEntity.setEtlExecutedQty(milestoneEntity.getBoqsWithQuantities().get(i).getEtlExecutedQty());
        milestoneBoqQuantityEntity.setApprovedQuantity(milestoneEntity.getBoqsWithQuantities().get(i).getApprovedQuantity());
        return milestoneBoqQuantityEntity;
    }

    private static ContentValues milestoneBoqsListToValues(String milestoneNumber, String milestoneName,
                                                           String wincode, MilestoneBoqQuantityEntity boqEntity,String boqItemNumber) {
        ContentValues values = new ContentValues();
        values.put(MilestoneBOQ.MILESTONE_NUMBER, milestoneNumber);
        values.put(MilestoneBOQ.BOQ_ITEM_NUMBER,boqItemNumber);
        values.put(MilestoneBOQ.WINCODE, wincode);
        values.put(MilestoneBOQ.MILESTONE_NAME, milestoneName);
        values.put(MilestoneBOQ.MILESTONE_BOQ_APPROVED_QUANTITY, boqEntity.getApprovedQuantity());
        values.put(MilestoneBOQ.ETL_EXECUTED_QUANTITY, boqEntity.getEtlExecutedQty());
        values.put(MilestoneBOQ.EXECUTED_QUANTITY, boqEntity.getExecutedQuantity());
        return values;
    }


    public static List<String> loadMilestoneBoqs(Context context, String milestoneNumber, String winCode) {
        MilestoneBOQDAORoom milestoneBOQDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneBOQDAORoom();

//        List<String> boqsList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONEBOQ;
//
//        Cursor cursor = resolver.query(uri, new String[]{MilestoneBOQ.BOQ_ITEM_NUMBER}, MilestoneBOQ.MILESTONE_NUMBER + "=?",
//                new String[]{milestoneNumber}, null);
//        Log.d("BOQsUsingMilestoneId1", DatabaseUtils.dumpCursorToString(cursor));
//
//        while (cursor.moveToNext()) {
//
//            boqsList.add(cursor.getString(cursor.getColumnIndex(MilestoneBOQ.BOQ_ITEM_NUMBER)));
//        }
//        cursor.close();
        return  milestoneBOQDAORoom.loadMilestoneBoqs(milestoneNumber);
    }

    public static List<MilestoneEntity> loadMilestoneListUsingBoqID(Context context, String boqItemNumber) {
        MilestoneBOQDAORoom milestoneBOQDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneBOQDAORoom();
        List<MilestoneEntity> milestoneList = new ArrayList<>();

        List<MilestoneBoqQuantityEntity> milestoneBoqQuantityEntityList =milestoneBOQDAORoom.loadMilestoneListUsingBoqID(boqItemNumber);
         for (MilestoneBoqQuantityEntity milestoneBoqQuantity:milestoneBoqQuantityEntityList){
             MilestoneEntity milestoneEntity =new MilestoneEntity();
             milestoneEntity.setMilestoneNumber(milestoneBoqQuantity.getMilestoneNumber());
             milestoneEntity.setMilestoneName(milestoneBoqQuantity.getMilestoneName());
             milestoneList.add(milestoneEntity);

         }
//        List<MilestoneEntity> milestoneList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONEBOQ;
//
//        Cursor cursor = resolver.query(uri, new String[]{MilestoneBOQ.MILESTONE_NUMBER,MilestoneBOQ.MILESTONE_NAME}, MilestoneBOQ.BOQ_ITEM_NUMBER + "=?",
//                new String[]{boqItemNumber}, null);
//        while (cursor.moveToNext()) {
//            MilestoneEntity milestoneEntity=new MilestoneEntity();
//            milestoneEntity.setMilestoneNumber(cursor.getString(cursor.getColumnIndex(MilestoneBOQ.MILESTONE_NUMBER)));
//            milestoneEntity.setMilestoneName(cursor.getString(cursor.getColumnIndex(MilestoneBOQ.MILESTONE_NAME)));
//            milestoneList.add(milestoneEntity);
//        }
//        cursor.close();
        return milestoneList;
    }

    public static float loadBOQQuantity(Context context, String boqItemNumber) {
        MilestoneBOQDAORoom milestoneBOQDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneBOQDAORoom();
        float approvedQuantity=0;

       approvedQuantity= milestoneBOQDAORoom.loadBOQQuantity((boqItemNumber));
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONEBOQ;
//        float approvedQuantity=0;
//        Cursor cursor = resolver.query(uri, new String[]{MilestoneBOQ.MILESTONE_BOQ_APPROVED_QUANTITY},
//                MilestoneBOQ.BOQ_ITEM_NUMBER + "=?",
//                new String[]{boqItemNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            approvedQuantity = cursor.getFloat(cursor.getColumnIndex(MilestoneBOQ.MILESTONE_BOQ_APPROVED_QUANTITY));
//        }
//        cursor.close();
        return approvedQuantity;
    }
 public static float loadBOQEtlExecutedAndExecutedQuantity(Context context, String boqItemNumber,String coloumnName) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONEBOQ;
     MilestoneBOQDAORoom milestoneBOQDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneBOQDAORoom();

     float quantity=0;

     if (coloumnName.equals(MilestoneBOQ.ETL_EXECUTED_QUANTITY)) {
         quantity = milestoneBOQDAORoom.getEtlExecutedQuantity(boqItemNumber);
     } else if (coloumnName.equals(MilestoneBOQ.EXECUTED_QUANTITY)) {
         quantity = milestoneBOQDAORoom.getExecutedQuantity(boqItemNumber);
     }
//        if (coloumnName.equals(MilestoneBOQ.ETL_EXECUTED_QUANTITY)) Log.e("etlqnty","yes");

//        float Quantity=0;
//        Cursor cursor = resolver.query(uri, new String[]{coloumnName},
//                MilestoneBOQ.BOQ_ITEM_NUMBER + "=?",
//                new String[]{boqItemNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            Quantity = cursor.getFloat(cursor.getColumnIndex(coloumnName));
//        }
//        cursor.close();
        return quantity;
    }

    public static String loadMilestoneName(Context context, String milestoneNumber) {
        MilestoneBOQDAORoom milestoneBOQDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneBOQDAORoom();
        milestoneBOQDAORoom.loadMilestoneName(milestoneNumber);
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONEBOQ;
//        String milestoneName="";
//        Cursor cursor = resolver.query(uri, new String[]{MilestoneBOQ.MILESTONE_NAME}, MilestoneBOQ.MILESTONE_NUMBER + "=?",
//                new String[]{milestoneNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            milestoneName = cursor.getString(cursor.getColumnIndex(MilestoneBOQ.MILESTONE_NAME));
//        }
//        cursor.close();
        return  milestoneBOQDAORoom.loadMilestoneName(milestoneNumber);
    }


}
