package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class InceptionLocationDAO {

    public static void saveLocations(Context context, String referenceNumber, List<InceptionLocationEntity> locations, boolean isFromSync) {
        if (locations == null || locations.isEmpty()) {
            return;
        }

        List<InceptionLocationRoomEntity> locationList = new ArrayList<>();

        for (InceptionLocationEntity locationEntity : locations) {
            InceptionLocationRoomEntity location = new InceptionLocationRoomEntity();
            location.setGpsLocation(locationEntity.getGpsLocation());
            location.setCreatedAt(locationEntity.getCreatedAt());
            location.setAccuracy(String.valueOf(locationEntity.getAccuracy()));
            location.setSequence(locationEntity.getSequence());
            String imageRefNumber = ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_LOCATION);
            location.setImageIdentificationReferenceNumber(imageRefNumber);

            if (isFromSync) {
                location.setReferenceNumber(locationEntity.getWinCode());
            } else {
                location.setReferenceNumber(referenceNumber);
            }

            locationList.add(location);

            // Uncomment and implement saving images if required
            // InceptionImagesDAO.saveInceptionImages(context, imageRefNumber, locationEntity.getImageFileNames(), isFromSync);
        }

        GPMSRoomDataBase.getDatabase(context).inceptionLocationDAO().insertAll(locationList);
    }

//    public static List<InceptionLocationEntity> getLocations(ContentResolver resolver, String recordID) {
//        List<InceptionLocationEntity> inceptionLocationEntityList = new ArrayList<>();
//        Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_LOCATION;
//
//        Cursor cursor = resolver.query(uri, null, InceptionLocation.REFERENCE_NUMBER + "=?", new String[]{""+recordID}, null);
//        Log.i("INCPSubmission","12345");
//
//        while (cursor.moveToNext()) {
//            InceptionLocationEntity entity = new InceptionLocationEntity();
//            entity.setReferenceNumber(cursor.getString(cursor.getColumnIndex(InceptionLocation.REFERENCE_NUMBER)));
//            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(InceptionLocation.GPS_LOCATION)));
//            entity.setImageIdentificationReferenceNumber(cursor.getString(cursor.getColumnIndex(InceptionLocation.IMAGE_IDENTIFICATION_REF_NUMBER)));
//            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(InceptionLocation.CREATED_AT)));
//            entity.setAccuracy(cursor.getFloat(cursor.getColumnIndex(InceptionLocation.ACCURACY)));
//            entity.setSequence(cursor.getInt(cursor.getColumnIndex(InceptionLocation.SEQUENCE)));
////            entity.setImageFileNames(InceptionImagesDAO.getImages(resolver,entity.getImageIdentificationReferenceNumber()));
//            inceptionLocationEntityList.add(entity);
//        }
//        cursor.close();
//        Log.i("INCPSubmission","123456");
//
//        return inceptionLocationEntityList;
//    }

    public static List<InceptionLocationEntity> getLocations(Context context, String recordID) {


        // Fetch locations from Room
        List<InceptionLocationRoomEntity> locations = GPMSRoomDataBase.getDatabase(context).inceptionLocationDAO().getLocationsByReferenceNumber(recordID);

        // Convert to `InceptionLocationEntity` if needed
        List<InceptionLocationEntity> inceptionLocationEntityList = new ArrayList<>();
        for (InceptionLocationRoomEntity location : locations) {
            InceptionLocationEntity entity = new InceptionLocationEntity();
            entity.setReferenceNumber(location.getReferenceNumber());
            entity.setGpsLocation(location.getGpsLocation());
            entity.setImageIdentificationReferenceNumber(location.getImageIdentificationReferenceNumber());
            entity.setCreatedAt(location.getCreatedAt());
            entity.setAccuracy(Float.parseFloat(location.getAccuracy())); // Assuming accuracy is a String in Room
            entity.setSequence(location.getSequence());

            // Uncomment if InceptionImagesDAO needs to be implemented for images
            // entity.setImageFileNames(InceptionImagesDAO.getImages(context, entity.getImageIdentificationReferenceNumber()));

            inceptionLocationEntityList.add(entity);
        }

        return inceptionLocationEntityList;
    }

//    public static void deleteLocations(ContentResolver contentResolver, String referenceNumber) {
//        Log.i("INCPSubmission","1234567");
//
//        Cursor cursor = contentResolver.query(OperationsProvider.CONTENT_URI_INCEPTION_LOCATION,
//                null, InceptionLocation.REFERENCE_NUMBER + "=?",
//                new String[]{referenceNumber}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                String imageId = cursor.getString(cursor.getColumnIndex(InceptionLocation.IMAGE_IDENTIFICATION_REF_NUMBER));
//                InceptionImagesDAO.deleteImages(contentResolver, imageId);
//
//            }
//        }
//        Log.i("INCPSubmission","12345678");
//
//        contentResolver.delete(OperationsProvider.CONTENT_URI_INCEPTION_LOCATION,
//                InceptionLocation.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//    }

    public static void deleteLocations(Context context, String referenceNumber) {
        Log.i("INCPSubmission", "1234567");


        // Retrieve image reference numbers
        List<String> imageIds = GPMSRoomDataBase.getDatabase(context).inceptionLocationDAO().getImageReferenceNumbers(referenceNumber);

        // Delete associated images
        for (String imageId : imageIds) {
            InceptionImagesDAO.deleteImages(context, imageId); // Update this method to use Room if needed
        }

        Log.i("INCPSubmission", "12345678");

        // Delete locations
        GPMSRoomDataBase.getDatabase(context).inceptionLocationDAO().deleteByReferenceNumber(referenceNumber);
    }


//    public static void updateInception(ContentResolver contentResolver, String referenceNumber, WorkInceptionEntity entity) {
//        Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_LOCATION;
//        Log.i("INCPSubmission","123"+referenceNumber);
//
//        ContentValues values = new ContentValues();
//        if (entity.getWinCode()!=null)values.put(InceptionLocation.REFERENCE_NUMBER, entity.getWinCode());
//
//     try {
//         contentResolver.update(uri, values,
//                 InceptionLocation.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//     }catch (Exception e){
//         Log.e(Utils.EXCEPTION,e.toString());
//     }
//        Log.i("INCPSubmission","1234");
//    }

    public static void updateInception(Context context, String referenceNumber, WorkInceptionEntity entity) {


        if (entity.getWinCode() != null) {
            try {
                GPMSRoomDataBase.getDatabase(context).inceptionLocationDAO().updateReferenceNumber(referenceNumber, entity.getWinCode());
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }

        Log.i("INCPSubmission", "1234");
    }

}
