package com.leadwinner.gpms_upsida.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.MBookImagesNew;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;

/**
 * Created by office999 on 11/08/2016.
 */
public class ClearCacheUtility {

    private static final String TAG = "ClearCacheUtility";

    public static void clearCache(ContentResolver resolver, Context context) throws IOException {
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
//        Cursor cursor;

        //For MBook Recordings and Check measurements
        //For images
//        cursor = resolver.query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
//                new String[]{MBookRecordingNew.REFERENCE_NUMBER}, MBookRecordingNew.SYNC_STATUS + "=?",
//                new String[]{"" + DBUtils.SYNC_SENT_ITEMS}, null);
        List<String> referenceNumberList = gpmsRoomDataBase.mBookRecordingRoomDAONew().getReferenceNumberList(DBUtils.SYNC_SENT_ITEMS);
        if (referenceNumberList != null && !referenceNumberList.isEmpty()) {
            for (String referenceNumber : referenceNumberList) {
                clearSentMBImages(resolver, DBUtils.MBOOK, referenceNumber, context);
            }
        }
        //For records
//        resolver.delete(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
//                MBookRecordingNew.SYNC_STATUS + "=? and " + MBookRecordingNew.CREATED_AT + "<=?",
//                new String[]{"" + DBUtils.SYNC_SENT_ITEMS, "" + getOldDate()});
        gpmsRoomDataBase.mBookRecordingRoomDAONew().deleteOldRecords(DBUtils.SYNC_SENT_ITEMS, getOldDate());

        //For Milestone Inspection
//        cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION,
//                new String[]{MilestoneInspection.REFERENCE_NUMBER}, MilestoneInspection.SYNC_STATUS + "=?",
//                new String[]{"" + DBUtils.SYNC_SENT_ITEMS}, null);
        referenceNumberList = gpmsRoomDataBase.milestoneInspectionDAORoom().getReferenceNumberList(DBUtils.SYNC_SENT_ITEMS);
        if (referenceNumberList != null && !referenceNumberList.isEmpty()) {
            for (String referenceNumber : referenceNumberList) {
                clearSentMBImages(resolver, DBUtils.MILESTONE_INSPECTION, referenceNumber, context);
            }
        }
//        resolver.delete(OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION,
//                MilestoneInspection.SYNC_STATUS + "=? and " + MilestoneInspection.CREATED_AT + "<=?",
//                new String[]{"" + DBUtils.SYNC_SENT_ITEMS, "" + getOldDate()});
        gpmsRoomDataBase.milestoneInspectionDAORoom().deleteOldRecords(DBUtils.SYNC_SENT_ITEMS, getOldDate());
    }

    private static void clearSentMBImages(ContentResolver resolver, int type, String recordId, Context context) throws IOException {
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
        switch (type) {
            case DBUtils.MILESTONE_INSPECTION:
//                Cursor milestoneCursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION_IMAGES,
//                        new String[]{MilestoneInspectionImages.IMAGE_FILE_NAME},
//                        MilestoneInspectionImages.MILESTONE_ID + "=?", new String[]{recordId}, null);
                List<String> imageFileNameList = gpmsRoomDataBase.milestoneInspectionImagesDAORoom().getImageFileName(recordId);
                if (imageFileNameList != null && !imageFileNameList.isEmpty()) {
                    for (String imageFileName : imageFileNameList) {
                        deleteImage(imageFileName, context);
                    }
                }
                break;

            case DBUtils.MBOOK:
                try {
//                    Cursor mbookCursor = resolver.query(OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW,
//                            new String[]{MBookImagesNew.IMAGE}, MBookImagesNew.MBOOK_RECORDING_ID + "=?",
//                            new String[]{recordId}, null);
                    List<String> imageList = gpmsRoomDataBase.mBookImagesDAONewRoom().getImages(recordId);
                    if (imageList != null && !imageList.isEmpty()) {
                        for (String image : imageList) {
                            deleteImage(image, context);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
    }

    private static void deleteImage(String path, Context context) throws IOException {
        boolean isDeleted = false;
        if (path != null && !path.trim().isEmpty()) {
            File file = new File(path);
            if (file.exists()) {
                context.deleteFile(file.getName());
            }
            Log.w(TAG, "path : " + path + "\n delete status : " + isDeleted);
        }
    }

    public static void deleteDirectory(File dir, Context context) throws IOException {
        if (dir.isDirectory()) {
            String[] children = dir.list();
            for (String aChildren : children) {
                Log.w(TAG, "Files : " + aChildren);
                File childEntry = new File(dir, aChildren);
                if (childEntry.isDirectory()) {
                    deleteDirectory(childEntry, context);
                } else {
                    context.deleteFile(childEntry.getName());
                }
            }
        }
        boolean isDeleted = context.deleteFile(dir.getName());
        Log.w(TAG, dir.getPath() + " deleted : " + isDeleted);
    }

    private static long getOldDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, -7);
        return calendar.getTimeInMillis();
    }
}