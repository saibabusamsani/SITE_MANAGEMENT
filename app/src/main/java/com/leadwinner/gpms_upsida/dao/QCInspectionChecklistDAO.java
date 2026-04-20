package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionChecklistEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
class QCInspectionChecklistDAO {

//    public static void saveInspectionChecklist(ContentResolver resolver, String inspectionId, List<QCChecklistEntity> checklists) {
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION_CHECKLIST;
//        if (checklists != null && !checklists.isEmpty()) {
//            for (QCChecklistEntity checklist : checklists) {
//                ContentValues values = new ContentValues();
//                values.put(QCInspectionChecklist.INSPECTION_ID, inspectionId);
//             //   values.put(QCInspectionChecklist.CHECKLIST_ID, checklist.getInspectionChecklistId());
//                values.put(QCInspectionChecklist.STATUS, checklist.getStatus());
//                values.put(QCInspectionChecklist.QUESTION, checklist.getQuestion());
//
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<QCChecklistEntity> loadInspectionChecklist(ContentResolver resolver, String inspectionId) {
//        List<QCChecklistEntity> checklists = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION_CHECKLIST;
//        Cursor cursor = resolver.query(uri, null, QCInspectionChecklist.INSPECTION_ID + "=?", new String[]{inspectionId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                QCChecklistEntity checklistEntity = new QCChecklistEntity();
//                checklistEntity.setQuestion(cursor.getString(cursor.getColumnIndex(QCInspectionChecklist.QUESTION)));
//                checklistEntity.setStatus(cursor.getInt(cursor.getColumnIndex(QCInspectionChecklist.STATUS)));
//
//                checklists.add(checklistEntity);
//            }
//            cursor.close();
//        }
//        return checklists;
//    }

    public static void saveInspectionChecklist(Context context, String inspectionId, List<QCChecklistEntity> checklists) {
        QCInspectionChecklistDAORoom qcInspectionChecklistDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionChecklistDAORoom();
        if (checklists != null && !checklists.isEmpty()) {
            for (QCChecklistEntity checklist : checklists) {
                QCInspectionChecklistEntity qcInspectionChecklistEntity = new QCInspectionChecklistEntity();
                qcInspectionChecklistEntity.setInspectionId(inspectionId);
                qcInspectionChecklistEntity.setStatus(checklist.getStatus());
                qcInspectionChecklistEntity.setQuestion(checklist.getQuestion());
                qcInspectionChecklistDAORoom.saveInspectionChecklist(qcInspectionChecklistEntity);
            }
        }
    }

    public static List<QCChecklistEntity> loadInspectionChecklist(Context context, String inspectionId) {
        List<QCChecklistEntity> checklists = new ArrayList<>();
        QCInspectionChecklistDAORoom qcInspectionChecklistDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionChecklistDAORoom();
        List<QCInspectionChecklistEntity> qcInspectionChecklistEntities = qcInspectionChecklistDAORoom.loadInspectionChecklist(inspectionId);
        if (qcInspectionChecklistEntities != null) {
            for (QCInspectionChecklistEntity qcInspectionChecklistEntity : qcInspectionChecklistEntities) {
                QCChecklistEntity checklistEntity = new QCChecklistEntity();
                checklistEntity.setQuestion(qcInspectionChecklistEntity.getQuestion());
                checklistEntity.setStatus(qcInspectionChecklistEntity.getStatus());
                checklists.add(checklistEntity);
            }
        }
        return checklists;
    }

}
