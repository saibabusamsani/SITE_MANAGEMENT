package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;

import java.util.List;

@Dao
public interface ULBDAORoom {
    @Insert
    long insert(ULBEntity ulbEntity);

    @Update
    void update(ULBEntity ulbEntity);

    @Query("UPDATE ulbEmpDesignation SET totalWorks = :totalWorks  WHERE employeeDesignationId = :designationId")
    void updateTotalWorkCount(int totalWorks, String designationId);

    @Query("SELECT COUNT(*) FROM ulbEmpDesignation WHERE employeeDesignationId = :designationId")
    int countByEmpUlbDesignationId(String designationId);

    @Query("SELECT * FROM ulbEmpDesignation")
    List<ULBEntity> loadAllULBs();


    @Query("SELECT * FROM ulbEmpDesignation WHERE ulbCode = :ulbId LIMIT 1")
    ULBEntity getULBByCode(String ulbId);

    @Query("DELETE FROM ulbEmpDesignation")
    void deleteAll();



//    @Insert
//    void insertAll(List<ULBEntity> ulbEntities);
//
//    @Update
//    void updateAll(List<ULBEntity> ulbEntities);
}
