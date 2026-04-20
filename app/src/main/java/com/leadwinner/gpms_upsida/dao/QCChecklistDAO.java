package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class QCChecklistDAO {

    public static void saveOrUpdateChecklists(Context context, List<QCChecklistEntity> checkList, long syncTime) {
        if (syncTime == 0) {
            List<QCChecklistRoomEntity> valuesArray = new ArrayList<>();
            for (QCChecklistEntity entity : checkList) {
                QCChecklistRoomEntity values = checkListToValues(entity);
                valuesArray.add(values);
            }
            GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().insertBulk(valuesArray);
        } else {

            for (QCChecklistEntity entity : checkList) {
                QCChecklistRoomEntity qcChecklistRoomEntity = GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().findByName(entity.getQuestion());
                if (qcChecklistRoomEntity != null) {
                    QCChecklistRoomEntity qcChecklistRoomEntity1 = checkListToValues(entity);
                    qcChecklistRoomEntity1.setId(qcChecklistRoomEntity.getId());
                    GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().update(qcChecklistRoomEntity1);
                    Log.w("QC ChecklistDAO", "Checklist Updated...");
                } else {
                    GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().insert(checkListToValues(entity));
                    Log.w("QC ChecklistDAO", "Checklist Saved...");
                }
            }
        }

    }

    private static QCChecklistRoomEntity checkListToValues(QCChecklistEntity entity) {
        QCChecklistRoomEntity values = new QCChecklistRoomEntity();
        values.setName(entity.getQuestion());
        values.setTypeOfWorkId(entity.getMainCategory());
        values.setTypeOfWorks(entity.getTypeOfWorks());
        return values;
    }

    public static List<QCChecklistEntity> loadAllChecklist(String workTypeId, ArrayList<String> typeOfWorks, Context context) {
        List<QCChecklistEntity> qcChecklist = new ArrayList<>();
        List<QCChecklistRoomEntity> qcChecklistRoomEntities = GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().loadAllChecklistByTypeOfWorks(typeOfWorks);
        if (qcChecklistRoomEntities != null) {
            qcChecklist = new ArrayList<>();
            for (QCChecklistRoomEntity qcChecklistRoomEntity : qcChecklistRoomEntities) {
                QCChecklistEntity entity = new QCChecklistEntity();
                if (qcChecklistRoomEntity.getTypeOfWorkId() != null) {
                    entity.setQuestion(qcChecklistRoomEntity.getName());
                    entity.setMainCategory(qcChecklistRoomEntity.getTypeOfWorkId());
                    entity.setTypeOfWorks(qcChecklistRoomEntity.getTypeOfWorks());
                }
                qcChecklist.add(entity);
            }
            return qcChecklist;
        } else {
            List<QCChecklistRoomEntity> qcChecklistRoom = GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().loadChecklistByWorkTypeId(workTypeId);
            if (qcChecklistRoom != null) {
                qcChecklist = new ArrayList<>();
                for (QCChecklistRoomEntity qcChecklistRoomEntity : qcChecklistRoom) {
                    QCChecklistEntity entity = new QCChecklistEntity();
                    if (qcChecklistRoomEntity.getTypeOfWorkId() != null) {
                        entity.setQuestion(qcChecklistRoomEntity.getName());
                        entity.setMainCategory(qcChecklistRoomEntity.getTypeOfWorkId());
                        entity.setTypeOfWorks(qcChecklistRoomEntity.getTypeOfWorks());
                    }
                    qcChecklist.add(entity);
                }
            }
            return qcChecklist;
        }
    }

    public static Boolean isChecklistAvailable(String workTypeId, ArrayList<String> typOfWorks, Context context) {
        boolean isChecklist = false;
        List<QCChecklistRoomEntity> qcChecklistRoomEntities = GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().loadAllChecklistByTypeOfWorks(typOfWorks);
        if (qcChecklistRoomEntities != null) {
            isChecklist = true;
        } else {
            List<QCChecklistRoomEntity> qcChecklistRoom = GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().loadChecklistByWorkTypeId(workTypeId);
            if (qcChecklistRoom != null) {
                isChecklist = true;
            }
        }
        return isChecklist;
    }

}
