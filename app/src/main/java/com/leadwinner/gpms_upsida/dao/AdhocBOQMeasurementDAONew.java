package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocBOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AdhocBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class AdhocBOQMeasurementDAONew {

//    public static void saveBOQMeasurement(ContentResolver resolver, String mbookRecordingId,
//                                          List<BOQMeasurementEntity> boqMeasurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_BOQ_MEASUREMENT_NEW;
//        for (BOQMeasurementEntity boqMeasurementEntity : boqMeasurementList) {
//            resolver.insert(uri, boqMeasurementToValues(boqMeasurementEntity, mbookRecordingId));
//            AdhocMeasurementDAONew.saveMeasurement(resolver, boqMeasurementEntity.getBoqMeasurementId(),
//                    boqMeasurementEntity.getMeasurementsList());
//        }
//    }

//    private static ContentValues boqMeasurementToValues(BOQMeasurementEntity entity, String mbookRecordingId) {
//        ContentValues values = new ContentValues();
//        values.put(AdhocBOQMeasurementNew.MBOOK_RECORDING_ID, mbookRecordingId);
//        values.put(AdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID, entity.getBoqMeasurementId());
//        values.put(AdhocBOQMeasurementNew.BOQ_ID, entity.getBoqId());
//        values.put(AdhocBOQMeasurementNew.BOQ_NAME, entity.getBoqName());
//        values.put(AdhocBOQMeasurementNew.MEASURED_QUANTITY, entity.getMeasuredQuantity());
//        values.put(AdhocBOQMeasurementNew.DEVIATIONS_ADDITION, entity.getDeviationsAddition());
//        values.put(AdhocBOQMeasurementNew.DEVIATIONS_DEDUCTION, entity.getDeviationsDeduction());
//        values.put(AdhocBOQMeasurementNew.UOM_ID, entity.getUomId());
//        values.put(AdhocBOQMeasurementNew.UOM_NAME,entity.getAdhocUOMName());
//
//        return values;
//    }

//    public static List<BOQMeasurementEntity> loadBOQMeasurement(ContentResolver resolver, String mbookRecordingId) {
//        List<BOQMeasurementEntity> boqMeasurementList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_BOQ_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, AdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookRecordingId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                BOQMeasurementEntity entity = new BOQMeasurementEntity();
//                entity.setBoqMeasurementId(cursor.getString(cursor.getColumnIndex(AdhocBOQMeasurementNew.BOQ_MEASUREMENT_ID)));
//                entity.setBoqId(cursor.getString(cursor.getColumnIndex(AdhocBOQMeasurementNew.BOQ_ID)));
//                entity.setBoqName(cursor.getString(cursor.getColumnIndex(AdhocBOQMeasurementNew.BOQ_NAME)));
//                entity.setUomId(cursor.getInt(cursor.getColumnIndex(AdhocBOQMeasurementNew.UOM_ID)));
//                entity.setMeasuredQuantity(cursor.getFloat(cursor.getColumnIndex(AdhocBOQMeasurementNew.MEASURED_QUANTITY)));
//                entity.setDeviationsAddition(cursor.getFloat(cursor.getColumnIndex(AdhocBOQMeasurementNew.DEVIATIONS_ADDITION)));
//                entity.setDeviationsDeduction(cursor.getFloat(cursor.getColumnIndex(AdhocBOQMeasurementNew.DEVIATIONS_DEDUCTION)));
//                entity.setMeasurementsList(AdhocMeasurementDAONew.loadMeasurements(resolver, entity.getBoqMeasurementId()));
//                entity.setAdhocUOMName(cursor.getString(cursor.getColumnIndex(AdhocBOQMeasurementNew.UOM_NAME)));
//                boqMeasurementList.add(entity);
//            }
//            cursor.close();
//        }
//        return boqMeasurementList;
//    }

    /**
     * This method will delete the data in the table
     */
//    public static void deleteBoqMeasurement(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_BOQ_MEASUREMENT_NEW;
//        resolver.delete(uri, null, null);
//    }

    public static void saveBOQMeasurement(Context context, String mbookRecordingId,
                                          List<BOQMeasurementEntity> boqMeasurementList) {
        AdhocBOQMeasurementDAONewRoom adhocBOQMeasurementDAONewRoom = GPMSRoomDataBase.getDatabase(context).adhocBOQMeasurementDAONewRoom();
        for (BOQMeasurementEntity boqMeasurementEntity : boqMeasurementList) {
            AdhocBOQMeasurementEntity adhocBOQMeasurementEntity = new AdhocBOQMeasurementEntity();
            adhocBOQMeasurementEntity.setMbookRecordingId(mbookRecordingId);
            adhocBOQMeasurementEntity.setBoqMeasurementId(boqMeasurementEntity.getBoqMeasurementId());
            adhocBOQMeasurementEntity.setBoqId(boqMeasurementEntity.getBoqId());
            adhocBOQMeasurementEntity.setBoqName(boqMeasurementEntity.getBoqName());
            adhocBOQMeasurementEntity.setMeasuredQuantity(boqMeasurementEntity.getMeasuredQuantity());
            adhocBOQMeasurementEntity.setDeviationsAddition(boqMeasurementEntity.getDeviationsAddition());
            adhocBOQMeasurementEntity.setDeviationsDeduction(boqMeasurementEntity.getDeviationsDeduction());
            adhocBOQMeasurementEntity.setUomId(boqMeasurementEntity.getUomId());
            adhocBOQMeasurementEntity.setUomName(boqMeasurementEntity.getAdhocUOMName());

           adhocBOQMeasurementDAONewRoom.saveBOQMeasurement(adhocBOQMeasurementEntity);

            // Insert related measurements (if any)
            if (boqMeasurementEntity.getMeasurementsList() != null) {
                for (MeasurementEntity measurement : boqMeasurementEntity.getMeasurementsList()) {
                    measurement.setBoqMeasurementId(boqMeasurementEntity.getBoqMeasurementId());
                }
                // Assuming you have a DAO for MeasurementEntity as well
                AdhocMeasurementDAONew.saveMeasurement(context, boqMeasurementEntity.getBoqMeasurementId(),
                        boqMeasurementEntity.getMeasurementsList());
            }
        }

        Log.w("BOQMeasurementDAO", "BOQ Measurements and associated data saved.");
    }

    public static List<BOQMeasurementEntity> loadBOQMeasurement(Context context, String mbookRecordingId) {
        AdhocBOQMeasurementDAONewRoom adhocBOQMeasurementDAONewRoom = GPMSRoomDataBase.getDatabase(context).adhocBOQMeasurementDAONewRoom();

        List<AdhocBOQMeasurementEntity> boqMeasurementList = adhocBOQMeasurementDAONewRoom.loadBOQMeasurements(mbookRecordingId);

        List<BOQMeasurementEntity> boqMeasurementEntityArrayList = new ArrayList<>();
        for (AdhocBOQMeasurementEntity adhocBOQMeasurementEntity : boqMeasurementList) {
            BOQMeasurementEntity boqMeasurementEntity = new BOQMeasurementEntity();
            List<MeasurementEntity> measurements = MeasurementDAONew.loadMeasurements(context, boqMeasurementEntity.getBoqMeasurementId());
            boqMeasurementEntity.setMeasurementsList(measurements);
            boqMeasurementEntity.setBoqMeasurementId(adhocBOQMeasurementEntity.getBoqMeasurementId());
            boqMeasurementEntity.setBoqId(adhocBOQMeasurementEntity.getBoqId());
            boqMeasurementEntity.setBoqName(adhocBOQMeasurementEntity.getBoqName());
            boqMeasurementEntity.setUomId(adhocBOQMeasurementEntity.getUomId());
            boqMeasurementEntity.setMeasuredQuantity(adhocBOQMeasurementEntity.getMeasuredQuantity());
            boqMeasurementEntity.setDeviationsAddition(adhocBOQMeasurementEntity.getDeviationsAddition());
            boqMeasurementEntity.setDeviationsDeduction(adhocBOQMeasurementEntity.getDeviationsDeduction());
            boqMeasurementEntity.setAdhocUOMName(adhocBOQMeasurementEntity.getUomName());
            boqMeasurementEntityArrayList.add(boqMeasurementEntity);
        }
        return boqMeasurementEntityArrayList;
    }

    public static void deleteBoqMeasurement(Context context) {
        GPMSRoomDataBase.getDatabase(context).adhocBOQMeasurementDAONewRoom().deleteAllBOQMeasurements();
        Log.w("BOQMeasurementDAO", "All BOQ measurements deleted.");
    }




}
