package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;

/**
 * Created by Srinivasv on 8/29/2016.
 */
public class SMSDeliveryDAO {

//    public static void saveSMSDelivery(ContentResolver resolver, List<SMSDeliveryEntity> entity, String referenceNumber) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS_DELIVERY;
//
//        for (int i = 0; i < entity.size(); i++) {
//            resolver.insert(uri, employeeMessageToValues(entity.get(i), referenceNumber));
//            Log.w("SMSDeliveryDAO", "SMSDelivery Saved...");
//        }
//    }
//
//    public static void updateSMS(ContentResolver resolver, String referenceNumber, SMSDeliveryEntity entity) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS_DELIVERY;
//        ContentValues values = new ContentValues();
//        values.put(SMSDelivery.DELIVERED_AT, entity.getDeliveredAt());
//        values.put(SMSDelivery.DELIVERY_STATUS, entity.getDeliveryStatus());
//        values.put(SMSDelivery.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//        resolver.update(uri, values, SMSDelivery.MESSAGE_REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//        Log.w("SMSDeliveryDAO", "SMS Updated...");
//    }
//
//    private static ContentValues employeeMessageToValues(SMSDeliveryEntity entity, String referenceNumber) {
//        ContentValues values = new ContentValues();
//        values.put(SMSDelivery.DELIVERED_AT, entity.getDeliveredAt());
//        values.put(SMSDelivery.DELIVERY_STATUS, entity.getDeliveryStatus());
//        values.put(SMSDelivery.EMPLOYEE_ID, entity.getEmployeeId());
//        values.put(SMSDelivery.FIRST_NAME, entity.getEmployeeName());
//        values.put(SMSDelivery.DESIGNATION, entity.getDesignationName());
//        values.put(SMSDelivery.MESSAGE_REFERENCE_NUMBER, referenceNumber);
//        values.put(SMSDelivery.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//
//        return values;
//    }
//
//    public static List<SMSDeliveryEntity> loadSMSDelivery(ContentResolver resolver,
//                                                          String referenceNumber) {
//
//        Uri uri = OperationsProvider.CONTENT_URI_SMS_DELIVERY;
//        Cursor cursor = resolver.query(uri, null, SMSDelivery.MESSAGE_REFERENCE_NUMBER + "=?",
//                new String[]{referenceNumber}, null);
//
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//
//        List<SMSDeliveryEntity> smsDeliveryList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            SMSDeliveryEntity entity = new SMSDeliveryEntity();
//            entity.setDeliveredAt(cursor.getLong(cursor.getColumnIndex(SMSDelivery.DELIVERED_AT)));
//            entity.setDeliveryStatus(cursor.getInt(cursor.getColumnIndex(SMSDelivery.DELIVERY_STATUS)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(SMSDelivery.EMPLOYEE_ID)));
//            entity.setEmployeeName(cursor.getString(cursor.getColumnIndex(SMSDelivery.FIRST_NAME)));
//            entity.setDesignationName(cursor.getString(cursor.getColumnIndex(SMSDelivery.DESIGNATION)));
//            smsDeliveryList.add(entity);
//        }
//
//        cursor.close();
//
//        return smsDeliveryList;
//    }
//
//    public static List<SMSDeliveryEntity> functionaryId(ContentResolver resolver,
//                                                        String referenceNumber) {
//        Uri uri = OperationsProvider.CONTENT_URI_SMS_DELIVERY;
//        Cursor cursor = resolver.query(uri, null, SMSDelivery.MESSAGE_REFERENCE_NUMBER + "=?",
//                new String[]{referenceNumber}, null);
//
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//        List<SMSDeliveryEntity> employeeId = new ArrayList<>();
//        while (cursor.moveToNext()) {
//            SMSDeliveryEntity entity = new SMSDeliveryEntity();
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(SMSDelivery.EMPLOYEE_ID)));
//            entity.setDeliveryStatus(cursor.getInt(cursor.getColumnIndex(SMSDelivery.DELIVERY_STATUS)));
//            entity.setDeliveredAt(cursor.getLong(cursor.getColumnIndex(SMSDelivery.DELIVERED_AT)));
//            employeeId.add(entity);
//        }
//
//        cursor.close();
//
//        return employeeId;
//    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteSMSDelivery(Context context) {
        GPMSRoomDataBase.getDatabase(context).smsDeliveryRoomDAO().deleteAll();
    }
}
