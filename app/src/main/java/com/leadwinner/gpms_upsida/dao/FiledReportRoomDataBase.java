package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;

import androidx.annotation.RequiresApi;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FiledReportRoomDataBase {

    public static Long saveFileReport(Context context, DPRFormEntity dprFormEntity) {
        return GPMSRoomDataBase.getDatabase(context).filedReportRoomDataBase().saveFR(dprFormEntity);
    }

    @RequiresApi(api = Build.VERSION_CODES.N)

    public static List<DPRStatusListEntity> getDPRData(Context context,int operation) {

        List<DPREntityHelper> dprEntityHelperList;

        List<DPRStatusListEntity> dprStatusListEntities = new ArrayList<>();

        dprEntityHelperList = GPMSRoomDataBase.getDatabase(context).filedReportRoomDataBase().getDprData(String.valueOf(operation));

        dprEntityHelperList.forEach(dprEntityHelper -> {
            DPRStatusListEntity entity = new DPRStatusListEntity();
            entity.setDprImageEntityList(dprEntityHelper.getImageEntities());
            List<String> dprImages = new ArrayList<>();
//            for (DPRImageEntity imageEntity : dprEntityHelper.getImageEntities()) {
//                dprImages.add(imageEntity.getImage());
//            }
//            List<DPRImageEntity> dprImageEntities=new ArrayList<>();
//            DPRImageEntity dprImageEntity=new DPRImageEntity();
            for (int i = 0; i <= dprEntityHelper.getImageEntities().size()-1; i++) {
                File image = new File(dprEntityHelper.getImageEntities().get(i).getImage());
                BitmapFactory.Options bmOptions = new BitmapFactory.Options();
                Bitmap bitmap = BitmapFactory.decodeFile(image.getAbsolutePath(), bmOptions);
//                    bitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), true);
                String encodedImage = Utils.convertToBase64(bitmap);
                dprEntityHelper.getImageEntities().get(i).setImage(encodedImage);
                dprImages.add(encodedImage);
            }

//            for (int i=0;i<=dprImages.size()-1;i++)
//            {
//                dprImageEntity.setImage(dprImages.get(i));
//                dprImageEntities.add(dprImageEntity);
//            }
            entity.setDprImages(dprImages);
            entity.setDprImageEntityList(dprEntityHelper.getImageEntities());
            entity.setWinCode(dprEntityHelper.getDprFormEntity().getWinCode());
            entity.setDprReferenceNumber(dprEntityHelper.getDprFormEntity().getDprReferenceNumber());
            entity.setDelayReasons(dprEntityHelper.getDprFormEntity().getDelayReasons());
            entity.setDelayReasonsId(dprEntityHelper.getDprFormEntity().getDelayReasonsId());
            entity.setPhysicalStatus(dprEntityHelper.getDprFormEntity().getPhysicalStatus());
            entity.setEngineerSignature(dprEntityHelper.getDprFormEntity().getEngineerSignature());
            entity.setEngineerEmployeeName(dprEntityHelper.getDprFormEntity().getEngineerEmployeeName());
            entity.setContractorName(dprEntityHelper.getDprFormEntity().getContractorName());
            entity.setContractorSignature(dprEntityHelper.getDprFormEntity().getContractorSignature());
            entity.setNextApproverEmployeeId(dprEntityHelper.getDprFormEntity().getNextApproverEmployeeId());
            entity.setNextApproverDesignation(dprEntityHelper.getDprFormEntity().getNextApproverDesignation());
            entity.setNextApproverEmployeeName(dprEntityHelper.getDprFormEntity().getNextApproverEmployeeName());
            entity.setCreatedByEmployeeDesignation(dprEntityHelper.getDprFormEntity().getCreatedByEmployeeDesignation());
            entity.setCreatedByEmployeeName(dprEntityHelper.getDprFormEntity().getCreatedByEmployeeName());
            entity.setCreatedAt(dprEntityHelper.getDprFormEntity().getCreatedAt());
            entity.setStatus(dprEntityHelper.getDprFormEntity().getStatus());
            entity.setSender(dprEntityHelper.getDprFormEntity().getSender());
            entity.setModifiedAt(dprEntityHelper.getDprFormEntity().getModifiedAt());
            entity.setGpsLocation(dprEntityHelper.getDprFormEntity().getGpsLocation());
            entity.setComments(dprEntityHelper.getDprFormEntity().getComments());
            dprStatusListEntities.add(entity);

        });
        return dprStatusListEntities;

    }

    public static void deleteDprRecords(Context context) {
        GPMSRoomDataBase.getDatabase(context).filedReportRoomDataBase().deleteDprRecords();
    }

    public void saveFRImages(Context context, List<DPRImageEntity> imageEntities) {
        GPMSRoomDataBase.getDatabase(context).filedReportRoomDataBase().saveFrImages(imageEntities);
    }
    public static void updateStatus(Context context, int syncStatus, String refernaceNumber) {
        GPMSRoomDataBase.getDatabase(context).filedReportRoomDataBase().update(syncStatus, refernaceNumber);
    }

}
