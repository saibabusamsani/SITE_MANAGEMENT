package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookRecordingDAONewRoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class AdhocMBookRecordingDAONew {

//    public static void saveMBookRecording(ContentResolver resolver, MBookRecordingEntity mbookEntity) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_RECORDING_NEW;
//        resolver.insert(uri, mbookToValues(mbookEntity));
//        AdhocMBookImagesDAONew.saveMBookImages(resolver, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages());
//        AdhocBOQMeasurementDAONew.saveBOQMeasurement(resolver, mbookEntity.getReferenceNumber(), mbookEntity.getBoqMeasurementsList());
//        Log.w("AdhocMBRecordingDAONew", "Adhoc MBook Recording Saved...");
//    }

//    private static ContentValues mbookToValues(MBookRecordingEntity entity) {
//        ContentValues values = new ContentValues();
//
//        values.put(AdhocMBookRecordingNew.WORK_NAME, entity.getWorkName());
//        values.put(AdhocMBookRecordingNew.RECORDING_DATE, entity.getRecordingDate());
//        values.put(AdhocMBookRecordingNew.CREATED_AT, entity.getCreatedAt());
//        values.put(AdhocMBookRecordingNew.CREATED_BY, entity.getCreatedBy());
//        values.put(AdhocMBookRecordingNew.EMPLOYEE_ID, entity.getEmployeeId());
//        values.put(AdhocMBookRecordingNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(AdhocMBookRecordingNew.COMMENTS, entity.getComments());
//        values.put(AdhocMBookRecordingNew.REFERENCE_NUMBER, entity.getReferenceNumber());
//        values.put(AdhocMBookRecordingNew.ENGINEER_SIGNATURE, entity.getEngineerSignature());
//        values.put(AdhocMBookRecordingNew.CONTRACTOR_NAME, entity.getContractorName());
//        values.put(AdhocMBookRecordingNew.CONTRACTOR_SIGNATURE, entity.getContractorSignature());
//        values.put(AdhocMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//        values.put(AdhocMBookRecordingNew.ULB_ID, entity.getUlbId());
//        return values;
//    }

//    public static List<MBookRecordingEntity> loadAllMBRecording(Cursor cursor, ContentResolver resolver) {
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//        List<MBookRecordingEntity> mbRecordingList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            MBookRecordingEntity entity = new MBookRecordingEntity();
//            String referenceNumber = cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.REFERENCE_NUMBER));
//
//            entity.setWorkName(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.WORK_NAME)));
//            entity.setRecordingDate(cursor.getLong(cursor.getColumnIndex(AdhocMBookRecordingNew.RECORDING_DATE)));
//            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(AdhocMBookRecordingNew.CREATED_AT)));
//            entity.setCreatedBy(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.CREATED_BY)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.EMPLOYEE_ID)));
//            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.GPS_LOCATION)));
//            entity.setComments(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.COMMENTS)));
//            entity.setReferenceNumber(referenceNumber);
//            entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.ENGINEER_SIGNATURE)));
//            entity.setContractorName(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.CONTRACTOR_NAME)));
//            entity.setContractorSignature(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.CONTRACTOR_SIGNATURE)));
//            entity.setUlbId(cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.ULB_ID)));
//
//            entity.setmBookRecordingImages(AdhocMBookImagesDAONew.loadMBookImages(resolver, referenceNumber));
//            entity.setBoqMeasurementsList(AdhocBOQMeasurementDAONew.loadBOQMeasurement(resolver, referenceNumber));
//
//            Log.w("AdhocMBRecordingDAONew", entity.toString());
//            mbRecordingList.add(entity);
//        }
//        cursor.close();
//        return mbRecordingList;
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deleteMbookRecordings(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_RECORDING_NEW;
//        resolver.delete(uri, null, null);
//    }


    public static void saveMBookRecording(Context context, MBookRecordingEntity mbookEntity) {
        AdhocMBookRecordingDAONewRoom adhocMBookRecordingDAONewRoom = GPMSRoomDataBase.getDatabase(context).adhocMBookRecordingDAONewRoom();
        AdhocMBookRecordingEntity adhocMBookRecordingEntity = setValues(mbookEntity);
        adhocMBookRecordingEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
        adhocMBookRecordingDAONewRoom.insertBOQMeasurement(adhocMBookRecordingEntity);
        if (mbookEntity.getmBookRecordingImages() != null) {
            AdhocMBookImagesDAONew.saveMBookImages(context, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages());
        }
        if (mbookEntity.getBoqMeasurementsList() != null) {
            AdhocBOQMeasurementDAONew.saveBOQMeasurement(context, mbookEntity.getReferenceNumber(), mbookEntity.getBoqMeasurementsList());
        }
    }

    private static AdhocMBookRecordingEntity setValues(MBookRecordingEntity mBookRecordingEntity) {
        AdhocMBookRecordingEntity adhocMBookRecordingEntity = new AdhocMBookRecordingEntity();
        adhocMBookRecordingEntity.setWorkName(mBookRecordingEntity.getWorkName());
        adhocMBookRecordingEntity.setCreatedAt(mBookRecordingEntity.getCreatedAt());
        adhocMBookRecordingEntity.setContractorName(mBookRecordingEntity.getContractorName());
        adhocMBookRecordingEntity.setEmployeeId(mBookRecordingEntity.getEmployeeId());
        adhocMBookRecordingEntity.setEngineerSignature(mBookRecordingEntity.getEngineerSignature());
        adhocMBookRecordingEntity.setContractorSignature(mBookRecordingEntity.getContractorSignature());
        adhocMBookRecordingEntity.setReferenceNumber(mBookRecordingEntity.getReferenceNumber());
        adhocMBookRecordingEntity.setGpsLocation(mBookRecordingEntity.getGpsLocation());
        adhocMBookRecordingEntity.setComments(mBookRecordingEntity.getComments());
        adhocMBookRecordingEntity.setUlbId(mBookRecordingEntity.getUlbId());
        return adhocMBookRecordingEntity;

    }

    public static List<MBookRecordingEntity> loadAllMBRecording(Context context) {
        AdhocMBookRecordingDAONewRoom adhocMBookRecordingDAONewRoom = GPMSRoomDataBase.getDatabase(context).adhocMBookRecordingDAONewRoom();

        try {
            // Fetch all MBook Recording data
            List<MbookRecordingRoomEntity> mBookRecordingList = adhocMBookRecordingDAONewRoom.loadAllMBookRecordings(DBUtils.SYNC_OUTBOX);
            List<MBookRecordingEntity> mBookRecordingEntities = convertToResponse(mBookRecordingList, context);
            // Fetch associated images and BOQ measurements for each recording
            for (MBookRecordingEntity entity : mBookRecordingEntities) {
                String referenceNumber = entity.getReferenceNumber();

                // Fetch related images
                List<ImageEntity> images = AdhocMBookImagesDAONew.loadMBookImages(context, referenceNumber);
                entity.setmBookRecordingImages(images);

                // Fetch related BOQ measurements
                List<BOQMeasurementEntity> boqMeasurements = AdhocBOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber);
                entity.setBoqMeasurementsList(boqMeasurements);

                Log.w("MBookRecordingDAO", entity.toString());
            }

            return mBookRecordingEntities;

        } catch (Exception e) {
            e.printStackTrace();
            Log.e("MBookRecordingDAO", "Error loading MBook recordings: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    private static List<MBookRecordingEntity> convertToResponse(List<MbookRecordingRoomEntity> entityList, Context context) {
        List<MBookRecordingEntity> mbRecordingList = new ArrayList<>();
        for (MbookRecordingRoomEntity mbookRecordingRoomEntity : entityList) {
            try {
                MBookRecordingEntity entity = new MBookRecordingEntity();
                String referenceNumber = mbookRecordingRoomEntity.getReferenceNumber();
                entity.setId(mbookRecordingRoomEntity.getMbRecordingId());
                entity.setWorkOrderId(mbookRecordingRoomEntity.getWorkOrderId());
                entity.setRecordingDate(mbookRecordingRoomEntity.getRecordingDate());
                entity.setCreatedAt(mbookRecordingRoomEntity.getCreatedAt());
                entity.setEmployeeId(mbookRecordingRoomEntity.getEmployeeId());
                entity.setGpsLocation(mbookRecordingRoomEntity.getGpsLocation());
                entity.setComments(mbookRecordingRoomEntity.getComments());
                entity.setPreviousComments(mbookRecordingRoomEntity.getPreviousComments());
                entity.setDefectsDescription(mbookRecordingRoomEntity.getDefectsDescription());
                entity.setActionToBeTaken(mbookRecordingRoomEntity.getActionToBeTaken());
                entity.setReferenceNumber(referenceNumber);
                entity.setEngineerSignature(mbookRecordingRoomEntity.getEngineerSignature());
                entity.setContractorSignature(mbookRecordingRoomEntity.getContractorSignature());
                entity.setWinCode(mbookRecordingRoomEntity.getWinCode());
                entity.setWorkName(mbookRecordingRoomEntity.getWorkName());
                entity.setMbReferenceNumber(mbookRecordingRoomEntity.getMbReferenceNumber());
                entity.setMbookId(mbookRecordingRoomEntity.getMbookId());
                entity.setSenderFirstName(mbookRecordingRoomEntity.getSenderFirstName());
                entity.setSenderDesignation(mbookRecordingRoomEntity.getSenderDesignation());
                entity.setContractorName(mbookRecordingRoomEntity.getContractorName());
                entity.setReadStatus(mbookRecordingRoomEntity.getReadStatus());
                entity.setIsCheckMeasurement(mbookRecordingRoomEntity.getIsCheckMeasurement());
                entity.setIsApproved(mbookRecordingRoomEntity.getIsApproved() != 0);
                entity.setIsFinalApprover(mbookRecordingRoomEntity.getIsFinalApprover() != 0);
                entity.setBoqStatus(mbookRecordingRoomEntity.getBoqStatus());
                entity.setUlbId(mbookRecordingRoomEntity.getUlbId());
                entity.setCheckMeasureInDraft(mbookRecordingRoomEntity.getIsCheckMeasureInDraft() != 0);
                entity.setDraftMbReferenceNumber(mbookRecordingRoomEntity.getDraftMbReferenceNumber());
                entity.setMbookReferenceNumber(mbookRecordingRoomEntity.getMbookReferenceNumber());
                entity.setHierarchyLevel(mbookRecordingRoomEntity.getHierarchyLevel());
                entity.setFileNumber(mbookRecordingRoomEntity.getFileNumber());
                entity.setPeriodOfWork(mbookRecordingRoomEntity.getPeriodOfWork());
                entity.setDateOfMeasurement(mbookRecordingRoomEntity.getDateOfMeasurement());
                entity.setmBookRecordingImages(MBookImagesDAONew.loadMBookImages(context, referenceNumber));
                if (entity.isCheckMeasureInDraft()) {
                    entity.setBoqMeasurementsList(PartialBOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));
                } else {
                    entity.setBoqMeasurementsList(BOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));
                }
                entity.setRecordedFromCloud(entity.isRecordedFromCloud());
                entity.setCheckedPercentage(entity.getCheckedPercentage());
                mbRecordingList.add(entity);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return mbRecordingList;
    }

    public static void deleteMbookRecordings(Context context) {
        AdhocMBookRecordingDAONewRoom adhocMBookRecordingDAONewRoom = GPMSRoomDataBase.getDatabase(context).adhocMBookRecordingDAONewRoom();
        adhocMBookRecordingDAONewRoom.deleteAllMBookRecordings();
    }

}
