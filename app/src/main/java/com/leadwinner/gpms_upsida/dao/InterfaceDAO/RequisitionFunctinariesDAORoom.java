package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.RequisitionFunctinariesEntity;

import java.util.List;

@Dao
public interface RequisitionFunctinariesDAORoom {


    @Insert
    void insertFunctionaries(List<RequisitionFunctinariesEntity> entities);


    @Query("DELETE FROM requisitionFunctinaries WHERE winCode = :winCode")
    void deleteFunctionaries(String winCode);


    @Query("SELECT winCode FROM requisitionFunctinaries WHERE employeeId = :employeeId")
    List<String> getWorkIdsByEmployeeId(String employeeId);

    @Query("SELECT employeeId FROM requisitionFunctinaries WHERE winCode = :winCode")
    List<String> getFunctionariesByWinCode(String winCode);

    @Query("DELETE FROM requisitionFunctinaries")
    void deleteAll();

}