package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.util.ArrayList;
import java.util.List;

public class FieldReportImagesDAO {

    public static void saveInceptionImages(ContentResolver resolver, String imageRefNumber, List<ImageEntity> imageFileNames) {
        Uri uri = OperationsProvider.CONTENT_URI_FIELD_REPORT_IMAGES;
        if (imageFileNames!=null){
            for (int i = 0; i < imageFileNames.size(); i++) {
            ContentValues values = new ContentValues();
            values.put(FieldReportImages.IMAGE_IDENTIFICATION_REF_NUMBER, imageRefNumber);
            values.put(FieldReportImages.IMAGE_CREATEDAT, imageFileNames.get(i).getCreatedAt());
            values.put(FieldReportImages.IMAGE_GPSLOCATION, imageFileNames.get(i).getGpsLocation());
            values.put(FieldReportImages.IMAGE_GPSADDRESS, imageFileNames.get(i).getGpsAddress());
            values.put(FieldReportImages.IMAGE_IMAGE, imageFileNames.get(i).getImage());
            values.put(FieldReportImages.IMAGE_EMPLOYEEID, imageFileNames.get(i).getEmployeeId());
            resolver.insert(uri, values);
        }
        }
    }

    public static List<ImageEntity> getImages(ContentResolver resolver, String imageIdentificationReferenceNumber) {
        List<ImageEntity> imagesList = new ArrayList<>();
        Uri uri = OperationsProvider.CONTENT_URI_FIELD_REPORT_IMAGES;
        try {
            Cursor cursor = resolver.query(uri, null, FieldReportImages.IMAGE_IDENTIFICATION_REF_NUMBER + "=?",
                    new String[]{imageIdentificationReferenceNumber}, null);

            while (cursor.moveToNext()) {
                ImageEntity imageEntity = new ImageEntity();
                imageEntity.setImage(cursor.getString(cursor.getColumnIndex(FieldReportImages.IMAGE_IMAGE)));
                imageEntity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(FieldReportImages.IMAGE_CREATEDAT)));
                imageEntity.setGpsLocation(cursor.getString(cursor.getColumnIndex(FieldReportImages.IMAGE_GPSLOCATION)));
                imageEntity.setGpsAddress(cursor.getString(cursor.getColumnIndex(FieldReportImages.IMAGE_GPSADDRESS)));
                imageEntity.setEmployeeId(cursor.getString(cursor.getColumnIndex(FieldReportImages.IMAGE_EMPLOYEEID)));
                imagesList.add(imageEntity);
            }
            cursor.close();
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return imagesList;
    }

    public static void deleteImages(ContentResolver contentResolver, String imageId) {
        Uri uri = OperationsProvider.CONTENT_URI_FIELD_REPORT_IMAGES;
        contentResolver.delete(uri, FieldReportImages.IMAGE_IDENTIFICATION_REF_NUMBER + "=?", new String[]{imageId});
    }


}

