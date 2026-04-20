package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AdhocDeviationEntity;
import com.leadwinner.gpms_upsida.dao.entity.DeviationEntityNew;

import java.util.ArrayList;
import java.util.List;

public class AdhocDeviationDAONew {

//    public static void saveDeviation(ContentResolver resolver, String measurementId,
//                                     List<DeviationEntityNew> deviationList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_DEVIATION_NEW;
//        if (deviationList != null && !deviationList.isEmpty()) {
//            for (DeviationEntityNew entity : deviationList) {
//                resolver.insert(uri, deviationToValues(entity, measurementId));
//                Log.w("DeviationDAONew", "New Deviations saved" + measurementId);
//            }
//        }
//    }

    public static void saveDeviation(Context context, String measurementId, List<DeviationEntityNew> deviationList) {
        if (deviationList != null && !deviationList.isEmpty()) {
            List<AdhocDeviationEntity> adhocDeviationEntities = new ArrayList<>();

            for (DeviationEntityNew entity : deviationList) {
                AdhocDeviationEntity adhocDeviationEntity = new AdhocDeviationEntity();

                adhocDeviationEntity.setDeviationId(entity.getDeviationId());
                adhocDeviationEntity.setMeasurementId(measurementId);
                adhocDeviationEntity.setCreatedAt(entity.getCreatedAt());
                adhocDeviationEntity.setGpsLocation(entity.getGpsLocation());
                adhocDeviationEntity.setNumbers(entity.getNumbers());
                adhocDeviationEntity.setLength(entity.getLength());
                adhocDeviationEntity.setBreadth(entity.getWidth());
                adhocDeviationEntity.setHeight(entity.getHeight());
                adhocDeviationEntity.setDescription(entity.getDescription());
                adhocDeviationEntity.setMeasurementsOrder(entity.getMeasurementsOrder());
                adhocDeviationEntity.setDeviationQuantity(entity.getDeviationQuantity());

                adhocDeviationEntities.add(adhocDeviationEntity);
            }
            GPMSRoomDataBase.getDatabase(context).adhocDeviationDAONewRoom().insertDeviation(adhocDeviationEntities);
        }
    }


//    public static void updateDeviation(ContentResolver resolver, String measurementId,
//                                       List<DeviationEntityNew> deviationList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_DEVIATION_NEW;
//        resolver.delete(uri, AdhocDeviationNew.MEASUREMENT_ID + "=?", new String[]{measurementId});
//        if (deviationList != null && !deviationList.isEmpty()) {
//            for (DeviationEntityNew entity : deviationList) {
//                resolver.insert(uri, deviationToValues(entity, measurementId));
//            }
//        }
//    }
public static void updateDeviation(Context context, String measurementId, List<DeviationEntityNew> deviationList) {
    // Get the DAO instance
    AdhocDeviationDAONewRoom dao = GPMSRoomDataBase.getDatabase(context).adhocDeviationDAONewRoom();

    // Delete existing deviations for the given measurementId
    dao.deleteDeviationsByMeasurementId(measurementId);

    // If the deviationList is not null and not empty, save the new deviations
    if (deviationList != null && !deviationList.isEmpty()) {
        List<AdhocDeviationEntity> adhocDeviationEntities = new ArrayList<>();

        for (DeviationEntityNew entity : deviationList) {
            AdhocDeviationEntity adhocDeviationEntity = new AdhocDeviationEntity();

            // Map properties from DeviationEntityNew to AdhocDeviationEntity
            adhocDeviationEntity.setDeviationId(entity.getDeviationId());
            adhocDeviationEntity.setMeasurementId(measurementId);
            adhocDeviationEntity.setCreatedAt(entity.getCreatedAt());
            adhocDeviationEntity.setGpsLocation(entity.getGpsLocation());
            adhocDeviationEntity.setNumbers(entity.getNumbers());
            adhocDeviationEntity.setLength(entity.getLength());
            adhocDeviationEntity.setBreadth(entity.getWidth());
            adhocDeviationEntity.setHeight(entity.getHeight());
            adhocDeviationEntity.setDescription(entity.getDescription());
            adhocDeviationEntity.setMeasurementsOrder(entity.getMeasurementsOrder());
            adhocDeviationEntity.setDeviationQuantity(entity.getDeviationQuantity());

            adhocDeviationEntities.add(adhocDeviationEntity);
        }

        dao.insertDeviations(adhocDeviationEntities);
    }
}

//
//    private static ContentValues deviationToValues(DeviationEntityNew entity, String measurementId) {
//        ContentValues values = new ContentValues();
//        values.put(AdhocDeviationNew.DEVIATION_ID, entity.getDeviationId());
//        values.put(AdhocDeviationNew.MEASUREMENT_ID, measurementId);
//        values.put(AdhocDeviationNew.CREATED_AT, entity.getCreatedAt());
//        values.put(AdhocDeviationNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(AdhocDeviationNew.NUMBERS, entity.getNumbers());
//        values.put(AdhocDeviationNew.LENGTH, entity.getLength());
//        values.put(AdhocDeviationNew.BREADTH, entity.getWidth());
//        values.put(AdhocDeviationNew.HEIGHT, entity.getHeight());
//        values.put(AdhocDeviationNew.DESCRIPTION, entity.getDescription());
//        values.put(AdhocDeviationNew.MEASUREMENTS_ORDER, entity.getMeasurementsOrder());
//        values.put(AdhocDeviationNew.DEVIATION_QUANTITY, entity.getDeviationQuantity());
//
//        return values;
//    }

//    public static List<DeviationEntityNew> loadDeviations(ContentResolver resolver, String measurementId) {
//        List<DeviationEntityNew> deviationList = null;
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_DEVIATION_NEW;
//        Cursor cursor = resolver.query(uri, null, AdhocDeviationNew.MEASUREMENT_ID + "=?",
//                new String[]{measurementId}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            deviationList = new ArrayList<>();
//            while (cursor.moveToNext()) {
//                DeviationEntityNew entity = new DeviationEntityNew();
//                entity.setDeviationId(cursor.getString(cursor.getColumnIndex(AdhocDeviationNew.DEVIATION_ID)));
//                entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(AdhocDeviationNew.CREATED_AT)));
//                entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(AdhocDeviationNew.GPS_LOCATION)));
//                entity.setNumbers(cursor.getFloat(cursor.getColumnIndex(AdhocDeviationNew.NUMBERS)));
//                entity.setLength(cursor.getFloat(cursor.getColumnIndex(AdhocDeviationNew.LENGTH)));
//                entity.setWidth(cursor.getFloat(cursor.getColumnIndex(AdhocDeviationNew.BREADTH)));
//                entity.setHeight(cursor.getFloat(cursor.getColumnIndex(AdhocDeviationNew.HEIGHT)));
//                entity.setDescription(cursor.getString(cursor.getColumnIndex(AdhocDeviationNew.DESCRIPTION)));
//                entity.setMeasurementsOrder(cursor.getInt(cursor.getColumnIndex(AdhocDeviationNew.MEASUREMENTS_ORDER)));
//                entity.setDeviationQuantity(cursor.getFloat(cursor.getColumnIndex(AdhocDeviationNew.DEVIATION_QUANTITY)));
//
//                deviationList.add(entity);
//            }
//            cursor.close();
//        }
//        return deviationList;
//    }

    public static List<DeviationEntityNew> loadDeviations(Context context, String measurementId) {
        // Get the DAO instance
        AdhocDeviationDAONewRoom dao = GPMSRoomDataBase.getDatabase(context).adhocDeviationDAONewRoom();

        // Fetch deviations from the Room database
        List<AdhocDeviationEntity> adhocDeviationEntities = dao.loadDeviationsByMeasurementId(measurementId);

        // Map AdhocDeviationEntity to DeviationEntityNew
        List<DeviationEntityNew> deviationList = new ArrayList<>();
        for (AdhocDeviationEntity entity : adhocDeviationEntities) {
            DeviationEntityNew deviationEntityNew = new DeviationEntityNew();
            deviationEntityNew.setDeviationId(entity.getDeviationId());
            deviationEntityNew.setCreatedAt(entity.getCreatedAt());
            deviationEntityNew.setGpsLocation(entity.getGpsLocation());
            deviationEntityNew.setNumbers(entity.getNumbers());
            deviationEntityNew.setLength(entity.getLength());
            deviationEntityNew.setWidth(entity.getBreadth());
            deviationEntityNew.setHeight(entity.getHeight());
            deviationEntityNew.setDescription(entity.getDescription());
            deviationEntityNew.setMeasurementsOrder(entity.getMeasurementsOrder());
            deviationEntityNew.setDeviationQuantity(entity.getDeviationQuantity());

            deviationList.add(deviationEntityNew);
        }

        return deviationList;
    }


//    public static void deleteDeviation(ContentResolver resolver, String measurementId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_DEVIATION_NEW;
//        resolver.delete(uri, AdhocDeviationNew.MEASUREMENT_ID + "=?", new String[]{measurementId});
//    }

    /**
     * This method will delete the data in the table
     */
    public static void deleteDeviations(Context context) {
        // Get the DAO instance
        AdhocDeviationDAONewRoom dao = GPMSRoomDataBase.getDatabase(context).adhocDeviationDAONewRoom();
        dao.deleteAllDeviations();
    }

}
