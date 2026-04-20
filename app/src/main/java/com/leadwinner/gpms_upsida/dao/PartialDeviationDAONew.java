package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.DeviationEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.PartialDeviationEntity;

import java.util.ArrayList;
import java.util.List;

public class PartialDeviationDAONew {
//    public static void saveDeviation(ContentResolver resolver, String measurementId,
//                                     List<DeviationEntityNew> deviationList) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_DEVIATION_NEW;
//        if (deviationList != null && !deviationList.isEmpty()) {
//            for (DeviationEntityNew entity : deviationList) {
//                if (entity.getDeviationId() == null) {
//                    entity.setDeviationId(UUID.randomUUID().toString());
//                }
//                resolver.insert(uri, deviationToValues(entity, measurementId));
//            }
//            Log.w("PartialMeasurementDAO", "Partial Deviation Saved...");
//        }
//    }
public static void saveDeviation(Context context, String measurementId, List<DeviationEntityNew> deviationList) {
    if (deviationList != null && !deviationList.isEmpty()) {
        List<PartialDeviationEntity> partialDeviationList = new ArrayList<>();
        for (DeviationEntityNew entity : deviationList) {
            PartialDeviationEntity pde = new PartialDeviationEntity();

            // Mapping properties from DeviationEntityNew to PartialDeviationEntity
            pde.setDeviationId(entity.getDeviationId());
            pde.setMeasurementId(measurementId);
            pde.setCreatedAt(entity.getCreatedAt());
            pde.setGpsLocation(entity.getGpsLocation());
            pde.setNumbers(entity.getNumbers());
            pde.setLength(entity.getLength());
            pde.setBreadth(entity.getWidth());
            pde.setHeight(entity.getHeight());
            pde.setDescription(entity.getDescription());
            pde.setMeasurementsOrder(entity.getMeasurementsOrder());
            pde.setDeviationQuantity(entity.getDeviationQuantity());
            pde.setColorCodeRefNumber(entity.getColorCodingReferenceNumber());
            pde.setColorCoding(entity.getColorCoding());
            pde.setIsNewRecord(entity.isNewRecord() ? 1 : 0);
            pde.setDiameter(String.valueOf(entity.getDiameter()));
            pde.setCount(String.valueOf(entity.getCount()));
            pde.setLexpression(entity.getLexpression());
            pde.setWexpression(entity.getWexpression());
            pde.setHexpression(entity.getHexpression());
            pde.setCexpression(entity.getCexpression());
            pde.setNexpression(entity.getNexpression());
            pde.setCoefficient(entity.getCoefficient());

            // Adding mapped entity to the list
            partialDeviationList.add(pde);
        }

        // Insert mapped list into the Room database
        GPMSRoomDataBase.getDatabase(context).partialDeviationDAONewRoom().insertDeviations(partialDeviationList);
    }
}



//    public static void deleteDeviation(ContentResolver resolver, List<String> measurementsIdList) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_DEVIATION_NEW;
//     try {
//         if (measurementsIdList != null && !measurementsIdList.isEmpty()) {
//             resolver.delete(uri, PartialDeviationNew.MEASUREMENT_ID + " IN ("
//                             + DBUtils.getDBPlaceholders(measurementsIdList.size()) + ")",
//                     measurementsIdList.toArray(new String[measurementsIdList.size()]));
//         }
//     }catch (Exception e){
//         Log.e(Utils.EXCEPTION,e.toString());
//     }
//    }


    public static void deleteDeviations(Context context, List<String> measurementsIdList) {
        GPMSRoomDataBase.getDatabase(context).partialDeviationDAONewRoom().deleteDeviationsByMeasurementIds(measurementsIdList);
    }

//    private static ContentValues deviationToValues(DeviationEntityNew entity, String measurementId) {
//        ContentValues values = new ContentValues();
//        if (entity.getId() == null) {
//            values.put(PartialDeviationNew.DEVIATION_ID, entity.getDeviationId());
//            //values.put(PartialDeviationNew.ID, entity.getId());
//        } else {
//            values.put(PartialDeviationNew.DEVIATION_ID, entity.getId());
//            values.put(PartialDeviationNew.ID, entity.getId());
//        }
//        values.put(PartialDeviationNew.MEASUREMENT_ID, measurementId);
//        values.put(PartialDeviationNew.CREATED_AT, entity.getCreatedAt());
//        values.put(PartialDeviationNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(PartialDeviationNew.NUMBERS, entity.getNumbers());
//        values.put(PartialDeviationNew.LENGTH, entity.getLength());
//        values.put(PartialDeviationNew.COUNT, entity.getCount());
//        values.put(PartialDeviationNew.BREADTH, entity.getWidth());
//        values.put(PartialDeviationNew.HEIGHT, entity.getHeight());
//        values.put(PartialDeviationNew.DIAMETER, entity.getDiameter());
//        values.put(PartialDeviationNew.DESCRIPTION, entity.getDescription());
//        values.put(PartialDeviationNew.MEASUREMENTS_ORDER, entity.getMeasurementsOrder());
//        values.put(PartialDeviationNew.DEVIATION_QUANTITY, entity.getDeviationQuantity());
//        values.put(PartialDeviationNew.COLOR_CODE_REF_NUM, entity.getColorCodingReferenceNumber());
//        values.put(PartialDeviationNew.COLOR_CODING, entity.getColorCoding());
//        values.put(PartialDeviationNew.L_EXPRESSION, entity.getLexpression());
//        values.put(PartialDeviationNew.W_EXPRESSION, entity.getWexpression());
//        values.put(PartialDeviationNew.H_EXPRESSION, entity.getHexpression());
//        values.put(PartialDeviationNew.C_EXPRESSION, entity.getCexpression());
//        values.put(PartialDeviationNew.N_EXPRESSION, entity.getNexpression());
//
//        if (entity.isNewRecord()) {
//            values.put(PartialDeviationNew.IS_NEW_RECORD, DBUtils.BOOLEAN_TRUE);
//        }
//
//
//        return values;
//    }
public static List<DeviationEntityNew> loadDeviations(Context context, String measurementId) {
    // Fetch data from the Room database
    List<PartialDeviationEntity> partialDeviationEntities =
            GPMSRoomDataBase.getDatabase(context)
                    .partialDeviationDAONewRoom().loadDeviationsByMeasurementId(measurementId);

    // Map PartialDeviationEntity to DeviationEntityNew
    List<DeviationEntityNew> deviationList = new ArrayList<>();
    for (PartialDeviationEntity pde : partialDeviationEntities) {
        DeviationEntityNew entity = new DeviationEntityNew();

        entity.setDeviationId(pde.getDeviationId());
        entity.setCreatedAt(pde.getCreatedAt());
        entity.setGpsLocation(pde.getGpsLocation());
        entity.setNumbers(pde.getNumbers());
        entity.setCount(Float.parseFloat(pde.getCount()));
        entity.setLength(pde.getLength());
        entity.setWidth(pde.getBreadth());
        entity.setDiameter(Float.parseFloat(pde.getDiameter()));
        entity.setHeight(pde.getHeight());
        entity.setDescription(pde.getDescription());
        entity.setMeasurementsOrder(pde.getMeasurementsOrder());
        entity.setDeviationQuantity(pde.getDeviationQuantity());
        entity.setColorCodingReferenceNumber(pde.getColorCodeRefNumber());
        entity.setColorCoding(pde.getColorCoding());
        entity.setIsNewRecord(pde.getIsNewRecord() == 1);
        entity.setLexpression(pde.getLexpression());
        entity.setWexpression(pde.getWexpression());
        entity.setHexpression(pde.getHexpression());
        entity.setCexpression(pde.getCexpression());
        entity.setNexpression(pde.getNexpression());
        entity.setCoefficient(pde.getCoefficient());

        deviationList.add(entity);
    }

    return deviationList;
}



//    public static List<DeviationEntityNew> loadDeviations(ContentResolver resolver, String measurementId) {
//        List<DeviationEntityNew> deviationList = null;
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_DEVIATION_NEW;
//        Cursor cursor = resolver.query(uri, null, PartialDeviationNew.MEASUREMENT_ID + "=?",
//                new String[]{measurementId}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            deviationList = new ArrayList<>();
//            while (cursor.moveToNext()) {
//                DeviationEntityNew entity = new DeviationEntityNew();
//                //entity.setId(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.ID)));
//                entity.setDeviationId(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.DEVIATION_ID)));
//                entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialDeviationNew.CREATED_AT)));
//                entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.GPS_LOCATION)));
//                entity.setNumbers(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.NUMBERS)));
//                entity.setCount(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.COUNT)));
//                entity.setLength(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.LENGTH)));
//                entity.setWidth(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.BREADTH)));
//                entity.setDiameter(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.DIAMETER)));
//                entity.setHeight(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.HEIGHT)));
//                entity.setDescription(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.DESCRIPTION)));
//                entity.setMeasurementsOrder(cursor.getInt(cursor.getColumnIndex(PartialDeviationNew.MEASUREMENTS_ORDER)));
//                entity.setDeviationQuantity(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.DEVIATION_QUANTITY)));
//                entity.setColorCodingReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.COLOR_CODE_REF_NUM)));
//                entity.setColorCoding(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.COLOR_CODING)));
//                entity.setIsNewRecord(DBUtils.getBooleanField(cursor, PartialDeviationNew.IS_NEW_RECORD));
//                entity.setLexpression(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.L_EXPRESSION)));
//                entity.setWexpression(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.W_EXPRESSION)));
//                entity.setHexpression(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.H_EXPRESSION)));
//                entity.setCexpression(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.C_EXPRESSION)));
//                entity.setNexpression(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.N_EXPRESSION)));
//
//                deviationList.add(entity);
//            }
//            cursor.close();
//        }
//        return deviationList;
//    }

//    public static void deleteDeviation(ContentResolver resolver, String measurementId) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_DEVIATION_NEW;
//        resolver.delete(uri, PartialDeviationNew.MEASUREMENT_ID + "=?", new String[]{measurementId});
//    }

    public static void deleteDeviation(Context context, String measurementId) {
        GPMSRoomDataBase.getDatabase(context).partialDeviationDAONewRoom().deleteDeviationsByMeasurementId(measurementId);
    }
/*
    public static void saveAdhocDeviation(ContentResolver resolver, String boqId,
                                          List<DeviationEntity> deviationList) {
        Uri uri = OperationsProvider.CONTENT_URI_DEVIATION;
        if (deviationList != null && !deviationList.isEmpty()) {
            for (DeviationEntity entity : deviationList) {
                resolver.insert(uri, deviationToValues(entity, null, boqId));
            }
        }
    }

    public static List<DeviationEntity> loadAdhocDeviations(ContentResolver resolver, String boqId) {
        List<DeviationEntity> deviationList = null;
        Uri uri = OperationsProvider.CONTENT_URI_DEVIATION;
        Cursor cursor = resolver.query(uri, null, PartialDeviationNew.BOQ_ID + "=?", new String[]{boqId}, null);

        if (cursor != null && cursor.getCount() > 0) {
            deviationList = new ArrayList<>();
            while (cursor.moveToNext()) {
                DeviationEntity entity = new DeviationEntity();
                entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialDeviationNew.CREATED_AT)));
                entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.GPS_LOCATION)));
                entity.setDeviationType(cursor.getInt(cursor.getColumnIndex(PartialDeviationNew.DEVIATION_TYPE)));
                entity.setQuantity(cursor.getFloat(cursor.getColumnIndex(PartialDeviationNew.QUANTITY)));
                entity.setDescription(cursor.getString(cursor.getColumnIndex(PartialDeviationNew.DESCRIPTION)));

                deviationList.add(entity);
            }
            cursor.close();
        }
        return deviationList;
    }

    */

    /**
     * This method will delete the data in the tabel
     */
    public static void deletePartialDeviations(Context context) {
        GPMSRoomDataBase.getDatabase(context).partialDeviationDAONewRoom().deleteAllDeviations();
    }
}
