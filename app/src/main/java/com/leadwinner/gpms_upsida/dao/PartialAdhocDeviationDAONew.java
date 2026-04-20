package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.DeviationEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocDeviationRoomEntity;

import java.util.ArrayList;
import java.util.List;

public class PartialAdhocDeviationDAONew {

    public static void saveDeviation(Context context, String measurementId,
                                     List<DeviationEntityNew> deviationList) {
        if (deviationList != null && !deviationList.isEmpty()) {
            for (DeviationEntityNew entity : deviationList) {
                GPMSRoomDataBase.getDatabase(context).partialAdhocDeviationDAONewRoom().insertDeviation(deviationToValues(entity, measurementId));
            }
            Log.w("PartialMeasurementDAO", "Partial Deviation Saved...");
        }
    }

//    public static void deleteDeviation(ContentResolver resolver, List<String> measurementsIdList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_DEVIATION_NEW;
//        if (measurementsIdList != null && !measurementsIdList.isEmpty()) {
//            resolver.delete(uri, PartialAdhocDeviationNew.MEASUREMENT_ID + " IN ("
//                            + DBUtils.getDBPlaceholders(measurementsIdList.size()) + ")",
//                    measurementsIdList.toArray(new String[measurementsIdList.size()]));
//        }
//    }

    private static PartialAdhocDeviationRoomEntity deviationToValues(DeviationEntityNew entity, String measurementId) {
        PartialAdhocDeviationRoomEntity values = new PartialAdhocDeviationRoomEntity();
        values.setDeviationId(entity.getDeviationId());
        values.setMeasurementId(measurementId);
        values.setCreatedAt(entity.getCreatedAt());
        values.setGpsLocation(entity.getGpsLocation());
        values.setNumbers(entity.getNumbers());
        values.setLength(entity.getLength());
        values.setBreadth(entity.getWidth());
        values.setHeight(entity.getHeight());
        values.setDescription(entity.getDescription());
        values.setMeasurementsOrder(entity.getMeasurementsOrder());
        values.setDeviationQuantity(entity.getDeviationQuantity());

        return values;
    }

    public static List<DeviationEntityNew> loadDeviations(Context context, String measurementId) {
        List<DeviationEntityNew> deviationList = null;
        List<PartialAdhocDeviationRoomEntity> partialAdhocDeviationRoomEntities = GPMSRoomDataBase.getDatabase(context)
                .partialAdhocDeviationDAONewRoom().getDeviationsByMeasurementId(measurementId);
        if (partialAdhocDeviationRoomEntities != null) {
            deviationList = new ArrayList<>();
            for (PartialAdhocDeviationRoomEntity adhocDeviationRoom : partialAdhocDeviationRoomEntities) {
                DeviationEntityNew entity = new DeviationEntityNew();
                entity.setDeviationId(adhocDeviationRoom.getDeviationId());
                entity.setCreatedAt(adhocDeviationRoom.getCreatedAt());
                entity.setGpsLocation(adhocDeviationRoom.getGpsLocation());
                entity.setNumbers((float) adhocDeviationRoom.getNumbers());
                entity.setLength((float) adhocDeviationRoom.getLength());
                entity.setWidth((float) adhocDeviationRoom.getBreadth());
                entity.setHeight((float) adhocDeviationRoom.getHeight());
                entity.setDescription(adhocDeviationRoom.getDescription());
                entity.setMeasurementsOrder(adhocDeviationRoom.getMeasurementsOrder());
                entity.setDeviationQuantity((float) adhocDeviationRoom.getDeviationQuantity());
                deviationList.add(entity);
            }
        }
        return deviationList;
    }

//    public static void deleteDeviation(ContentResolver resolver, String measurementId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_DEVIATION_NEW;
//        resolver.delete(uri, PartialAdhocDeviationNew.MEASUREMENT_ID + "=?", new String[]{measurementId});
//    }
//
//    /**
//     * This method will delete the data in the tabel
//     */
//    public static void deletePartialAdhocDeviations(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_DEVIATION_NEW;
//        resolver.delete(uri, null, null);
//    }
}
