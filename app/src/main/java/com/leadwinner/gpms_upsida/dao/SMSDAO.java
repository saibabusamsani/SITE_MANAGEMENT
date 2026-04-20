package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.SMSEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSRoomEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by Srinivasv on 8/25/2016.
 */
public class SMSDAO {

//    public static void saveSMS(ContentResolver resolver, SMSEntity entity) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS;
//        resolver.insert(uri, smsToValues(entity));
//
//        //SMSDeliveryDAO.saveSMSDelivery(resolver, entity.getEmployeeMessagesEntities(), entity.getMessageReferenceNumber());
//        Log.w("SMSDAO", "SMS Saved : " + entity);
//    }

//    public static void updateSMS(ContentResolver resolver, String referenceNumber, String empId, long createdAt) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS;
//
//        ContentValues values = new ContentValues();
//        values.put(SMS.CREATED_AT, createdAt);
//
//        resolver.update(uri, values, SMS.MESSAGE_REFERENCE_NUMBER + "=? and " +
//                SMS.EMPLOYEE_ID + "=? ", new String[]{referenceNumber, empId});
//        Log.w("SMSDAO", "SMS Updated...");
//    }
//
private static SMSRoomEntity smsToValues(SMSEntity entity) {
    SMSRoomEntity values = new SMSRoomEntity();
    values.setWinCode(entity.getWinCode());
    values.setWorkOrderId(entity.getWinCode());
    values.setMessage(entity.getMessage());
    values.setCreatedAt(entity.getCreatedDate());
    values.setMessageReferenceNumber(entity.getMessageReferenceNumber());
    values.setDeliveredAt(entity.getDeliveredAt());
    values.setDeliveryStatus(entity.getDeliveryStatus());
    values.setEmployeeId(entity.getEmpConId());
    values.setSyncStatus(DBUtils.SYNC_OUTBOX);
    return values;
}

//    public static void updateSMS(ContentResolver resolver, String referenceNumber, String empId, SMSEntity entity) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS;
//        try {
//            ContentValues values = new ContentValues();
//            values.put(SMS.DELIVERED_AT, entity.getDeliveredAt());
//            values.put(SMS.DELIVERY_STATUS, entity.getDeliveryStatus());
//            values.put(SMS.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//            resolver.update(uri, values, SMS.MESSAGE_REFERENCE_NUMBER + "=? and " + SMS.EMPLOYEE_ID + " =?",
//                    new String[]{referenceNumber, empId});
//            Log.w("SMSDeliveryDAO", "SMS Updated...");
//        }catch (Exception e){
//
//        }
//
//    }

//    public static List<SMSEntity> loadSMS(Cursor cursor, ContentResolver resolver, Context context) {
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//
//        List<SMSEntity> smsList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            SMSEntity entity = new SMSEntity();
//            entity.setMessage(cursor.getString(cursor.getColumnIndex(SMS.MESSAGE)));
//            entity.setCreatedDate(cursor.getLong(cursor.getColumnIndex(SMS.CREATED_AT)));
//            entity.setMessageReferenceNumber(cursor.getString(cursor.getColumnIndex(SMS.MESSAGE_REFERENCE_NUMBER)));
//            entity.setWinCode(cursor.getString(cursor.getColumnIndex(SMS.WIN_CODE)));
//            entity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
//            entity.setEmpConId(cursor.getString(cursor.getColumnIndex(SMS.EMPLOYEE_ID)));
//            entity.setDeliveryStatus(cursor.getInt(cursor.getColumnIndex(SMS.DELIVERY_STATUS)));
//            entity.setDeliveredAt(cursor.getLong(cursor.getColumnIndex(SMS.DELIVERED_AT)));
//            smsList.add(entity);
//            Log.w("SMSDAO", "SMS Loaded : " + entity);
//        }
//
//        cursor.close();
//        return smsList;
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deleteSMS(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS;
//        resolver.delete(uri, null, null);
//    }

    public static void deleteSMSFunctionary(ContentResolver resolver, String referenceNumber) {
        Uri uri = OperationsProvider.CONTENT_URI_SMS;
        resolver.delete(uri, SMS.MESSAGE_REFERENCE_NUMBER + "=? " , new String[]{referenceNumber});
    }

    public static void saveSMS(Context context, SMSEntity entity) {
        // Get the DAO instance
        SMSDAORoom smsDAORoom = GPMSRoomDataBase.getDatabase(context).smsdaoRoom();
        // Insert the SMS entity using Room
        SMSRoomEntity smsRoom = smsToValues(entity);
        smsRoom.setSyncStatus(DBUtils.SYNC_OUTBOX);
        smsDAORoom.insertSMS(smsRoom);
        Log.w("SMSDAO", "SMS Saved: " + entity);
    }

    public static void updateSMS(Context context, String referenceNumber, String empId, SMSEntity entity) {
        SMSDAORoom smsDAORoom = GPMSRoomDataBase.getDatabase(context).smsdaoRoom();

        // First, check if the SMS entity exists
        SMSRoomEntity existingSMS = smsDAORoom.getSMS(referenceNumber, empId);

        if (existingSMS != null) {
            existingSMS.setDeliveredAt(entity.getDeliveredAt());
            existingSMS.setDeliveryStatus(entity.getDeliveryStatus());
            existingSMS.setSyncStatus(DBUtils.SYNC_OUTBOX);

            // Update the entity
            int rowsUpdated = smsDAORoom.updateSMS(existingSMS);

            // Log the number of rows updated
            Log.w("SMSDeliveryDAO", "SMS Updated: " + rowsUpdated + " rows affected.");
        } else {
            Log.w("SMSDeliveryDAO", "SMS not found for the given reference and employee ID");
        }
    }

    public static List<SMSEntity> loadSMS(Context context) {
        SMSDAORoom smsDAORoom = GPMSRoomDataBase.getDatabase(context).smsdaoRoom();
        // Fetch SMS records using Room
        List<SMSRoomEntity> smsList = smsDAORoom.getSMSByWinCodeAndEmployeeId();

        if (smsList == null || smsList.isEmpty()) {
            return Collections.emptyList();
        }

        List<SMSEntity> smsEntities = new ArrayList<>();
        for (SMSRoomEntity smsRoomEntity : smsList) {
            SMSEntity entity = new SMSEntity();
            entity.setMessage(smsRoomEntity.getMessage());
            entity.setCreatedDate(smsRoomEntity.getCreatedAt());
            entity.setMessageReferenceNumber(smsRoomEntity.getMessageReferenceNumber());
            entity.setWinCode(smsRoomEntity.getWinCode());
            entity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
            entity.setEmpConId(smsRoomEntity.getEmployeeId());
            entity.setDeliveryStatus(smsRoomEntity.getDeliveryStatus());
            entity.setDeliveredAt(smsRoomEntity.getDeliveredAt());
            smsEntities.add(entity);
        }
        return smsEntities;
    }

    public static void deleteSMS(Context context) {
        SMSDAORoom smsDAORoom = GPMSRoomDataBase.getDatabase(context).smsdaoRoom();
        smsDAORoom.deleteAllSMS();
        Log.w("SMSDAO", "All SMS records deleted.");
    }


}

