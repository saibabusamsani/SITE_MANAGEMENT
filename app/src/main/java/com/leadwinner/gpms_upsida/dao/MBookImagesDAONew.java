package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookImagesDAONewRoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookImagesEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class MBookImagesDAONew {

//    public static void saveMBookImages(ContentResolver resolver, String mbookId, List<ImageEntity> mbookImages) {
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW;
//        if (mbookImages != null && !mbookImages.isEmpty()) {
//            for (ImageEntity image : mbookImages) {
//                try {
//                    ContentValues values = new ContentValues();
//                    values.put(MBookImagesNew.MBOOK_RECORDING_ID, mbookId);
//                    values.put(MBookImagesNew.CREATED_AT, image.getCreatedAt());
//                    values.put(MBookImagesNew.GPS_LOCATION, image.getGpsLocation());
//                    values.put(MBookImagesNew.IMAGE, image.getImage());
//
//                    resolver.insert(uri, values);
//                }catch (Exception e)
//                {
//                    e.printStackTrace();
//                }
//            }
//        }
//    }

//    public static void updateMBookImages(ContentResolver resolver, String mbookId, List<ImageEntity> mbookImages) {
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, MBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId});
//        if (mbookImages != null && !mbookImages.isEmpty()) {
//            for (ImageEntity image : mbookImages) {
//                ContentValues values = new ContentValues();
//                values.put(MBookImagesNew.MBOOK_RECORDING_ID, mbookId);
//                values.put(MBookImagesNew.CREATED_AT, image.getCreatedAt());
//                values.put(MBookImagesNew.GPS_LOCATION, image.getGpsLocation());
//                values.put(MBookImagesNew.IMAGE, image.getImage());
//
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<ImageEntity> loadMBookImages(ContentResolver resolver, String mbookId) {
//        List<ImageEntity> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW;
//        Cursor cursor = resolver.query(uri, null, MBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                ImageEntity imageEntity = new ImageEntity();
//                imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(MBookImagesNew.CREATED_AT)));
//                imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(MBookImagesNew.GPS_LOCATION)));
//                imageEntity.setImage(cursor.getString(cursor.getColumnIndex(MBookImagesNew.IMAGE)));
//
//                imageList.add(imageEntity);
//            }
//            cursor.close();
//        }
//        return imageList;
//    }

//    public static List<ImageEntity> loadMBookImagesToSend(ContentResolver resolver, String mbookId) {
//        List<ImageEntity> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW;
//        try
//        {
//            Cursor cursor = resolver.query(uri, null, MBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId}, null);
//            if (cursor != null && cursor.getCount() > 0) {
//                while (cursor.moveToNext()) {
//                    ImageEntity imageEntity = new ImageEntity();
//
//                    imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(MBookImagesNew.CREATED_AT)));
//                    imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(MBookImagesNew.GPS_LOCATION)));
//                    imageEntity.setImage(cursor.getString(cursor.getColumnIndex(MBookImagesNew.IMAGE)));
//                 /* if (imageEntity.getImage().length() > 250) {
//                    imageList.add(imageEntity);
//                }*/
//                    imageList.add(imageEntity);
//                }
//                cursor.close();
//            }
//
//        }
//        catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//        return imageList;
//    }

//    public static void deleteMBookImages(ContentResolver resolver, String mbookId) {
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, MBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId});
//    }

    /**
     * This method will delete the data in the table
     */
//    public static void deleteMbookImages(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, null, null);
//    }

    public static void saveMBookImages(Context context, String mbookId, List<ImageEntity> mbookImages) {
        MBookImagesDAONewRoom mBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).mBookImagesDAONewRoom();
        for (ImageEntity image : mbookImages) {
            MbookImagesEntity entity = new MbookImagesEntity();
            entity.setMbookRecordingId(mbookId);
            entity.setCreatedAt(image.getCreatedAt());
            entity.setGpsLocation(image.getGpsLocation());
            entity.setImage(image.getImage());
            mBookImagesDAONewRoom.insertImage(entity);
        }
    }

    public static void updateMBookImages(Context context, String mbookId, List<ImageEntity> mbookImages) {
        MBookImagesDAONewRoom mBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).mBookImagesDAONewRoom();
        mBookImagesDAONewRoom.deleteImagesByMBookId(mbookId);
        for (ImageEntity image : mbookImages) {
            MbookImagesEntity entity = new MbookImagesEntity();
            entity.setMbookRecordingId(mbookId);
            entity.setCreatedAt(image.getCreatedAt());
            entity.setGpsLocation(image.getGpsLocation());
            entity.setImage(image.getImage());
            mBookImagesDAONewRoom.insertImage(entity);
        }
    }

    public static List<ImageEntity> loadMBookImages(Context context, String mbookId) {
        MBookImagesDAONewRoom mBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).mBookImagesDAONewRoom();
        List<MbookImagesEntity> mBookImageEntities = mBookImagesDAONewRoom.getImagesByMBookId(mbookId);
        List<ImageEntity> imageEntities = new ArrayList<>();

        for (MbookImagesEntity entity : mBookImageEntities) {
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setCreatedAt(entity.getCreatedAt());
            imageEntity.setGpsLocation(entity.getGpsLocation());
            imageEntity.setImage(entity.getImage());
            imageEntities.add(imageEntity);
        }
        return imageEntities;
    }

    public static List<ImageEntity> loadMBookImagesToSend(Context context, String mbookId) {
        MBookImagesDAONewRoom mBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).mBookImagesDAONewRoom();
        List<MbookImagesEntity> mBookImageEntities = mBookImagesDAONewRoom.getImagesByMBookId(mbookId);
        List<ImageEntity> imageEntities = new ArrayList<>();

        for (MbookImagesEntity entity : mBookImageEntities) {
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setCreatedAt(entity.getCreatedAt());
            imageEntity.setGpsLocation(entity.getGpsLocation());
            imageEntity.setImage(entity.getImage());

            imageEntities.add(imageEntity);

        }
        return imageEntities;
    }

    public static void deleteMBookImages(Context context, String mbookId) {
        MBookImagesDAONewRoom mBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).mBookImagesDAONewRoom();
        try {
            mBookImagesDAONewRoom.deleteImagesByMBookId(mbookId);
            Log.i("MBookImageDAO", "Images for MBook ID " + mbookId + " deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("MBookImageDAO", "Error deleting MBook Images: " + e.getMessage());
        }
    }

    public static void deleteMBookImages(Context context) {
        MBookImagesDAONewRoom mBookImagesDAONewRoom = GPMSRoomDataBase.getDatabase(context).mBookImagesDAONewRoom();
        try {
            mBookImagesDAONewRoom.deleteAllMBookImages();
            Log.i("MBookImageDAO", "All MBook images deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("MBookImageDAO", "Error deleting MBook images: " + e.getMessage());
        }
    }



}
