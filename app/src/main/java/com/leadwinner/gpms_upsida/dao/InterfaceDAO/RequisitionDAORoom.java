package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.RequisitionRoomEntity;

import java.util.List;

@Dao
public interface RequisitionDAORoom {

    // Insert or update requisitions
    @Insert
    void insertAll(List<RequisitionRoomEntity> requisitions);

    // Delete all requisitions
    @Query("DELETE FROM requisition")
    void deleteAll();

    // Update the inception status
    @Query("UPDATE requisition SET isInceptionCreated = :isInceptionCreated WHERE winCode = :winCode")
    void updateInceptionStatus(String winCode, int isInceptionCreated);


    // Get requisitions by work IDs
    @Query("SELECT * FROM requisition WHERE winCode IN (:workIds) ORDER BY requisitionDate DESC")
    List<RequisitionRoomEntity> loadRequisitionsByWorkIds(List<String> workIds);
}
