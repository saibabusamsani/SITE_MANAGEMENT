package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.ContractorRoomEntity;

import java.util.List;

@Dao
public interface ContractorRoomDAO {

    @Insert
    void insertContractors(List<ContractorRoomEntity> contractor);

    @Insert
    void insertContractor(ContractorRoomEntity contractor);

    @Update
    void updateContractor(ContractorRoomEntity contractor);

    @Query("SELECT * FROM contractor WHERE code = :contractorCode")
    ContractorRoomEntity loadContractorInfo(String contractorCode);

    @Query("SELECT name FROM contractor WHERE code = :contractorCode")
    String loadContractorName(String contractorCode);

    @Query("DELETE FROM contractor")
    void deleteAllContractors();

}
