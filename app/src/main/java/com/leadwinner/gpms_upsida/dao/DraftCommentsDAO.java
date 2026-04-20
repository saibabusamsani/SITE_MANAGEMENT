package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DraftCommentsDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Lopamudra on 8/05/2018.
 */

public class DraftCommentsDAO {

    public static void saveComments(Context context, String measurementId,
                                    List<DraftCommentsEntity> commentsList) {
      DraftCommentsDAORoom draftCommentsDAORoom= GPMSRoomDataBase.getDatabase(context).draftCommentsDAORoom();
//        Uri uri = OperationsProvider.CONTENT_URI_DRAFT_COMMENTS;
        if (commentsList != null && !commentsList.isEmpty()) {
            for (DraftCommentsEntity entity : commentsList) {
                 entity.setMeasurementId(measurementId);
                 draftCommentsDAORoom.insert(entity);
//                resolver.insert(uri, commentsToValues(entity, measurementId));
            }
            Log.w("draft","comments added new");
        }
    }

    public static void saveSingleComment(Context context, String measurementId,
                                         DraftCommentsEntity comments) {
//        Uri uri = OperationsProvider.CONTENT_URI_DRAFT_COMMENTS;
        DraftCommentsDAORoom draftCommentsDAORoom= GPMSRoomDataBase.getDatabase(context).draftCommentsDAORoom();

        if (comments != null) {
            comments.setMeasurementId(measurementId);
            draftCommentsDAORoom.insert(comments);
//            resolver.insert(uri, commentsToValues(comments, measurementId));

            Log.w("PartialMeasurementDAO", "Partial Deviation Saved...");
        }
    }

//    private static ContentValues commentsToValues(DraftCommentsEntity entity, String measurementId) {
//        ContentValues values = new ContentValues();
//
//        values.put(DraftComments.MB_REFERENCE_NUMBER, entity.getMbReferenceNumber());
//
//        values.put(DraftComments.MEASUREMENT_ID, measurementId);
//        values.put(DraftComments.ID, entity.getId());
//        values.put(DraftComments.CREATED_BY, entity.getCreatedBy());
//        values.put(DraftComments.EMPLOYEE_NAME, entity.getEmployeeName());
//        values.put(DraftComments.DESIGNATION_NAME, entity.getDesignationName());
//        values.put(DraftComments.CREATED_AT, entity.getCreatedAt());
//        values.put(DraftComments.COMMENTS, entity.getComment());
//        values.put(DraftComments.MB_RECORD_BOQ_MEASUREMENT_ID, entity.getMbRecordBOQMeasurementId());
//
//        return values;
//    }


    public static List<DraftCommentsEntity> loadComments(Context context, String measurementId) {
        DraftCommentsDAORoom draftCommentsDAORoom= GPMSRoomDataBase.getDatabase(context).draftCommentsDAORoom();
//        Uri uri = OperationsProvider.CONTENT_URI_DRAFT_COMMENTS;
//        Cursor cursor = resolver.query(uri, null, DraftComments.MEASUREMENT_ID + "=?",
//                new String[]{measurementId}, null);
//
//        if (cursor != null && cursor.getCount() > 0) {
//            commentsList = new ArrayList<>();
//            while (cursor.moveToNext()) {
//                DraftCommentsEntity entity = new DraftCommentsEntity();
//                //    entity.setId(cursor.getString(cursor.getColumnIndex(DraftComments.ID)));
//                //  entity.setMbRecordBOQMeasurementId(cursor.getString(cursor.getColumnIndex(DraftComments.MB_RECORD_BOQ_MEASUREMENT_ID)));
//                entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(DraftComments.CREATED_AT)));
//                entity.setComment(cursor.getString(cursor.getColumnIndex(DraftComments.COMMENTS)));
//                entity.setMbReferenceNumber(cursor.getString(cursor.getColumnIndex(DraftComments.MB_REFERENCE_NUMBER)));
//                //entity.setMeasurementId(cursor.getString(cursor.getColumnIndex(DraftComments.MEASUREMENT_ID)));
//                entity.setCreatedBy(cursor.getString(cursor.getColumnIndex(DraftComments.CREATED_BY)));
//                entity.setDesignationName(cursor.getString(cursor.getColumnIndex(DraftComments.DESIGNATION_NAME)));
//                entity.setEmployeeName(cursor.getString(cursor.getColumnIndex(DraftComments.EMPLOYEE_NAME)));
//                //entity.setReplay(cursor.getString(cursor.getColumnIndex(DraftComments.R)));
//
//                commentsList.add(entity);
//            }
//            cursor.close();
//        }
        return  draftCommentsDAORoom.loadComments(measurementId);
    }

    public static void deleteComments(Context context, String measurementId) {
        DraftCommentsDAORoom draftCommentsDAORoom= GPMSRoomDataBase.getDatabase(context).draftCommentsDAORoom();
        draftCommentsDAORoom.deleteComments(measurementId);


    }
}
