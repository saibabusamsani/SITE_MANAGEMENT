package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class QCInspectionDAO {

//    public static void saveQCInspection(Context context, QCInspectionEntity qcInspectionEntity) {
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION;
//        ContentResolver resolver = context.getContentResolver();
//        resolver.insert(uri, inspectionToValues(qcInspectionEntity));
//
//        QCInspectionChecklistDAO.saveInspectionChecklist(resolver, qcInspectionEntity.getReferenceNumber(),
//                qcInspectionEntity.getInspectionChecklistStatusEntities());
//
//        QCInspectionImageDAO.saveInspectionImage(resolver, qcInspectionEntity.getReferenceNumber(),
//                qcInspectionEntity.getInspectionImagesEntities());
//
//        QCInspectionDocumentDAO.saveInspectionDocument(resolver, qcInspectionEntity.getReferenceNumber(),
//                qcInspectionEntity.getInspectionDocuments());
//
//        Log.w("QCInspectionDAO", "QCInspection Saved...");
//    }

//    private static ContentValues inspectionToValues(QCInspectionEntity entity) {
//        ContentValues values = new ContentValues();
//        values.put(QCInspection.NAME, entity.getName());
//        values.put(QCInspection.TEST_TYPE, entity.getTestType());
//        values.put(QCInspection.STATUS, entity.getStatus());
//        values.put(QCInspection.CREATED_AT, entity.getCreatedAt());
//        values.put(QCInspection.INSPECTED_AT, entity.getInspectedAt());
//        values.put(QCInspection.GPS_LOCATION, entity.getGpsLocation());
//        values.put(QCInspection.EMPLOYEE_ID, entity.getEmployeeId());
//        values.put(QCInspection.REFERENCE_NUMBER, entity.getReferenceNumber());
//        values.put(QCInspection.WORK_ID, entity.getWinCode());
//        values.put(QCInspection.REMARKS, entity.getRemarks());
//        values.put(QCInspection.INSPECTOR_SIGNATURE, entity.getInspectorSignature());
//        values.put(QCInspection.CONTRACTOR_SIGNATURE, entity.getContractorSignature());
//        values.put(QCInspection.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//        values.put(QCInspection.CREATED_BY, entity.getCreatedBy());
//        values.put(QCInspection.NEXT_APPROVER_EMPLOYEE_ID, entity.getNextApproverEmployeeId());
//        values.put(QCInspection.COMMENTS, entity.getComments());
//        values.put(QCInspection.FILEEXTENSION,entity.getFileExtension());
//
//        return values;
//    }

//    public static List<QCInspectionEntity> loadAllQCInspections(Cursor cursor, ContentResolver resolver) {
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//        List<QCInspectionEntity> inspectionList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            QCInspectionEntity entity = new QCInspectionEntity();
//            String referenceNumber = cursor.getString(cursor.getColumnIndex(QCInspection.REFERENCE_NUMBER));
//            entity.setReferenceNumber(referenceNumber);
//            entity.setName(cursor.getString(cursor.getColumnIndex(QCInspection.NAME)));
//            entity.setTestType(cursor.getString(cursor.getColumnIndex(QCInspection.TEST_TYPE)));
//            entity.setStatus(cursor.getInt(cursor.getColumnIndex(QCInspection.STATUS)));
//            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(QCInspection.CREATED_AT)));
//            entity.setInspectedAt(cursor.getLong(cursor.getColumnIndex(QCInspection.INSPECTED_AT)));
//            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(QCInspection.GPS_LOCATION)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(QCInspection.EMPLOYEE_ID)));
//            entity.setWinCode(cursor.getString(cursor.getColumnIndex(QCInspection.WORK_ID)));
//            entity.setRemarks(cursor.getString(cursor.getColumnIndex(QCInspection.REMARKS)));
//            entity.setInspectorSignature(cursor.getString(cursor.getColumnIndex(QCInspection.INSPECTOR_SIGNATURE)));
//            entity.setContractorSignature(cursor.getString(cursor.getColumnIndex(QCInspection.CONTRACTOR_SIGNATURE)));
//            entity.setInspectionChecklistStatusEntities(QCInspectionChecklistDAO.loadInspectionChecklist(resolver, referenceNumber));
//            entity.setInspectionImagesEntities(QCInspectionImageDAO.loadInspectionImage(resolver, referenceNumber));
//            entity.setInspectionDocuments(QCInspectionDocumentDAO.loadInspectionDocument(resolver, referenceNumber));
//            entity.setCreatedBy(cursor.getString(cursor.getColumnIndex(QCInspection.CREATED_BY)));
//            entity.setNextApproverEmployeeId(cursor.getString(cursor.getColumnIndex(QCInspection.NEXT_APPROVER_EMPLOYEE_ID)));
//            entity.setComments(cursor.getString(cursor.getColumnIndex(QCInspection.COMMENTS)));
//            entity.setFileExtension(cursor.getString(cursor.getColumnIndex(QCInspection.FILEEXTENSION)));
//            inspectionList.add(entity);
//        }
//        cursor.close();
//        return inspectionList;
//    }

    public static void saveQCInspection(Context context, QCInspectionEntity qcInspectionEntity) {

        QCInspectionChecklistDAO.saveInspectionChecklist(context, qcInspectionEntity.getReferenceNumber(),
                    qcInspectionEntity.getInspectionChecklistStatusEntities());

        QCInspectionImageDAO.saveQCInspectionImage(context, qcInspectionEntity.getReferenceNumber(), qcInspectionEntity.getInspectionImagesEntities());

        QCInspectionDocumentDAO.saveInspectionDocuments(context, qcInspectionEntity.getReferenceNumber(), qcInspectionEntity.getInspectionDocuments());

        Log.w("QCInspectionDAO", "QCInspection Saved...");
    }

    public static List<QCInspectionEntity> loadAllQCInspections(Context context) {
        QCInspectionDAORoom qcInspectionDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionDAORoom();

        List<QCInspectionEntity> inspections = qcInspectionDAORoom.loadAllQCInspections(DBUtils.SYNC_OUTBOX);

        for (QCInspectionEntity inspection : inspections) {
            String referenceNumber = inspection.getReferenceNumber();

            List<ImageEntity> images = QCInspectionImageDAO.loadQCInspectionImage(context, referenceNumber);
            inspection.setInspectionImagesEntities(images);

            List<QCInspectionDocumentEntity> documents = QCInspectionDocumentDAO.loadInspectionDocument(context, referenceNumber);
            inspection.setInspectionDocuments(documents);

            List<QCChecklistEntity> checklists = QCInspectionChecklistDAO.loadInspectionChecklist(context, referenceNumber);
            inspection.setInspectionChecklistStatusEntities(checklists);
        }
        Log.w("QCInspectionDAO", "QCInspection List...");
        return inspections;
    }

}
