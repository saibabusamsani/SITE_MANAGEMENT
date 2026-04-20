package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionImagesDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionImagesEntity;

import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
public class MilestoneInspectionImagesDAO {

//    public static void saveMilestoneInspectionImages(ContentResolver resolver, String milestoneId,
//                                                     List<String> imageList, int type) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_IMAGES;
//        if (imageList != null && !imageList.isEmpty()) {
//            for (String image : imageList) {
//                ContentValues values = new ContentValues();
//                values.put(MilestoneInspectionImages.MILESTONE_ID, milestoneId);
//                values.put(MilestoneInspectionImages.IMAGE_FILE_NAME, image);
//                values.put(MilestoneInspectionImages.IMAGE_TYPE, type);
//
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<String> loadMilestoneInspectionImages(ContentResolver resolver,
//                                                             String milestoneId, int type) {
//        List<String> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_IMAGES;
//        Cursor cursor = resolver.query(uri, new String[]{MilestoneInspectionImages.IMAGE_FILE_NAME},
//                MilestoneInspectionImages.MILESTONE_ID + "=? and " + MilestoneInspectionImages.IMAGE_TYPE + "=?",
//                new String[]{milestoneId, "" + type}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                imageList.add(cursor.getString(cursor.getColumnIndex(MilestoneInspectionImages.IMAGE_FILE_NAME)));
//            }
//            cursor.close();
//        }
//        return imageList;
//    }

    /**
     * This method will delete the data in the tabel
     */
//    public static void deleteMilestoneInspectionImages(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_IMAGES;
//        resolver.delete(uri, null, null);
//    }


    public static void saveMilestoneInspectionImages(Context context, String milestoneId, List<String> imageList, int type) {
        MilestoneInspectionImagesDAORoom milestoneInspectionDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneInspectionImagesDAORoom();
        if (imageList != null && !imageList.isEmpty()) {
            for (String image : imageList) {
                MilestoneInspectionImagesEntity imageEntity = new MilestoneInspectionImagesEntity();
                imageEntity.setMilestoneId(milestoneId);
                imageEntity.setImageFileName(image);
                imageEntity.setImageType(type);
                milestoneInspectionDAORoom.saveMilestoneInspectionImages(imageEntity);
            }
        }
    }

    public static List<String> loadMilestoneInspectionImages(Context context, String milestoneId, int type) {
        MilestoneInspectionImagesDAORoom milestoneInspectionImagesDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneInspectionImagesDAORoom();
        return milestoneInspectionImagesDAORoom.getMilestoneInspectionImagesByType(milestoneId, type);
    }

    public static void deleteMilestoneInspectionImages(Context context) {
        MilestoneInspectionImagesDAORoom milestoneInspectionImagesDAORoom = GPMSRoomDataBase.getDatabase(context).milestoneInspectionImagesDAORoom();
        milestoneInspectionImagesDAORoom.deleteAllMilestoneInspectionImages();
    }

}
