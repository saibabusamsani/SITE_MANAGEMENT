package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMBookRecordingEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class PartialMBookRecordingDAONew {

//    public static void saveDraftMBookRecordingList(ContentResolver resolver,
//                                                   List<MBookRecordingEntity> mbookRecordingList, Context context) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//        int i = 0;
//        for (MBookRecordingEntity entity : mbookRecordingList) {
////            Log.w("MBookRecordingDAO", "Chk MBook Recording From Server : " + entity.toString());
//            String employeeId = mbookRecordingList.get(i).getCreatedBy();
//            i++;
//            if(entity.getReferenceNumber()!=null && !employeeId.isEmpty()) {
//                Cursor draftsCursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.REFERENCE_NUMBER},
//                        PartialMBookRecordingNew.REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                        new String[]{entity.getReferenceNumber(), employeeId}, null);
//                if (draftsCursor != null && draftsCursor.getCount() > 0) {
//                    updateMBookRecording(context.getContentResolver(), entity, 0);
//                } else {
//                    savePartialMBookRecording(resolver, entity, 0, context);
//                }
//            }
//        }
//    }

    public static void saveDraftMBookRecordingList(Context context, List<MBookRecordingEntity> mbookRecordingList) {
        if (mbookRecordingList == null || mbookRecordingList.isEmpty()) {
            return;
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        for (MBookRecordingEntity entity : mbookRecordingList) {
            String employeeId = entity.getCreatedBy();

            if (entity.getReferenceNumber() != null && employeeId != null) {
                PartialMBookRecordingEntity existingDraft = mbookDAO.getMBookRecordingByReferenceAndEmployee(entity.getReferenceNumber(), employeeId);

                if (existingDraft != null) {
                    // Update existing record
                    updateMBookRecording(context, entity, 0);
                } else {
                    // Save new record
                    savePartialMBookRecording(entity, 0, context);
                }
            }
        }
    }



//    public static void savePartialMBookRecording(MBookRecordingEntity mbookEntity, int fromEdit, Context context) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//        String workName = WorkDAO.getWorkName(mbookEntity.getWinCode(), context);
//        ContentValues values = mbookToValues(mbookEntity);
//        if (mbookEntity.getCreatedBy() == null) {
//            values.put(PartialMBookRecordingNew.EMPLOYEE_ID, mbookEntity.getEmployeeId());
//        } else {
//            values.put(PartialMBookRecordingNew.EMPLOYEE_ID, mbookEntity.getCreatedBy());
//        }
//        values.put(PartialMBookRecordingNew.HIERARCHY_LEVEL, mbookEntity.getHierarchyLevel());
//        values.put(PartialMBookRecordingNew.REFERENCE_NUMBER, mbookEntity.getReferenceNumber());
//        values.put(PartialMBookRecordingNew.WORK_NAME, workName);
//        values.put(PartialMBookRecordingNew.IS_FIRST_REQUEST, DBUtils.BOOLEAN_TRUE);
//        values.put(PartialMBookRecordingNew.CHECKED_PERCENTAGE, mbookEntity.getCheckedPercentage());
//        values.put(PartialMBookRecordingNew.PERIOD_OF_WORK, mbookEntity.getPeriodOfWork());
//        values.put(PartialMBookRecordingNew.DATE_OF_MEASUREMENT, mbookEntity.getDateOfMeasurement());
//        if (fromEdit == 1) {// from pages
//            values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_SENT_DRAFT_PENDING);
//        }else if (fromEdit == 0) {//from server in sync
//            values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_SENT_DRAFT_SENT);
//        }
//
//        resolver.insert(uri, values);
//        if (mbookEntity.getCreatedBy() == null) {
//            PartialMBookImagesDAONew.saveMBookImages(resolver, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages(), mbookEntity.getEmployeeId());
//        } else {
//            PartialMBookImagesDAONew.saveMBookImages(resolver, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages(), mbookEntity.getCreatedBy());
//        }
//        //PartialMBookImagesDAONew.saveMBookImages(resolver, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingPreviousImages(), mbookEntity.getEmployeeId());
//        PartialBOQMeasurementDAONew.saveBOQMeasurement(resolver, mbookEntity.getReferenceNumber(), mbookEntity.getBoqMeasurementsList());
//        Log.w("PartialMBRecordingDAO", "Save : " + mbookEntity.toString());
//
//
//        if (mbookEntity.getCurrentStatus() != null && mbookEntity.getCurrentStatus().equals("CHECK_MEASURED")) {
//            if (mbookEntity.getDraftMbReferenceNumber() != null) {
//                MBookRecordingDAONew.updateDraftRefNumberForCheckM(resolver, mbookEntity.getMainMbReferenceNumber(), mbookEntity.getDraftMbReferenceNumber());
//            }
//        }
//
//        values.put(PartialMBookRecordingNew.IS_DRAFT, DBUtils.BOOLEAN_TRUE);
//
//    }



    public static void savePartialMBookRecording(MBookRecordingEntity mbookEntity, int fromEdit, Context context) {
        if (mbookEntity == null) {
            return;
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();
        String workName = WorkDAO.getWorkName(mbookEntity.getWinCode(), context);



        PartialMBookRecordingEntity partialMBook = new PartialMBookRecordingEntity();
        // Set employee information
        if (mbookEntity.getCreatedBy() == null) {
            partialMBook.setEmployeeId(mbookEntity.getEmployeeId());
        } else {
            partialMBook.setEmployeeId(mbookEntity.getCreatedBy());
        }

        partialMBook.setHierarchyLevel(mbookEntity.getHierarchyLevel());
        partialMBook.setReferenceNumber(mbookEntity.getReferenceNumber());
        partialMBook.setWorkName(workName);
        partialMBook.setIsFirstRequest(DBUtils.BOOLEAN_TRUE);
        partialMBook.setCheckedPercentage((float) mbookEntity.getCheckedPercentage());
        partialMBook.setPeriodOfWork(mbookEntity.getPeriodOfWork());
        partialMBook.setDateOfMeasurement(mbookEntity.getDateOfMeasurement());
        if (fromEdit == 1) {
            partialMBook.setSyncStatus(DBUtils.SYNC_SENT_DRAFT_PENDING);
        } else if (fromEdit == 0) {
            partialMBook.setSyncStatus(DBUtils.SYNC_SENT_DRAFT_SENT);
        }

        mbookDAO.insertMBookRecording(partialMBook);

        // Save MBook images into Room
        if (mbookEntity.getCreatedBy() == null) {
            PartialMBookImagesDAONew.saveMBookImages(context, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages(), mbookEntity.getEmployeeId());
        } else {
            PartialMBookImagesDAONew.saveMBookImages(context, mbookEntity.getReferenceNumber(), mbookEntity.getmBookRecordingImages(), mbookEntity.getCreatedBy());
        }

        // Save associated BOQ measurements
        PartialBOQMeasurementDAONew.saveBOQMeasurement(context, mbookEntity.getReferenceNumber(), mbookEntity.getBoqMeasurementsList());

        Log.w("PartialMBRecordingDAO", "Save : " + mbookEntity.toString());

        // Additional logic for check-measured status
        if ("CHECK_MEASURED".equals(mbookEntity.getCurrentStatus())) {
            if (mbookEntity.getDraftMbReferenceNumber() != null) {
                MBookRecordingDAONew.updateDraftRefNumberForCheckM(context, mbookEntity.getMainMbReferenceNumber(), mbookEntity.getDraftMbReferenceNumber());
            }
        }
        partialMBook.setIsDraft(DBUtils.BOOLEAN_TRUE);


    }


    /*
     * If we are saving record first time then we are saving in DB then sending to server in response we are getting
     * total record again we are deleting measurements of this record and saving with reference number.
     * */
//
//    public static void updateMBookRecording(ContentResolver resolver, MBookRecordingEntity mbookEntity, int fromEdit) {
//        PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(resolver, mbookEntity.getReferenceNumber());
//        ContentValues values = mbookToValues(mbookEntity);
//
//        if (fromEdit == 1) {
//            values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_SENT_DRAFT_PENDING);
//        }else if (fromEdit == 2) {
//            values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_SENT_DELETE_FOR_SUBMISSION);
//        }else if (fromEdit == 0) {//from server in sync
//            values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_SENT_DRAFT_SENT);
//        }
//
//        /*
//        * Createdby property will come from server. When we save MB recordings in draft which is already in drafts(which is not synced with server because internet
//         * is available )then created by is null so we are saving with EmployeeID. if it is already synced with server then we are saving with createdBy.
//        * */
//     try {
//         if (mbookEntity.getCreatedBy() == null) {
//
//             resolver.update(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW, values,
//                     PartialMBookRecordingNew.REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                     new String[]{mbookEntity.getReferenceNumber(), mbookEntity.getEmployeeId()});
//             PartialMBookImagesDAONew.updateMBookImages(resolver, mbookEntity.getReferenceNumber(),
//                     mbookEntity.getEmployeeId(), mbookEntity.getmBookRecordingImages());
//         } else {
//             resolver.update(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW, values,
//                     PartialMBookRecordingNew.REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                     new String[]{mbookEntity.getReferenceNumber(), mbookEntity.getCreatedBy()});
//             PartialMBookImagesDAONew.updateMBookImages(resolver, mbookEntity.getReferenceNumber(),
//                     mbookEntity.getCreatedBy(), mbookEntity.getmBookRecordingImages());
//         }
//
//
//        PartialBOQMeasurementDAONew.saveBOQMeasurement(resolver, mbookEntity.getReferenceNumber(),
//                mbookEntity.getBoqMeasurementsList());
//     }catch (Exception e){
//         Log.e(Utils.EXCEPTION,e.toString());
//     }
//
//    }

    public static void updateMBookRecording(Context context, MBookRecordingEntity mbookEntity, int fromEdit) {
        if (mbookEntity == null) {
            return;
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(context, mbookEntity.getReferenceNumber());

        PartialMBookRecordingEntity partialMBook = new PartialMBookRecordingEntity();

        partialMBook.setId(mbookEntity.getId());
        partialMBook.setMbRecordingId(mbookEntity.getMbookId());
        partialMBook.setMbookId(mbookEntity.getMbookId());
        partialMBook.setMbReferenceNumber(mbookEntity.getMbReferenceNumber());
        partialMBook.setDraftMbReferenceNumber(mbookEntity.getDraftMbReferenceNumber());
        partialMBook.setMainMbReferenceNumber(mbookEntity.getMainMbReferenceNumber());
        partialMBook.setWorkOrderId(mbookEntity.getWorkOrderId());
        partialMBook.setRecordingDate(mbookEntity.getRecordingDate());
        partialMBook.setCreatedAt(mbookEntity.getCreatedAt());
        partialMBook.setGpsLocation(mbookEntity.getGpsLocation());
        partialMBook.setComments(mbookEntity.getComments());
        partialMBook.setPreviousComments(mbookEntity.getPreviousComments());
        partialMBook.setDefectsDescription(mbookEntity.getDefectsDescription());
        partialMBook.setActionToBeTaken(mbookEntity.getActionToBeTaken());
        partialMBook.setContractorName(mbookEntity.getContractorName());
        partialMBook.setEngineerSignature(mbookEntity.getEngineerSignature());
        partialMBook.setContractorSignature(mbookEntity.getContractorSignature());
        partialMBook.setCheckedPercentage((float) mbookEntity.getCheckedPercentage());
        partialMBook.setMbookReferenceNumber(mbookEntity.getMbookReferenceNumber());
        partialMBook.setHierarchyLevel(mbookEntity.getHierarchyLevel());
        partialMBook.setFileNumber(mbookEntity.getFileNumber());
        partialMBook.setPeriodOfWork(mbookEntity.getPeriodOfWork());
        partialMBook.setDateOfMeasurement(mbookEntity.getDateOfMeasurement());
        partialMBook.setWinCode(mbookEntity.getWinCode());
        partialMBook.setIsFinalApprover(mbookEntity.isFinalApprover()==true?1:0);
        partialMBook.setBoqStatus(mbookEntity.getBoqStatus());
        partialMBook.setUlbId(mbookEntity.getUlbId());
        partialMBook.setShared(mbookEntity.isShared()==true?1:0);

        if ("CHECK_MEASURED".equals(mbookEntity.getCurrentStatus())) {
            partialMBook.setIsCheckMeasurement(DBUtils.MBOOK_CHECK_MEASUREMENT);
        } else {
            partialMBook.setIsCheckMeasurement(mbookEntity.getIsCheckMeasurement());
        }

        if (fromEdit == 1) {
            partialMBook.setSyncStatus(DBUtils.SYNC_SENT_DRAFT_PENDING);
        } else if (fromEdit == 2) {
            partialMBook.setSyncStatus(DBUtils.SYNC_SENT_DELETE_FOR_SUBMISSION);
        } else if (fromEdit == 0) {
            partialMBook.setSyncStatus(DBUtils.SYNC_SENT_DRAFT_SENT);
        }

        partialMBook.setIsDraft(DBUtils.BOOLEAN_TRUE);

        mbookDAO.updateMBookRecording(partialMBook);

        if (mbookEntity.getCreatedBy() == null) {
            PartialMBookImagesDAONew.updateMBookImages(context, mbookEntity.getReferenceNumber(),
                    mbookEntity.getEmployeeId(), mbookEntity.getmBookRecordingImages());
        } else {
            PartialMBookImagesDAONew.updateMBookImages(context, mbookEntity.getReferenceNumber(),
                    mbookEntity.getCreatedBy(), mbookEntity.getmBookRecordingImages());
        }

        PartialBOQMeasurementDAONew.saveBOQMeasurement(context, mbookEntity.getReferenceNumber(),
                mbookEntity.getBoqMeasurementsList());
    }




//    public static void updateMBookRecordingDrafts(ContentResolver resolver, MBookRecordingEntity mbookEntity) {
//        PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(resolver, mbookEntity.getReferenceNumber());
//        ContentValues values = mbookToValues(mbookEntity);
//        //  values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//
//        if (mbookEntity.getCreatedBy() == null) {
//            resolver.update(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW, values,
//                    PartialMBookRecordingNew.REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                    new String[]{mbookEntity.getReferenceNumber(), mbookEntity.getEmployeeId()});
//            PartialMBookImagesDAONew.updateMBookImages(resolver, mbookEntity.getReferenceNumber(),
//                    mbookEntity.getEmployeeId(), mbookEntity.getmBookRecordingImages());
//        } else {
//            resolver.update(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW, values,
//                    PartialMBookRecordingNew.REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                    new String[]{mbookEntity.getReferenceNumber(), mbookEntity.getCreatedBy()});
//            PartialMBookImagesDAONew.updateMBookImages(resolver, mbookEntity.getReferenceNumber(),
//                    mbookEntity.getCreatedBy(), mbookEntity.getmBookRecordingImages());
//        }
//
//
//        PartialBOQMeasurementDAONew.saveBOQMeasurement(resolver, mbookEntity.getReferenceNumber(),
//                mbookEntity.getBoqMeasurementsList());
//
//    }

//    private static ContentValues mbookToValues(MBookRecordingEntity entity) {
//        ContentValues values = new ContentValues();
//
//        values.put(PartialMBookRecordingNew.ID, entity.getId());
//        values.put(PartialMBookRecordingNew.MB_RECORDING_ID, entity.getMbookId());
//        values.put(PartialMBookRecordingNew.MBOOK_ID, entity.getMbookId());
//        values.put(PartialMBookRecordingNew.MB_REFERENCE_NUMBER, entity.getMbReferenceNumber());
//        values.put(PartialMBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER, entity.getDraftMbReferenceNumber());
//        values.put(PartialMBookRecordingNew.MAIN_MB_REFERENCE_NUMBER, entity.getMainMbReferenceNumber());
//        values.put(PartialMBookRecordingNew.WORK_ORDER_ID, entity.getWorkOrderId());
//        values.put(PartialMBookRecordingNew.RECORDING_DATE, entity.getRecordingDate());
//        values.put(PartialMBookRecordingNew.CREATED_AT, entity.getCreatedAt());
//        values.put(PartialMBookRecordingNew.GPS_LOCATION, entity.getGpsLocation());
//        values.put(PartialMBookRecordingNew.COMMENTS, entity.getComments());
//        values.put(PartialMBookRecordingNew.PREVIOUS_COMMENTS, entity.getPreviousComments());
//        values.put(PartialMBookRecordingNew.DEFECTS_DESCRIPTION, entity.getDefectsDescription());
//        values.put(PartialMBookRecordingNew.ACTION_TO_BE_TAKEN, entity.getActionToBeTaken());
//        values.put(PartialMBookRecordingNew.CONTRACTOR_NAME, entity.getContractorName());
//        values.put(PartialMBookRecordingNew.ENGINEER_SIGNATURE, entity.getEngineerSignature());
//        values.put(PartialMBookRecordingNew.CONTRACTOR_SIGNATURE, entity.getContractorSignature());
//        values.put(PartialMBookRecordingNew.CHECKED_PERCENTAGE, entity.getCheckedPercentage());
//        values.put(PartialMBookRecordingNew.MBOOK_REFERENCE_NO, entity.getMbookReferenceNumber());
//        values.put(PartialMBookRecordingNew.HIERARCHY_LEVEL, entity.getHierarchyLevel());
//        values.put(PartialMBookRecordingNew.FILE_NUMBER, entity.getFileNumber());
//        values.put(PartialMBookRecordingNew.PERIOD_OF_WORK, entity.getPeriodOfWork());
//        values.put(PartialMBookRecordingNew.DATE_OF_MEASUREMENT, entity.getDateOfMeasurement());
//
//        if (entity.getCurrentStatus() != null) {
//            if (entity.getCurrentStatus().equals("CHECK_MEASURED")) {
//                values.put(PartialMBookRecordingNew.IS_CHECK_MEASUREMENT, DBUtils.MBOOK_CHECK_MEASUREMENT);
//            } else {
//                values.put(PartialMBookRecordingNew.IS_CHECK_MEASUREMENT, DBUtils.MBOOK_RECORDING);
//            }
//        } else {
//            values.put(PartialMBookRecordingNew.IS_CHECK_MEASUREMENT, entity.getIsCheckMeasurement());
//        }
//
//        values.put(PartialMBookRecordingNew.WIN_CODE, entity.getWinCode());
//        values.put(PartialMBookRecordingNew.IS_FINAL_APPROVER, entity.isFinalApprover());
//        values.put(MBookRecordingNew.BOQ_STATUS, entity.getBoqStatus());
//        values.put(PartialMBookRecordingNew.ULB_ID, entity.getUlbId());
//        values.put(PartialMBookRecordingNew.SHARED, entity.isShared());
//
//     //   values.put(PartialMBookRecordingNew.SYNC_STATUS, DBUtils.SYNC_SENT_DRAFT_SENT);
//        values.put(PartialMBookRecordingNew.IS_DRAFT, DBUtils.BOOLEAN_TRUE);
//
//        return values;
//    }

//    public static MBookRecordingEntity loadSingleMBRecording(Cursor cursor, ContentResolver resolver) {
//        MBookRecordingEntity entity = null;
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//
//            entity = new MBookRecordingEntity();
//            String referenceNumber = cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.REFERENCE_NUMBER));
//
//            entity.setId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ID)));
//            entity.setWorkOrderId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.WORK_ORDER_ID)));
//            entity.setWorkName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.WORK_NAME)));
//            entity.setRecordingDate(cursor.getLong(cursor.getColumnIndex(PartialMBookRecordingNew.RECORDING_DATE)));
//            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialMBookRecordingNew.CREATED_AT)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.EMPLOYEE_ID)));
//            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.GPS_LOCATION)));
//            entity.setComments(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.COMMENTS)));
//            entity.setPreviousComments(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.PREVIOUS_COMMENTS)));
//            entity.setDefectsDescription(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.DEFECTS_DESCRIPTION)));
//            entity.setActionToBeTaken(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ACTION_TO_BE_TAKEN)));
//            entity.setReferenceNumber(referenceNumber);
//            entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ENGINEER_SIGNATURE)));
//            entity.setContractorSignature(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.CONTRACTOR_SIGNATURE)));
//            entity.setWinCode(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.WIN_CODE)));
//            entity.setMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MB_REFERENCE_NUMBER)));
//            entity.setMbookId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MBOOK_ID)));
//            entity.setSenderFirstName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.SENDER_FIRST_NAME)));
//            //  entity.setSenderLastName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.SENDER_LAST_NAME)));
//            entity.setSenderDesignation(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.SENDER_DESIGNATION)));
//            entity.setContractorName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.CONTRACTOR_NAME)));
//            entity.setIsCheckMeasurement(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.IS_CHECK_MEASUREMENT)));
//            entity.setIsFinalApprover(DBUtils.getBooleanField(cursor, PartialMBookRecordingNew.IS_FINAL_APPROVER));
//            entity.setBoqStatus(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.BOQ_STATUS)));
//            entity.setIsFirstRequest(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.IS_FIRST_REQUEST)));
//            entity.setUlbId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ULB_ID)));
//            entity.setShared(DBUtils.getBooleanField(cursor, PartialMBookRecordingNew.SHARED));
//            entity.setCheckedPercentage(cursor.getDouble(cursor.getColumnIndex(PartialMBookRecordingNew.CHECKED_PERCENTAGE)));
//            entity.setPeriodOfWork(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.PERIOD_OF_WORK)));
//            entity.setDateOfMeasurement(cursor.getLong(cursor.getColumnIndex(PartialMBookRecordingNew.DATE_OF_MEASUREMENT)));
//
//
//            entity.setDraftMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER)));
//            entity.setMainMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MAIN_MB_REFERENCE_NUMBER)));
//
//            entity.setmBookRecordingImages(PartialMBookImagesDAONew.loadMBookImages(resolver, referenceNumber, cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.EMPLOYEE_ID))));
//            //entity.setmBookRecordingPreviousImages(PartialMBookImagesDAONew.loadMBookPreviousImages(resolver, referenceNumber));
//            if(entity.getIsCheckMeasurement()==DBUtils.MBOOK_CHECK_MEASUREMENT) {
//                String refNumberFromDraft = MBookRecordingDAONew.getRefNumber(resolver, entity.getMainMbReferenceNumber());
//                entity.setmBookRecordingPreviousImages(MBookImagesDAONew.loadMBookImages(resolver, refNumberFromDraft));
//            }
//            entity.setDraft(DBUtils.getBooleanField(cursor, PartialMBookRecordingNew.IS_DRAFT));
//
//            //entity.setmBookRecordingPreviousImages(PartialMBookImagesDAONew.loadMBookPreviousImagesForDrafts(resolver, refNumberFromDraft));
//            entity.setBoqMeasurementsList(PartialBOQMeasurementDAONew.loadBOQMeasurement(resolver, referenceNumber));
//            entity.setMbookReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MBOOK_REFERENCE_NO)));
//            entity.setHierarchyLevel(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.HIERARCHY_LEVEL)));
//            entity.setFileNumber(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.FILE_NUMBER)));
//            Log.w("PartialMBRecordingDAO", "load : " + entity.toString());
//        }
//        cursor.close();
//        return entity;
//    }

    public static MBookRecordingEntity loadSingleMBRecording(String referenceNumber, Context context) {
        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        PartialMBookRecordingEntity partialMBook = mbookDAO.getMBookRecordingByReferenceNumber(referenceNumber);

        if (partialMBook == null) {
            return null;
        }

        // Map PartialMBookRecordingEntity to MBookRecordingEntity
        MBookRecordingEntity entity = new MBookRecordingEntity();
        entity.setId(partialMBook.getId());
        entity.setWorkOrderId(partialMBook.getWorkOrderId());
        entity.setWorkName(partialMBook.getWorkName());
        entity.setRecordingDate(partialMBook.getRecordingDate());
        entity.setCreatedAt(partialMBook.getCreatedAt());
        entity.setEmployeeId(partialMBook.getEmployeeId());
        entity.setGpsLocation(partialMBook.getGpsLocation());
        entity.setComments(partialMBook.getComments());
        entity.setPreviousComments(partialMBook.getPreviousComments());
        entity.setDefectsDescription(partialMBook.getDefectsDescription());
        entity.setActionToBeTaken(partialMBook.getActionToBeTaken());
        entity.setReferenceNumber(partialMBook.getReferenceNumber());
        entity.setEngineerSignature(partialMBook.getEngineerSignature());
        entity.setContractorSignature(partialMBook.getContractorSignature());
        entity.setWinCode(partialMBook.getWinCode());
        entity.setMbReferenceNumber(partialMBook.getMbReferenceNumber());
        entity.setMbookId(partialMBook.getMbookId());
        entity.setSenderFirstName(partialMBook.getSenderFirstName());
        entity.setSenderDesignation(partialMBook.getSenderDesignation());
        entity.setContractorName(partialMBook.getContractorName());
        entity.setIsCheckMeasurement(partialMBook.getIsCheckMeasurement());
        entity.setIsFinalApprover(partialMBook.getIsFinalApprover()==1);
        entity.setBoqStatus(partialMBook.getBoqStatus());
        entity.setIsFirstRequest(partialMBook.getIsFirstRequest());
        entity.setUlbId(partialMBook.getUlbId());
        entity.setShared(partialMBook.getShared()==1);
        entity.setCheckedPercentage(partialMBook.getCheckedPercentage());
        entity.setPeriodOfWork(partialMBook.getPeriodOfWork());
        entity.setDateOfMeasurement(partialMBook.getDateOfMeasurement());
        entity.setDraftMbReferenceNumber(partialMBook.getDraftMbReferenceNumber());
        entity.setMainMbReferenceNumber(partialMBook.getMainMbReferenceNumber());
        entity.setMbookReferenceNumber(partialMBook.getMbookReferenceNumber());
        entity.setHierarchyLevel(partialMBook.getHierarchyLevel());
        entity.setFileNumber(partialMBook.getFileNumber());

        entity.setmBookRecordingImages(PartialMBookImagesDAONew.loadMBookImages(context, referenceNumber, partialMBook.getEmployeeId()));

        if (partialMBook.getIsCheckMeasurement() == DBUtils.MBOOK_CHECK_MEASUREMENT) {
            String refNumberFromDraft = MBookRecordingDAONew.getRefNumber(context, partialMBook.getMainMbReferenceNumber());
            entity.setmBookRecordingPreviousImages(MBookImagesDAONew.loadMBookImages(context, refNumberFromDraft));
        }

        entity.setDraft(partialMBook.getIsDraft()==1);

        entity.setBoqMeasurementsList(PartialBOQMeasurementDAONew.loadBOQMeasurement(context, referenceNumber));

        Log.w("PartialMBRecordingDAO", "load : " + entity.toString());

        return entity;
    }

//    public static List<MBookRecordingEntity> loadDraftMBRecording(Cursor cursor, ContentResolver resolver) {
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//        MBookRecordingEntity entity = null;
//        List<MBookRecordingEntity> mbRecordingList = new ArrayList<>();
//        while (cursor.moveToNext()) {
//            entity = new MBookRecordingEntity();
//            String referenceNumber = cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.REFERENCE_NUMBER));
//
//            entity.setId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ID)));
//            entity.setWorkOrderId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.WORK_ORDER_ID)));
//            entity.setWorkName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.WORK_NAME)));
//            entity.setRecordingDate(cursor.getLong(cursor.getColumnIndex(PartialMBookRecordingNew.RECORDING_DATE)));
//            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialMBookRecordingNew.CREATED_AT)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.EMPLOYEE_ID)));
//            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.GPS_LOCATION)));
//            entity.setComments(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.COMMENTS)));
//            entity.setPreviousComments(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.PREVIOUS_COMMENTS)));
//            entity.setDefectsDescription(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.DEFECTS_DESCRIPTION)));
//            entity.setActionToBeTaken(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ACTION_TO_BE_TAKEN)));
//            entity.setReferenceNumber(referenceNumber);
//            entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ENGINEER_SIGNATURE)));
//            entity.setContractorSignature(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.CONTRACTOR_SIGNATURE)));
//            entity.setWinCode(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.WIN_CODE)));
//            entity.setMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MB_REFERENCE_NUMBER)));
//            entity.setMbookId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MBOOK_ID)));
//            entity.setSenderFirstName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.SENDER_FIRST_NAME)));
//            //  entity.setSenderLastName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.SENDER_LAST_NAME)));
//            entity.setSenderDesignation(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.SENDER_DESIGNATION)));
//            entity.setContractorName(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.CONTRACTOR_NAME)));
//            entity.setIsCheckMeasurement(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.IS_CHECK_MEASUREMENT)));
//            entity.setIsFinalApprover(DBUtils.getBooleanField(cursor, PartialMBookRecordingNew.IS_FINAL_APPROVER));
//            entity.setBoqStatus(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.BOQ_STATUS)));
//            entity.setIsFirstRequest(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.IS_FIRST_REQUEST)));
//            entity.setUlbId(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.ULB_ID)));
//            entity.setShared(DBUtils.getBooleanField(cursor, PartialMBookRecordingNew.SHARED));
//            entity.setPeriodOfWork(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.PERIOD_OF_WORK)));
//            entity.setDateOfMeasurement(cursor.getLong(cursor.getColumnIndex(PartialMBookRecordingNew.DATE_OF_MEASUREMENT)));
//
//            entity.setCheckedPercentage(cursor.getDouble(cursor.getColumnIndex(PartialMBookRecordingNew.CHECKED_PERCENTAGE)));
//
//
//            entity.setDraftMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER)));
//            entity.setMainMbReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MAIN_MB_REFERENCE_NUMBER)));
//
//            entity.setmBookRecordingImages(PartialMBookImagesDAONew.loadMBookImages(resolver, referenceNumber, cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.EMPLOYEE_ID))));
//            entity.setmBookRecordingPreviousImages(PartialMBookImagesDAONew.loadMBookPreviousImages(resolver, referenceNumber));
//            entity.setBoqMeasurementsList(PartialBOQMeasurementDAONew.loadBOQMeasurement(resolver, referenceNumber));
//            entity.setDraft(DBUtils.getBooleanField(cursor, PartialMBookRecordingNew.IS_DRAFT));
//
//            entity.setMbookReferenceNumber(cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MBOOK_REFERENCE_NO)));
//            entity.setHierarchyLevel(cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.HIERARCHY_LEVEL)));
//            entity.setFileNumber(cursor.getString(cursor.getColumnIndex(MBookRecordingNew.FILE_NUMBER)));
//            mbRecordingList.add(entity);
//        }
//        cursor.close();
//        return mbRecordingList;
//    }

    public static List<MBookRecordingEntity> loadDraftMBRecording(Context context) {
        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();
        List<MBookRecordingEntity> mBookRecordingEntities = convertToDefaultEntity(mbookDAO.getAllMBookRecordings(), context);
        return mBookRecordingEntities;
    }

    private static List<MBookRecordingEntity> convertToDefaultEntity(List<PartialMBookRecordingEntity> allMBookRecordings, Context context) {
        List<MBookRecordingEntity> mBookRecordingEntities = new ArrayList<>();
        for (PartialMBookRecordingEntity partialMBookRecordingEntity : allMBookRecordings) {
            MBookRecordingEntity mBookRecordingEntity = new MBookRecordingEntity();

            mBookRecordingEntity.setId(partialMBookRecordingEntity.getId());
            mBookRecordingEntity.setWorkOrderId(partialMBookRecordingEntity.getWorkOrderId());
            mBookRecordingEntity.setWorkName(partialMBookRecordingEntity.getWorkName());
            mBookRecordingEntity.setRecordingDate(partialMBookRecordingEntity.getRecordingDate());
            mBookRecordingEntity.setCreatedAt(partialMBookRecordingEntity.getCreatedAt());
            mBookRecordingEntity.setEmployeeId(partialMBookRecordingEntity.getEmployeeId());
            mBookRecordingEntity.setGpsLocation(partialMBookRecordingEntity.getGpsLocation());
            mBookRecordingEntity.setComments(partialMBookRecordingEntity.getComments());
            mBookRecordingEntity.setPreviousComments(partialMBookRecordingEntity.getPreviousComments());
            mBookRecordingEntity.setDefectsDescription(partialMBookRecordingEntity.getDefectsDescription());
            mBookRecordingEntity.setActionToBeTaken(partialMBookRecordingEntity.getActionToBeTaken());
            mBookRecordingEntity.setReferenceNumber(partialMBookRecordingEntity.getReferenceNumber());
            mBookRecordingEntity.setEngineerSignature(partialMBookRecordingEntity.getEngineerSignature());
            mBookRecordingEntity.setContractorSignature(partialMBookRecordingEntity.getContractorSignature());
            mBookRecordingEntity.setWinCode(partialMBookRecordingEntity.getWinCode());
            mBookRecordingEntity.setMbReferenceNumber(partialMBookRecordingEntity.getMbReferenceNumber());
            mBookRecordingEntity.setMbookId(partialMBookRecordingEntity.getMbookId());
            mBookRecordingEntity.setSenderFirstName(partialMBookRecordingEntity.getSenderFirstName());

            mBookRecordingEntity.setSenderDesignation(partialMBookRecordingEntity.getSenderDesignation());
            mBookRecordingEntity.setContractorName(partialMBookRecordingEntity.getContractorName());
            mBookRecordingEntity.setIsCheckMeasurement(partialMBookRecordingEntity.getIsCheckMeasurement());
            mBookRecordingEntity.setIsFinalApprover(partialMBookRecordingEntity.getIsFinalApprover() == 1);
            mBookRecordingEntity.setBoqStatus(partialMBookRecordingEntity.getBoqStatus());
            mBookRecordingEntity.setIsFirstRequest(partialMBookRecordingEntity.getIsFirstRequest());
            mBookRecordingEntity.setUlbId(partialMBookRecordingEntity.getUlbId());
            mBookRecordingEntity.setShared(partialMBookRecordingEntity.getShared() == 1);
            mBookRecordingEntity.setPeriodOfWork(partialMBookRecordingEntity.getPeriodOfWork());
            mBookRecordingEntity.setDateOfMeasurement(partialMBookRecordingEntity.getDateOfMeasurement());
            mBookRecordingEntity.setCheckedPercentage(partialMBookRecordingEntity.getCheckedPercentage());
            mBookRecordingEntity.setDraftMbReferenceNumber(partialMBookRecordingEntity.getDraftMbReferenceNumber());
            mBookRecordingEntity.setMainMbReferenceNumber(partialMBookRecordingEntity.getMainMbReferenceNumber());
            mBookRecordingEntity.setMbookReferenceNumber(partialMBookRecordingEntity.getMbookReferenceNumber());
            mBookRecordingEntity.setHierarchyLevel(partialMBookRecordingEntity.getHierarchyLevel());
            mBookRecordingEntity.setFileNumber(partialMBookRecordingEntity.getFileNumber());

            mBookRecordingEntity.setmBookRecordingImages(
                    PartialMBookImagesDAONew.loadMBookImages(context, partialMBookRecordingEntity.getReferenceNumber(), partialMBookRecordingEntity.getEmployeeId())
            );
            mBookRecordingEntity.setmBookRecordingPreviousImages(
                    PartialMBookImagesDAONew.loadMBookPreviousImages(context, partialMBookRecordingEntity.getReferenceNumber())
            );

            mBookRecordingEntity.setBoqMeasurementsList(
                    PartialBOQMeasurementDAONew.loadBOQMeasurement(context, partialMBookRecordingEntity.getReferenceNumber())
            );

            mBookRecordingEntity.setDraft(partialMBookRecordingEntity.getIsDraft() == 1);

            mBookRecordingEntities.add(mBookRecordingEntity);
        }
        return mBookRecordingEntities;
    }


//    public static void deleteMBookRecording(ContentResolver resolver, String referenceNumber) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//        Cursor cursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.REFERENCE_NUMBER},
//                PartialMBookRecordingNew.MB_REFERENCE_NUMBER + " =? ", new String[]{referenceNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            String boqMeasurementsId = "";
//            while (cursor.moveToNext()) {
//                boqMeasurementsId=cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.REFERENCE_NUMBER));
//            }
//            PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(resolver, boqMeasurementsId);
//        }
//        PartialMBookImagesDAONew.deleteMBookImages(resolver, referenceNumber);
//        resolver.delete(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW,
//                PartialMBookRecordingNew.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//    }

    public static void deleteMBookRecording(Context context, String referenceNumber) {
        try{
        if (referenceNumber == null || referenceNumber.isEmpty()) {
            return;
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();
        // Fetch the MBook recording by reference number
        PartialMBookRecordingEntity mbookRecording = mbookDAO.getMBookRecordingByReferenceNumber(referenceNumber);

        if (mbookRecording != null) {
            if ( mbookRecording.getReferenceNumber() != null){
                String boqMeasurementsId = mbookRecording.getReferenceNumber();

                // Delete associated BOQ measurements
                PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(context, boqMeasurementsId);
            }

            // Delete associated MBook images
            PartialMBookImagesDAONew.deleteMBookImages(context, referenceNumber);

            // Delete the MBook recording itself
            mbookDAO.deleteMBookRecordingByReferenceNumber(referenceNumber);
        }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    //    public static void deleteMBookRecordingFromDrafts(ContentResolver resolver, String referenceNumber, String employeeId) {
//
//
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//      try {
//
//        Cursor cursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.REFERENCE_NUMBER},
//                PartialMBookRecordingNew.MB_REFERENCE_NUMBER + " =? ", new String[]{referenceNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            String boqMeasurementsId = "";
//            while (cursor.moveToNext()) {
//                boqMeasurementsId=cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.REFERENCE_NUMBER));
//            }
//            PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(resolver, boqMeasurementsId);
//        }
//
//
//        PartialMBookImagesDAONew.deleteMBookImages(resolver, referenceNumber);
//        resolver.delete(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW,
//                PartialMBookRecordingNew.MB_REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//      }catch (Exception e){
//        Log.e(Utils.EXCEPTION,e.toString());
//      }
//    }
    public static void deleteMBookRecordingFromDrafts(Context context, String referenceNumber, String employeeId) {
        if (referenceNumber == null || referenceNumber.isEmpty()) {
            return;
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        try {
            // Fetch MBook recordings by main reference number
            List<PartialMBookRecordingEntity> mbookRecordings = mbookDAO.getMBookRecordingsByMainReference(referenceNumber);

            if (mbookRecordings != null && !mbookRecordings.isEmpty()) {
                for (PartialMBookRecordingEntity mbookRecording : mbookRecordings) {
                    // Delete associated BOQ measurements for each found recording
                    PartialBOQMeasurementDAONew.deleteBOQMeasurementNew(context, mbookRecording.getReferenceNumber());
                }
            }

            // Delete associated MBook images for the provided reference number
            PartialMBookImagesDAONew.deleteMBookImages(context, referenceNumber);

            // Delete MBook recordings by main reference number
            mbookDAO.deleteMBookRecordingsByMainReference(referenceNumber);
        } catch (Exception e) {
            Log.e("PartialMBookDAO", "Error deleting MBook Recording from drafts: " + e.toString());
        }
    }






    /**
     * This method will delete the data in the tabel
     */
//    public static void deletePartialMbookRecordings(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//        resolver.delete(uri, null, null);
//    }
    public static void deletePartialMbookRecordings(Context context) {
        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        try {
            // Delete all MBook recordings from the database
            mbookDAO.deleteAllMBookRecordings();
            Log.i("PartialMBookDAO", "All MBook recordings deleted successfully.");
        } catch (Exception e) {
            Log.e("PartialMBookDAO", "Error deleting all MBook recordings: " + e.toString());
        }
    }

//    public static void updateSharedStatus(ContentResolver resolver, String referenceNumber, String employeeId) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//
//        ContentValues values = new ContentValues();
//        values.put(PartialMBookRecordingNew.SHARED, DBUtils.SYNC_OUTBOX);
//
//        resolver.update(uri, values,
//                PartialMBookRecordingNew.MB_REFERENCE_NUMBER + "=? and " + PartialMBookRecordingNew.EMPLOYEE_ID + "=?",
//                new String[]{referenceNumber, employeeId});
//
//    }

    public static void updateSharedStatus(Context context, String referenceNumber, String employeeId) {
        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        try {
            mbookDAO.updateSharedStatus(referenceNumber, employeeId, DBUtils.SYNC_OUTBOX);
            Log.i("PartialMBookDAO", "Shared status updated successfully for reference: " + referenceNumber);
        } catch (Exception e) {
            Log.e("PartialMBookDAO", "Error updating shared status: " + e.toString());
        }
    }

//    public static void updateMBreferenceNumber(ContentResolver resolver, String mbReferenceNumber,String referenceNumber) {
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//
//        ContentValues values = new ContentValues();
//        values.put(PartialMBookRecordingNew.MB_REFERENCE_NUMBER, mbReferenceNumber);
//    try {
//        resolver.update(uri, values,
//                PartialMBookRecordingNew.REFERENCE_NUMBER + " =? ", new String[]{referenceNumber});
//}catch (Exception e){
//    Log.e(Utils.EXCEPTION,e.toString());
//}
//    }

    public static void updateMBreferenceNumber(Context context, String mbReferenceNumber, String referenceNumber) {

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        try {
            // Update the MB reference number
            mbookDAO.updateMBReferenceNumber(mbReferenceNumber, referenceNumber);
            Log.i("PartialMBookDAO", "MB reference number updated successfully for reference: " + referenceNumber);
        } catch (Exception e) {
            Log.e("PartialMBookDAO", "Error updating MB reference number: " + e.toString());
        }
    }

//    public static String getRefNumber(ContentResolver resolver, String mbReferenceNumber) {
//        String refnumber = "";
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//        Cursor cursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.REFERENCE_NUMBER},
//                PartialMBookRecordingNew.MAIN_MB_REFERENCE_NUMBER + " =? ", new String[]{mbReferenceNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                refnumber=cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.REFERENCE_NUMBER));
//            }
//        }
//        return refnumber;
//    }

    public static String getRefNumber(Context context, String mbReferenceNumber) {
        if (mbReferenceNumber == null || mbReferenceNumber.isEmpty()) {
            return "";
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        try {
            String refNumber = mbookDAO.getRefNumberByMainMBReferenceNumber(mbReferenceNumber);
            return refNumber != null ? refNumber : "";
        } catch (Exception e) {
            Log.e("PartialMBookDAO", "Error fetching reference number: " + e.toString());
            return "";
        }
    }

//    public static String getMbRefNumber(ContentResolver resolver, String referenceNumber) {
//        String refnumber = "";
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//
//     try {
//         Cursor cursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.MB_REFERENCE_NUMBER},
//                 PartialMBookRecordingNew.REFERENCE_NUMBER + " =? ", new String[]{referenceNumber}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                refnumber=cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.MB_REFERENCE_NUMBER));
//            }
//        }
//     }catch (Exception e){
//         Log.e(Utils.EXCEPTION,e.toString());
//
//     }
//        return refnumber;
//    }

    public static String getMbRefNumber(Context context, String referenceNumber) {
        if (referenceNumber == null || referenceNumber.isEmpty()) {
            return "";
        }

        PartialMBookRecordingDAONewRoom mbookDAO = GPMSRoomDataBase.getDatabase(context).partialMBookRecordingDAONewRoom();

        try {
            // Fetch the MB reference number from the database
            String mbRefNumber = mbookDAO.getMbReferenceNumberByReferenceNumber(referenceNumber);
            return mbRefNumber != null ? mbRefNumber : "";
        } catch (Exception e) {
            Log.e("PartialMBookDAO", "Error fetching MB reference number: " + e.toString());
            return "";
        }
    }

//    public static int getMbHierarchyevel(ContentResolver resolver, String referenceNumber) {
//        int refnumber = 0;
//        Uri uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//
//     try {
//         Cursor cursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.MB_REFERENCE_NUMBER},
//                 PartialMBookRecordingNew.HIERARCHY_LEVEL + " =? ", new String[]{referenceNumber}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                refnumber=cursor.getInt(cursor.getColumnIndex(PartialMBookRecordingNew.HIERARCHY_LEVEL));
//            }
//        }
//     }catch (Exception e){
//         Log.e(Utils.EXCEPTION,e.toString());
//
//     }
//        return refnumber;
//    }
}
