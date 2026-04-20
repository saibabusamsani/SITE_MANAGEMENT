package com.leadwinner.gpms_upsida.dao;

import android.content.ContentValues;
import android.content.Context;

import androidx.annotation.NonNull;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookHierarchyRoomDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MBookHierarchyRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookHierarchyEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Srinivasv on 1/12/2018.
 */

public class MBookHierarchyDAO {

    public static void saveOrUpdateMBookHierarchy(Context context, List<MbookHierarchyEntity> mbookHierarchyEntityList, long syncTime) {
        MBookHierarchyRoomDAO dao = GPMSRoomDataBase.getDatabase(context).mBookHierarchyDAO();

        if (syncTime == 0) {
            for(MbookHierarchyEntity mbookHierarchyEntity :mbookHierarchyEntityList){
                MBookHierarchyRoomEntity mBookHierarchyRoomEntity = getmBookHierarchyRoom(mbookHierarchyEntity);
                dao.insertMBookHierarchy(mBookHierarchyRoomEntity);
            }
            // Insert all entities directly since syncTime is 0
        } else {
            for (MbookHierarchyEntity entity : mbookHierarchyEntityList) {
                // Check if the hierarchy already exists for the given criteria
                List<MBookHierarchyRoomEntity> existingEntities = dao.getHierarchyByWorkOrderEmployeeAndLevel(
                        entity.getWorkOrderId(),
                        entity.getEmployeeDesignationId(),
                        entity.getHierarchyLevel()
                );

                if (!existingEntities.isEmpty()) {
                    // Update the existing record
                    for (MBookHierarchyRoomEntity existingEntity : existingEntities) {
                        // Update only the necessary fields
                        existingEntity.setWorkOrderId(entity.getWorkOrderId()); // Replace with actual fields
                        existingEntity.setHierarchyLevel(entity.getHierarchyLevel()); // Replace with actual fields
                        existingEntity.setEmployeeDesignationId(entity.getEmployeeDesignationId()); // Replace with actual fields
                        dao.updateMBookHierarchy(existingEntity);
                    }
                } else {
                    MBookHierarchyRoomEntity mBookHierarchyRoomEntity = getmBookHierarchyRoom(entity);
                    dao.insertMBookHierarchy(mBookHierarchyRoomEntity);
                    // Insert a new record
//                    dao.insertMBookHierarchies(Collections.singletonList(entity));
                }
            }
        }
    }

    @NonNull
    private static MBookHierarchyRoomEntity getmBookHierarchyRoom(MbookHierarchyEntity mbookHierarchyEntity) {
        MBookHierarchyRoomEntity mBookHierarchyRoomEntity =new MBookHierarchyRoomEntity();
        // Update only the necessary fields
        mBookHierarchyRoomEntity.setWorkOrderId(mbookHierarchyEntity.getWorkOrderId()); // Replace with actual fields
        mBookHierarchyRoomEntity.setHierarchyLevel(mbookHierarchyEntity.getHierarchyLevel()); // Replace with actual fields
        mBookHierarchyRoomEntity.setEmployeeDesignationId(mbookHierarchyEntity.getEmployeeDesignationId()); // Replace with actual fields
        mBookHierarchyRoomEntity.setHierarchyOrder(mbookHierarchyEntity.getHierarchyOrder());
        mBookHierarchyRoomEntity.setMbookReferenceNumber(mbookHierarchyEntity.getMbookReferenceNumber());
        return mBookHierarchyRoomEntity;
    }


    private static ContentValues mbookHierarchyListToValues(MbookHierarchyEntity entity) {
        ContentValues values = new ContentValues();
        values.put(MBookHierarchy.WORK_ORDER_ID, entity.getWorkOrderId());
        values.put(MBookHierarchy.EMP_DESIGNATION_ID, entity.getEmployeeDesignationId());
        values.put(MBookHierarchy.HIERARCHY_LEVEL, entity.getHierarchyLevel());
        values.put(MBookHierarchy.MBOOK_REFERENCE_NO, entity.getMbookReferenceNumber());
        values.put(MBookHierarchy.HIERARCHY_ORDER, entity.getHierarchyOrder());
        return values;
    }

    public static boolean getFlagForLastEmployeeMBRecording(Context context, String winCode, int hierarchyLevel, String empDesID) {
        // Fetch the database instance
        // Get the count of hierarchies at the specified level
        int hierarchyCount = GPMSRoomDataBase.getDatabase(context).mBookHierarchyDAO().getHierarchyCountByLevel(winCode, hierarchyLevel);

        // Get the records for the last hierarchy order
        List<MBookHierarchyRoomEntity> hierarchies = GPMSRoomDataBase.getDatabase(context).mBookHierarchyDAO().getHierarchyByOrderAndLevel(winCode, hierarchyCount, hierarchyLevel);

        // Check if the employee designation ID matches
        for (MBookHierarchyRoomEntity entity : hierarchies) {
            if (empDesID.equals(entity.getEmployeeDesignationId())) {
                return true;
            }
        }

        return false;
    }

    public static List<MBookHierarchyRoomEntity> mapToRoomEntity(List<MbookHierarchyEntity> source) {
        List<MBookHierarchyRoomEntity> target = new ArrayList<>();
        for (MbookHierarchyEntity entity : source) {
            MBookHierarchyRoomEntity mBookHierarchy = new MBookHierarchyRoomEntity();
            mBookHierarchy.setWorkOrderId(entity.getWorkOrderId());
            mBookHierarchy.setEmployeeDesignationId(entity.getEmployeeDesignationId());
            mBookHierarchy.setHierarchyLevel(entity.getHierarchyLevel());
            mBookHierarchy.setMbookReferenceNumber(entity.getMbookReferenceNumber());
            mBookHierarchy.setHierarchyOrder(entity.getHierarchyOrder());
        }
        return target;
    }

    public static List<MbookHierarchyEntity> mapToResponseEntity(List<MBookHierarchyRoomEntity> source) {
        List<MbookHierarchyEntity> target = new ArrayList<>();
        for (MBookHierarchyRoomEntity entity : source) {
            MbookHierarchyEntity mBookHierarchy = new MbookHierarchyEntity();
            mBookHierarchy.setWorkOrderId(entity.getWorkOrderId());
            mBookHierarchy.setEmployeeDesignationId(entity.getEmployeeDesignationId());
            mBookHierarchy.setHierarchyLevel(entity.getHierarchyLevel());
            mBookHierarchy.setMbookReferenceNumber(entity.getMbookReferenceNumber());
            mBookHierarchy.setHierarchyOrder(entity.getHierarchyOrder());
            target.add(mBookHierarchy);
        }
        return target;
    }

    public static List<MbookHierarchyEntity> getHierarchies(Context context, String workOrderId, String employeeId) {
        // Query for hierarchies
        List<MBookHierarchyRoomEntity> entities = GPMSRoomDataBase.getDatabase(context).mBookHierarchyDAO().getHierarchiesByWorkOrderAndEmployee(workOrderId, employeeId);
        return mapToResponseEntity(entities);
    }


//    public static boolean IsInHierarchy(String workOrderId, Context context) {
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MBOOK_HIERARCHY, null,
//                MBookHierarchy.WORK_ORDER_ID + "=?", new String[]{workOrderId}, null);
//        Long count = GPMSRoomDataBase.getDatabase(context).mBookHierarchyDAO().getHierarchyCount(workOrderId);
////        Log.w("cursorCount", ": " + DatabaseUtils.dumpCursorToString(cursor));
//        int count = 0;
//        if (cursor != null) {
//            count = cursor.getCount();
//            cursor.close();
//        }
//        return count > 0;
//    }

    public static boolean IsInHierarchy(Context context, String workOrderId) {
        // Fetch the database instance
        int count = 0;
        // Query for the count of records with the given workOrderId
        Long countByWorkOrderId = GPMSRoomDataBase.getDatabase(context).mBookHierarchyDAO().countByWorkOrderId(workOrderId);
        if (countByWorkOrderId != null) {
            count = countByWorkOrderId.intValue();
        }
        // Return true if count > 0, false otherwise
        return count > 0;
    }


}
