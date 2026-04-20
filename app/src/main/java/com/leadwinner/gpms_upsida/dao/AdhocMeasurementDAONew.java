package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementDAORoom;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class AdhocMeasurementDAONew {

//    public static void saveMeasurement(ContentResolver resolver, String boqMeasurementId,
//                                       List<MeasurementEntity> measurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MEASUREMENT_NEW;
//        for (MeasurementEntity entity : measurementList) {
//            resolver.insert(uri, measurementToValues(entity, boqMeasurementId));
//            AdhocDeviationDAONew.saveDeviation(resolver, entity.getMeasurementId(),
//                    entity.getDeviationsEntities());
//        }
//    }
    public static void saveMeasurement(Context context, String boqMeasurementId, List<MeasurementEntity> measurementList) {
        AdhocMeasurementDAORoom dao = GPMSRoomDataBase.getDatabase(context).adhocMeasurementDAORoom();
        for (MeasurementEntity entity : measurementList) {
            AdhocMeasurementEntity measurementEntity = new AdhocMeasurementEntity();
            measurementEntity.setMeasurementId(entity.getMeasurementId());
            measurementEntity.setBoqMeasurementId(boqMeasurementId);
            measurementEntity.setCreatedAt(entity.getCreatedAt());
            measurementEntity.setGpsLocation(entity.getGpsLocation());
            measurementEntity.setNumbers(entity.getNumbers());
            measurementEntity.setLength(entity.getLength());
            measurementEntity.setCount(entity.getCount());
            measurementEntity.setBreadth(entity.getWidth());
            measurementEntity.setDiameter(entity.getDiameter());
            measurementEntity.setHeight(entity.getHeight());
            measurementEntity.setDescription(entity.getDescription());
            measurementEntity.setMeasurementsOrder(entity.getMeasurementsOrder());
            measurementEntity.setMeasurementsQuantity(entity.getMeasurementsQuantity());

            dao.insertMeasurement(measurementEntity);

            // Save deviations associated with the measurement
            AdhocDeviationDAONew.saveDeviation(context, entity.getMeasurementId(), entity.getDeviationsEntities());
        }
    }


//    public static void updateMeasurement(ContentResolver resolver, String boqMeasurementId,
//                                         List<MeasurementEntity> measurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MEASUREMENT_NEW;
//        resolver.delete(uri, MeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId});
//        for (MeasurementEntity entity : measurementList) {
//            resolver.insert(uri, measurementToValues(entity, boqMeasurementId));
//            AdhocDeviationDAONew.updateDeviation(resolver, entity.getMeasurementId(), entity.getDeviationsEntities());
//        }
//    }



//    private static ContentValues measurementToValues(MeasurementEntity entity, String boqMeasurementId) {
//        ContentValues values = new ContentValues();
//        values.put(AdhocMeasurementNew.MEASUREMENT_ID, entity.getMeasurementId());
//        values.put(AdhocMeasurementNew.BOQ_MEASUREMENT_ID, boqMeasurementId);
//        values.put(AdhocMeasurementNew.CREATED_AT, entity.getCreatedAt());
//        values.put(AdhocMeasurementNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(AdhocMeasurementNew.NUMBERS, entity.getNumbers());
//        values.put(AdhocMeasurementNew.LENGTH, entity.getLength());
//        values.put(AdhocMeasurementNew.COUNT, entity.getCount());
//        values.put(AdhocMeasurementNew.BREADTH, entity.getWidth());
//        values.put(AdhocMeasurementNew.DIAMETER, entity.getDiameter());
//        values.put(AdhocMeasurementNew.HEIGHT, entity.getHeight());
//        values.put(AdhocMeasurementNew.DESCRIPTION, entity.getDescription());
//        values.put(AdhocMeasurementNew.MEASUREMENTS_ORDER, entity.getMeasurementsOrder());
//        values.put(AdhocMeasurementNew.MEASUREMENTS_QUANTITY, entity.getMeasurementsQuantity());
//
//        return values;
//    }

//    public static List<MeasurementEntity> loadMeasurements(ContentResolver resolver, String boqMeasurementId) {
//        List<MeasurementEntity> measurementList = null;
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, AdhocMeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{boqMeasurementId}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            measurementList = new ArrayList<>();
//            while (cursor.moveToNext()) {
//                MeasurementEntity entity = new MeasurementEntity();
//                entity.setMeasurementId(cursor.getString(cursor.getColumnIndex(AdhocMeasurementNew.MEASUREMENT_ID)));
//                entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(AdhocMeasurementNew.CREATED_AT)));
//                entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(AdhocMeasurementNew.GPS_LOCATION)));
//                entity.setNumbers(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.NUMBERS)));
//                entity.setLength(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.LENGTH)));
//                entity.setCount(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.COUNT)));
//                entity.setWidth(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.BREADTH)));
//                entity.setDiameter(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.DIAMETER)));
//                entity.setHeight(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.HEIGHT)));
//                entity.setDescription(cursor.getString(cursor.getColumnIndex(AdhocMeasurementNew.DESCRIPTION)));
//                entity.setMeasurementsOrder(cursor.getInt(cursor.getColumnIndex(AdhocMeasurementNew.MEASUREMENTS_ORDER)));
//                entity.setMeasurementsQuantity(cursor.getFloat(cursor.getColumnIndex(AdhocMeasurementNew.MEASUREMENTS_QUANTITY)));
//                entity.setDeviationsEntities(AdhocDeviationDAONew.loadDeviations(resolver, entity.getMeasurementId()));
//
//                measurementList.add(entity);
//            }
//            cursor.close();
//        }
//        return measurementList;
//    }
public static List<MeasurementEntity> loadMeasurements(Context context, String boqMeasurementId) {
    AdhocMeasurementDAORoom dao = GPMSRoomDataBase.getDatabase(context).adhocMeasurementDAORoom();

    // Fetch AdhocMeasurementEntity list
    List<AdhocMeasurementEntity> adhocMeasurementEntities = dao.loadMeasurementsByBoqMeasurementId(boqMeasurementId);

    // Convert AdhocMeasurementEntity to MeasurementEntity
    List<MeasurementEntity> measurementList = new ArrayList<>();
    for (AdhocMeasurementEntity adhocEntity : adhocMeasurementEntities) {
        MeasurementEntity measurementEntity = new MeasurementEntity();
        measurementEntity.setMeasurementId(adhocEntity.getMeasurementId());
        measurementEntity.setCreatedAt(adhocEntity.getCreatedAt());
        measurementEntity.setGpsLocation(adhocEntity.getGpsLocation());
        measurementEntity.setNumbers((float) adhocEntity.getNumbers());
        measurementEntity.setLength((float)adhocEntity.getLength());
        measurementEntity.setCount((float)adhocEntity.getCount());
        measurementEntity.setWidth((float)adhocEntity.getBreadth()); // Assuming 'breadth' in AdhocMeasurementEntity maps to 'width'
        measurementEntity.setDiameter((float)adhocEntity.getDiameter());
        measurementEntity.setHeight((float)adhocEntity.getHeight());
        measurementEntity.setDescription(adhocEntity.getDescription());
        measurementEntity.setMeasurementsOrder(adhocEntity.getMeasurementsOrder());
        measurementEntity.setMeasurementsQuantity((float)adhocEntity.getMeasurementsQuantity());

        measurementEntity.setDeviationsEntities(AdhocDeviationDAONew.loadDeviations(context, measurementEntity.getMeasurementId()));

        measurementList.add(measurementEntity);
    }

    return measurementList;
}


//    public static void deleteMeasurement(ContentResolver resolver, String boqMeasurementId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri,
//                new String[]{AdhocMeasurementNew.MEASUREMENT_ID}, AdhocMeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{boqMeasurementId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String measurementId = cursor.getString(cursor.getColumnIndex(AdhocMeasurementNew.MEASUREMENT_ID));
//                AdhocDeviationDAONew.deleteDeviation(resolver, measurementId);
//            }
//        }
//        resolver.delete(uri, AdhocMeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId});
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deleteMeasurements(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MEASUREMENT_NEW;
//        resolver.delete(uri, null, null);
//    }

    public static void deleteMeasurements(Context context) {
        AdhocMeasurementDAORoom dao = GPMSRoomDataBase.getDatabase(context).adhocMeasurementDAORoom();
        dao.deleteAllMeasurements();
    }

}


