package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.MBookHierarchyRoomEntity;
import java.util.List;

    @Dao
    public interface MBookHierarchyRoomDAO {

        @Insert
        void insertMBookHierarchies(List<MBookHierarchyRoomEntity> entities);

        @Insert
        void insertMBookHierarchy(MBookHierarchyRoomEntity entity);

        @Query("SELECT COUNT(*) FROM mbookHierarcy WHERE workOrderId = :workOrderId")
        int getHierarchyCountByWorkOrder(String workOrderId);

        @Query("SELECT * FROM mbookHierarcy WHERE workOrderId = :workOrderId AND hierarchyLevel = :hierarchyLevel")
        MBookHierarchyRoomEntity getHierarchyByLevel(String workOrderId, int hierarchyLevel);

        @Query("SELECT * FROM mbookHierarcy WHERE workOrderId = :workOrderId AND employeeDesignationId = :employeeId AND hierarchyLevel = :hierarchyLevel")
        List<MBookHierarchyRoomEntity> getHierarchyByWorkOrderEmployeeAndLevel(String workOrderId, String employeeId, int hierarchyLevel);


        @Update
        void updateMBookHierarchy(MBookHierarchyRoomEntity entity);

        @Query("DELETE FROM mbookHierarcy WHERE workOrderId = :workOrderId")
        void deleteMBookHierarchiesByWorkOrder(String workOrderId);

        @Query("SELECT COUNT(*) FROM mbookHierarcy WHERE workOrderId = :workOrderId AND hierarchyLevel = :hierarchyLevel")
        int getHierarchyCountByLevel(String workOrderId, int hierarchyLevel);

        @Query("SELECT * FROM mbookHierarcy WHERE workOrderId = :workOrderId AND hierarchyOrder = :hierarchyOrder AND hierarchyLevel = :hierarchyLevel")
        List<MBookHierarchyRoomEntity> getHierarchyByOrderAndLevel(String workOrderId, int hierarchyOrder, int hierarchyLevel);

        @Query("SELECT * FROM mbookHierarcy WHERE workOrderId = :workOrderId AND employeeDesignationId = :employeeId")
        List<MBookHierarchyRoomEntity> getHierarchiesByWorkOrderAndEmployee(String workOrderId, String employeeId);

        @Query("SELECT COUNT(*) FROM mbookHierarcy WHERE workOrderId = :workOrderId")
        Long countByWorkOrderId(String workOrderId);

        @Query("DELETE FROM mbookHierarcy")
        void deleteAll();

    }


