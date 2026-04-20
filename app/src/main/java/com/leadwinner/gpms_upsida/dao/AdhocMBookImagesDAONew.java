package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookImagesDAONewRooom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookImagesEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class AdhocMBookImagesDAONew {

//    public static void saveMBookImages(ContentResolver resolver, String mbookId, List<ImageEntity> mbookImages) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_IMAGES_NEW;
//        if (mbookImages != null && !mbookImages.isEmpty()) {
//            for (ImageEntity image : mbookImages) {
//                ContentValues values = new ContentValues();
//                values.put(AdhocMBookImagesNew.MBOOK_RECORDING_ID, mbookId);
//                values.put(AdhocMBookImagesNew.CREATED_AT, image.getCreatedAt());
//                values.put(AdhocMBookImagesNew.GPS_LOCATION, image.getGpsLocation());
//                values.put(AdhocMBookImagesNew.IMAGE, image.getImage());
//
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static void updateMBookImages(ContentResolver resolver, String mbookId, List<ImageEntity> mbookImages) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, AdhocMBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId});
//        if (mbookImages != null && !mbookImages.isEmpty()) {
//            for (ImageEntity image : mbookImages) {
//                ContentValues values = new ContentValues();
//                values.put(AdhocMBookImagesNew.MBOOK_RECORDING_ID, mbookId);
//                values.put(AdhocMBookImagesNew.CREATED_AT, image.getCreatedAt());
//                values.put(AdhocMBookImagesNew.GPS_LOCATION, image.getGpsLocation());
//                values.put(AdhocMBookImagesNew.IMAGE, image.getImage());
//
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<ImageEntity> loadMBookImages(ContentResolver resolver, String mbookId) {
//        List<ImageEntity> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_IMAGES_NEW;
//        Cursor cursor = resolver.query(uri, null, AdhocMBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                ImageEntity imageEntity = new ImageEntity();
//                imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(AdhocMBookImagesNew.CREATED_AT)));
//                imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(AdhocMBookImagesNew.GPS_LOCATION)));
//                imageEntity.setImage(cursor.getString(cursor.getColumnIndex(AdhocMBookImagesNew.IMAGE)));
//
//                imageList.add(imageEntity);
//            }
//            cursor.close();
//        }
//        return imageList;
//    }

//    public static void deleteMBookImages(ContentResolver resolver, String mbookId) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, AdhocMBookImagesNew.MBOOK_RECORDING_ID + "=?", new String[]{mbookId});
//    }

    /**
     * This method will delete the data in the table
     */
//    public static void deleteMbookImages(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_IMAGES_NEW;
//        resolver.delete(uri, null, null);
//    }

    public static void saveMBookImages(Context context, String mbookId, List<ImageEntity> mbookImages) {
        if (mbookImages != null && !mbookImages.isEmpty()) {
            AdhocMBookImagesDAONewRooom mBookImagesDAORoom = GPMSRoomDataBase.getDatabase(context).adhocMBookImagesDAONewRooom();

            for (ImageEntity image : mbookImages) {
                AdhocMBookImagesEntity adhocMBookImagesEntity = new AdhocMBookImagesEntity();
                adhocMBookImagesEntity.setMbookRecordingId(mbookId);
                adhocMBookImagesEntity.setCreatedAt(image.getCreatedAt());
                adhocMBookImagesEntity.setGpsLocation(image.getGpsLocation());
                adhocMBookImagesEntity.setImage(image.getImage());
                mBookImagesDAORoom.saveMBookImages(adhocMBookImagesEntity);
            }

            Log.w("MBookImagesDAO", "MBook Images Saved...");
        }
    }

    public static List<ImageEntity> loadMBookImages(Context context, String mbookId) {
        AdhocMBookImagesDAONewRooom mBookImagesDAORoom = GPMSRoomDataBase.getDatabase(context).adhocMBookImagesDAONewRooom();

        List<AdhocMBookImagesEntity> adhocMBookImagesEntities = mBookImagesDAORoom.loadMBookImages(mbookId);

        List<ImageEntity> imageList = new ArrayList<>();
        for (AdhocMBookImagesEntity entity : adhocMBookImagesEntities) {
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setCreatedAt(entity.getCreatedAt());
            imageEntity.setGpsLocation(entity.getGpsLocation());
            imageEntity.setImage(entity.getImage());
            imageList.add(imageEntity);
        }
        return imageList;
    }

    public static void deleteMbookImages(Context context) {
        AdhocMBookImagesDAONewRooom mBookImagesDAORoom = GPMSRoomDataBase.getDatabase(context).adhocMBookImagesDAONewRooom();
        mBookImagesDAORoom.deleteAllMbookImages();
        Log.w("MBookImagesDAO", "All MBook Images Deleted.");
    }

}
