package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMeasurementRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class PartialAdhocMeasurementDAONew {

//    public static void saveMeasurement(ContentResolver resolver, String boqMeasurementId,
//                                       List<MeasurementEntity> measurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MEASUREMENT_NEW;
//        if (measurementList != null && !measurementList.isEmpty()) {
//            for (MeasurementEntity entity : measurementList) {
//                resolver.insert(uri, measurementToValues(entity, boqMeasurementId));
//                PartialAdhocDeviationDAONew.saveDeviation(resolver, entity.getMeasurementId(),
//                        entity.getDeviationsEntities());
//            }
//            Log.w("PartialMeasurementDAO", "Partial Measurement Saved...");
//        }
//    }

    public static void saveMeasurement(Context context, String boqMeasurementId, List<MeasurementEntity> measurementList) {
        if (measurementList != null && !measurementList.isEmpty()) {
            // Get the database instance

            // Loop through the measurement list
            for (MeasurementEntity entity : measurementList) {
                // Map MeasurementEntity to PartialAdhocMeasurement
                PartialAdhocMeasurementRoomEntity measurement = new PartialAdhocMeasurementRoomEntity();
                measurement.setMeasurementId(entity.getMeasurementId());
                measurement.setBoqMeasurementId(boqMeasurementId);
                measurement.setCreatedAt(entity.getCreatedAt());
                measurement.setGpsLocation(entity.getGpsLocation());
                measurement.setNumbers(entity.getNumbers());
                measurement.setLength(entity.getLength());
                measurement.setBreadth(entity.getWidth());
                measurement.setHeight(entity.getHeight());
                measurement.setDescription(entity.getDescription());
                measurement.setMeasurementsOrder(entity.getMeasurementsOrder());
                measurement.setMeasurementsQuantity(entity.getMeasurementsQuantity());

                // Save measurement
                GPMSRoomDataBase.getDatabase(context).partialAdhocMeasurementDAO().insert(measurement);

                // Save deviations
                PartialAdhocDeviationDAONew.saveDeviation(context, entity.getMeasurementId(), entity.getDeviationsEntities());
            }

            Log.w("PartialMeasurementDAO", "Partial Measurement Saved...");
        }
    }

//    public static void deleteMeasurementNew(ContentResolver resolver, List<String> boqMeasurementsIdList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, new String[]{PartialAdhocMeasurementNew.MEASUREMENT_ID},
//                PartialAdhocMeasurementNew.BOQ_MEASUREMENT_ID + " IN ("
//                        + DBUtils.getDBPlaceholders(boqMeasurementsIdList.size()) + ")",
//                boqMeasurementsIdList.toArray(new String[boqMeasurementsIdList.size()]), null);
//        if (cursor != null && cursor.getCount() > 0) {
//            List<String> measurementsIdList = new ArrayList<>(cursor.getCount());
//            while (cursor.moveToNext()) {
//                measurementsIdList.add(cursor.getString(cursor.getColumnIndex(PartialAdhocMeasurementNew.MEASUREMENT_ID)));
//            }
//            PartialDeviationDAONew.deleteDeviation(resolver, measurementsIdList);
//            resolver.delete(uri, PartialAdhocMeasurementNew.BOQ_MEASUREMENT_ID + " IN ("
//                            + DBUtils.getDBPlaceholders(boqMeasurementsIdList.size()) + ")",
//                    boqMeasurementsIdList.toArray(new String[boqMeasurementsIdList.size()]));
//        }
//    }
//
//    private static ContentValues measurementToValues(MeasurementEntity entity, String boqMeasurementId) {
//        ContentValues values = new ContentValues();
//        values.put(PartialAdhocMeasurementNew.MEASUREMENT_ID, entity.getMeasurementId());
//        values.put(PartialAdhocMeasurementNew.BOQ_MEASUREMENT_ID, boqMeasurementId);
//        values.put(PartialAdhocMeasurementNew.CREATED_AT, entity.getCreatedAt());
//        values.put(PartialAdhocMeasurementNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(PartialAdhocMeasurementNew.NUMBERS, entity.getNumbers());
//        values.put(PartialAdhocMeasurementNew.LENGTH, entity.getLength());
//        values.put(PartialAdhocMeasurementNew.BREADTH, entity.getWidth());
//        values.put(PartialAdhocMeasurementNew.HEIGHT, entity.getHeight());
//        values.put(PartialAdhocMeasurementNew.DESCRIPTION, entity.getDescription());
//        values.put(PartialAdhocMeasurementNew.MEASUREMENTS_ORDER, entity.getMeasurementsOrder());
//        values.put(PartialAdhocMeasurementNew.MEASUREMENTS_QUANTITY, entity.getMeasurementsQuantity());
//
//        return values;
//    }

    public static List<MeasurementEntity> loadMeasurements(Context context, String boqMeasurementId) {

        // Fetch data from Room
        List<PartialAdhocMeasurementRoomEntity> partialMeasurements = GPMSRoomDataBase.getDatabase(context).
                partialAdhocMeasurementDAO().getMeasurementsByBoqMeasurementId(boqMeasurementId);

        // Map PartialAdhocMeasurement to MeasurementEntity
        List<MeasurementEntity> measurementList = new ArrayList<>();
        for (PartialAdhocMeasurementRoomEntity partialMeasurement : partialMeasurements) {
            MeasurementEntity entity = new MeasurementEntity();
            entity.setMeasurementId(partialMeasurement.getMeasurementId());
            entity.setCreatedAt(partialMeasurement.getCreatedAt());
            entity.setGpsLocation(partialMeasurement.getGpsLocation());
            entity.setNumbers((float) partialMeasurement.getNumbers());
            entity.setLength((float) partialMeasurement.getLength());
            entity.setWidth((float) partialMeasurement.getBreadth());
            entity.setHeight((float) partialMeasurement.getHeight());
            entity.setDescription(partialMeasurement.getDescription());
            entity.setMeasurementsOrder(partialMeasurement.getMeasurementsOrder());
            entity.setMeasurementsQuantity((float) partialMeasurement.getMeasurementsQuantity());

            // Fetch and set deviations
            entity.setDeviationsEntities(PartialAdhocDeviationDAONew.loadDeviations(context, entity.getMeasurementId()));

            measurementList.add(entity);
        }

        return measurementList;
    }


//    public static void deleteMeasurement(ContentResolver resolver, String boqMeasurementId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, new String[]{PartialAdhocMeasurementNew.MEASUREMENT_ID},
//                PartialAdhocMeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String measurementId = cursor.getString(cursor.getColumnIndex(PartialAdhocMeasurementNew.MEASUREMENT_ID));
//                PartialAdhocDeviationDAONew.deleteDeviation(resolver, measurementId);
//            }
//        }
//        resolver.delete(uri, PartialAdhocMeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId});
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deletePartialAdhocMeasurements(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MEASUREMENT_NEW;
//        resolver.delete(uri, null, null);
//    }
}
