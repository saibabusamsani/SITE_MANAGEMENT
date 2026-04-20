package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class MBookRecordingDAONew {

    public static void saveMBookRecording(MBookRecordingEntity mbookEntity, Context context) {
        Log.w("MBookRecordingDAONew", mbookEntity.toString());
        String workName = WorkDAO.getWorkName(mbookEntity.getWinCode(), context);
        MbookRecordingRoomEntity mbookRecordingRoomEntity = mbookToValues(mbookEntity);
        mbookRecordingRoomEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
        mbookRecordingRoomEntity.setWinCode(mbookEntity.getWinCode());
        mbookRecordingRoomEntity.setWorkName(workName);
        mbookRecordingRoomEntity.setCheckedPercentage((float) mbookEntity.getCheckedPercentage());
        mbookRecordingRoomEntity.setPeriodOfWork(mbookEntity.getPeriodOfWork());
        mbookRecordingRoomEntity.setDateOfMeasurement(mbookEntity.getDateOfMeasurement());
        mbookRecordingRoomEntity.setWinCode(mbookEntity.getWinCode());
        mbookRecordingRoomEntity.setWorkName(mbookEntity.getWorkName());
        mbookRecordingRoomEntity.setSenderFirstName(mbookEntity.getSenderFirstName());
        mbookRecordingRoomEntity.setSenderDesignation(mbookEntity.getSenderDesignation());
        mbookRecordingRoomEntity.setReadStatus(mbookEntity.getReadStatus());
        mbookRecordingRoomEntity.setEmployeeId(mbookEntity.getEmployeeId());
        mbookRecordingRoomEntity.setReferenceNumber(mbookEntity.getReferenceNumber());  // Using the passed referenceNumber parameter
        mbookRecordingRoomEntity.setUlbId(mbookEntity.getUlbId());
        mbookRecordingRoomEntity.setNextApprover(mbookEntity.getNextApprover());
        GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().saveMBookRecording(mbookRecordingRoomEntity);
        MBookImagesDAONew.saveMBookImages(context, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages());
        BOQMeasurementDAONew.saveBOQMeasurement(context, mbookEntity.getReferenceNumber(), mbookEntity.getBoqMeasurementsList());
    }

    public static void updateMBookRecording(Context context, MBookRecordingEntity mbookEntity) {
        String referenceNumber = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .getReferenceNumber(mbookEntity.getMbReferenceNumber(), mbookEntity.getEmployeeId());
        if (referenceNumber != null) {
            BOQMeasurementDAONew.updateBOQMeasurement(context, referenceNumber, mbookEntity.getBoqMeasurementsList());
            MBookImagesDAONew.updateMBookImages(context, referenceNumber, mbookEntity.getmBookRecordingImages());
            MbookRecordingRoomEntity mbookRecordingRoomEntity = mbookToValues(mbookEntity);
            mbookRecordingRoomEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
            GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().updateMBookRecording(mbookRecordingRoomEntity);
        }
    }

    public static void updateMBookRecordingForSyncPending(Context context, MBookRecordingEntity mbookEntity) {
//        Log.w("MBookRecordingDAO", "Chk MBook Update : " + mbookEntity.toString());
        String referenceNumber = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .getReferenceNumber(mbookEntity.getMbReferenceNumber(), mbookEntity.getEmployeeId());
        if (referenceNumber != null) {
            MbookRecordingRoomEntity mbookRecordingRoomEntity = mbookToValues(mbookEntity);
            mbookRecordingRoomEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
            GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().updateMBookRecording(mbookRecordingRoomEntity);
        }
    }

    public static void saveMBookRecordingList(ContentResolver resolver,
                                              List<MBookRecordingEntity> mbookRecordingList, Context context) {
        int i = 0;
        for (MBookRecordingEntity entity : mbookRecordingList) {
            try {
            Log.w("MBookRecordingDAO", "Chk MBook Recording From Server : " + entity.toString());
                String employeeId = mbookRecordingList.get(i).getNextApprover();
                i++;
                String referenceNumber = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                        .getReferenceNumber(entity.getMbReferenceNumber(), entity.getEmployeeId());
                if (referenceNumber == null) {
                    /* && !(draftsCursor != null && draftsCursor.getCount() > 0)*/
                    referenceNumber = ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_CHECK_MEASUREMENT_BOOK);
                    MbookRecordingRoomEntity values = mbookToValues(entity);
                    values.setEmployeeId(employeeId);
                    values.setMbookReferenceNumber(entity.getMbReferenceNumber());
                    values.setMbookId(entity.getMbookId());
                    values.setSenderFirstName(entity.getSenderFirstName());
                    values.setSenderDesignation(entity.getSenderDesignation());
                    values.setContractorName(DBUtils.getContractorName(context, entity.getWorkOrderId()));
                    values.setSyncStatus(DBUtils.SYNC_PENDING);
                    values.setIsCheckMeasurement(DBUtils.MBOOK_CHECK_MEASUREMENT);
//                    values.setSyncStatus(DBUtils.SYNC_OUTBOX);
                    values.setWinCode(entity.getWinCode());
                    values.setWorkName(entity.getWorkName());
                    values.setCheckedPercentage((float) entity.getCheckedPercentage());
                    values.setPeriodOfWork(entity.getPeriodOfWork());
                    values.setDateOfMeasurement(entity.getDateOfMeasurement());
                    values.setWinCode(entity.getWinCode());
                    values.setWorkName(entity.getWorkName());
                    values.setSenderFirstName(entity.getSenderFirstName());
                    values.setSenderDesignation(entity.getSenderDesignation());
                    values.setReadStatus(entity.getReadStatus());
                    values.setReferenceNumber(entity.getReferenceNumber());  // Using the passed referenceNumber parameter
                    values.setUlbId(entity.getUlbId());
                    values.setNextApprover(entity.getNextApprover());


 /* values.put(MBookRecordingNew.MBOOK_REFERENCE_NO, entity.getMbookReferenceNumber());
                values.put(MBookRecordingNew.HIERARCHY_LEVEL, entity.getHierarchyLevel());
*/
                    if (entity.getReadStatus() == 0) {
                        values.setReadStatusSent(DBUtils.SYNC_PENDING);
                    } else {
                        values.setReadStatusSent(DBUtils.SYNC_SENT_ITEMS);
                    }
                    values.setIsRecordedFromCloud(entity.isRecordedFromCloud() ? 1 : 0);
                    GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().saveMBookRecording(values);
                    MBookImagesDAONew.saveMBookImages(context, referenceNumber, entity.getmBookRecordingImages());
                    BOQMeasurementDAONew.saveBOQMeasurement(context, referenceNumber, entity.getBoqMeasurementsList());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
//    public static void saveMBookRecordingList(ContentResolver resolver,
//                                              List<MBookRecordingEntity> mbookRecordingList, Context context) {
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW;
//        int i = 0;
//        for (MBookRecordingEntity entity : mbookRecordingList) {
//            try {
////            Log.w("MBookRecordingDAO", "Chk MBook Recording From Server : " + entity.toString());
//                String employeeId = mbookRecordingList.get(i).getNextApprover();
//                i++;
//                Cursor outboxCursor = resolver.query(uri, new String[]{MBookRecordingNew.REFERENCE_NUMBER},
//                        MBookRecordingNew.MB_REFERENCE_NUMBER + "=? and " + MBookRecordingNew.EMPLOYEE_ID + "=?",
//                        new String[]{entity.getMbReferenceNumber(), employeeId}, null);
//
//          /*  Cursor draftsCursor = resolver.query(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW,
//                    new String[]{PartialMBookRecordingNew.REFERENCE_NUMBER},
//                    PartialMBookRecordingNew.MB_REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                    new String[]{entity.getMbReferenceNumber(), employeeId}, null);*/
//                if (!(outboxCursor != null && outboxCursor.getCount() > 0)
//                    /* && !(draftsCursor != null && draftsCursor.getCount() > 0)*/) {
//                    String referenceNumber = ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_CHECK_MEASUREMENT_BOOK);
//                    MbookRecordingRoomEntity values = mbookToValues(entity);
//                    values.setEmployeeId(employeeId);
//                    values.put(MBookRecordingNew.WIN_CODE, entity.getWinCode());
//                    values.put(MBookRecordingNew.WORK_NAME, entity.getWorkName());
//                    values.put(MBookRecordingNew.MB_REFERENCE_NUMBER, entity.getMbReferenceNumber());
//                    values.put(MBookRecordingNew.MBOOK_ID, entity.getMbookId());
//                    values.put(MBookRecordingNew.SENDER_FIRST_NAME, entity.getSenderFirstName());
//                    //    values.put(MBookRecordingNew.SENDER_LAST_NAME, entity.getSenderLastName());
//                    values.put(MBookRecordingNew.SENDER_DESIGNATION, entity.getSenderDesignation());
//                    values.put(MBookRecordingNew.CONTRACTOR_NAME, DBUtils.getContractorName(context, entity.getWorkOrderId()));
//                    values.put(MBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_PENDING);
//                    values.put(MBookRecordingNew.IS_CHECK_MEASUREMENT, DBUtils.MBOOK_CHECK_MEASUREMENT);
//                    values.put(MBookRecordingNew.READ_STATUS, entity.getReadStatus());
//                    values.put(MBookRecordingNew.REFERENCE_NUMBER, referenceNumber);
//                    values.put(MBookRecordingNew.ULB_ID, entity.getUlbId());
//                    values.put(MBookRecordingNew.NEXT_APPROVER, entity.getNextApprover());
//                    values.put(MBookRecordingNew.CHECKED_PERCENTAGE, entity.getCheckedPercentage());
//                    values.put(MBookRecordingNew.PERIOD_OF_WORK, entity.getPeriodOfWork());
//                    values.put(MBookRecordingNew.DATE_OF_MEASUREMENT, entity.getDateOfMeasurement());
//
// /* values.put(MBookRecordingNew.MBOOK_REFERENCE_NO, entity.getMbookReferenceNumber());
//                values.put(MBookRecordingNew.HIERARCHY_LEVEL, entity.getHierarchyLevel());
//*/
//                    if (entity.getReadStatus() == 0) {
//                        values.put(MBookRecordingNew.READ_STATUS_SENT, DBUtils.SYNC_PENDING);
//                    } else {
//                        values.put(MBookRecordingNew.READ_STATUS_SENT, DBUtils.SYNC_SENT_ITEMS);
//                    }
//                    values.put(MBookRecordingNew.IS_RECORDING_FROM_CLOUD, entity.isRecordedFromCloud());
//
//                    resolver.insert(uri, values);
//                    MBookImagesDAONew.saveMBookImages(resolver, referenceNumber, entity.getmBookRecordingImages());
////                Log.w("BoqMeasurementsList", referenceNumber+ "  = "  + entity.getBoqMeasurementsList().size());
//                    BOQMeasurementDAONew.saveBOQMeasurement(context, referenceNumber, entity.getBoqMeasurementsList());
//
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }

    private static MbookRecordingRoomEntity mbookToValues(MBookRecordingEntity entity) {
        MbookRecordingRoomEntity mbookRecordingRoomEntity = new MbookRecordingRoomEntity();
//        mbookRecordingRoomEntity.setMbRecordingId(entity.getMbRe());
        mbookRecordingRoomEntity.setMbookId(entity.getMbookId());
        mbookRecordingRoomEntity.setMbookReferenceNumber(entity.getMbReferenceNumber());
        mbookRecordingRoomEntity.setWorkOrderId(entity.getWorkOrderId());
        mbookRecordingRoomEntity.setRecordingDate(entity.getRecordingDate());
        mbookRecordingRoomEntity.setCreatedAt(entity.getCreatedAt());
        mbookRecordingRoomEntity.setGpsLocation(entity.getGpsLocation());
        mbookRecordingRoomEntity.setComments(entity.getComments());
        mbookRecordingRoomEntity.setPreviousComments(entity.getPreviousComments());
        mbookRecordingRoomEntity.setDefectsDescription(entity.getDefectsDescription());
        mbookRecordingRoomEntity.setActionToBeTaken(entity.getActionToBeTaken());
        mbookRecordingRoomEntity.setEngineerSignature(entity.getEngineerSignature());
        mbookRecordingRoomEntity.setContractorSignature(entity.getContractorSignature());
        mbookRecordingRoomEntity.setIsCheckMeasurement(entity.getIsCheckMeasurement());
        mbookRecordingRoomEntity.setIsApproved(entity.isApproved() ? 1 : 0);
        mbookRecordingRoomEntity.setIsFinalApprover(entity.isFinalApprover() ? 1 : 0);
        mbookRecordingRoomEntity.setBoqStatus(entity.getBoqStatus());
        mbookRecordingRoomEntity.setCreatedBy(entity.getCreatedBy());
        mbookRecordingRoomEntity.setDraftMbReferenceNumber(entity.getDraftMbReferenceNumber());
        mbookRecordingRoomEntity.setMbookReferenceNumber(entity.getMbookReferenceNumber());
        mbookRecordingRoomEntity.setHierarchyLevel(entity.getHierarchyLevel());
        // Handling boolean-like fields
        if (entity.isCheckMeasureInDraft()) {
            mbookRecordingRoomEntity.setIsCheckMeasureInDraft(DBUtils.BOOLEAN_TRUE);
        } else {
            mbookRecordingRoomEntity.setIsCheckMeasureInDraft(DBUtils.BOOLEAN_FALSE);
        }
        mbookRecordingRoomEntity.setIsRecordedFromCloud(entity.isRecordedFromCloud() ? 1 : 0);
        mbookRecordingRoomEntity.setCheckedPercentage((float) entity.getCheckedPercentage());
        mbookRecordingRoomEntity.setFileNumber(entity.getFileNumber());
        mbookRecordingRoomEntity.setPeriodOfWork(entity.getPeriodOfWork());
        mbookRecordingRoomEntity.setDateOfMeasurement(entity.getDateOfMeasurement());
        return mbookRecordingRoomEntity;
    }

    public static List<MBookRecordingEntity> loadAllMBRecording(Context context) {
        List<MbookRecordingRoomEntity> mbookRecordingRoomEntities = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().getAllRecords();
        if (mbookRecordingRoomEntities == null) {
            return Collections.emptyList();
        }
        List<MBookRecordingEntity> mbRecordingList = new ArrayList<>();
        for (MbookRecordingRoomEntity mbookRecordingRoomEntity : mbookRecordingRoomEntities) {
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

//    public static MBookRecordingEntity loadSingleMBRecording(Cursor cursor, ContentResolver resolver) {
//        MBookRecordingEntity entity = null;
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//
//            entity = new MBookRecordingEntity();
//            String referenceNumber = cursor.getString(cursor.getColumnIndex(MBookRecordingNew.REFERENCE_NUMBER));
//
//            entity.setId(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.MB_RECORDING_ID)));
//            entity.setWorkOrderId(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.WORK_ORDER_ID)));
//            entity.setRecordingDate(cursor.getLong(cursor.getColumnIndex(MBookRecordingNew.RECORDING_DATE)));
//            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(MBookRecordingNew.CREATED_AT)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.EMPLOYEE_ID)));
//            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.GPS_LOCATION)));
//            entity.setComments(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.COMMENTS)));
//            entity.setPreviousComments(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.PREVIOUS_COMMENTS)));
//            entity.setDefectsDescription(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.DEFECTS_DESCRIPTION)));
//            entity.setActionToBeTaken(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.ACTION_TO_BE_TAKEN)));
//            entity.setReferenceNumber(referenceNumber);
//            entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.ENGINEER_SIGNATURE)));
//            entity.setContractorSignature(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.CONTRACTOR_SIGNATURE)));
//            entity.setWinCode(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.WIN_CODE)));
//            entity.setMbReferenceNumber(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.MB_REFERENCE_NUMBER)));
//            entity.setMbookId(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.MBOOK_ID)));
//            entity.setSenderFirstName(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.SENDER_FIRST_NAME)));
//            //   entity.setSenderLastName(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.SENDER_LAST_NAME)));
//            entity.setSenderDesignation(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.SENDER_DESIGNATION)));
//            entity.setContractorName(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.CONTRACTOR_NAME)));
//            entity.setIsCheckMeasurement(cursor.getInt(cursor.getColumnIndex(MBookRecordingNew.IS_CHECK_MEASUREMENT)));
//            entity.setIsApproved(DBUtils.getBooleanField(cursor, MBookRecordingNew.IS_APPROVED));
//            entity.setIsFinalApprover(DBUtils.getBooleanField(cursor, MBookRecordingNew.IS_FINAL_APPROVER));
//            entity.setCheckMeasureInDraft(DBUtils.getBooleanField(cursor, MBookRecordingNew.IS_CHECKMEASURE_DRAFT));
//            entity.setDraftMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER)));
//            entity.setMbookReferenceNumber(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.MBOOK_REFERENCE_NO)));
//            entity.setHierarchyLevel(cursor.getInt(cursor.getColumnIndex(MBookRecordingNew.HIERARCHY_LEVEL)));
//            entity.setFileNumber(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.FILE_NUMBER)));
//
//            entity.setmBookRecordingImages(MBookImagesDAONew.loadMBookImages(resolver, referenceNumber));
//            //    entity.setBoqMeasurementsList(BOQMeasurementDAONew.loadBOQMeasurement(resolver, referenceNumber));
//            if (entity.isCheckMeasureInDraft()) {
//                entity.setBoqMeasurementsList(PartialBOQMeasurementDAONew.loadBOQMeasurement(resolver, referenceNumber));
//            } else {
//                entity.setBoqMeasurementsList(BOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));
//            }
//            entity.setRecordedFromCloud(DBUtils.getBooleanField(cursor, MBookRecordingNew.IS_RECORDING_FROM_CLOUD));
//
//            entity.setCheckedPercentage(cursor.getDouble(cursor.getColumnIndex(MBookRecordingNew.CHECKED_PERCENTAGE)));
//
////            Log.w("MBookRecordingDAO", entity.toString());
//        }
//        cursor.close();
//        return entity;
//    }

//    public static void changeReadStatus(ContentResolver resolver, String mbReferenceNumber) {
//        Log.w("ChkDAO", "mb ref no : " + mbReferenceNumber);
//        ContentValues values = new ContentValues();
//        values.put(MBookRecordingNew.READ_STATUS, DBUtils.INBOX_READ);
//        resolver.update(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW, values,
//                MBookRecordingNew.MB_REFERENCE_NUMBER + "=?", new String[]{mbReferenceNumber});
//    }

    public static void changeReadStatusSent(Context context, String mbReferenceNumber) {
        GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().updateReadStatusSent(mbReferenceNumber, DBUtils.SYNC_SENT_ITEMS);
    }

    public static void deletedFromDraft(Context context, String mbReferenceNumber) {
        MbookRecordingRoomEntity mbookRecordingRoomEntity = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .getRecordByDraftMbReferenceNumber(mbReferenceNumber);
        if (mbookRecordingRoomEntity != null) {
            GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                    .updateCheckMeasureDraftStatus(mbReferenceNumber, DBUtils.BOOLEAN_FALSE);
        }
    }

    //for check measure
    public static void updateDraftRefNumberForCheckM(Context context, String mbReferenceNumber, String draftRefNumber) {
        GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .updateDraftMbReferenceNumber(mbReferenceNumber, draftRefNumber);
    }

    public static void updateFlagForCheckM(Context context, String mbReferenceNumber) {
        GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .updateFlagForCheckM(mbReferenceNumber, DBUtils.BOOLEAN_TRUE);
    }

    //for normal submission
//    public static void updateDraftRefNumber(ContentResolver resolver, String mbReferenceNumber, String draftRefNumber) {
//        Log.w("ChkDAO", "mb ref no : " + mbReferenceNumber);
//        ContentValues values = new ContentValues();
//        values.put(MBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER, draftRefNumber);
//        resolver.update(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW, values,
//                MBookRecordingNew.REFERENCE_NUMBER + "=?", new String[]{mbReferenceNumber});
//    }

   /* public static void saveInDraft(ContentResolver resolver, String mbReferenceNumber) {
        Log.w("ChkDAO", "mb ref no : " + mbReferenceNumber);
        ContentValues values = new ContentValues();

        resolver.update(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW, values,
                MBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER + "=?", new String[]{mbReferenceNumber});
    }*/

    public static void deleteMBookRecording(Context context) {
        List<MbookRecordingRoomEntity> mbookRecordingRoomEntities = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .getMBookRecordingsBySyncStatus(DBUtils.SYNC_PENDING);
        if (mbookRecordingRoomEntities != null) {
            for (MbookRecordingRoomEntity mbookRecordingRoomEntity : mbookRecordingRoomEntities) {
                String referenceNumber = mbookRecordingRoomEntity.getReferenceNumber();
                BOQMeasurementDAONew.deleteBOQMeasurement(context, referenceNumber);
                MBookImagesDAONew.deleteMBookImages(context, referenceNumber);
                GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().deleteBOQMeasurement(referenceNumber);
            }
        }
    }

//    public static void deleteMBookRecording(ContentResolver resolver, String referenceNumber) {
//
//        BOQMeasurementDAONew.deleteBOQMeasurement(resolver, referenceNumber);
//        MBookImagesDAONew.deleteMBookImages(resolver, referenceNumber);
//        resolver.delete(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
//                MBookRecordingNew.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//    }

    public static void deleteMBookRecordingSync(ContentResolver resolver, String referenceNumber, Context context) {
        List<MbookRecordingRoomEntity> mbookRecordingRoomEntities = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .getRecordByDraftReferenceNumber(referenceNumber);
        if (mbookRecordingRoomEntities != null) {
            for (MbookRecordingRoomEntity mbookRecordingRoomEntity : mbookRecordingRoomEntities) {
                String boqMeasurementId = mbookRecordingRoomEntity.getReferenceNumber();
                BOQMeasurementDAONew.deleteBOQMeasurement(context, boqMeasurementId);
                MBookImagesDAONew.deleteMBookImages(context, boqMeasurementId);
            }
        }
        GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew()
                .deleteBOQMeasurementByMBReference(referenceNumber);
    }

//    public static int getUnreadCount(Context context, String employeeId) {
//        if (employeeId != null) {
//            Cursor cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
//                    null, MBookRecordingNew.SYNC_STATUS + "=? and " + MBookRecordingNew.EMPLOYEE_ID + "=? and "
//                            + MBookRecordingNew.READ_STATUS + "=?", new String[]{"" + DBUtils.SYNC_PENDING,
//                            employeeId, "" + DBUtils.INBOX_UNREAD}, null);
//            if (cursor != null) {
//                cursor.close();
//                return cursor.getCount();
//            } else {
//                return 0;
//            }
//
//        } else {
//            return 0;
//        }
//
//    }

    /**
     * Gets the list of MB records which does not contain boqs which are created in mobile and not synced with server
     */
    public static List<MBookRecordingEntity> loadMBRecordingWithoutNewBOQ(Context context) {

        List<MbookRecordingRoomEntity> results = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().getRecordsBySyncStatus(DBUtils.SYNC_OUTBOX);

        if (results == null) {
            return Collections.emptyList();
        }
        List<MBookRecordingEntity> mbRecordingList = new ArrayList<>();
        for (MbookRecordingRoomEntity mbookRecordingRoomEntity : results) {
            String referenceNumber = mbookRecordingRoomEntity.getReferenceNumber();
            if (BOQMeasurementDAONew.isSyncedWithServer(context, referenceNumber)) {
                MBookRecordingEntity entity = new MBookRecordingEntity();
                entity.setId(mbookRecordingRoomEntity.getMbRecordingId());
                entity.setWorkOrderId(mbookRecordingRoomEntity.getWorkOrderId());
                entity.setRecordingDate(mbookRecordingRoomEntity.getRecordingDate());
                entity.setCreatedAt(mbookRecordingRoomEntity.getCreatedAt());
                entity.setCreatedBy(mbookRecordingRoomEntity.getCreatedBy());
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
                if (entity.isCheckMeasureInDraft()) {
                    String refNumberFromDraft = PartialMBookRecordingDAONew.getRefNumber(context, entity.getMbReferenceNumber());

                    entity.setBoqMeasurementsList(PartialBOQMeasurementDAONew.loadBOQMeasurement(context, refNumberFromDraft));
                    entity.setmBookRecordingImages(PartialMBookImagesDAONew.loadMBookImages(context, refNumberFromDraft, mbookRecordingRoomEntity.getEmployeeId()));

                } else {
                    entity.setBoqMeasurementsList(BOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));
                    entity.setmBookRecordingImages(MBookImagesDAONew.loadMBookImagesToSend(context, referenceNumber));
                }
                entity.setRecordedFromCloud(mbookRecordingRoomEntity.getIsRecordedFromCloud() != 0);
                mbRecordingList.add(entity);
            }
        }
        return mbRecordingList;
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteMbookRecordings(Context context) {
        GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().deleteAllRecords();
    }

    public static String getRefNumber(Context context, String mainMbReferenceNumber) {
        String refNum = "";
        refNum = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().getReferenceNumberByMbReferenceNumber(mainMbReferenceNumber);
        return refNum;
    }

//    public static int getCountMBRecordings(Context context) {
//        int count = 0;
//        String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
//        Cursor cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
//                null, MBookRecordingNew.SYNC_STATUS + "=? and " + MBookRecordingNew.NEXT_APPROVER + "=? and "
//                        + MBookRecordingNew.IS_CHECKMEASURE_DRAFT + "=?",
//                new String[]{"" + DBUtils.SYNC_PENDING, employeeId, DBUtils.BOOLEAN_FALSE + ""}, MBookRecordingNew.CREATED_AT + " DESC");
//
//        List<MBookRecordingEntity> mbookRecordingList = MBookRecordingDAONew.loadAllMBRecording(context);
//        if (mbookRecordingList != null && !mbookRecordingList.isEmpty()) {
//            count = mbookRecordingList.size();
//        }
//        return count;
//    }
}
