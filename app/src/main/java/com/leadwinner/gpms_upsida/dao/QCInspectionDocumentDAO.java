package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDocumentDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;

import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
class QCInspectionDocumentDAO {

//    public static void saveInspectionDocument(ContentResolver resolver, String inspectionId, List<QCInspectionDocumentEntity> inspectionDocuments) {
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION_DOCUMENT;
//        if (inspectionDocuments != null && !inspectionDocuments.isEmpty()) {
//            for (QCInspectionDocumentEntity document : inspectionDocuments) {
//                ContentValues values = new ContentValues();
//                values.put(QCInspectionDocument.INSPECTION_ID, inspectionId);
//                values.put(QCInspectionDocument.NAME, document.getName());
//                values.put(QCInspectionDocument.FILEEXTENSION,document.getFileExtension());
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<QCInspectionDocumentEntity> loadInspectionDocument(ContentResolver resolver, String inspectionId) {
//        List<QCInspectionDocumentEntity> documentList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION_DOCUMENT;
//        Cursor cursor = resolver.query(uri, null, QCInspectionDocument.INSPECTION_ID + "=?", new String[]{inspectionId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                QCInspectionDocumentEntity documentEntity = new QCInspectionDocumentEntity();
//                documentEntity.setName(cursor.getString(cursor.getColumnIndex(QCInspectionDocument.NAME)));
//                documentEntity.setFileExtension(cursor.getString(cursor.getColumnIndex(QCInspectionDocument.FILEEXTENSION)));
//                documentList.add(documentEntity);
//            }
//            cursor.close();
//        }
//        return documentList;
//    }

    public static void saveInspectionDocuments(Context context, String inspectionId, List<QCInspectionDocumentEntity> inspectionDocuments) {
        QCInspectionDocumentDAORoom qcInspectionDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionDocumentDAORoom();
        if (inspectionDocuments != null && !inspectionDocuments.isEmpty()) {
            for (QCInspectionDocumentEntity document : inspectionDocuments) {
                QCInspectionDocumentEntity qcInspectionDocumentEntity = new QCInspectionDocumentEntity();
                qcInspectionDocumentEntity.setInspectionId(inspectionId);
                qcInspectionDocumentEntity.setName(document.getName());
                qcInspectionDocumentEntity.setFileExtension(document.getFileExtension());
                qcInspectionDAORoom.saveInspectionDocument(qcInspectionDocumentEntity);
            }
        }
    }

    public static List<QCInspectionDocumentEntity> loadInspectionDocument(Context context, String inspectionId) {
        QCInspectionDocumentDAORoom qcInspectionDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionDocumentDAORoom();
        return qcInspectionDAORoom.loadInspectionDocument(inspectionId);
    }



}
