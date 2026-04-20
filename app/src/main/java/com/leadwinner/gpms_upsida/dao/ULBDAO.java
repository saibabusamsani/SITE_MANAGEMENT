package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ULBDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;


import java.util.List;
import java.util.Map;

/**
 * Created by office999 on 13/05/2016.
 */
public class ULBDAO {

//    public static void saveOrUpdateULB(ContentResolver resolver, List<ULBEntity> ulbList) {
//        Uri uri = OperationsProvider.CONTENT_URI_ULB;
//        for (ULBEntity entity : ulbList) {
//            Cursor cursor = resolver.query(uri, null, ULB.EMP_ULB_DESIGNATION_ID + "=?", new String[]{entity.getEmployeeDesignationId()}, null);
//            if (cursor != null && cursor.getCount() > 0) {
//                resolver.update(uri, ulbToValues(entity), ULB.EMP_ULB_DESIGNATION_ID + "=?", new String[]{entity.getEmployeeDesignationId()});
//                Log.w("ULBDAO", "ULB Updated...");
//            } else {
//                resolver.insert(uri, ulbToValues(entity));
//                Log.w("ULBDAO", "ULB Saved...");
//            }
//            cursor.close();
//        }
//    }
    public static void saveOrUpdateULB(Context context, List<ULBEntity> ulbList) {
        ULBDAORoom ulbdaoRoom = GPMSRoomDataBase.getDatabase(context).ulbdaoRoom();
        for (ULBEntity entity : ulbList) {
            int count = ulbdaoRoom.countByEmpUlbDesignationId(entity.getEmployeeDesignationId());
            if (count > 0) {
                ulbdaoRoom.update(entity); // Update the existing entity
                Log.w("ULBDAO", "ULB Updated...");
            } else {
                ulbdaoRoom.insert(entity); // Insert new entity
                Log.w("ULBDAO", "ULB Saved...");
            }
        }
    }

//    public static void saveOrUpdateNoOfWorks(ContentResolver resolver, Map<String, Integer> totalWorks) {
//        Uri uri = OperationsProvider.CONTENT_URI_ULB;
//        for (Map.Entry<String, Integer> entry : totalWorks.entrySet()) {
//            Cursor cursor = resolver.query(uri, null, ULB.EMP_ULB_DESIGNATION_ID + "=?", new String[]{entry.getKey()}, null);
//            if (cursor != null && cursor.getCount() > 0) {
//                resolver.update(uri, noOfWorksToValues(entry.getValue()), ULB.EMP_ULB_DESIGNATION_ID + "=?", new String[]{entry.getKey()});
//
//            } else {
//                resolver.insert(uri, noOfWorksToValues(entry.getValue()));
//
//            }
//            cursor.close();
//        }
//
//    }

    public static void saveOrUpdateNoOfWorks(Context context, Map<String, Integer> totalWorks) {
        ULBDAORoom ulbdaoRoom = GPMSRoomDataBase.getDatabase(context).ulbdaoRoom();

        for (Map.Entry<String, Integer> entry : totalWorks.entrySet()) {
            String designationId = entry.getKey();
            int totalWorkCount = entry.getValue();

            // Check if the record exists
            int count = ulbdaoRoom.countByEmpUlbDesignationId(designationId);

            // Create ULBEntity instance
//            ULBEntity entity = new ULBEntity();
//            entity.setEmployeeDesignationId(designationId);
//            entity.setTotalWorks(totalWorkCount);

            if (count > 0) {
                // Update existing record
                ulbdaoRoom.updateTotalWorkCount(totalWorkCount,designationId);
                Log.w("ULBDAO", "Updated NoOfWorks for designation: " + designationId);
            }
//            else {
//                // Insert new record
//                ulbdaoRoom.insert(entity);
//                Log.w("ULBDAO", "Inserted NoOfWorks for designation: " + designationId);
//            }
        }
    }

//    private static ContentValues noOfWorksToValues(Integer value) {
//        ContentValues values = new ContentValues();
//        values.put(ULB.TOTAL_WORKS, value);
//        return values;
//    }

//    private static ContentValues ulbToValues(ULBEntity entity) {
//        ContentValues values = new ContentValues();
//        values.put(ULB.EMP_ULB_DESIGNATION_ID, entity.getEmployeeDesignationId());
//        values.put(ULB.EMP_ID, entity.getEmployeeId());
//        values.put(ULB.DESIGNATION_ID, entity.getDesignationId());
//        values.put(ULB.DESIGNATION_NAME, entity.getDesignationName());
//        values.put(ULB.DESIGNATION_ACRONY, entity.getDesignationAcronym());
//        values.put(ULB.ULB_CODE, entity.getUlbCode());
//        values.put(ULB.ULB_GRADE_ID, entity.getUlbGradeId());
//        values.put(ULB.ULB_GRADE_NAME, entity.getUlbGradeName());
//        values.put(ULB.ULB_MAGNITUDE, entity.getUlbMagnitude());
//        values.put(ULB.ULB_NAME, entity.getUlbName());
//        values.put(ULB.DISTRICT_NAME, entity.getDistrictName());
//        values.put(ULB.NO_OF_WORKS_IN_PROGRESS, entity.getNoOfWorksInProgress());
//        values.put(ULB.TOTAL_WORKS, entity.getTotalWorks());
//        if (entity.isActiveStatus()) {
//            values.put(ULB.ACTIVE_STATUS, Utils.AUTH_SUCCESS);
//        } else {
//            values.put(ULB.ACTIVE_STATUS, Utils.AUTH_FAILURE);
//        }
//        values.put(ULB.FROM_DATE, entity.getFromDate());
//        values.put(ULB.TO_DATE, entity.getToDate());
//        values.put(ULB.LATITUDE, entity.getLatitude());
//        values.put(ULB.LONGITUDE, entity.getLongitude());
//        values.put(ULB.BOUNDARY_LATLNG, entity.getBoundaryLatLng());
//        return values;
//    }

    public static List<ULBEntity> loadAllULBs(Context context) {
        ULBDAORoom ulbdaoRoom = GPMSRoomDataBase.getDatabase(context).ulbdaoRoom();
        return ulbdaoRoom.loadAllULBs();
    }


//    public static List<ULBEntity> loadAllULBs(Cursor cursor) {
//        if (cursor == null && cursor.getCount() == 0) {
//            return Collections.emptyList();
//        }
//        List<ULBEntity> ulbsList = new ArrayList<>(cursor.getCount());
//        while (cursor.moveToNext()) {
//            ULBEntity entity = new ULBEntity();
//            entity.setEmployeeDesignationId(cursor.getString(cursor.getColumnIndex(ULB.EMP_ULB_DESIGNATION_ID)));
//            entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(ULB.EMP_ID)));
//            entity.setUlbName(cursor.getString(cursor.getColumnIndex(ULB.ULB_NAME)));
//            entity.setUlbCode(cursor.getString(cursor.getColumnIndex(ULB.ULB_CODE)));
//            entity.setDistrictName(cursor.getString(cursor.getColumnIndex(ULB.DISTRICT_NAME)));
//            entity.setNoOfWorksInProgress(cursor.getInt(cursor.getColumnIndex(ULB.NO_OF_WORKS_IN_PROGRESS)));
//            entity.setTotalWorks(cursor.getInt(cursor.getColumnIndex(ULB.TOTAL_WORKS)));
//            entity.setUlbGradeId(cursor.getInt(cursor.getColumnIndex(ULB.ULB_GRADE_ID)));
//            entity.setUlbName(cursor.getString(cursor.getColumnIndex(ULB.ULB_NAME)));
//            entity.setUlbMagnitude(cursor.getString(cursor.getColumnIndex(ULB.ULB_MAGNITUDE)));
//            entity.setDesignationId(cursor.getInt(cursor.getColumnIndex(ULB.DESIGNATION_ID)));
//            entity.setDesignationName(cursor.getString(cursor.getColumnIndex(ULB.DESIGNATION_NAME)));
//            entity.setDesignationAcronym(cursor.getString(cursor.getColumnIndex(ULB.DESIGNATION_ACRONY)));
//            entity.setActiveStatus(DBUtils.getBooleanField(cursor, ULB.ACTIVE_STATUS));
//            entity.setFromDate(cursor.getLong(cursor.getColumnIndex(ULB.FROM_DATE)));
//            entity.setToDate(cursor.getLong(cursor.getColumnIndex(ULB.TO_DATE)));
//            entity.setLatitude(cursor.getString(cursor.getColumnIndex(ULB.LATITUDE)));
//            entity.setLongitude(cursor.getString(cursor.getColumnIndex(ULB.LONGITUDE)));
//            entity.setBoundaryLatLng(cursor.getString(cursor.getColumnIndex(ULB.BOUNDARY_LATLNG)));
//
//            ulbsList.add(entity);
//        }
//        cursor.close();
//        return ulbsList;
//    }

//    public static ULBEntity getULBName(String ULBId, ContentResolver resolver) {
//        ULBEntity entity = null;
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null,
//                ULB.ULB_CODE + "=?", new String[]{ULBId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            entity = new ULBEntity();
//            entity.setUlbMagnitude(cursor.getString(cursor.getColumnIndex(ULB.ULB_MAGNITUDE)));
//            entity.setUlbName(cursor.getString(cursor.getColumnIndex(ULB.ULB_NAME)));
//            entity.setLatitude(cursor.getString(cursor.getColumnIndex(ULB.LATITUDE)));
//            entity.setLongitude(cursor.getString(cursor.getColumnIndex(ULB.LONGITUDE)));
//        }
//        cursor.close();
//        return entity;
//    }

    public static ULBEntity getULBName(String ulbId, Context context) {

        ULBDAORoom ulbdaoRoom = GPMSRoomDataBase.getDatabase(context).ulbdaoRoom();

        return ulbdaoRoom.getULBByCode(ulbId);
    }

    /**
     * This method will delete the data in the tabel
     */

    public static void deleteULB(Context context) {
        ULBDAORoom ulbdaoRoom = GPMSRoomDataBase.getDatabase(context).ulbdaoRoom();

        ulbdaoRoom.deleteAll();
        Log.w("ULBDAO", "All ULB records deleted.");
    }
//    public static void deleteULB(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_ULB;
//        resolver.delete(uri, null, null);
//    }



}
