package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionLocationAssociation;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.DbBitmapUtility;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
/*
  Created By Anjikumar 08-03-2022
 */
public class InceptionDraftRoom {

    public static Long saveOrUpdateInception(Context context, WorkInceptionEntity workInceptionEntity) {
        if (workInceptionEntity.getWinCode() != null) {
            GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteSingleInception(DBUtils.SYNC_SENT_ITEMS,
                    workInceptionEntity.getWinCode());
            GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteLocation(workInceptionEntity.getWinCode());
            workInceptionEntity.setReferenceNumber(workInceptionEntity.getWinCode());
            workInceptionEntity.setSyncStatus(DBUtils.SYNC_SENT_ITEMS);
        } else {
            GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteSingleInception(0, workInceptionEntity.getReferenceNumber());
            GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteLocation(workInceptionEntity.getReferenceNumber());
            workInceptionEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
        }
        Log.d("isfromInceptionPage", "saveOrUpdateInception: "+workInceptionEntity.isFromInceptionPage());
        return GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insert(workInceptionEntity);
    }
    public static Long saveIcneption(Context context,WorkInceptionEntity workInceptionEntity)
    {
        return GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insert(workInceptionEntity);
    }
    @RequiresApi(api = Build.VERSION_CODES.N)
    public static void saveOrUpdateInceptionList(Context context, List<WorkInceptionEntity> workInceptionEntities) {
        for (WorkInceptionEntity workInceptionEntity : workInceptionEntities) {
            try {
                GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().delete(workInceptionEntity.getSyncStatus(), workInceptionEntity.getWinCode());
                GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteLocation(workInceptionEntity.getWinCode());
                workInceptionEntity.setReferenceNumber(workInceptionEntity.getWinCode());
                Long id = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insert(workInceptionEntity);
                saveLoctions(id, workInceptionEntity.getLocations(), context);
            }catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }

    public static WorkInceptionLocationAssociation getInceptionRecord(Context context, String wincode, String recordId) {
        WorkInceptionLocationAssociation workInceptionEntity;
        if (wincode != null) {
            workInceptionEntity = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().getInceptionView(wincode, recordId);
        } else {
            workInceptionEntity = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().getInceptionView(null, recordId);
        }
        return workInceptionEntity;
    }
    public static List<WorkInceptionLocationAssociation> getIncetpionList(Context context,int syncStatus,int type)
    {
        List<WorkInceptionLocationAssociation> workInceptionLocationAssociation;
        workInceptionLocationAssociation=GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().getIncetionListData(syncStatus,type);
        return workInceptionLocationAssociation;
    }
    public static List<WorkInceptionLocationAssociation> getDraftInceptionList(Context context)
    {
        List<WorkInceptionLocationAssociation> workInceptionLocationAssociation;
        workInceptionLocationAssociation=GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().getDraftIncetionListData(DBUtils.BOOLEAN_TRUE);
        return workInceptionLocationAssociation;
    }
    public static void updateInceptionActive(Context context,int syncStatus,String refrenceNumber)
    {
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().update(syncStatus,refrenceNumber);
    }
    public static void updateEditStatus(Context context, String referenceNumber, WorkInceptionEntity workInceptionEntity)
    {
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().isEditedstatus(referenceNumber,false);
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().updateLocation(workInceptionEntity.getWinCode(), referenceNumber);
    }
    public static List<WorkInceptionLocationAssociation> getInceptionListDraft(Context context) {
        List<WorkInceptionLocationAssociation> workInceptionEntities;

        workInceptionEntities = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().getInceptionList();
        return workInceptionEntities;
    }

    public static List<WorkInceptionEntity> getInceptionDraftRecords(Context context) {
        List<WorkInceptionEntity> workInceptionEntities;
        workInceptionEntities = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().getInceptionDraftLoad(DBUtils.BOOLEAN_TRUE);

        return workInceptionEntities;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public static void saveLoctions(Long id, List<InceptionLocationEntity> inceptionLocationEntities, Context context) {
        inceptionLocationEntities.forEach(inceptionLocationEntity -> inceptionLocationEntity.setInceptionParentId(id));
        for (InceptionLocationEntity inceptionLocationEntity : inceptionLocationEntities) {
            try {
                Long imageId = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertLocation(inceptionLocationEntity);
                Log.d("WorkInceptionData", "saveOrUpdateInceptionList: " + imageId + " :Index No : ");
                saveImages(imageId, inceptionLocationEntity, context);
            }catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }

    public static void updateInception(Context context, String referenceNumber, WorkInceptionEntity workInceptionEntity) {
        workInceptionEntity.setSyncStatus(DBUtils.SYNC_SENT_ITEMS);
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().updateInception(DBUtils.SYNC_SENT_ITEMS, workInceptionEntity.getWinCode(),
                DBUtils.BOOLEAN_TRUE, referenceNumber);
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().updateLocation(workInceptionEntity.getWinCode(), referenceNumber);
    }

    public static void deleteSingleInception(Context context, WorkInceptionEntity workInceptionEntity) {
        if (workInceptionEntity.getWinCode() != null) {
            for (int i = 0; i < workInceptionEntity.getLocations().size(); i++) {
                if(workInceptionEntity.getLocations().get(i).getImages()!=null) {
                    for (int j = 0; j < workInceptionEntity.getLocations().get(i).getImages().size(); j++) {
                        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteImages(workInceptionEntity.getLocations().get(i).getImages().get(j).getImageRefrenceNumber());
                    }
                }
                GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteWorkInceptionLocation(workInceptionEntity.getLocations().get(i).getInceptionParentId());
            }
        } else {
            for (int i = 0; i < workInceptionEntity.getLocations().size(); i++) {
                if(workInceptionEntity.getLocations().get(i).getImages()!=null) {
                    for (int j = 0; j < workInceptionEntity.getLocations().get(i).getImages().size(); j++) {
                        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteImages(workInceptionEntity.getLocations().get(i).getImages().get(j).getImageRefrenceNumber());
                    }
                }
                GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteWorkInceptionLocation(workInceptionEntity.getLocations().get(i).getInceptionParentId());
            }
        }
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteSingleInception(DBUtils.SYNC_SENT_ITEMS, workInceptionEntity.getWinCode());
    }

    public static void deleteInception(Context context) {
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteAllImages();
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteAllLocations();
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteInceptionDraft();
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private static void saveImages(Long id, InceptionLocationEntity inceptionLocationEntity, Context context) {
        List<Images> images = new ArrayList<>();
        for (int i = 0; i <= inceptionLocationEntity.getImageFileNames().size() - 1; i++) {
            try {
                Images images1 = new Images();
                images1.setImageId(id);
                images1.setImageFileName(inceptionLocationEntity.getImageFileNames().get(i));
                images1.setImageFileNameInStorage(DbBitmapUtility.storeImage(Utils.convertUrlToBitmap(HttpHelper.IMAGE_URL + inceptionLocationEntity.getImageFileNames().get(i)),
                        inceptionLocationEntity.getImageFileNames().get(i), GPMSApplication.getAct()));
                images1.setImageRefrenceNumber(inceptionLocationEntity.getImageIdentificationReferenceNumber());
                images1.setWinCode(inceptionLocationEntity.getWinCode());
                images1.setReferenceNumber(inceptionLocationEntity.getReferenceNumber());
                images.add(images1);
            }catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertImages(images);
        Log.d("WorkInceptionData", "saveOrUpdateInceptionList: "+ id +" In Images Level ");
    }
}
