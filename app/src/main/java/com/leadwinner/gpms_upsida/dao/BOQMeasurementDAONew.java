package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.BoqMeasurementRoomEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Created by office999 on 21/05/2016.
 */
public class BOQMeasurementDAONew {

//    public static void saveBOQMeasurement(ContentResolver resolver, String mbookRecordingId,
//                                          List<BOQMeasurementEntity> boqMeasurementList, Context context) {
//        Uri uri = OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW;
//        for (int i = 0; i < boqMeasurementList.size(); i++) {
//            try {
//                BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);
//                if (boqMeasurementEntity.getSerialNo() == 0) {
//                    boqMeasurementEntity.setSerialNo(i);
//                }
//
//                if (boqMeasurementEntity.getBoqItemNumber().equals("" + DBUtils.SYNC_OUTBOX)) {
//                    String boqId = UnapprovedBOQDAO.getBOQId(context, boqMeasurementEntity.getReferenceNumber());
//                    if (boqId != null) {
//                        boqMeasurementEntity.setBoqId(boqId);
//                        boqMeasurementEntity.setBoqItemNumber(boqId);
//
//                    }
//                }
//
//                //for check measurement
//                if (boqMeasurementEntity.getBoqMeasurementId() == null) {
//                    boqMeasurementEntity.setBoqMeasurementId(UUID.randomUUID().toString());
//                }
//
//                ContentValues values = boqMeasurementToValues(boqMeasurementEntity);
//                values.put(BOQMeasurementNew.BOQ_MEASUREMENT_ID, boqMeasurementEntity.getBoqMeasurementId());
//                values.put(BOQMeasurementNew.BOQ_ID, boqMeasurementEntity.getBoqId());
//                values.put(BOQMeasurementNew.REFERENCE_NUMBER, boqMeasurementEntity.getReferenceNumber());
//                values.put(BOQMeasurementNew.MBOOK_RECORDING_ID, mbookRecordingId);
//                values.put(BOQMeasurementNew.CHECK_MEASURED_PER_CAL, boqMeasurementEntity.getCheckedPercentage());
//                resolver.insert(uri, values);
//
//                MeasurementDAONew.saveMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(),
//                        boqMeasurementEntity.getMeasurementsList());
//            }catch (Exception e)
//            {
//                e.printStackTrace();
//            }
//        }
//    }


    public static void saveBOQMeasurement(Context context, String mbookRecordingId, List<BOQMeasurementEntity> boqMeasurementList) {
        BOQMeasurementDAONewRoom dao = GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom();

        for (int i = 0; i < boqMeasurementList.size(); i++) {
            try {
                BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);

                // Assign serial number if not already set
                if (boqMeasurementEntity.getSerialNo() == 0) {
                    boqMeasurementEntity.setSerialNo(i);
                }

                // Update BOQ ID and item number for unapproved BOQs
                if (boqMeasurementEntity.getBoqItemNumber().equals("" + DBUtils.SYNC_OUTBOX)) {
                    String boqId = UnapprovedBOQDAO.getBOQId(context, boqMeasurementEntity.getReferenceNumber());
                    if (boqId != null) {
                        boqMeasurementEntity.setBoqId(boqId);
                        boqMeasurementEntity.setBoqItemNumber(boqId);
                    }
                }

                // Assign a new UUID if the BOQ measurement ID is null
                if (boqMeasurementEntity.getBoqMeasurementId() == null) {
                    boqMeasurementEntity.setBoqMeasurementId(UUID.randomUUID().toString());
                }

                BoqMeasurementRoomEntity values = boqMeasurementToValues(boqMeasurementEntity);
                values.setBoqMeasurementId(boqMeasurementEntity.getBoqMeasurementId());
                values.setBoqId(boqMeasurementEntity.getBoqId());
                values.setReferenceNumber(boqMeasurementEntity.getReferenceNumber());
                values.setMbookRecordingId(mbookRecordingId);
                values.setCheckedPercentage(boqMeasurementEntity.getCheckedPercentage());


                // Insert the BOQ measurement into the database
                dao.insert(values);

                // Save the related measurements list
                MeasurementDAONew.saveMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(),
                        boqMeasurementEntity.getMeasurementsList());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

//    public static void updateBOQMeasurement(Context context, String mbookRecordingId,
//                                            List<BOQMeasurementEntity> boqMeasurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW;
//        for (int i = 0; i < boqMeasurementList.size(); i++) {
//            BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);
//            boqMeasurementEntity.setSerialNo(i);
//            resolver.update(uri, boqMeasurementToValues(boqMeasurementEntity),
//                    BOQMeasurementNew.MBOOK_RECORDING_ID + "=? and " + BOQMeasurementNew.BOQ_ITEM_NUMBER + "=?",
//                    new String[]{mbookRecordingId, boqMeasurementEntity.getBoqItemNumber()});
//            MeasurementDAONew.updateMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(),
//                    boqMeasurementEntity.getMeasurementsList());
//        }
//    }

    public static void updateBOQMeasurement(Context context, String mbookRecordingId,
                                            List<BOQMeasurementEntity> boqMeasurementList) {
        BOQMeasurementDAONewRoom dao = GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom();

        for (int i = 0; i < boqMeasurementList.size(); i++) {
            BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);
            boqMeasurementEntity.setSerialNo(i);
            BoqMeasurementRoomEntity boqMeasurementRoomEntity = boqMeasurementToValues(boqMeasurementEntity);
            boqMeasurementRoomEntity.setMbookRecordingId(mbookRecordingId);
            dao.update(boqMeasurementRoomEntity);
            MeasurementDAONew.updateMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(),
                    boqMeasurementEntity.getMeasurementsList());
        }
    }


    private static BoqMeasurementRoomEntity boqMeasurementToValues(BOQMeasurementEntity entity) {
        BoqMeasurementRoomEntity values = new BoqMeasurementRoomEntity();
        values.setMeasuredQuantity(entity.getMeasuredQuantity());
        values.setDeviationsAddition(entity.getDeviationsAddition());
        values.setDeviationsDeduction(entity.getDeviationsDeduction());
        values.setBoqItemNumber(entity.getBoqItemNumber());
        values.setAliasName(entity.getAliasName());
        if (entity.isNewBOQ()) {
            values.setIsNewBOQ(DBUtils.BOOLEAN_TRUE);
        }
        values.setUomId(entity.getUomId());
        values.setUomName(entity.getUomName());
        values.setBoqItemDescription(entity.getBoqItemDescription());
        values.setSerialNo((int) entity.getSerialNo());
        values.setMilestoneNumber(entity.getMilestoneNumber());
        values.setTempExecutedQuantity(entity.getTempExecutedQuantity());
        values.setCheckedPercentage(entity.getCheckedPercentage());
        return values;
    }

    /**
     * Checks whether the mb recording has any boqs which are not synced with server
     */
//    public static boolean isSyncedWithServer(ContentResolver resolver, String mbookRecordingId) {
//        Uri uri = OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, BOQMeasurementNew.MBOOK_RECORDING_ID + "=? AND "
//                + BOQMeasurementNew.BOQ_ID + "=?", new String[]{mbookRecordingId, "" + DBUtils.SYNC_OUTBOX}, null);
//        return !(cursor != null && cursor.getCount() > 0);
//    }
    public static boolean isSyncedWithServer(Context context, String mbookRecordingId) {
        int count = GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom()
                .isSyncedWithServer(mbookRecordingId, "" + DBUtils.SYNC_OUTBOX);
        return count == 0;
    }


//    public static List<BOQMeasurementEntity> loadBOQMeasurement(ContentResolver resolver, String mbookRecordingId, Context context) {
//        List<BOQMeasurementEntity> boqMeasurementList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, BOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookRecordingId}, BOQMeasurementNew.SNO+" ASC");
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                try {
//                    BOQMeasurementEntity entity = new BOQMeasurementEntity();
//                    entity.setBoqMeasurementId(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.BOQ_MEASUREMENT_ID)));
//                    entity.setBoqId(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.BOQ_ID)));
//                    entity.setReferenceNumber(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.REFERENCE_NUMBER)));
//                    entity.setMeasuredQuantity(cursor.getFloat(cursor.getColumnIndex(BOQMeasurementNew.MEASURED_QUANTITY)));
//                    entity.setDeviationsAddition(cursor.getFloat(cursor.getColumnIndex(BOQMeasurementNew.DEVIATIONS_ADDITION)));
//                    entity.setDeviationsDeduction(cursor.getFloat(cursor.getColumnIndex(BOQMeasurementNew.DEVIATIONS_DEDUCTION)));
//                    entity.setMeasurementsList(MeasurementDAONew.loadMeasurements(context, entity.getBoqMeasurementId()));
//                    //    entity.setDeviationsList(DeviationDAO.loadDeviations(resolver, mbookRecordingId, boqId));
//
//                    //for check measurement
//                    entity.setBoqItemNumber(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.BOQ_ITEM_NUMBER)));
//                    entity.setAliasName(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.ALIAS_NAME)));
//                    entity.setIsNewBOQ(DBUtils.getBooleanField(cursor, BOQMeasurementNew.IS_NEW_BOQ));
//                    entity.setUomId(cursor.getInt(cursor.getColumnIndex(BOQMeasurementNew.UOM_ID)));
//                    entity.setUomName(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.UOM_NAME)));
//                    entity.setBoqItemDescription(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.BOQ_ITEM_DESCRIPTION)));
//                    entity.setSerialNo(cursor.getInt(cursor.getColumnIndex(BOQMeasurementNew.SNO)));
//                    entity.setMilestoneNumber(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.MILESTONE_NUMBER)));
//                    entity.setTempExecutedQuantity(cursor.getFloat(cursor.getColumnIndex(BOQMeasurementNew.TEMP_EXECUTED_QUANTITY)));
//                    entity.setCheckedPercentage(cursor.getDouble(cursor.getColumnIndex(BOQMeasurementNew.CHECK_MEASURED_PER_CAL)));
//
//                    boqMeasurementList.add(entity);
//                }catch (Exception e)
//                {
//                    e.printStackTrace();
//                }
//            }
//            Log.w("checkmeasure", "" + DatabaseUtils.dumpCursorToString(cursor));
//
//            cursor.close();
//        }
//        return boqMeasurementList;
//    }

    public static List<BOQMeasurementEntity> loadBOQMeasurement(Context context, String mbookRecordingId) {
        List<BoqMeasurementRoomEntity> roomEntities = GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom()
                .loadAllByMBookRecordingId(mbookRecordingId);
        List<BOQMeasurementEntity> measurementEntities = new ArrayList<>();
        if (roomEntities != null) {
            for (BoqMeasurementRoomEntity boqMeasurementRoomEntity : roomEntities) {
                try {
                    BOQMeasurementEntity entity = new BOQMeasurementEntity();
                    entity.setBoqMeasurementId(boqMeasurementRoomEntity.getBoqMeasurementId());
                    entity.setBoqId(boqMeasurementRoomEntity.getBoqId());
                    entity.setReferenceNumber(boqMeasurementRoomEntity.getReferenceNumber());
                    entity.setMeasuredQuantity((float) boqMeasurementRoomEntity.getMeasuredQuantity());
                    entity.setDeviationsAddition((float) boqMeasurementRoomEntity.getDeviationsAddition());
                    entity.setDeviationsDeduction((float) boqMeasurementRoomEntity.getDeviationsDeduction());
                    entity.setMeasurementsList(MeasurementDAONew.loadMeasurements(context, entity.getBoqMeasurementId()));
                    entity.setBoqItemNumber(boqMeasurementRoomEntity.getBoqItemNumber());
                    entity.setAliasName(boqMeasurementRoomEntity.getAliasName());
                    entity.setIsNewBOQ(boqMeasurementRoomEntity.getIsNewBOQ() != 0);
                    entity.setUomId(boqMeasurementRoomEntity.getUomId());
                    entity.setUomName(boqMeasurementRoomEntity.getUomName());
                    entity.setBoqItemDescription(boqMeasurementRoomEntity.getBoqItemDescription());
                    entity.setSerialNo(boqMeasurementRoomEntity.getSerialNo());
                    entity.setMilestoneNumber(boqMeasurementRoomEntity.getMilestoneNumber());
                    entity.setTempExecutedQuantity(boqMeasurementRoomEntity.getTempExecutedQuantity());
                    entity.setCheckedPercentage(boqMeasurementRoomEntity.getCheckedPercentage());
                    measurementEntities.add(entity);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return measurementEntities;
    }


//    public static void deleteBOQMeasurement(ContentResolver resolver, String mbookRecordingId, Context context) {
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW,
//                new String[]{BOQMeasurementNew.BOQ_MEASUREMENT_ID}, BOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookRecordingId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String boqMeasurementId = cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.BOQ_MEASUREMENT_ID));
//                MeasurementDAONew.deleteMeasurement(boqMeasurementId, context);
//            }
//        }
//        resolver.delete(OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW,
//                BOQMeasurementNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookRecordingId});
//    }

    public static void deleteBOQMeasurement(Context context, String mbookRecordingId) {
        GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom().deleteByMBookRecordingId(mbookRecordingId);
    }


    /**
     * This method will delete the data in the tabel
     */
    public static void deleteBoqMeasurement(Context context) {
        GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom().deleteAll();

    }

    public static void updateNewBOQInfo(BOQEntity entity, Context context) {
        GPMSRoomDataBase.getDatabase(context).boqMeasurementDAONewRoom()
                .updateNewBOQInfo(entity.getId(), entity.getBoqItemNumber(), entity.getReferenceNumber());
    }
}
