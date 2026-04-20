package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.Log;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DbBitmapUtility;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InceptionImagesDAO {
    public static void saveInceptionImages(ContentResolver resolver, String imageRefNumber, List<String> imageFileNames,boolean isFromSync) {
        Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_IMAGES;
        try {
            Log.i("imagesSync", "1212"+imageFileNames.size());
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        List<ContentValues> contentValues=new ArrayList<>();
        for (int i = 0; i < imageFileNames.size(); i++) {
            ContentValues values = new ContentValues();
            if (isFromSync){
//                String encodedURL = Utils.convertUrlToBase64(HttpHelper.IMAGE_URL+imageFileNames.get(i));

                values.put(InceptionImages.IMAGE_FILE_NAME, imageFileNames.get(i));
                values.put(InceptionImages.IMAGE_IDENTIFICATION_REF_NUMBER, imageRefNumber);
                try {
                    values.put(InceptionImages.IMAGE_FILE_NAME_IN_STORAGE, DbBitmapUtility.storeImage(Utils.convertUrlToBitmap(HttpHelper.IMAGE_URL+imageFileNames.get(i)),imageFileNames.get(i),GPMSApplication.getAct()));
                }catch (Exception e){
                    Log.e(Utils.EXCEPTION,e.toString());
                    values.put(InceptionImages.IMAGE_FILE_NAME_IN_STORAGE,"");

                }
                Log.i("imagesSync", "1212");

            }else {
                Log.i("imagesSync", "1313");
                values.put(InceptionImages.IMAGE_FILE_NAME, imageFileNames.get(i));
                values.put(InceptionImages.IMAGE_IDENTIFICATION_REF_NUMBER, imageRefNumber);
                try {
                    String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss.SSS").format(new Date());
                    values.put(InceptionImages.IMAGE_FILE_NAME_IN_STORAGE, DbBitmapUtility.storeImage(Utils.convertBase64ToBitmap(imageFileNames.get(i)),timeStamp,GPMSApplication.getAct()));
                }catch (Exception e){
                    Log.e(Utils.EXCEPTION,e.toString());
                    values.put(InceptionImages.IMAGE_FILE_NAME_IN_STORAGE,"");

                }

            }
            contentValues.add(values);
        }
        ContentValues[] values = contentValues.toArray(new ContentValues[contentValues.size()]);
        resolver.bulkInsert(uri, values);

    }

//    public static List<String> getImages(ContentResolver resolver, String imageIdentificationReferenceNumber) {
//        List<String> imagesList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_IMAGES;
//        try
//        {
//            Cursor cursor = resolver.query(uri, null, InceptionImages.IMAGE_IDENTIFICATION_REF_NUMBER + "=?",
//                    new String[]{imageIdentificationReferenceNumber}, null);
//
//            while (cursor.moveToNext()) {
//                String imagename=cursor.getString(cursor.getColumnIndex(InceptionImages.IMAGE_FILE_NAME));
//                imagesList.add(imagename);
//
//            }
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//
//        Log.i("INCPSubmission","1234567890");
//
//        return imagesList;
//    }

    public static List<String> getImages(Context context, String imageIdentificationReferenceNumber) {

        List<String> imagesList = new ArrayList<>();
        try {
            imagesList = GPMSRoomDataBase.getDatabase(context).inceptionImagesDAO().getImageFileNames(imageIdentificationReferenceNumber);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Log.i("INCPSubmission", "1234567890");

        return imagesList;
    }

//    public static List<String> getImagesFromStorage(ContentResolver resolver, String imageIdentificationReferenceNumber) {
//        List<String> imagesList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_IMAGES;
//        Log.i("INCPSubmission","123456789");
//
//        Cursor cursor = resolver.query(uri, null, InceptionImages.IMAGE_IDENTIFICATION_REF_NUMBER + "=?",
//                new String[]{imageIdentificationReferenceNumber}, null);
//        while (cursor.moveToNext()) {
//            String imagename=cursor.getString(cursor.getColumnIndex(InceptionImages.IMAGE_FILE_NAME_IN_STORAGE));
//            imagesList.add(imagename);
//            try {
//                Log.i("IMAGE_IN_STORAGE",""+cursor.getString(cursor.getColumnIndex(InceptionImages.IMAGE_FILE_NAME_IN_STORAGE)));
//            }catch (Exception e){
//                Log.e(Utils.EXCEPTION,e.toString());
//
//            }
//        }
//        cursor.close();
//        Log.i("INCPSubmission","1234567890");
//
//        return imagesList;
//    }

//    public static void deleteImages(ContentResolver contentResolver, String imageId) {
//        Log.i("INCPSubmission","12345678901");
//
//        Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_IMAGES;
//        contentResolver.delete(uri, InceptionImages.IMAGE_IDENTIFICATION_REF_NUMBER + "=?", new String[]{imageId});
//    }

    public static void deleteImages(Context context, String imageId) {

        try {
            GPMSRoomDataBase.getDatabase(context).inceptionImagesDAO().getImagesByReferenceNumber(imageId);
        } catch (Exception e) {
            Log.e("INCPSubmission", "Error deleting images: " + e.getMessage());
        }
    }

}

