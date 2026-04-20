package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AreaDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AreaEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Lopamudra on 10/01/2018.
 */

public class AreaDAO {
//    public static void saveAreas(ContentResolver resolver, String workId, JsonObject areaList) {
//        Uri uri = OperationsProvider.CONTENT_URI_AREAS;
//
//        HashMap<String, String> Areas = new Gson().fromJson(areaList.toString(), HashMap.class);
//        List<ContentValues> valuesArray = new ArrayList<>();
//        for (String key : Areas.keySet()) {
//            ContentValues values = areasToValues(key, Areas.get(key), workId);
//            valuesArray.add(values);
//
//        }
//        ContentValues[] values = valuesArray.toArray(new ContentValues[areaList.size()]);
//        resolver.bulkInsert(uri, values);
//
//        Log.w("AreasDAO", "Areas Saved...");
//    }
//
//    public static void updateAreas(ContentResolver resolver, String workId, List<String> functionariesList) {
//        Uri uri = OperationsProvider.CONTENT_URI_AREAS;
//        resolver.delete(uri, Work.WORK_ID + "=?", new String[]{workId});
//        if (functionariesList != null && !functionariesList.isEmpty()) {
//            for (String id : functionariesList) {
//                //  resolver.insert(uri, areasToValues(id, workId));
//            }
//        }
//        Log.w("AreasDAO", "Areas Updated...");
//    }
//
//    public static void updateTransferAreas(ContentResolver resolver, List<MbookHierarchyEntity> list) {
//        Uri uri = OperationsProvider.CONTENT_URI_AREAS;
//        List<String> deleteWorks = new ArrayList<>();
//        for (int i = 0; i < list.size(); i++) {
//            Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null, null, null, null);
//            if (cursor.getCount() > 1) {
//                resolver.delete(uri, Area.WORK_ID + "=? and " + Area.WORK_ID + "=?",
//                        new String[]{list.get(i).getWinCode(), list.get(i).getEmployeeDesignationId()});
//
//                resolver.delete(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW, MBookRecordingNew.WIN_CODE + "=? and "
//                                + MBookRecordingNew.SYNC_STATUS + "=? and" + MBookRecordingNew.NEXT_APPROVER + "=?",
//                        new String[]{list.get(i).getWinCode(), String.valueOf(DBUtils.SYNC_PENDING), list.get(i).getEmployeeDesignationId()});
//                Log.w("AreaDAO", "Area Deleted...");
//            } else {
//                deleteWorks.add(list.get(i).getWinCode());
//            }
//        }
//        if (!deleteWorks.isEmpty()) {
//            ArchivedWorksRemovableDAO.removeWorks(resolver, deleteWorks, 0);
//            Log.w("AreaDAO", "Work Deleted...");
//        }
//
//    }
//
//    private static ContentValues areasToValues(String key, String value, String workId) {
//        ContentValues values = new ContentValues();
//        values.put(Area.WORK_ID, workId);
//        values.put(Area.AREA_KEY, key);
//        values.put(Area.AREA_VALUE, value);
//        return values;
//    }

//    public static List<String> getWorkId(String key, String value, ContentResolver resolver) {
//        List<String> workIdList = new ArrayList<>();
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_AREAS, null,
//                Area.AREA_KEY + "=? and " + Area.AREA_VALUE + "=?", new String[]{key, value}, null);
//
//        assert cursor != null;
//        while (cursor.moveToNext()) {
//            workIdList.add(cursor.getString(cursor.getColumnIndex(Area.WORK_ID)));
//        }
//        cursor.close();
//        return workIdList;
//    }

//    public static List<String> getAreaIdList(String workId, ContentResolver resolver) {
//        List<String> functIdList = new ArrayList<>();
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_AREAS, null,
//                Area.WORK_ID + "=?", new String[]{workId}, null);
//
//        assert cursor != null;
//        while (cursor.moveToNext()) {
//            functIdList.add(cursor.getString(cursor.getColumnIndex(Area.WORK_ID)));
//        }
//        cursor.close();
//        return functIdList;
//    }

//    public static void deleteWorkArea(ContentResolver resolver) {
//        Uri uri = OperationsProvider.CONTENT_URI_AREAS;
//        resolver.delete(uri, null, null);
//    }

    public static void saveAreas(Context context, String workId, JsonObject areaList) {
        List<AreaEntity> areaEntities = convertJsonToArray(areaList, workId);
       AreaDAORoom areaDAORoom = GPMSRoomDataBase.getDatabase(context).areaDAORoom();
       for (AreaEntity areaEntity : areaEntities) {
           areaDAORoom.insertAreas(areaEntity);
       }
    }

    public static List<AreaEntity> convertJsonToArray(JsonObject areaList, String workId) {
        Map<String, String> areas = new Gson().fromJson(areaList.toString(), HashMap.class);
        List<AreaEntity> valuesArray = new ArrayList<>();
        for (Map.Entry<String, String> entry : areas.entrySet()) {
            AreaEntity areaEntity = new AreaEntity();
            areaEntity.setAreaKey(entry.getKey());
            areaEntity.setAreaValue(entry.getValue());
            areaEntity.setWorkId(workId);
            valuesArray.add(areaEntity);
        }
        return valuesArray;
    }

    public static List<String> getWorkId(Context context, String area_key, String area_value) {
        AreaDAORoom areaDAORoom = GPMSRoomDataBase.getDatabase(context).areaDAORoom();
        return areaDAORoom.getWorkId(area_key, area_value);
    }

    public static List<String> getAreaIdList(Context context, String workId) {
        AreaDAORoom areaDAORoom = GPMSRoomDataBase.getDatabase(context).areaDAORoom();
        return areaDAORoom.getAreaIdList(workId);
    }

    public static void deleteWorkAreas(Context context) {
        AreaDAORoom areaDAORoom = GPMSRoomDataBase.getDatabase(context).areaDAORoom();
        areaDAORoom.deleteWorkAreas();
    }

}
