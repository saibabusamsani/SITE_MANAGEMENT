package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesDAONewRoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class PartialAdhocMBookImagesDAONew {

//    public static void saveMBookImages(Context context, String mbookId, List<ImageEntity> mbookImages) {
//        if (mbookImages != null && !mbookImages.isEmpty()) {
//            List<PartialAdhocMBookImagesRoomEntity> partialImages = new ArrayList<>();
//            for (ImageEntity image : mbookImages) {
//                PartialAdhocMBookImagesRoomEntity partialImage = new PartialAdhocMBookImagesRoomEntity();
//                partialImage.setMbookRecordingId(mbookId);
//                partialImage.setCreatedAt(image.getCreatedAt());
//                partialImage.setGpsLocation(image.getGpsLocation());
//                partialImage.setImage(image.getImage());
//                partialImages.add(partialImage);
//            }
//
//            GPMSRoomDataBase.getDatabase(context).partialAdhocMBookImagesDAO().insertAll(partialImages);
//        }
//    }


    public static void updateMBookImages(Context context, String mbookId, List<ImageEntity> mbookImages) {
        // Get the database instance


        // Delete existing images for the given mbookId
        GPMSRoomDataBase.getDatabase(context).partialAdhocMBookImagesDAO().deleteByRecordingId(mbookId);

        // Insert new images if provided
        if (mbookImages != null && !mbookImages.isEmpty()) {
            List<PartialAdhocMBookImagesRoomEntity> partialImages = new ArrayList<>();
            for (ImageEntity image : mbookImages) {
                PartialAdhocMBookImagesRoomEntity partialImage = new PartialAdhocMBookImagesRoomEntity();
                partialImage.setMbookRecordingId(mbookId);
                partialImage.setCreatedAt(image.getCreatedAt());
                partialImage.setGpsLocation(image.getGpsLocation());
                partialImage.setImage(image.getImage());
                partialImages.add(partialImage);
            }
            GPMSRoomDataBase.getDatabase(context).partialAdhocMBookImagesDAO().insertAll(partialImages);
        }
    }


//    public static List<ImageEntity> loadMBookImages(ContentResolver resolver, String mbookId) {
//        List<ImageEntity> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MBOOK_IMAGES_NEW;
//        Cursor cursor = resolver.query(uri, null, PartialAdhocMBookImagesNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookId}, "");
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                ImageEntity imageEntity = new ImageEntity();
//                imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialAdhocMBookImagesNew.CREATED_AT)));
//                imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialAdhocMBookImagesNew.GPS_LOCATION)));
//                imageEntity.setImage(cursor.getString(cursor.getColumnIndex(PartialAdhocMBookImagesNew.IMAGE)));
////                imageEntity.setEmployeeId(cursor.getString(cursor.getColumnIndex(PartialAdhocMBookImagesNew.EMPLOYEE_ID)));
//
//                imageList.add(imageEntity);
//            }
//            cursor.close();
//        }
//        return imageList;
//    }


//    public static List<ImageEntity> loadMBookImages(Context context, String mbookId) {
//        // Get the database instance
//
//        // Retrieve the list of PartialAdhocMBookImages
//        List<PartialAdhocMBookImagesRoomEntity> partialImages = GPMSRoomDataBase.getDatabase(context).partialAdhocMBookImagesDAO().loadPartialAdhocMBookImages(mbookId);
//
//        // Map PartialAdhocMBookImage to ImageEntity
//        List<ImageEntity> imageList = new ArrayList<>();
//        for (PartialAdhocMBookImagesRoomEntity partialImage : partialImages) {
//            ImageEntity imageEntity = new ImageEntity();
//            imageEntity.setCreatedAt(partialImage.getCreatedAt());
//            imageEntity.setGpsLocation(partialImage.getGpsLocation());
//            imageEntity.setImage(partialImage.getImage());
//            // Add additional mapping logic if needed
//            imageList.add(imageEntity);
//        }
//
//        return imageList;
//    }


//    public static List<ImageEntity> loadMBookPreviousImages(ContentResolver resolver, String mbookId) {
//        List<ImageEntity> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MBOOK_IMAGES_NEW;
//        Cursor cursor = resolver.query(uri, null, PartialAdhocMBookImagesNew.MBOOK_RECORDING_ID + "=?",
//                new String[]{mbookId}, "");
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                ImageEntity imageEntity = new ImageEntity();
//                imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(PartialAdhocMBookImagesNew.CREATED_AT)));
//                imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(PartialAdhocMBookImagesNew.GPS_LOCATION)));
//                imageEntity.setImage(cursor.getString(cursor.getColumnIndex(PartialAdhocMBookImagesNew.IMAGE)));
//
//                imageList.add(imageEntity);
//            }
//            cursor.close();
//        }
//        return imageList;
//    }

//    public static void deleteMBookImages(ContentResolver resolver, String mbookId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, PartialAdhocMBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId});
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deletePartialAdhocMbookImages(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, null, null);
//    }

    public static void saveMBookImages(Context context, String mbookId, List<ImageEntity> mbookImages) {
        if (mbookImages != null && !mbookImages.isEmpty()) {
            PartialAdhocMBookImagesDAONewRoom partialAdhocMBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).partialAdhocMBookImagesDAONewRoom();
            for (ImageEntity image : mbookImages) {
                PartialAdhocMBookImagesRoomEntity partialImage = new PartialAdhocMBookImagesRoomEntity();
                partialImage.setMbookRecordingId(mbookId);
                partialImage.setCreatedAt(image.getCreatedAt());
                partialImage.setGpsLocation(image.getGpsLocation());
                partialImage.setImage(image.getImage());
                partialAdhocMBookImagesDAONewRoom.insertPartialMBookImages(partialImage);
            }

        }
    }

    // Load MBook images using Room
    public static List<ImageEntity> loadMBookImages(Context context, String mbookId) {
        // Get the database instance
        PartialAdhocMBookImagesDAONewRoom partialAdhocMBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).partialAdhocMBookImagesDAONewRoom();

        // Retrieve the list of PartialAdhocMBookImages
        List<PartialAdhocMBookImagesRoomEntity> partialImages = partialAdhocMBookImagesDAONewRoom.loadPartialAdhocMBookImages(mbookId);

        // Map PartialAdhocMBookImage to ImageEntity
        List<ImageEntity> imageList = new ArrayList<>();
        for (PartialAdhocMBookImagesRoomEntity partialImage : partialImages) {
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setCreatedAt(partialImage.getCreatedAt());
            imageEntity.setGpsLocation(partialImage.getGpsLocation());
            imageEntity.setImage(partialImage.getImage());
            // Add additional mapping logic if needed
            imageList.add(imageEntity);
        }

        return imageList;
    }

}
