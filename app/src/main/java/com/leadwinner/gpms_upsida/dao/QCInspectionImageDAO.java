package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionImageDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionImageEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 21/05/2016.
 */
class QCInspectionImageDAO {

//    public static void saveInspectionImage(ContentResolver resolver, String inspectionId, List<ImageEntity> inspectionImages) {
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION_IMAGE;
//        if (inspectionImages != null && !inspectionImages.isEmpty()) {
//            for (ImageEntity image : inspectionImages) {
//                ContentValues values = new ContentValues();
//                values.put(QCInspectionImage.INSPECTION_ID, inspectionId);
//                values.put(QCInspectionImage.CREATED_AT, image.getCreatedAt());
//                values.put(QCInspectionImage.GPS_LOCATION, image.getGpsLocation());
//                values.put(QCInspectionImage.IMAGE, image.getImage());
//
//                resolver.insert(uri, values);
//            }
//        }
//    }

//    public static List<ImageEntity> loadInspectionImage(ContentResolver resolver, String inspectionId) {
//        List<ImageEntity> imageList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_QC_INSPECTION_IMAGE;
//        try {
//            Cursor cursor = resolver.query(uri, null, QCInspectionImage.INSPECTION_ID + "=?", new String[]{inspectionId}, null);
//            if (cursor != null && cursor.getCount() > 0) {
//                while (cursor.moveToNext()) {
//                    ImageEntity imageEntity = new ImageEntity();
//                    imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(QCInspectionImage.CREATED_AT)));
//                    imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(QCInspectionImage.GPS_LOCATION)));
//                    imageEntity.setImage(cursor.getString(cursor.getColumnIndex(QCInspectionImage.IMAGE)));
//
//                    imageList.add(imageEntity);
//                }
//                cursor.close();
//            }
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//        return imageList;
//    }

    public static void saveQCInspectionImage(Context context, String inspectionId, List<ImageEntity> inspectionImages) {
        QCInspectionImageDAORoom qcInspectionDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionImageDAORoom();
        if (inspectionImages != null && !inspectionImages.isEmpty()) {
            for (ImageEntity image : inspectionImages) {
                QCInspectionImageEntity qcInspectionImageEntity = new QCInspectionImageEntity();
                qcInspectionImageEntity.setInspectionId(inspectionId);
                qcInspectionImageEntity.setCreatedAt(image.getCreatedAt());
                qcInspectionImageEntity.setGpsLocation(image.getGpsAddress());
                qcInspectionImageEntity.setImage(image.getImage());
                qcInspectionDAORoom.saveQCInspectionImage(qcInspectionImageEntity);
            }
        }
    }

    public static List<QCInspectionImageEntity> loadInspectionImagesByInspection(Context context, String inspectionId) {
        QCInspectionImageDAORoom qcInspectionImageDAORoom = GPMSRoomDataBase.getDatabase(context).qcInspectionImageDAORoom();
        return qcInspectionImageDAORoom.loadQCInspectionImage(inspectionId);
    }

    public static List<ImageEntity> loadQCInspectionImage(Context context, String inspectionId) {

        List<QCInspectionImageEntity> inspectionImageEntities = loadInspectionImagesByInspection(context, inspectionId);

        List<ImageEntity> imageEntities = new ArrayList<>();
        for (QCInspectionImageEntity qcInspectionImageEntity : inspectionImageEntities) {
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setCreatedAt(qcInspectionImageEntity.getCreatedAt());
            imageEntity.setGpsLocation(qcInspectionImageEntity.getGpsLocation());
            imageEntity.setImage(qcInspectionImageEntity.getImage());
            imageEntities.add(imageEntity);
        }

        return imageEntities;
    }



}
