package com.leadwinner.gpms_upsida.dao;


import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementRoomEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Created by office999 on 21/05/2016.
 */
public class MeasurementDAONew {

//    public static void saveMeasurement(ContentResolver resolver, String boqMeasurementId,
//                                       List<MeasurementEntity> measurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_MEASUREMENT_NEW;
//        for (MeasurementEntity entity : measurementList) {
//
//            //for check measurement
//            if (entity.getMeasurementId() == null) {
//                entity.setMeasurementId(UUID.randomUUID().toString());
//            }
//
//            resolver.insert(uri, measurementToValues(entity, boqMeasurementId));
//        }
//    }


    public static void saveMeasurement(Context context, String boqMeasurementId, List<MeasurementEntity> measurementList) {
        for (MeasurementEntity entity : measurementList) {
            if (entity.getMeasurementId() == null) {
                entity.setMeasurementId(UUID.randomUUID().toString());
            }
            entity.setMeasurementId(boqMeasurementId);
            GPMSRoomDataBase.getDatabase(context).measurementDAONewRoom().insert(measurementToValues(entity, boqMeasurementId));

        }
    }

    public static void updateMeasurement(Context context, String boqMeasurementId, List<MeasurementEntity> measurementList) {
        MeasurementDAONewRoom dao = GPMSRoomDataBase.getDatabase(context).measurementDAONewRoom();
        dao.deleteMeasurementsByMeasurementId(boqMeasurementId);
        for (MeasurementEntity entity : measurementList) {
            GPMSRoomDataBase.getDatabase(context).measurementDAONewRoom().insert(measurementToValues(entity, boqMeasurementId));
        }
    }


//    public static void updateMeasurement(ContentResolver resolver, String boqMeasurementId,
//                                         List<MeasurementEntity> measurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_MEASUREMENT_NEW;
//        resolver.delete(uri, MeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId});
//        for (MeasurementEntity entity : measurementList) {
//            resolver.insert(uri, measurementToValues(entity, boqMeasurementId));
//        }
//    }

    private static MeasurementRoomEntity measurementToValues(MeasurementEntity entity, String boqMeasurementId) {
        MeasurementRoomEntity values = new MeasurementRoomEntity();
        values.setMeasurementId(entity.getMeasurementId());
        values.setBoqMeasurementId(boqMeasurementId);
        values.setCreatedAt(entity.getCreatedAt());
        values.setGpsLocation(entity.getGpsLocation());
        values.setNumbers(entity.getNumbers());
        values.setLength(entity.getLength());
        values.setCount(String.valueOf(entity.getCount()));
        values.setBreadth(entity.getWidth());
        values.setDiameter(String.valueOf(entity.getDiameter()));
        values.setHeight(entity.getHeight());
        values.setDescription(entity.getDescription());
        values.setMeasurementsOrder(entity.getMeasurementsOrder());
        values.setMeasurementsQuantity(entity.getMeasurementsQuantity());
        values.setColorCodeRefNumber(entity.getColorCodingReferenceNumber());
        values.setColorCoding(entity.getColorCoding());
        values.setLexpression(entity.getLexpression());
        values.setWexpression(entity.getWexpression());
        values.setHexpression(entity.getHexpression());
        values.setCexpression(entity.getCexpression());
        values.setNexpression(entity.getNexpression());
        values.setCoefficient(entity.getCoefficient());
        if (entity.isCheckedForPercentage() == true) {
            values.setIsCheckedForPercentage(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isNewRecord()) {
            values.setIsNewRecord(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isDeviation()) {
            values.setIsDeviation(DBUtils.BOOLEAN_TRUE);
        } else {
            values.setIsDeviation(DBUtils.BOOLEAN_FALSE);

        }
        return values;
    }


    public static List<MeasurementEntity> loadMeasurements(Context context, String measurementId) {
        List<MeasurementRoomEntity> measurementEntities = GPMSRoomDataBase.getDatabase(context).measurementDAONewRoom().loadMeasurementsByBoqMeasurementId(measurementId);
        return loadMeasurements(measurementEntities, measurementId);
    }


    public static List<MeasurementEntity> loadMeasurements(List<MeasurementRoomEntity> roomEntities, String boqMeasurementId) {
        List<MeasurementEntity> measurementList = null;
        if (roomEntities != null) {
            measurementList = new ArrayList<>();
            for (MeasurementRoomEntity measurementRoom : roomEntities) {
                try {
                    MeasurementEntity entity = new MeasurementEntity();
                    entity.setMeasurementId(measurementRoom.getMeasurementId());
                    entity.setCreatedAt(measurementRoom.getCreatedAt());
                    entity.setGpsLocation(measurementRoom.getGpsLocation());
                    entity.setNumbers((float) measurementRoom.getNumbers());
                    entity.setLength((float) measurementRoom.getLength());
                    entity.setWidth((float) measurementRoom.getBreadth());
                    entity.setCount(Float.parseFloat(measurementRoom.getCount()));
                    entity.setHeight((float) measurementRoom.getHeight());
                    entity.setDiameter(Float.parseFloat(measurementRoom.getDiameter()));
                    entity.setDescription(measurementRoom.getDescription());
                    entity.setMeasurementsOrder(measurementRoom.getMeasurementsOrder());
                    entity.setMeasurementsQuantity((float) measurementRoom.getMeasurementsQuantity());
                    entity.setColorCodingReferenceNumber(measurementRoom.getColorCodeRefNumber());
                    entity.setColorCoding(measurementRoom.getColorCoding());
                    entity.setIsNewRecord(measurementRoom.getIsNewRecord() != 0);
                    entity.setCheckedForPercentage(measurementRoom.getIsCheckedForPercentage() != 0);
                    entity.setLexpression(measurementRoom.getLexpression());
                    entity.setWexpression(measurementRoom.getWexpression());
                    entity.setHexpression(measurementRoom.getHexpression());
                    entity.setCexpression(measurementRoom.getCexpression());
                    entity.setNexpression(measurementRoom.getNexpression());
                    entity.setCoefficient((float) measurementRoom.getCoefficient());
                    entity.setDeviation(measurementRoom.getIsDeviation() != 0);
                    measurementList.add(entity);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return measurementList;
    }

    public static void deleteMeasurement(String boqMeasurementId, Context context) {
        GPMSRoomDataBase.getDatabase(context).measurementDAONewRoom().deleteMeasurementsByMeasurementId(boqMeasurementId);
    }


//    public static void deleteMeasurement(ContentResolver resolver, String boqMeasurementId, Context context) {
//        Uri uri = OperationsProvider.CONTENT_URI_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri,
//                new String[]{MeasurementNew.MEASUREMENT_ID}, MeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{boqMeasurementId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String measurementId = cursor.getString(cursor.getColumnIndex(MeasurementNew.MEASUREMENT_ID));
//            }
//        }
//        resolver.delete(uri, MeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId});
//    }

    /*
       public static void saveAdhocMeasurement(ContentResolver resolver, String boqId,
                                               List<MeasurementEntity> measurementList) {
           Uri uri = OperationsProvider.CONTENT_URI_MEASUREMENT;
           for (MeasurementEntity entity : measurementList) {
               resolver.insert(uri, measurementToValues(entity, null, boqId));
           }
       }

       public static List<MeasurementEntity> loadAdhocMeasurements(ContentResolver resolver, String boqId) {
           List<MeasurementEntity> measurementList = null;
           Uri uri = OperationsProvider.CONTENT_URI_MEASUREMENT;
           Cursor cursor = resolver.query(uri, null, MeasurementNew.BOQ_ID + "=?", new String[]{boqId}, null);

           if (cursor != null && cursor.getCount() > 0) {
               measurementList = new ArrayList<>();
               while (cursor.moveToNext()) {
                   MeasurementEntity entity = new MeasurementEntity();
                   entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(MeasurementNew.CREATED_AT)));
                   entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(MeasurementNew.GPS_LOCATION)));
                   entity.setNumbers(cursor.getFloat(cursor.getColumnIndex(MeasurementNew.NUMBERS)));
                   entity.setLength(cursor.getFloat(cursor.getColumnIndex(MeasurementNew.LENGTH)));
                   entity.setWidth(cursor.getFloat(cursor.getColumnIndex(MeasurementNew.BREADTH)));
                   entity.setHeight(cursor.getFloat(cursor.getColumnIndex(MeasurementNew.HEIGHT)));
                   entity.setDescription(cursor.getString(cursor.getColumnIndex(MeasurementNew.DESCRIPTION)));
                   entity.setMeasurementsOrder(cursor.getInt(cursor.getColumnIndex(MeasurementNew.MEASUREMENTS_ORDER)));

                   measurementList.add(entity);
               }
               cursor.close();
           }
           return measurementList;
       }

       /**
        * This method will delete the data in the tabel
        */
//    public static void deleteMeasurements(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_MEASUREMENT_NEW;
//        resolver.delete(uri, null, null);
//    }

    public static void deleteMeasurements(Context context) {
        GPMSRoomDataBase.getDatabase(context).measurementDAONewRoom().deleteAll();
    }

    /*
    public static void updateBOQId(String oldBOQId, String newBOQId, ContentResolver resolver) {
        ContentValues values = new ContentValues();
        values.put(MeasurementNew.BOQ_ID, newBOQId);
        int i = resolver.update(OperationsProvider.CONTENT_URI_MEASUREMENT, values, MeasurementNew.BOQ_ID + "=?", new String[]{oldBOQId});
        Log.w("MeasureentDAO", "updated : " + i + "new : " + newBOQId + "old : " + oldBOQId);
    }*/
}
