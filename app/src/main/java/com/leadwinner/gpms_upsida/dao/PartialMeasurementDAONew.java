package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMeasurementEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Created by office999 on 21/05/2016.
 */
public class PartialMeasurementDAONew {

//    public static void saveMeasurement(Context context, String boqMeasurementId,
//                                       List<MeasurementEntity> measurementList) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MEASUREMENT_NEW;
//        if (measurementList != null && !measurementList.isEmpty()) {
//            for (MeasurementEntity entity : measurementList) {
//
//                if (entity.getMeasurementId() == null) {
//                    entity.setMeasurementId(UUID.randomUUID().toString());
//                }
//
//                resolver.insert(uri, measurementToValues(entity, boqMeasurementId));
//                if (entity.getId() == null) {
//                    PartialDeviationDAONew.saveDeviation(resolver, entity.getMeasurementId(),
//                            entity.getDeviationsEntities()); //creating new record from mbl
//
//                    DraftCommentsDAO.saveComments(resolver, entity.getMeasurementId(),
//                            entity.getMeasurementCommentsEntities());
//                } else {
//                    PartialDeviationDAONew.saveDeviation(resolver, entity.getId(),
//                            entity.getDeviationsEntities()); //saving from server
//
//                    DraftCommentsDAO.saveComments(resolver, entity.getId(),
//                            entity.getMeasurementCommentsEntities());
//                }
//
//
//            }
////            Log.w("PartialMeasurementDAO", "Partial Measurement Saved...");
//        }
//    }

    public static void saveMeasurement(Context context, String boqMeasurementId,
                                       List<MeasurementEntity> measurementList) {
        if (measurementList != null && !measurementList.isEmpty()) {
            List<PartialMeasurementEntity> partialMeasurements = new ArrayList<>();

            for (MeasurementEntity entity : measurementList) {
                PartialMeasurementEntity partialEntity = new PartialMeasurementEntity();

                partialEntity.setMeasurementId(entity.getMeasurementId() != null ? entity.getMeasurementId() : UUID.randomUUID().toString());
                partialEntity.setBoqMeasurementId(boqMeasurementId);
                partialEntity.setCreatedAt(entity.getCreatedAt());
                partialEntity.setGpsLocation(entity.getGpsLocation());
                partialEntity.setCount(String.valueOf(entity.getCount()));
                partialEntity.setNumbers(entity.getNumbers());
                partialEntity.setLength(entity.getLength());
                partialEntity.setBreadth(entity.getWidth());
                partialEntity.setDiameter(String.valueOf(entity.getDiameter()));
                partialEntity.setHeight(entity.getHeight());
                partialEntity.setDescription(entity.getDescription());
                partialEntity.setMeasurementsOrder(entity.getMeasurementsOrder());
                partialEntity.setMeasurementsQuantity(entity.getMeasurementsQuantity());
                partialEntity.setColorCodeRefNumber(entity.getColorCodingReferenceNumber());
                partialEntity.setColorCoding(entity.getColorCoding());
                partialEntity.setLexpression(entity.getLexpression());
                partialEntity.setWexpression(entity.getWexpression());
                partialEntity.setHexpression(entity.getHexpression());
                partialEntity.setCexpression(entity.getCexpression());
                partialEntity.setNexpression(entity.getNexpression());
                partialEntity.setCoefficient(entity.getCoefficient());
                partialEntity.setIsDeviation(entity.isDeviation()==true?1:0);
                partialEntity.setIsCheckedForPercentage(entity.isCheckedForPercentage()==true?1:0);
                partialEntity.setIsNewRecord(entity.isNewRecord()==true?1:0);
                partialEntity.setHasComments(entity.isHasComments()==true?1:0);

                partialMeasurements.add(partialEntity);

                // Save deviations and comments
                if (entity.getId() == null) {
                    PartialDeviationDAONew.saveDeviation(context, partialEntity.getMeasurementId(), entity.getDeviationsEntities());
                    DraftCommentsDAO.saveComments(context, partialEntity.getMeasurementId(), entity.getMeasurementCommentsEntities());
                } else {
                    PartialDeviationDAONew.saveDeviation(context, entity.getId(), entity.getDeviationsEntities());
                    DraftCommentsDAO.saveComments(context, entity.getId(), entity.getMeasurementCommentsEntities());
                }
            }

            // Insert all measurements into the database
            GPMSRoomDataBase.getDatabase(context).partialMeasurementDAORoom().insertMeasurements(partialMeasurements);
        }
    }




//    public static void deleteMeasurementNew(ContentResolver resolver, List<String> boqMeasurementsIdList) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MEASUREMENT_NEW;
//
//      try {
//          Cursor cursor = resolver.query(uri, new String[]{PartialMeasurementNew.MEASUREMENT_ID},
//                  PartialMeasurementNew.BOQ_MEASUREMENT_ID + " IN ("
//                          + DBUtils.getDBPlaceholders(boqMeasurementsIdList.size()) + ")",
//                  boqMeasurementsIdList.toArray(new String[boqMeasurementsIdList.size()]), null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            List<String> measurementsIdList = new ArrayList<>(cursor.getCount());
//            while (cursor.moveToNext()) {
//                measurementsIdList.add(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.MEASUREMENT_ID)));
//            }
//            PartialDeviationDAONew.deleteDeviations(resolver, measurementsIdList);
//            resolver.delete(uri, PartialMeasurementNew.BOQ_MEASUREMENT_ID + " IN ("
//                            + DBUtils.getDBPlaceholders(boqMeasurementsIdList.size()) + ")",
//                    boqMeasurementsIdList.toArray(new String[boqMeasurementsIdList.size()]));
//        }
//      }catch (Exception e){
//        Log.e(Utils.EXCEPTION,e.toString());
//      }
//    }

    public static void deleteMeasurementNew(Context context, List<String> boqMeasurementsIdList) {
        try {

            PartialMeasurementDAORoom measurementDao = GPMSRoomDataBase.getDatabase(context).partialMeasurementDAORoom();

            List<String> measurementsIdList = measurementDao.getMeasurementIdsByBoqIds(boqMeasurementsIdList);

            if (measurementsIdList != null && !measurementsIdList.isEmpty()) {
                PartialDeviationDAONew.deleteDeviations(context, measurementsIdList);
            }

            measurementDao.deleteMeasurementsByBoqIds(boqMeasurementsIdList);
        } catch (Exception e) {
            Log.e("PartialMeasurementDAO", "Error during deletion: " + e.toString());
        }
    }



//    private static ContentValues measurementToValues(MeasurementEntity entity, String boqMeasurementId) {
//        ContentValues values = new ContentValues();
//        if (entity.getId() == null) {
//            values.put(PartialMeasurementNew.MEASUREMENT_ID, entity.getMeasurementId());
//            // values.put(PartialMeasurementNew.ID, entity.getMeasurementId());
//        } else {
//            values.put(PartialMeasurementNew.ID, entity.getId());
//            values.put(PartialMeasurementNew.MEASUREMENT_ID, entity.getId());
//        }
//
//        values.put(PartialMeasurementNew.BOQ_MEASUREMENT_ID, boqMeasurementId);
//        values.put(PartialMeasurementNew.CREATED_AT, entity.getCreatedAt());
//        values.put(PartialMeasurementNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(PartialMeasurementNew.COUNT, entity.getCount());
//        values.put(PartialMeasurementNew.NUMBERS, entity.getNumbers());
//        values.put(PartialMeasurementNew.LENGTH, entity.getLength());
//        values.put(PartialMeasurementNew.BREADTH, entity.getWidth());
//        values.put(PartialMeasurementNew.DIAMETER, entity.getDiameter());
//        values.put(PartialMeasurementNew.HEIGHT, entity.getHeight());
//        values.put(PartialMeasurementNew.DESCRIPTION, entity.getDescription());
//        values.put(PartialMeasurementNew.MEASUREMENTS_ORDER, entity.getMeasurementsOrder());
//        values.put(PartialMeasurementNew.MEASUREMENTS_QUANTITY, entity.getMeasurementsQuantity());
//        values.put(PartialMeasurementNew.COLOR_CODE_REF_NUM, entity.getColorCodingReferenceNumber());
//        values.put(PartialMeasurementNew.COLOR_CODING, entity.getColorCoding());
//        values.put(PartialMeasurementNew.L_EXPRESSION, entity.getLexpression());
//        values.put(PartialMeasurementNew.W_EXPRESSION, entity.getWexpression());
//        values.put(PartialMeasurementNew.H_EXPRESSION, entity.getHexpression());
//        values.put(PartialMeasurementNew.C_EXPRESSION, entity.getCexpression());
//        values.put(PartialMeasurementNew.N_EXPRESSION, entity.getNexpression());
//        values.put(PartialMeasurementNew.COEFFICIENT, entity.getCoefficient());
//
//        if (entity.isDeviation()) {
//            values.put(PartialMeasurementNew.IS_DEVIATION, DBUtils.BOOLEAN_TRUE);
//        }else {
//            values.put(PartialMeasurementNew.IS_DEVIATION, DBUtils.BOOLEAN_FALSE);
//
//        }
//
//        if (entity.isCheckedForPercentage()==true)
//        {
//            values.put(PartialMeasurementNew.IS_CHECKED_FOR_PERCENTAGE, DBUtils.BOOLEAN_TRUE);
//        }
//
//        if (entity.isNewRecord()) {
//            values.put(PartialMeasurementNew.IS_NEW_RECORD, DBUtils.BOOLEAN_TRUE);
//        }
//        if (entity.isHasComments()) {
//            values.put(PartialMeasurementNew.HAS_COMMENTS, DBUtils.BOOLEAN_TRUE);
//        } else {
//            values.put(PartialMeasurementNew.HAS_COMMENTS, DBUtils.BOOLEAN_FALSE);
//        }
//
//        return values;
//    }

//    public static List<MeasurementEntity> loadMeasurements(ContentResolver resolver, String boqMeasurementId) {
//        List<MeasurementEntity> measurementList = null;
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri, null, PartialMeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{boqMeasurementId}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            measurementList = new ArrayList<>();
//            while (cursor.moveToNext()) {
//                MeasurementEntity entity = new MeasurementEntity();
//                //     entity.setId(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.ID)));
//                entity.setMeasurementId(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.MEASUREMENT_ID)));
//                entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialMeasurementNew.CREATED_AT)));
//                entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.GPS_LOCATION)));
//                entity.setNumbers(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.NUMBERS)));
//                entity.setLength(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.LENGTH)));
//                entity.setWidth(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.BREADTH)));
//                entity.setHeight(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.HEIGHT)));
//                entity.setCount(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.COUNT)));
//                entity.setDescription(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.DESCRIPTION)));
//                entity.setMeasurementsOrder(cursor.getInt(cursor.getColumnIndex(PartialMeasurementNew.MEASUREMENTS_ORDER)));
//                entity.setMeasurementsQuantity(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.MEASUREMENTS_QUANTITY)));
//                entity.setDiameter(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.DIAMETER)));
//                entity.setColorCodingReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.COLOR_CODE_REF_NUM)));
//                entity.setColorCoding(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.COLOR_CODING)));
//                entity.setIsNewRecord(DBUtils.getBooleanField(cursor, PartialMeasurementNew.IS_NEW_RECORD));
//                entity.setDeviationsEntities(PartialDeviationDAONew.loadDeviations(resolver, entity.getMeasurementId()));
//                entity.setMeasurementCommentsEntities(DraftCommentsDAO.loadComments(resolver, entity.getMeasurementId()));
//                entity.setHasComments(DBUtils.getBooleanField(cursor, PartialMeasurementNew.HAS_COMMENTS));
//                entity.setCheckedForPercentage(DBUtils.getBooleanField(cursor, PartialMeasurementNew.IS_CHECKED_FOR_PERCENTAGE));
//
//                entity.setLexpression(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.L_EXPRESSION)));
//                entity.setWexpression(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.W_EXPRESSION)));
//                entity.setHexpression(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.H_EXPRESSION)));
//                entity.setCexpression(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.C_EXPRESSION)));
//                entity.setNexpression(cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.N_EXPRESSION)));
//                entity.setCoefficient(cursor.getFloat(cursor.getColumnIndex(PartialMeasurementNew.COEFFICIENT)));
//                entity.setDeviation(DBUtils.getBooleanField(cursor,PartialMeasurementNew.IS_DEVIATION));
//
//                measurementList.add(entity);
//            }
//            cursor.close();
//        }
//        return measurementList;
//    }

    public static List<MeasurementEntity> loadMeasurements(Context context, String boqMeasurementId) {
        // Fetch data using Room DAO
        PartialMeasurementDAORoom dao = GPMSRoomDataBase.getDatabase(context).partialMeasurementDAORoom();
        List<PartialMeasurementEntity> measurementDetailsList = dao.loadMeasurements(boqMeasurementId);

        List<MeasurementEntity> measurementEntities = new ArrayList<>();
        if (measurementDetailsList != null) {
            for (PartialMeasurementEntity details : measurementDetailsList) {

                MeasurementEntity entity = new MeasurementEntity();

                entity.setMeasurementId(details.getMeasurementId());
                entity.setCreatedAt(details.getCreatedAt());
                entity.setGpsLocation(details.getGpsLocation());
                entity.setNumbers(details.getNumbers());
                entity.setLength(details.getLength());
                entity.setWidth(details.getBreadth());
                entity.setHeight(details.getHeight());
                entity.setCount(Float.parseFloat(details.getCount()));
                entity.setDescription(details.getDescription());
                entity.setMeasurementsOrder(details.getMeasurementsOrder());
                entity.setMeasurementsQuantity(details.getMeasurementsQuantity());
                entity.setDiameter(Float.parseFloat(details.getDiameter()));
                entity.setColorCodingReferenceNumber(details.getColorCodeRefNumber());
                entity.setColorCoding(details.getColorCoding());
                entity.setIsNewRecord(details.getIsNewRecord()==1);
                entity.setHasComments(details.getHasComments()==1);
                entity.setCheckedForPercentage(details.getIsCheckedForPercentage()==1);
                entity.setLexpression(details.getLexpression());
                entity.setWexpression(details.getWexpression());
                entity.setHexpression(details.getHexpression());
                entity.setCexpression(details.getCexpression());
                entity.setNexpression(details.getNexpression());
                entity.setCoefficient(details.getCoefficient());
                entity.setDeviation(details.getIsDeviation()==1);
                entity.setDeviationsEntities(PartialDeviationDAONew.loadDeviations(context, entity.getMeasurementId()));
                entity.setMeasurementCommentsEntities(DraftCommentsDAO.loadComments(context, entity.getMeasurementId()));

                measurementEntities.add(entity);
            }
        }
        return measurementEntities;
    }


//    public static void deleteMeasurement(ContentResolver resolver, String boqMeasurementId) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MEASUREMENT_NEW;
//        Cursor cursor = resolver.query(uri,
//                new String[]{PartialMeasurementNew.MEASUREMENT_ID}, PartialMeasurementNew.BOQ_MEASUREMENT_ID + "=?",
//                new String[]{boqMeasurementId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String measurementId = cursor.getString(cursor.getColumnIndex(PartialMeasurementNew.MEASUREMENT_ID));
//                PartialDeviationDAONew.deleteDeviation(resolver, measurementId);
//                DraftCommentsDAO.deleteComments(resolver, measurementId);
//            }
//        }
//        resolver.delete(uri, PartialMeasurementNew.BOQ_MEASUREMENT_ID + "=?", new String[]{boqMeasurementId});
//    }


    public static void deleteMeasurement(Context context, String boqMeasurementId) {

        PartialMeasurementDAORoom measurementDAO = GPMSRoomDataBase.getDatabase(context).partialMeasurementDAORoom();

        List<String> measurementIds = measurementDAO.getMeasurementIdsByBoqMeasurementId(boqMeasurementId);

        if (measurementIds != null && !measurementIds.isEmpty()) {
            for (String measurementId:measurementIds) {

                PartialDeviationDAONew.deleteDeviation(context, measurementId);
                PartialDeviationDAONew.deleteDeviation(context, measurementId);
            }
        }

        measurementDAO.deleteMeasurementsByBoqMeasurementId(boqMeasurementId);
    }


    /**
     * This method will delete the data in the table
     */
    public static void deletePartialMeasurements(Context context) {
        GPMSRoomDataBase.getDatabase(context).partialMeasurementDAORoom().deleteAllPartialMeasurements();
    }

}
