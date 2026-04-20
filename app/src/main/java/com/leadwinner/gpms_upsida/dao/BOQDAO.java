package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class BOQDAO {

    public static void saveOrUpdateBOQ(Context context, List<BOQEntity> boqList, long syncTime) {
        LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
        if (syncTime == 0) {
            for (BOQEntity firework : boqList) {
                if (!firework.isBOQInApprovalProcess()) {
                    BOQRoomEntity boqRoomEntity = boqToValues(firework, loginResponseEntity.getEmployeeDesignationId());
                    GPMSRoomDataBase.getDatabase(context).boqRoomDao().insert(boqRoomEntity);
                }
            }
        } else {
            for (BOQEntity entity : boqList) {
                if (entity.isBOQInApprovalProcess()) {
                    deleteBoqById(context, entity.getBoqItemNumber());
                } else {
                    BOQRoomEntity boqRoomEntity = GPMSRoomDataBase.getDatabase(context).boqRoomDao().findByBoqItemNumber(entity.getBoqItemNumber());
                    if (boqRoomEntity != null) {
                        BOQRoomEntity boq = boqToValues(entity, loginResponseEntity.getEmployeeDesignationId());
                        boq.setBoqItemNumber(entity.getBoqItemNumber());
                        GPMSRoomDataBase.getDatabase(context).boqRoomDao().update(boqRoomEntity);
                    } else {
                        BOQRoomEntity boq = boqToValues(entity, loginResponseEntity.getEmployeeDesignationId());
                        GPMSRoomDataBase.getDatabase(context).boqRoomDao().insert(boq);
                    }
                }
            }
        }
    }


    public static void saveOrUpdateNewBOQToApprovedList(Context context, List<BOQEntity> boqList) {
        LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
        for (BOQEntity entity : boqList) {
            BOQRoomEntity boqRoomEntity = GPMSRoomDataBase.getDatabase(context).boqRoomDao().findByBoqItemNumber(entity.getBoqItemNumber());
            if (boqRoomEntity != null) {
                BOQRoomEntity boq = boqToValues(entity, loginResponseEntity.getEmployeeDesignationId());
                boq.setBoqItemNumber(entity.getBoqItemNumber());
                GPMSRoomDataBase.getDatabase(context).boqRoomDao().update(boqRoomEntity);
            } else {
                BOQRoomEntity boq = boqToValues(entity, loginResponseEntity.getEmployeeDesignationId());
                GPMSRoomDataBase.getDatabase(context).boqRoomDao().insert(boq);
            }
        }

    }

    private static BOQRoomEntity boqToValues(BOQEntity entity, String employeeId) {
        BOQRoomEntity values = new BOQRoomEntity();
        values.setBoqId(entity.getId());
        values.setSerialNo(entity.getSerialNumber());
        values.setWorkOrderId(entity.getWinCode());
        values.setBoqItemNumber(entity.getBoqItemNumber());
        values.setAliasName(entity.getAliasName());
        values.setItemDescription(entity.getItemDescription());
        if (entity.isNewBOQ()) {
            values.setIsNewBOQ(true);
        }
        if (entity.isSOR()) {
            values.setIsSOR(true);
        }
        values.setUomId(entity.getUomId());
        values.setUomName(entity.getUomName());
        values.setApprovedQuantity(entity.getApprovedQuantity());
        values.setApprovedRate(entity.getApprovedRate());
        values.setUnits(entity.getUnits());
        values.setMilestoneId(entity.getMilestoneId());
        values.setMilestoneNumber(entity.getMilestoneNumber());
        values.setExecutedAmount(entity.getExecutedAmount());
        values.setExecutedQuantity(entity.getExecutedQuantity());
        values.setTempExecutedQuantity(entity.getExecutedQuantity());
        values.setEmployeeId(employeeId);

        return values;
    }

    public static List<BOQEntity> loadBOQs(Context context, String winCode) {
        List<BOQRoomEntity> boqRoomEntities = GPMSRoomDataBase.getDatabase(context).boqRoomDao().loadAllBOQs(winCode);
        List<BOQEntity> boqsList = new ArrayList<>();
        for (BOQRoomEntity boqRoomEntity : boqRoomEntities) {
            BOQEntity entity = getBoqEntity(boqRoomEntity);
            boqsList.add(entity);
        }
        return boqsList;
    }

    /*  public static int getUOMType(String boqId, ContentResolver resolver) {
          int uomType = 0;
          Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_BOQ, new String[]{BOQ.UOM_ID},
                  BOQ.BOQ_ID + "=?", new String[]{boqId}, null);
          if (cursor != null && cursor.getCount() > 0) {
              cursor.moveToFirst();
              uomType = cursor.getInt(cursor.getColumnIndex(BOQ.UOM_ID));
          }
          assert cursor != null;
          cursor.close();
          return uomType;
      }
  */
    public static String getUOMType(String boqItemNumber, Context context) {
        return GPMSRoomDataBase.getDatabase(context).boqRoomDao().getUOMTypeByBoqItemNumber(boqItemNumber);
    }


    public static BOQEntity loadBOQ(String boqId, Context context) {
        BOQRoomEntity boqRoomEntity = GPMSRoomDataBase.getDatabase(context).boqRoomDao().findByBoqItemNumber(boqId);
        if (boqRoomEntity != null) {
            BOQEntity entity = getBoqEntity(boqRoomEntity);
            return entity;
        }
        return null;
    }

    private static BOQEntity getBoqEntity(BOQRoomEntity boqRoomEntity) {
        BOQEntity entity = new BOQEntity();
        entity.setId(boqRoomEntity.getBoqId());
        entity.setSerialNumber(boqRoomEntity.getSerialNo());
        entity.setWinCode(boqRoomEntity.getWorkOrderId());
        entity.setBoqItemNumber(boqRoomEntity.getBoqItemNumber());
        entity.setAliasName(boqRoomEntity.getAliasName());
        entity.setItemDescription(boqRoomEntity.getItemDescription());
        entity.setIsNewBOQ(boqRoomEntity.isNewBOQ());
        entity.setIsSOR(boqRoomEntity.isSOR());
        entity.setUomId(boqRoomEntity.getUomId());
        entity.setUomName(boqRoomEntity.getUomName());
        entity.setApprovedQuantity(boqRoomEntity.getApprovedQuantity());
        entity.setApprovedRate(boqRoomEntity.getApprovedRate());
        entity.setUnits(boqRoomEntity.getUnits());
        entity.setMilestoneId(boqRoomEntity.getMilestoneId());
        entity.setMilestoneNumber(boqRoomEntity.getMilestoneNumber());
        entity.setExecutedQuantity(boqRoomEntity.getExecutedQuantity());
        entity.setExecutedAmount(boqRoomEntity.getExecutedAmount());
        entity.setTempExecutedQuantity(boqRoomEntity.getTempExecutedQuantity());
        entity.setEmployeeId(boqRoomEntity.getEmployeeId());
        return entity;
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteBoqs(Context context) {
        GPMSRoomDataBase.getDatabase(context).boqRoomDao().deleteAll();
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteBoq(Context context, String workId) {
        GPMSRoomDataBase.getDatabase(context).boqRoomDao().deleteByWorkOrderId(workId);
    }

    public static void deleteBoqById(Context context, String boqId) {
        GPMSRoomDataBase.getDatabase(context).boqRoomDao().deleteByBoqItemNumber(boqId);
    }


    public static boolean isNewBOQ(String boqId, Context context) {
        return GPMSRoomDataBase.getDatabase(context).boqRoomDao().isNewBoqById(boqId);

    }

    /**
     * Inserts a new boq into boq table
     *
     * @param boqEntity BOQ to be saved
     */
    public static void saveApprovedBOQ(Context context, BOQEntity boqEntity) {
        LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
        BOQRoomEntity boqRoomEntity = boqToValues(boqEntity, loginResponseEntity.getEmployeeDesignationId());
        GPMSRoomDataBase.getDatabase(context).boqRoomDao().insert(boqRoomEntity);
    }


    /*
     * Getting BOQs list by passing milestonenumber
     * */
    public static List<BOQEntity> loadBOQsUsingMilestoneId(List<String> boqIds, ContentResolver contentResolver, Context context) {
        List<BOQEntity> boqsList = new ArrayList<>();
        List<BOQRoomEntity> boqRoomEntities = GPMSRoomDataBase.getDatabase(context).boqRoomDao().getBoqsByItemNumbers(boqIds);
        for (BOQRoomEntity boqRoomEntity : boqRoomEntities) {
            BOQEntity entity = new BOQEntity();
            entity.setId(boqRoomEntity.getBoqId());
            entity.setSerialNumber(boqRoomEntity.getSerialNo());
            entity.setWinCode(boqRoomEntity.getWorkOrderId());
            entity.setBoqItemNumber(boqRoomEntity.getBoqItemNumber());
            entity.setAliasName(boqRoomEntity.getAliasName());
            entity.setItemDescription(boqRoomEntity.getItemDescription());
            entity.setIsNewBOQ(boqRoomEntity.isNewBOQ());
            entity.setIsSOR(boqRoomEntity.isSOR());
            entity.setUomId(boqRoomEntity.getUomId());
            entity.setUomName(boqRoomEntity.getUomName());
            entity.setApprovedQuantity(boqRoomEntity.getApprovedQuantity());
            entity.setApprovedRate(boqRoomEntity.getApprovedRate());
            entity.setUnits(boqRoomEntity.getUnits());
            entity.setMilestoneId(boqRoomEntity.getMilestoneId());
            entity.setMilestoneNumber(boqRoomEntity.getMilestoneNumber());
            entity.setMilestoneBOQApprovedQuantity(MilestoneBOQDAO.loadBOQQuantity(context,
                    entity.getBoqItemNumber()));
            entity.setExecutedQuantity(MilestoneBOQDAO.loadBOQEtlExecutedAndExecutedQuantity(context,
                    entity.getBoqItemNumber(), MilestoneBOQ.EXECUTED_QUANTITY));
            entity.setEtlExecutedQty(MilestoneBOQDAO.loadBOQEtlExecutedAndExecutedQuantity(context,
                    entity.getBoqItemNumber(), MilestoneBOQ.ETL_EXECUTED_QUANTITY));
            boqsList.add(entity);
        }
        return boqsList;
    }

    public static BOQEntity getTempExecutedQuantity(Context context, String boqItemNumber) {
        BOQEntity boqEntity = new BOQEntity();
        BOQRoomEntity boqRoomEntity = GPMSRoomDataBase.getDatabase(context).boqRoomDao().findByBoqItemNumber(boqItemNumber);
        if (boqRoomEntity != null) {
            boqEntity.setTempExecutedQuantity(boqRoomEntity.getTempExecutedQuantity());
            boqEntity.setApprovedQuantity(boqRoomEntity.getApprovedQuantity());
            boqEntity.setExecutedQuantity(boqRoomEntity.getExecutedQuantity());
        }
        return boqEntity;
    }

//    public static void saveOrUpdateTempExecutedQuantiity(Context context, BOQMeasurementEntity entity) {
//        Uri uri = OperationsProvider.CONTENT_URI_BOQ;
//        ContentResolver resolver = context.getContentResolver();
//        // LoginResponseEntity loginResponseEntity=Utils.getLoginDetails(context);
//        Cursor cursor = resolver.query(uri, null, BOQ.BOQ_ITEM_NUMBER + "=?", new String[]{entity.getBoqItemNumber()}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            resolver.update(uri, boqTempExecutedValues(entity.getTempExecutedQuantity()), BOQ.BOQ_ITEM_NUMBER + "=?", new String[]{entity.getBoqItemNumber()});
//            Log.w("BOQDAO", "BOQ Updated...");
//        } else {
//            resolver.insert(uri, boqTempExecutedValues(entity.getTempExecutedQuantity()));
//            Log.w("BOQDAO", "BOQ Saved...");
//        }
//        assert cursor != null;
//        cursor.close();
//    }

//    private static ContentValues boqTempExecutedValues(double tempExecuted) {
//        ContentValues values = new ContentValues();
//        values.put(BOQ.TEMP_EXECUTED_QUANTITY, tempExecuted);
//        return values;
//    }


}
