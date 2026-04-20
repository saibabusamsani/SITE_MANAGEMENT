package com.leadwinner.gpms_upsida.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.util.Log;

import androidx.annotation.NonNull;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnapprovedRoomBOQ;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class UnapprovedBOQDAO {
    public static void saveOrUpdateBOQ(Context context, List<BOQEntity> boqList) {
        // Use Room DAO instead of context

        for (BOQEntity entity : boqList) {
            if (entity.isApproved() || entity.isDeleted()) {
                GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().deleteBOQByItemNumber(entity.getBoqItemNumber());
                Log.w("BOQDAO", "UnapprovedBOQ Deleted..." + entity.toString());
            } else {
                UnapprovedRoomBOQ existingEntity = GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().getBOQByItemNumber(entity.getBoqItemNumber());
                UnapprovedRoomBOQ unapprovedRoomBOQ = boqToValues(entity);
                if (existingEntity != null) {
                    unapprovedRoomBOQ.set_id(existingEntity.get_id());
                    GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().updateBOQ(unapprovedRoomBOQ);
                    Log.w("BOQDAO", "UnapprovedBOQ Updated..." + entity.toString());
                } else {
                    GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().insertBOQ(unapprovedRoomBOQ);
                    Log.w("BOQDAO", "UnapprovedBOQ Saved..." + entity.toString());
                }
            }
        }
    }

    private static UnapprovedRoomBOQ boqToValues(BOQEntity entity) {
        UnapprovedRoomBOQ unapprovedRoomBOQ = new UnapprovedRoomBOQ();
        unapprovedRoomBOQ.setBoqId(entity.getId());
        unapprovedRoomBOQ.setEmployeeId(entity.getCreatedBy());
        unapprovedRoomBOQ.setSerialNo(entity.getSerialNumber());
        unapprovedRoomBOQ.setWorkOrderId(entity.getWinCode());
        unapprovedRoomBOQ.setBoqItemNumber(entity.getBoqItemNumber());
        unapprovedRoomBOQ.setAliasName(entity.getShortName());
        unapprovedRoomBOQ.setItemDescription(entity.getItemDescription());
        unapprovedRoomBOQ.setUomId(entity.getUomId());
        unapprovedRoomBOQ.setUomName(entity.getUomName());
        unapprovedRoomBOQ.setApprovedQuantity(entity.getApprovedQuantity());
        unapprovedRoomBOQ.setApprovedRate(entity.getApprovedRate());
        unapprovedRoomBOQ.setUnits(entity.getUnits());
        unapprovedRoomBOQ.setSyncStatus(DBUtils.SYNC_SENT_ITEMS);
        unapprovedRoomBOQ.setMilestoneId(entity.getMilestoneId());
        unapprovedRoomBOQ.setMilestoneNumber(entity.getMilestoneNumber());
        unapprovedRoomBOQ.setComments(entity.getComments());
        unapprovedRoomBOQ.setNextApproverId(entity.getNextApproverEmployeeId());
        return unapprovedRoomBOQ;
    }

    public static List<BOQEntity> loadBOQs(Context context) {
        List<BOQEntity> boqEntities = new ArrayList<>();
        // Use Room DAO instead of Context
        List<UnapprovedRoomBOQ> unapprovedRoomBOQS =  GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().getAllBOQs();
        for (UnapprovedRoomBOQ unapprovedRoomBOQ : unapprovedRoomBOQS){
            boqEntities.add(getBoqEntity(unapprovedRoomBOQ));
        }
        return boqEntities;
    }

    public static BOQEntity loadBOQ(String boqItemNumber, Context context) {
        UnapprovedRoomBOQ unapprovedRoomBOQ = GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().getBOQByItemNumber(boqItemNumber);
        return getBoqEntity(unapprovedRoomBOQ);
    }


    private static BOQEntity getBoqEntity(UnapprovedRoomBOQ unapprovedRoomBOQ) {
        BOQEntity entity =  new BOQEntity();
        entity.setId(unapprovedRoomBOQ.getBoqId());
        entity.setEmployeeId(unapprovedRoomBOQ.getEmployeeId());
        entity.setSerialNumber(unapprovedRoomBOQ.getSerialNo());
        entity.setWinCode(unapprovedRoomBOQ.getWorkOrderId());
        entity.setBoqItemNumber(unapprovedRoomBOQ.getBoqItemNumber());
        entity.setAliasName(unapprovedRoomBOQ.getAliasName());
        entity.setItemDescription(unapprovedRoomBOQ.getItemDescription());
        entity.setUomId(unapprovedRoomBOQ.getUomId());
        entity.setUomName(unapprovedRoomBOQ.getUomName());
        entity.setApprovedQuantity(unapprovedRoomBOQ.getApprovedQuantity());
        entity.setApprovedRate(unapprovedRoomBOQ.getApprovedRate());
        entity.setUnits(unapprovedRoomBOQ.getUnits());
        entity.setMilestoneId(unapprovedRoomBOQ.getMilestoneId());
        entity.setMilestoneNumber(unapprovedRoomBOQ.getMilestoneNumber());
        entity.setCreatedBy(unapprovedRoomBOQ.getCreatedBy());
        entity.setComments(unapprovedRoomBOQ.getComments());
        entity.setNextApproverEmployeeId(unapprovedRoomBOQ.getNextApproverId());
        return entity;
    }

    public static void saveNewBOQ(Context context, BOQEntity boqEntity) {

        UnapprovedRoomBOQ unapprovedRoomBOQ = boqToValues(boqEntity);
        unapprovedRoomBOQ.setNextApproverId(boqEntity.getNextApproverEmployeeId());
        unapprovedRoomBOQ.setApprovedAmount(boqEntity.getApprovedAmount());
        unapprovedRoomBOQ.setCreatedBy(boqEntity.getCreatedBy());
        unapprovedRoomBOQ.setCreatedAt(boqEntity.getCreatedAt());
        unapprovedRoomBOQ.setGpsLocation(boqEntity.getGpsLocation());
        unapprovedRoomBOQ.setReferenceNumber(boqEntity.getReferenceNumber());
        unapprovedRoomBOQ.setSyncStatus(DBUtils.SYNC_OUTBOX);
        unapprovedRoomBOQ.setMilestoneId(boqEntity.getMilestoneId());
        unapprovedRoomBOQ.setMilestoneNumber(boqEntity.getMilestoneNumber());
        unapprovedRoomBOQ.setComments(boqEntity.getComments());
        // Use Room DAO instead of Context
        GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().insertBOQ(unapprovedRoomBOQ);
        Log.w("BOQDAO", "boq saved");
    }

    public static void updateNewBOQ(List<BOQEntity> boqList, Context context) {
        // Use Room DAO instead of Context
        for (BOQEntity entity : boqList) {
            UnapprovedRoomBOQ unapprovedRoomBOQ = GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO()
                    .getBOQByItemNumberAndBOQId(entity.getBoqItemNumber(), entity.getId(), entity.getReferenceNumber());
            unapprovedRoomBOQ.setSyncStatus(DBUtils.SYNC_SENT_ITEMS);
            GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().updateBOQ(unapprovedRoomBOQ);

            BOQMeasurementDAONew.updateNewBOQInfo(entity, context);
            Log.w("BOQDAO", "BOQ updated: " + entity.getBoqItemNumber());
        }
    }

    public static String getBOQId(Context context, String referenceNumber) {
        // Use Room DAO instead of Context
        return GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().getBOQIdByReference(referenceNumber);
    }

    public static void deleteBOQ(String boqId, Context context) {
        // Use Room DAO instead of Context
        GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().deleteBOQByItemNumber(boqId);
    }

    public static void deleteUnapprovedBOQS(List<BOQEntity> boqList, Context context) {
        // Use Room DAO instead of Context
        List<String> boqItemNumbers = new ArrayList<>();
        for (BOQEntity entity : boqList) {
            boqItemNumbers.add(entity.getBoqItemNumber());
        }
        GPMSRoomDataBase.getDatabase(context).unapprovedBOQRoomDAO().deleteBOQsByItemNumbers(boqItemNumbers);
    }
}
