package com.leadwinner.gpms_upsida.dao;

import android.content.ContentValues;
import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocBOQMeasurementRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class PartialAdhocBOQMeasurementDAONew {

//    public static void saveBOQMeasurement(ContentResolver resolver, String mbookRecordingId,
//                                          List<BOQMeasurementEntity> boqMeasurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW;
//        for (BOQMeasurementEntity boqMeasurementEntity : boqMeasurementList) {
//            resolver.insert(uri, boqMeasurementToValues(boqMeasurementEntity, mbookRecordingId));
//            PartialAdhocMeasurementDAONew.saveMeasurement(resolver, boqMeasurementEntity.getBoqMeasurementId(),
//                    boqMeasurementEntity.getMeasurementsList());
//        }
//    }

    public static void saveBOQMeasurement(Context context, String mbookRecordingId,
                                          List<BOQMeasurementEntity> boqMeasurementList) {
        // Get the database instance

        // Map BOQMeasurementEntity to PartialAdhocBOQMeasurement and save
        for (BOQMeasurementEntity boqMeasurementEntity : boqMeasurementList) {
            PartialAdhocBOQMeasurementRoomEntity measurement = new PartialAdhocBOQMeasurementRoomEntity();
            measurement.setBoqMeasurementId(boqMeasurementEntity.getBoqMeasurementId());
            measurement.setMbookRecordingId(mbookRecordingId);
            measurement.setBoqId(boqMeasurementEntity.getBoqId());
            measurement.setBoqName(boqMeasurementEntity.getBoqName());
            measurement.setUomId(boqMeasurementEntity.getUomId());
            measurement.setMeasuredQuantity(boqMeasurementEntity.getMeasuredQuantity());
            measurement.setDeviationsAddition(boqMeasurementEntity.getDeviationsAddition());
            measurement.setDeviationsDeduction(boqMeasurementEntity.getDeviationsDeduction());
            measurement.setUomName(boqMeasurementEntity.getUomName());

            GPMSRoomDataBase.getDatabase(context).partialAdhocBOQMeasurementRDAO().insert(measurement);

            // Save nested measurements
            PartialAdhocMeasurementDAONew.saveMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(),
                    boqMeasurementEntity.getMeasurementsList());
        }
    }

//    public static void deleteBOQMeasurementNew(ContentResolver resolver, String mbookRecordingId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, new String[]{PartialAdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID},
//                PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + " =? ", new String[]{mbookRecordingId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            List<String> boqMeasurementsIdList = new ArrayList<>(cursor.getCount());
//            while (cursor.moveToNext()) {
//                boqMeasurementsIdList.add(cursor.getString(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID)));
//            }
//            PartialAdhocMeasurementDAONew.deleteMeasurementNew(resolver, boqMeasurementsIdList);
//            resolver.delete(uri, PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + " =? ", new String[]{mbookRecordingId});
//        }
//    }

    /*public static void updateBOQMeasurement(ContentResolver resolver, String mbookRecordingId,
                                            List<BOQMeasurementEntity> boqMeasurementList) {
        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW;
        for (BOQMeasurementEntity boqMeasurementEntity : boqMeasurementList) {
            resolver.delete(uri, PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=? and "
                            + PartialAdhocBOQMeasurementNew.BOQ_ID + "=?",
                    new String[]{mbookRecordingId, boqMeasurementEntity.getBoqId()});
            boqMeasurementEntity.setBoqId(UUID.randomUUID().toString());
            resolver.insert(uri, boqMeasurementToValues(boqMeasurementEntity, mbookRecordingId));
            PartialAdhocMeasurementDAONew.updateMeasurement(resolver, boqMeasurementEntity.getBoqId(),
                    boqMeasurementEntity.getMeasurementsList());
        }
    }*/

    private static ContentValues boqMeasurementToValues(BOQMeasurementEntity entity, String mbookRecordingId) {
        ContentValues values = new ContentValues();
        values.put(PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID, mbookRecordingId);
        values.put(PartialAdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID, entity.getBoqMeasurementId());
        values.put(PartialAdhocBOQMeasurementNew.BOQ_ID, entity.getBoqId());
        values.put(PartialAdhocBOQMeasurementNew.BOQ_NAME, entity.getBoqName());
        values.put(PartialAdhocBOQMeasurementNew.MEASURED_QUANTITY, entity.getMeasuredQuantity());
        values.put(PartialAdhocBOQMeasurementNew.DEVIATIONS_ADDITION, entity.getDeviationsAddition());
        values.put(PartialAdhocBOQMeasurementNew.DEVIATIONS_DEDUCTION, entity.getDeviationsDeduction());
        values.put(PartialAdhocBOQMeasurementNew.UOM_ID, entity.getUomId());
        values.put(PartialAdhocBOQMeasurementNew.UOM_NAME , entity.getAdhocUOMName());

        return values;
    }

//    public static List<BOQMeasurementEntity> loadBOQMeasurement(ContentResolver resolver, String mbookRecordingId) {
//        List<BOQMeasurementEntity> boqMeasurementList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookRecordingId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                BOQMeasurementEntity entity = new BOQMeasurementEntity();
//                entity.setBoqMeasurementId(cursor.getString(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID)));
//                entity.setBoqId(cursor.getString(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.BOQ_ID)));
//                entity.setBoqName(cursor.getString(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.BOQ_NAME)));
//                entity.setUomId(cursor.getInt(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.UOM_ID)));
//                entity.setMeasuredQuantity(cursor.getFloat(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.MEASURED_QUANTITY)));
//                entity.setDeviationsAddition(cursor.getFloat(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.DEVIATIONS_ADDITION)));
//                entity.setDeviationsDeduction(cursor.getFloat(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.DEVIATIONS_DEDUCTION)));
//                entity.setMeasurementsList(PartialAdhocMeasurementDAONew.loadMeasurements(resolver, entity.getBoqMeasurementId()));
//                entity.setAdhocUOMName(cursor.getString(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.UOM_NAME)));
//
//                boqMeasurementList.add(entity);
//            }
//            cursor.close();
//        }
//        return boqMeasurementList;
//    }

    public static List<BOQMeasurementEntity> loadBOQMeasurement(Context context, String mbookRecordingId) {
        // Get the database instance


        // Fetch measurements from the database
        List<PartialAdhocBOQMeasurementRoomEntity> partialMeasurements = GPMSRoomDataBase.
                getDatabase(context).partialAdhocBOQMeasurementRDAO().loadMeasurementsByRecordingId(mbookRecordingId);

        // Map PartialAdhocBOQMeasurement to BOQMeasurementEntity
        List<BOQMeasurementEntity> boqMeasurementList = new ArrayList<>();
        for (PartialAdhocBOQMeasurementRoomEntity partialMeasurement : partialMeasurements) {
            BOQMeasurementEntity entity = new BOQMeasurementEntity();
            entity.setBoqMeasurementId(partialMeasurement.getBoqMeasurementId());
            entity.setBoqId(partialMeasurement.getBoqId());
            entity.setBoqName(partialMeasurement.getBoqName());
            entity.setUomId(partialMeasurement.getUomId());
            entity.setMeasuredQuantity((float) partialMeasurement.getMeasuredQuantity());
            entity.setDeviationsAddition((float) partialMeasurement.getDeviationsAddition());
            entity.setDeviationsDeduction((float) partialMeasurement.getDeviationsDeduction());
            entity.setAdhocUOMName(partialMeasurement.getUomName());

            // Load nested measurements if needed
            entity.setMeasurementsList(PartialAdhocMeasurementDAONew.loadMeasurements(context, entity.getBoqMeasurementId()));

            boqMeasurementList.add(entity);
        }

        return boqMeasurementList;
    }


//    public static void deleteBOQMeasurement(ContentResolver resolver, String mbookRecordingId) {
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW,
//                new String[]{PartialAdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID},
//                PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookRecordingId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String boqMeasurementId = cursor.getString(cursor.getColumnIndex(PartialAdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID));
//                PartialAdhocMeasurementDAONew.deleteMeasurement(resolver, boqMeasurementId);
//            }
//        }
//        resolver.delete(OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW,
//                PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookRecordingId});
//    }
//
//    /**
//     * This method will delete the data in the tabel
//     */
//    public static void deletePartialBoqMeasurement(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW;
//        resolver.delete(uri, null, null);
//    }
}
