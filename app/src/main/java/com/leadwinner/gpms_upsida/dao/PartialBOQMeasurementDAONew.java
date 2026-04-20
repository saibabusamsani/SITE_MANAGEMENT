package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialBOQMeasurementEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Created by office999 on 21/05/2016.
 */
public class PartialBOQMeasurementDAONew {

//    public static void saveBOQMeasurement(ContentResolver resolver, String mbookRecordingId,
//                                          List<BOQMeasurementEntity> boqMeasurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW;
//        for (int i = 0; i < boqMeasurementList.size(); i++) {
//            BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);
//            if (boqMeasurementEntity.getSerialNo() == 0) {
//                boqMeasurementEntity.setSerialNo(i);
//            }
//            ContentValues values = boqMeasurementToValues(boqMeasurementEntity);
//           // if (boqMeasurementEntity.getId() == null) {
//                boqMeasurementEntity.setBoqMeasurementId(UUID.randomUUID().toString());
//            Log.e("BoqRefNumber","BoqMeasurementId- "+boqMeasurementEntity.getBoqMeasurementId());
//
//            values.put(PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID, boqMeasurementEntity.getBoqMeasurementId());
//               // values.put(PartialBOQMeasurementNew.ID, boqMeasurementEntity.getBoqMeasurementId());
//                PartialMeasurementDAONew.saveMeasurement(resolver, boqMeasurementEntity.getBoqMeasurementId(),
//                        boqMeasurementEntity.getMeasurementsList());
//           /* }else {
//                boqMeasurementEntity.setId(boqMeasurementEntity.getId());
//                values.put(PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID, boqMeasurementEntity.getId());
//                values.put(PartialBOQMeasurementNew.ID, boqMeasurementEntity.getId());
//                PartialMeasurementDAONew.saveMeasurement(resolver, boqMeasurementEntity.getId(),
//                        boqMeasurementEntity.getMeasurementsList());
//            }*/
//
//            values.put(PartialBOQMeasurementNew.BOQ_ID, boqMeasurementEntity.getBoqId());
//            values.put(PartialBOQMeasurementNew.MBOOK_RECORDING_ID, mbookRecordingId);
//            values.put(PartialBOQMeasurementNew.IS_MEASURED, boqMeasurementEntity.getIsMeasured());
//            values.put(PartialBOQMeasurementNew.CHECKED_PERCENTAGE, boqMeasurementEntity.getCheckedPercentage());
//            resolver.insert(uri, values);
//
//
////            Log.w("PartBOQMeasurementDAO", "Partial BOQ Saved : " + boqMeasurementEntity.toString());
//        }
//    }
public static void saveBOQMeasurement(Context context, String mbookRecordingId, List<BOQMeasurementEntity> boqMeasurementList) {
    if (boqMeasurementList != null && !boqMeasurementList.isEmpty()) {
        PartialBOQMeasurementDAONewRoom boqMeasurementDAO = GPMSRoomDataBase.getDatabase(context).partialBOQMeasurementDAONewRoom();

        for (int i = 0; i < boqMeasurementList.size(); i++) {
            PartialBOQMeasurementEntity partialBOQMeasurement = new PartialBOQMeasurementEntity();
            BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);

            if (partialBOQMeasurement.getSerialNo() == 0) {
                partialBOQMeasurement.setSerialNo(i);
            }

            partialBOQMeasurement.setBoqMeasurementId(UUID.randomUUID().toString());

            // Map fields from BOQMeasurementEntity to PartialBOQMeasurementEntity
            partialBOQMeasurement.setBoqId(boqMeasurementEntity.getBoqId());
            partialBOQMeasurement.setMbookRecordingId(mbookRecordingId);
            partialBOQMeasurement.setIsMeasured(boqMeasurementEntity.getIsMeasured());
            partialBOQMeasurement.setCheckedPercentage((float) boqMeasurementEntity.getCheckedPercentage());
            partialBOQMeasurement.setMeasuredQuantity(boqMeasurementEntity.getMeasuredQuantity());
            partialBOQMeasurement.setDeviationsAddition(boqMeasurementEntity.getDeviationsAddition());
            partialBOQMeasurement.setDeviationsDeduction(boqMeasurementEntity.getDeviationsDeduction());
            partialBOQMeasurement.setBoqItemNumber(boqMeasurementEntity.getBoqItemNumber());
            partialBOQMeasurement.setAliasName(boqMeasurementEntity.getAliasName());
            partialBOQMeasurement.setIsNewBOQ(boqMeasurementEntity.isNewBOQ() ? 1 : 0);
            partialBOQMeasurement.setUomId(boqMeasurementEntity.getUomId());
            partialBOQMeasurement.setUomName(boqMeasurementEntity.getUomName());
            partialBOQMeasurement.setBoqItemDescription(boqMeasurementEntity.getBoqItemDescription());
            partialBOQMeasurement.setMilestoneNumber(boqMeasurementEntity.getMilestoneNumber());
            partialBOQMeasurement.setUnits(boqMeasurementEntity.getUnits());
            partialBOQMeasurement.setApprovedQuantity((int) boqMeasurementEntity.getApprovedQuantity());

            // Save associated measurements
            PartialMeasurementDAONew.saveMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(), boqMeasurementEntity.getMeasurementsList());

            // Insert the BOQ Measurement
            boqMeasurementDAO.insertMeasurement(partialBOQMeasurement);
        }
    }
}



//    public static void deleteBOQMeasurementNew(ContentResolver resolver, String mbookRecordingId) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW;
//      try {
//
//          Cursor cursor1 = resolver.query(uri, null,
//                  null, null, null);
////          Log.w("cursor1", mbookRecordingId+" - " + DatabaseUtils.dumpCursorToString(cursor1));
//
//          Cursor cursor = resolver.query(uri, new String[]{PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID},
//                  PartialBOQMeasurementNew.MBOOK_RECORDING_ID + " =? ", new String[]{mbookRecordingId}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            List<String> boqMeasurementsIdList = new ArrayList<>(cursor.getCount());
//            while (cursor.moveToNext()) {
//                boqMeasurementsIdList.add(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID)));
//            }
//            PartialMeasurementDAONew.deleteMeasurementNew(resolver, boqMeasurementsIdList);
//            resolver.delete(uri, PartialBOQMeasurementNew.MBOOK_RECORDING_ID + " =? ", new String[]{mbookRecordingId});
//        }
//      }catch (Exception e){
//          Log.e(Utils.EXCEPTION,e.toString());
//      }
//    }

    public static void deleteBOQMeasurementNew(Context context, String mbookRecordingId) {
        PartialBOQMeasurementDAONewRoom boqMeasurementDAO = GPMSRoomDataBase.getDatabase(context).partialBOQMeasurementDAONewRoom();

        try {
            List<String> boqMeasurementsIdList = boqMeasurementDAO.getBoqMeasurementIdsByMbookRecordingId(mbookRecordingId);

            if (boqMeasurementsIdList != null && !boqMeasurementsIdList.isEmpty()) {
                PartialMeasurementDAONew.deleteMeasurementNew(context, boqMeasurementsIdList);

                boqMeasurementDAO.deleteMeasurementsByBoqMeasurementId(mbookRecordingId);
            }
        } catch (Exception e) {
            Log.e("Exception", "Error deleting BOQ measurements: " + e.toString());
        }
    }


//    private static ContentValues boqMeasurementToValues(BOQMeasurementEntity entity) {
//        ContentValues values = new ContentValues();
//        values.put(PartialBOQMeasurementNew.MEASURED_QUANTITY, entity.getMeasuredQuantity());
//        values.put(PartialBOQMeasurementNew.DEVIATIONS_ADDITION, entity.getDeviationsAddition());
//        values.put(PartialBOQMeasurementNew.DEVIATIONS_DEDUCTION, entity.getDeviationsDeduction());
//        values.put(PartialBOQMeasurementNew.SNO, entity.getSerialNo());
//
//        //for check measurement
//        values.put(PartialBOQMeasurementNew.BOQ_ITEM_NUMBER, entity.getBoqItemNumber());
//        values.put(PartialBOQMeasurementNew.ALIAS_NAME, entity.getAliasName());
//        if (entity.isNewBOQ()) {
//            values.put(PartialBOQMeasurementNew.IS_NEW_BOQ, DBUtils.BOOLEAN_TRUE);
//        }
//        values.put(PartialBOQMeasurementNew.UOM_ID, entity.getUomId());
//        values.put(PartialBOQMeasurementNew.UOM_NAME, entity.getUomName());
//        values.put(PartialBOQMeasurementNew.BOQ_ITEM_DESCRIPTION, entity.getBoqItemDescription());
//        values.put(BOQMeasurementNew.MILESTONE_NUMBER, entity.getMilestoneNumber());
//        values.put(PartialBOQMeasurementNew.CHECKED_PERCENTAGE, entity.getCheckedPercentage());
//        values.put(PartialBOQMeasurementNew.UNITS, entity.getUnits());
//        values.put(PartialBOQMeasurementNew.APPROVED_QUANTITY, entity.getApprovedQuantity());
//
//        return values;
//    }

//    public static List<BOQMeasurementEntity> loadBOQMeasurement(ContentResolver resolver, String mbookRecordingId) {
//        List<BOQMeasurementEntity> boqMeasurementList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookRecordingId}, PartialBOQMeasurementNew.SNO + " ASC");
//                    Log.w("PartBOQMeasurementDAO", "Partial BOQ Saved : " + DatabaseUtils.dumpCursorToString(cursor));
//
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                BOQMeasurementEntity entity = new BOQMeasurementEntity();
//                entity.setId(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.ID)));
//                entity.setBoqMeasurementId(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID)));
//                entity.setBoqId(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_ID)));
//                entity.setMeasuredQuantity(cursor.getFloat(cursor.getColumnIndex(PartialBOQMeasurementNew.MEASURED_QUANTITY)));
//                entity.setDeviationsAddition(cursor.getFloat(cursor.getColumnIndex(PartialBOQMeasurementNew.DEVIATIONS_ADDITION)));
//                entity.setDeviationsDeduction(cursor.getFloat(cursor.getColumnIndex(PartialBOQMeasurementNew.DEVIATIONS_DEDUCTION)));
//                entity.setMeasurementsList(PartialMeasurementDAONew.loadMeasurements(resolver, entity.getBoqMeasurementId()));
//                entity.setSerialNo(cursor.getInt(cursor.getColumnIndex(PartialBOQMeasurementNew.SNO)));
//
//                //for check measurement
//                entity.setBoqItemNumber(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_ITEM_NUMBER)));
//                entity.setAliasName(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.ALIAS_NAME)));
//                entity.setIsNewBOQ(DBUtils.getBooleanField(cursor, PartialBOQMeasurementNew.IS_NEW_BOQ));
//                entity.setUomId(cursor.getInt(cursor.getColumnIndex(PartialBOQMeasurementNew.UOM_ID)));
//                entity.setUomName(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.UOM_NAME)));
//                entity.setBoqItemDescription(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_ITEM_DESCRIPTION)));
//                entity.setIsMeasured(cursor.getInt(cursor.getColumnIndex(PartialBOQMeasurementNew.IS_MEASURED)));
//                entity.setMilestoneNumber(cursor.getString(cursor.getColumnIndex(BOQMeasurementNew.MILESTONE_NUMBER)));
//                entity.setCheckedPercentage(cursor.getDouble(cursor.getColumnIndex(BOQMeasurementNew.CHECK_MEASURED_PER_CAL)));
//                entity.setUnits(cursor.getInt(cursor.getColumnIndex(PartialBOQMeasurementNew.UNITS)));
//                entity.setApprovedQuantity(cursor.getInt(cursor.getColumnIndex(PartialBOQMeasurementNew.APPROVED_QUANTITY)));
//
//                boqMeasurementList.add(entity);
//            }
//            cursor.close();
//        }
//        return boqMeasurementList;
//    }


    public static List<BOQMeasurementEntity> loadBOQMeasurement(Context context, String mbookRecordingId) {
        List<BOQMeasurementEntity> boqMeasurementList = new ArrayList<>();

        PartialBOQMeasurementDAONewRoom boqMeasurementDAO = GPMSRoomDataBase.getDatabase(context).partialBOQMeasurementDAONewRoom();

        List<PartialBOQMeasurementEntity> partialBOQMeasurements = boqMeasurementDAO.getBOQMeasurementsByMbookRecordingId(mbookRecordingId);

        for (PartialBOQMeasurementEntity partialBOQMeasurement : partialBOQMeasurements) {
            BOQMeasurementEntity entity = new BOQMeasurementEntity();

            entity.setId(partialBOQMeasurement.getId());
            entity.setBoqMeasurementId(partialBOQMeasurement.getBoqMeasurementId());
            entity.setBoqId(partialBOQMeasurement.getBoqId());
            entity.setMeasuredQuantity(partialBOQMeasurement.getMeasuredQuantity());
            entity.setDeviationsAddition(partialBOQMeasurement.getDeviationsAddition());
            entity.setDeviationsDeduction(partialBOQMeasurement.getDeviationsDeduction());
            entity.setMeasurementsList(PartialMeasurementDAONew.loadMeasurements(context, partialBOQMeasurement.getBoqMeasurementId()));
            entity.setSerialNo(partialBOQMeasurement.getSerialNo());

            // Set additional fields
            entity.setBoqItemNumber(partialBOQMeasurement.getBoqItemNumber());
            entity.setAliasName(partialBOQMeasurement.getAliasName());
            entity.setIsNewBOQ(partialBOQMeasurement.getIsNewBOQ() == 1);
            entity.setUomId(partialBOQMeasurement.getUomId());
            entity.setUomName(partialBOQMeasurement.getUomName());
            entity.setBoqItemDescription(partialBOQMeasurement.getBoqItemDescription());
            entity.setIsMeasured(partialBOQMeasurement.getIsMeasured());
            entity.setMilestoneNumber(partialBOQMeasurement.getMilestoneNumber());
            entity.setCheckedPercentage(partialBOQMeasurement.getCheckedPercentage());
            entity.setUnits(partialBOQMeasurement.getUnits());
            entity.setApprovedQuantity(partialBOQMeasurement.getApprovedQuantity());

            boqMeasurementList.add(entity);
        }

        return boqMeasurementList;
    }


    /*public static BOQMeasurementEntity loadSingleBOQMeasurement(ContentResolver resolver,
                                                                String mbookRecordingId, String boqId) {
        BOQMeasurementEntity entity = null;
        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW,
                null, PartialBOQMeasurementNew.BOQ_ID + "=? and " + PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
                new String[]{boqId, mbookRecordingId}, null);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            entity = new BOQMeasurementEntity();

            entity.setBoqId(boqId);
            entity.setMeasuredQuantity(cursor.getFloat(cursor.getColumnIndex(PartialBOQMeasurementNew.MEASURED_QUANTITY)));
            entity.setDeviationsAddition(cursor.getFloat(cursor.getColumnIndex(PartialBOQMeasurementNew.DEVIATIONS_ADDITION)));
            entity.setDeviationsDeduction(cursor.getFloat(cursor.getColumnIndex(PartialBOQMeasurementNew.DEVIATIONS_DEDUCTION)));
            entity.setMeasurementsList(PartialMeasurementDAONew.loadMeasurements(resolver, mbookRecordingId, boqId));

            //for check measurement
            entity.setBoqItemNumber(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_ITEM_NUMBER)));
            entity.setAliasName(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.ALIAS_NAME)));
            entity.setUomId(cursor.getInt(cursor.getColumnIndex(PartialBOQMeasurementNew.UOM_TYPE)));
            entity.setUomName(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.UOM)));
            entity.setBoqItemDescription(cursor.getString(cursor.getColumnIndex(PartialBOQMeasurementNew.BOQ_ITEM_DESCRIPTION)));
        }
        cursor.close();
        return entity;
    }*/

//    public static void deleteBOQMeasurementByID(ContentResolver resolver, String mbookRecordingId, String boqMeasurementId) {
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW,
//                new String[]{}, PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=? "
//                        + "and " + PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{mbookRecordingId, boqMeasurementId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToNext();
//            PartialMeasurementDAONew.deleteMeasurement(resolver, boqMeasurementId);
//        }
//        resolver.delete(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW,
//                PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=?"
//                        + "and " + PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{mbookRecordingId, boqMeasurementId});
//    }

    public static void deleteBOQMeasurementByID(Context context, String mbookRecordingId, String boqMeasurementId) {
        PartialBOQMeasurementDAONewRoom boqMeasurementDAO = GPMSRoomDataBase.getDatabase(context).partialBOQMeasurementDAONewRoom();

        // Check if the BOQ Measurement exists
        PartialBOQMeasurementEntity boqMeasurement = boqMeasurementDAO.getBOQMeasurementById(mbookRecordingId, boqMeasurementId);

        if (boqMeasurement != null) {
            // Call the PartialMeasurementDAONew.deleteMeasurement method
            PartialMeasurementDAONew.deleteMeasurement(context, boqMeasurementId);

            // Delete the BOQ Measurement
            boqMeasurementDAO.deleteBOQMeasurementById(mbookRecordingId, boqMeasurementId);
        }
    }


    /*public static void deleteBOQMeasurement(ContentResolver resolver, String mbookRecordingId) {
        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW,
                new String[]{PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID},
                PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookRecordingId}, null);
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                String boqMeasurementId = cursor.getString(cursor
                        .getColumnIndex(PartialBOQMeasurementNew.BOQ_MEASUREMENT_ID));
                PartialMeasurementDAONew.deleteMeasurement(resolver, boqMeasurementId);
            }
        }
        resolver.delete(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW,
                PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookRecordingId});
    }*/

    /**
     * This method will delete the data in the tabel
     */
    public static void deletePartialBOQMeasurements(Context context) {
        PartialBOQMeasurementDAONewRoom boqMeasurementDAO = GPMSRoomDataBase.getDatabase(context).partialBOQMeasurementDAONewRoom();
        boqMeasurementDAO.deleteAllBOQMeasurements();
    }


}
