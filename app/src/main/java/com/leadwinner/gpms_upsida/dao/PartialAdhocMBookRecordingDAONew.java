package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookRecordingRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class PartialAdhocMBookRecordingDAONew {

    public static void saveMBookRecording(Context context, MBookRecordingEntity mbookEntity) {
        // Get the DAO instance
        MBookRecordingRoomDAO dao = GPMSRoomDataBase.getDatabase(context).mBookRecordingDAO();

        // Insert the main MBookRecording entity
        PartialAdhocMBookRecordingRoomEntity roomEntity = convertToRoomEntity(mbookEntity);
        dao.insertMBookRecording(roomEntity);

        // Save associated images and BOQ measurements
        PartialAdhocMBookImagesDAONew.saveMBookImages(context, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages());
        PartialAdhocBOQMeasurementDAONew.saveBOQMeasurement(context, mbookEntity.getReferenceNumber(), mbookEntity.getBoqMeasurementsList());

        Log.w("AdhocMBookRecordingDAO", mbookEntity.toString());
    }

    private static PartialAdhocMBookRecordingRoomEntity convertToRoomEntity(MBookRecordingEntity mbookEntity) {
        PartialAdhocMBookRecordingRoomEntity roomEntity = new PartialAdhocMBookRecordingRoomEntity();
        roomEntity.setUlbId(mbookEntity.getUlbId());
        roomEntity.setWorkName(mbookEntity.getWorkName());
        roomEntity.setRecordingDate(mbookEntity.getRecordingDate());
        roomEntity.setCreatedAt(mbookEntity.getCreatedAt());
        roomEntity.setEmployeeId(mbookEntity.getEmployeeId());
        roomEntity.setGpsLocation(mbookEntity.getGpsLocation());
        roomEntity.setComments(mbookEntity.getComments());
        roomEntity.setReferenceNumber(mbookEntity.getReferenceNumber());
        roomEntity.setEngineerSignature(mbookEntity.getEngineerSignature());
        roomEntity.setContractorName(mbookEntity.getContractorName());
        roomEntity.setContractorSignature(mbookEntity.getContractorSignature());
//        roomEntity.setSyncStatus(mbookEntity.getSyncStatus());
        roomEntity.setCreatedBy(mbookEntity.getCreatedBy());
        return roomEntity;
    }



    public static List<MBookRecordingEntity> loadAllMBRecording(Context context) {
        MBookRecordingRoomDAO dao = GPMSRoomDataBase.getDatabase(context).mBookRecordingDAO();

        // Fetch all PartialAdhocMBookRecordingRoomEntities
        List<PartialAdhocMBookRecordingRoomEntity> roomEntities = dao.loadAllMBookRecordings();

        List<MBookRecordingEntity> mbRecordingList = new ArrayList<>();
        for (PartialAdhocMBookRecordingRoomEntity roomEntity : roomEntities) {
            MBookRecordingEntity entity = convertToMBookRecordingEntity(roomEntity);

            // Load related images and BOQ measurements
            entity.setmBookRecordingImages(PartialAdhocMBookImagesDAONew.loadMBookImages(context, entity.getReferenceNumber()));
            entity.setBoqMeasurementsList(PartialAdhocBOQMeasurementDAONew.loadBOQMeasurement(context, entity.getReferenceNumber()));

            Log.w("AdhocMBookRecordingDAO", entity.toString());
            mbRecordingList.add(entity);
        }

        return mbRecordingList;
    }

    private static MBookRecordingEntity convertToMBookRecordingEntity(PartialAdhocMBookRecordingRoomEntity roomEntity) {
        MBookRecordingEntity entity = new MBookRecordingEntity();
        entity.setWorkName(roomEntity.getWorkName());
        entity.setRecordingDate(roomEntity.getRecordingDate());
        entity.setCreatedAt(roomEntity.getCreatedAt());
        entity.setCreatedBy(roomEntity.getCreatedBy());
        entity.setEmployeeId(roomEntity.getEmployeeId());
        entity.setGpsLocation(roomEntity.getGpsLocation());
        entity.setComments(roomEntity.getComments());
        entity.setReferenceNumber(roomEntity.getReferenceNumber());
        entity.setEngineerSignature(roomEntity.getEngineerSignature());
        entity.setContractorName(roomEntity.getContractorName());
        entity.setContractorSignature(roomEntity.getContractorSignature());
        return entity;
    }


//    private static ContentValues mbookToValues(MBookRecordingEntity entity) {
//        ContentValues values = new ContentValues();
//
//        values.put(PartialAdhocMBookRecordingNew.WORK_NAME, entity.getWorkName());
//        values.put(PartialAdhocMBookRecordingNew.RECORDING_DATE, entity.getRecordingDate());
//        values.put(PartialAdhocMBookRecordingNew.CREATED_AT, entity.getCreatedAt());
//        values.put(PartialAdhocMBookRecordingNew.CREATED_BY, entity.getCreatedBy());
//        values.put(PartialAdhocMBookRecordingNew.EMPLOYEE_ID, entity.getEmployeeId());
//        values.put(PartialAdhocMBookRecordingNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(PartialAdhocMBookRecordingNew.COMMENTS, entity.getComments());
//        values.put(PartialAdhocMBookRecordingNew.REFERENCE_NUMBER, entity.getReferenceNumber());
//        values.put(PartialAdhocMBookRecordingNew.ENGINEER_SIGNATURE, entity.getEngineerSignature());
//        values.put(PartialAdhocMBookRecordingNew.CONTRACTOR_NAME, entity.getContractorName());
//        values.put(PartialAdhocMBookRecordingNew.CONTRACTOR_SIGNATURE, entity.getContractorSignature());
//        values.put(PartialAdhocMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//        values.put(PartialAdhocMBookRecordingNew.ULB_ID, entity.getUlbId());
//        return values;
//    }

//    public static List<MBookRecordingEntity> loadAllMBRecording(Context context) {
//
//        List<MBookRecordingEntity> mbRecordingList =  GPMSRoomDataBase.getDatabase(context).mBookRecordingDAO().loadAllMBookRecordings();
//
//        for (MBookRecordingEntity entity : mbRecordingList) {
//            String referenceNumber = entity.getReferenceNumber();
//            entity.setmBookRecordingImages(PartialAdhocMBookImagesDAONew.loadMBookImages(context, referenceNumber));
//            entity.setBoqMeasurementsList(PartialAdhocBOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));
//            Log.w("AdhocMBookRecordingDAO", entity.toString());
//        }
//
//        return mbRecordingList;
//    }

    public static MBookRecordingEntity loadSingleMBRecording(Context context, String referenceNumber) {

        PartialAdhocMBookRecordingRoomEntity entity =  GPMSRoomDataBase.getDatabase(context).mBookRecordingDAO().loadSingleMBookRecording(referenceNumber);
        MBookRecordingEntity mBookRecordingEntity = convertToMBookRecordingEntity(entity);
        if (entity != null) {
            mBookRecordingEntity.setmBookRecordingImages(PartialAdhocMBookImagesDAONew.loadMBookImages(context, referenceNumber));
            mBookRecordingEntity.setBoqMeasurementsList(PartialAdhocBOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));
            Log.w("AdhocMBookRecordingDAO", mBookRecordingEntity.toString());
        }

        return mBookRecordingEntity;
    }

//    public static void deleteMBookRecording(Context context, String referenceNumber) {
//
//        PartialAdhocBOQMeasurementDAONew.deleteBOQMeasurement(context, referenceNumber);
//        PartialAdhocMBookImagesDAONew.deleteMBookImages(context, referenceNumber);
//
//        GPMSRoomDataBase.getDatabase(context).mBookRecordingDAO().deleteMBookRecording(referenceNumber);
//    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deletePartialAdhocMbookRecordings(Context context) {

        GPMSRoomDataBase.getDatabase(context).mBookRecordingDAO().deleteAllMBookRecordings();
        Log.w("AdhocMBookRecordingDAO", "All MBook recordings deleted.");
    }

}
