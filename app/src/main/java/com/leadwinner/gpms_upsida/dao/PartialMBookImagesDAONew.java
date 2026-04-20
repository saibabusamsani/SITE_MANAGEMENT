package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMBookImageRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class PartialMBookImagesDAONew {

    public static void saveMBookImages(Context context, String mbookId,
                                       List<ImageEntity> mbookImages, String employeeId) {
        if (mbookImages != null && !mbookImages.isEmpty()) {
            for (ImageEntity image : mbookImages) {
                PartialMBookImageRoomEntity partialMBookImageRoomEntity = new PartialMBookImageRoomEntity();
                partialMBookImageRoomEntity.setMbookRecordingId(mbookId);
                partialMBookImageRoomEntity.setCreatedAt(image.getCreatedAt());
                partialMBookImageRoomEntity.setGpsLocation(image.getGpsLocation());
                partialMBookImageRoomEntity.setImage(image.getImage());
                partialMBookImageRoomEntity.setEmployeeId(employeeId);
                GPMSRoomDataBase.getDatabase(context).partialMBookImagesRoomDAONew().insert(partialMBookImageRoomEntity);
            }
        }
    }

    public static void updateMBookImages(Context context, String mbookId,
                                         String employeeId, List<ImageEntity> mbookImages) {
        GPMSRoomDataBase.getDatabase(context).partialMBookImagesRoomDAONew().delete(mbookId, employeeId);
        if (mbookImages != null && !mbookImages.isEmpty()) {
            for (ImageEntity image : mbookImages) {
                PartialMBookImageRoomEntity partialMBookImageRoomEntity = new PartialMBookImageRoomEntity();
                partialMBookImageRoomEntity.setMbookRecordingId(mbookId);
                partialMBookImageRoomEntity.setCreatedAt(image.getCreatedAt());
                partialMBookImageRoomEntity.setGpsLocation(image.getGpsLocation());
                partialMBookImageRoomEntity.setImage(image.getImage());
                partialMBookImageRoomEntity.setEmployeeId(employeeId);
                GPMSRoomDataBase.getDatabase(context).partialMBookImagesRoomDAONew().insert(partialMBookImageRoomEntity);
            }
        }
    }

    public static List<ImageEntity> loadMBookImages(Context context, String mbookId, String employeeId) {
        List<ImageEntity> imageList = new ArrayList<>();
        List<PartialMBookImageRoomEntity> partialMBookImageRoomEntities = GPMSRoomDataBase.getDatabase(context)
                .partialMBookImagesRoomDAONew().getPartialMBookImages(mbookId, employeeId);
        if (partialMBookImageRoomEntities != null) {
            for (PartialMBookImageRoomEntity partialMBookImageRoomEntity : partialMBookImageRoomEntities) {
                ImageEntity imageEntity = new ImageEntity();
                imageEntity.setCreatedAt(partialMBookImageRoomEntity.getCreatedAt());
                imageEntity.setGpsLocation(partialMBookImageRoomEntity.getGpsLocation());
                imageEntity.setImage(partialMBookImageRoomEntity.getImage());
                imageEntity.setEmployeeId(employeeId);
                imageList.add(imageEntity);
            }
        }
        return imageList;
    }

    public static List<ImageEntity> loadMBookPreviousImages(Context context, String mbookId) {
        List<ImageEntity> imageList = new ArrayList<>();
        List<PartialMBookImageRoomEntity> partialMBookImageRoomEntities = GPMSRoomDataBase.getDatabase(context)
                .partialMBookImagesRoomDAONew().getPartialMBookImages(mbookId, "");
        if (partialMBookImageRoomEntities != null) {
            for (PartialMBookImageRoomEntity partialMBookImageRoomEntity : partialMBookImageRoomEntities) {
                ImageEntity imageEntity = new ImageEntity();
                imageEntity.setCreatedAt(partialMBookImageRoomEntity.getCreatedAt());
                imageEntity.setGpsLocation(partialMBookImageRoomEntity.getGpsLocation());
                imageEntity.setImage(partialMBookImageRoomEntity.getImage());
                imageList.add(imageEntity);
            }
        }
        return imageList;
    }

    public static void deleteMBookImages(Context context, String mbookId) {
        GPMSRoomDataBase.getDatabase(context).partialMBookImagesRoomDAONew().deleteByMBookId(mbookId);
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deletePartialMbookImages(Context context) {
        GPMSRoomDataBase.getDatabase(context).partialMBookImagesRoomDAONew().deleteAll();
    }
}
