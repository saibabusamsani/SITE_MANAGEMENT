package com.leadwinner.gpms_upsida.dao;


import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FunctionariesDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionaryRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class FunctionariesDAO {

//    public static void saveFunctionaries(ContentResolver resolver, List<FunctionariesEntity> functionariesList,long syncTime) {
//        Uri uri = OperationsProvider.CONTENT_URI_FUNCTIONARIES;
//
//        if (syncTime == 0) {
//            List<ContentValues> valuesArray = new ArrayList<>();
//            for (FunctionariesEntity entity : functionariesList) {
//                ContentValues values = functionariesToValues(entity);
//                valuesArray.add(values);
//
//            }
//            ContentValues[] values = valuesArray.toArray(new ContentValues[functionariesList.size()]);
//            resolver.bulkInsert(uri, values);
//
//            Log.w("FunctionariesDAO", "Functionaries Saved...");
//        } else {
//            for (FunctionariesEntity entity : functionariesList) {
//                Cursor cursor = resolver.query(uri, null, Functionaries.EMPLOYEE_ID + "=?", new String[]{entity.getId()}, null);
//                if (cursor != null && cursor.getCount() > 0) {
//                    resolver.update(uri, functionariesToValues(entity), Functionaries.EMPLOYEE_ID + "=?", new String[]{entity.getId()});
//                    Log.w("districtListDAO", "District Updated...");
//                } else {
//                    resolver.insert(uri, functionariesToValues(entity));
//                    Log.w("districtListDAO", "District Saved..."+ functionariesList.size());
//                }
//                assert cursor != null;
//                cursor.close();
//            }
//        }
//
//    }

    public static void saveFunctionaries(Context context, List<FunctionariesEntity> functionariesList, long syncTime) {
        FunctionariesDAORoom dao = GPMSRoomDataBase.getDatabase(context).functionariesDAORoom();

        if (syncTime == 0) {
            List<FunctionaryRoomEntity> functionaryRoomEntities = new ArrayList<>();
            for (FunctionariesEntity entity : functionariesList) {
                functionaryRoomEntities.add(functionariesToValues(entity));
            }
            dao.insertAll(functionaryRoomEntities);
            Log.w("FunctionariesDAO", "Functionaries Saved...");
        } else {
            for (FunctionariesEntity entity : functionariesList) {
                dao.insert(functionariesToValues(entity));
                Log.w("FunctionariesDAO", "Functionary Updated or Saved...");
            }
        }
    }

    private static FunctionaryRoomEntity functionariesToValues(FunctionariesEntity entity) {
        FunctionaryRoomEntity values = new FunctionaryRoomEntity();
        values.setEmployeeId(entity.getId());
        values.setFirstName(entity.getEmployeeName());
//        values.setLastName(Functionaries.LAST_NAME, entity.getLastName());
        values.setDesignation(entity.getDesignation());
        values.setPhoneNumber(entity.getPhoneNumber());
        return values;
    }


    public static FunctionariesEntity getFunctionaries(Context context, String empId) {
        FunctionaryRoomEntity functionaryRoomEntity = GPMSRoomDataBase.getDatabase(context).functionariesDAORoom().getFunctionaryById(empId);
        FunctionariesEntity entity = getFunctionariesEntity(functionaryRoomEntity);
        return entity;
    }

    private static FunctionariesEntity getFunctionariesEntity(FunctionaryRoomEntity functionaryRoomEntity) {
        FunctionariesEntity entity = new FunctionariesEntity();
        entity.setId(functionaryRoomEntity.getEmployeeId());
        entity.setEmployeeName(functionaryRoomEntity.getFirstName());
        entity.setDesignation(functionaryRoomEntity.getDesignation());
        entity.setPhoneNumber(functionaryRoomEntity.getPhoneNumber());
        return entity;
    }

//    public static FunctionariesEntity getFunctionaries(ContentResolver resolver, String empId) {
//        Uri uri = OperationsProvider.CONTENT_URI_FUNCTIONARIES;
//        //List<FunctionariesEntity> functionariesList = new ArrayList<>();
//        FunctionariesEntity entity = new FunctionariesEntity();
//        Cursor cursor = resolver.query(uri, null, Functionaries.EMPLOYEE_ID + "=?", new String[]{empId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//
//                entity.setId(cursor.getString(cursor.getColumnIndex(Functionaries.EMPLOYEE_ID)));
//                entity.setEmployeeName(cursor.getString(cursor.getColumnIndex(Functionaries.FIRST_NAME)));
//                //entity.setLastName(cursor.getString(cursor.getColumnIndex(Functionaries.LAST_NAME)));
//                entity.setDesignation(cursor.getString(cursor.getColumnIndex(Functionaries.DESIGNATION)));
//                entity.setPhoneNumber(cursor.getString(cursor.getColumnIndex(Functionaries.PHONE_NUMBER)));
//
//               // functionariesList.add(entity);
//            }
//            cursor.close();
//        }
//        return entity;
//    }


    public static List<FunctionariesEntity> getAllFunctionaries(Context context) {
        List<FunctionaryRoomEntity> functionaryRoomEntities = GPMSRoomDataBase.getDatabase(context).functionariesDAORoom().getAllFunctionaries();
        List<FunctionariesEntity> functionariesEntities = new ArrayList<>();
        for (FunctionaryRoomEntity functionaryRoomEntity : functionaryRoomEntities) {
            functionariesEntities.add(getFunctionariesEntity(functionaryRoomEntity));
        }
        return functionariesEntities;
    }

//    public static  List<FunctionariesEntity>  getAllFunctionaries(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_FUNCTIONARIES;
//        List<FunctionariesEntity> functionariesList = new ArrayList<>();
//        Cursor cursor = resolver.query(uri, null, null, null,null);
//        if (cursor != null && cursor.getCount() > 0) {
//            while (cursor.moveToNext()) {
//                FunctionariesEntity entity = new FunctionariesEntity();
//                entity.setId(cursor.getString(cursor.getColumnIndex(Functionaries.EMPLOYEE_ID)));
//                entity.setEmployeeName(cursor.getString(cursor.getColumnIndex(Functionaries.FIRST_NAME)));
//                //entity.setLastName(cursor.getString(cursor.getColumnIndex(Functionaries.LAST_NAME)));
//                entity.setDesignation(cursor.getString(cursor.getColumnIndex(Functionaries.DESIGNATION)));
//                entity.setPhoneNumber(cursor.getString(cursor.getColumnIndex(Functionaries.PHONE_NUMBER)));
//
//                functionariesList.add(entity);
//            }
//            cursor.close();
//        }
//        return functionariesList;
//    }

    /**
     * This method will delete the data in the tabel
     */

    public static void deleteFunctionaries(Context context) {
        GPMSRoomDataBase.getDatabase(context).functionariesDAORoom().deleteAll();
        Log.w("FunctionariesDAO", "All Functionaries Deleted");
    }
//    public static void deleteFunctionaries(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_FUNCTIONARIES;
//        resolver.delete(uri, null, null);
//    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteFunctionary(Context context, String workId) {
        GPMSRoomDataBase.getDatabase(context).functionariesDAORoom().deleteById(workId);
        Log.w("FunctionariesDAO", "Functionary Deleted with ID: " + workId);
    }

}
