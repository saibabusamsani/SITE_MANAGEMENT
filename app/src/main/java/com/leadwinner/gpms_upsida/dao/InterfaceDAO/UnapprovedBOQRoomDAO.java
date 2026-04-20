package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.UnapprovedRoomBOQ;

import java.util.List;

@Dao
public interface UnapprovedBOQRoomDAO {

    @Insert
    void insertBOQ(UnapprovedRoomBOQ boqEntity);

    @Update
    void updateBOQ(UnapprovedRoomBOQ boqEntity);

    @Query("SELECT * FROM unapprovedBOQ WHERE boqItemNumber = :boqItemNumber")
    UnapprovedRoomBOQ getBOQByItemNumber(String boqItemNumber);

    @Query("SELECT * FROM unapprovedBOQ")
    List<UnapprovedRoomBOQ> getAllBOQs();

    @Query("SELECT boqItemNumber FROM unapprovedBOQ WHERE referenceNumber = :referenceNumber LIMIT 1")
    String getBOQIdByReference(String referenceNumber);

    @Delete
    void deleteBOQ(UnapprovedRoomBOQ boqEntity);

    @Query("DELETE FROM unapprovedBOQ WHERE boqItemNumber = :boqItemNumber")
    void deleteBOQByItemNumber(String boqItemNumber);

    @Query("DELETE FROM unapprovedBOQ WHERE boqItemNumber IN (:boqItemNumbers)")
    void deleteBOQsByItemNumbers(List<String> boqItemNumbers);

    @Query("SELECT * FROM unapprovedBOQ WHERE boqItemNumber = :boqItemNumber AND boqId = :id AND referenceNumber = :referenceNumber")
    UnapprovedRoomBOQ getBOQByItemNumberAndBOQId(String boqItemNumber, String id, String referenceNumber);

    @Query("DELETE FROM unapprovedBOQ WHERE syncStatus != :syncOutbox")
    void deleteBasedOnSyncStatus(int syncOutbox);

    @Query("SELECT * FROM unapprovedBOQ WHERE syncStatus = :syncStatus AND employeeId = :employeeId ORDER BY createdAt DESC")
    List<UnapprovedRoomBOQ> filteredUnApprovedBOQ(int syncStatus, String employeeId);

    @Query("DELETE FROM unapprovedBOQ WHERE workOrderId = :workOrderId")
    void deleteByWorkOrderId(String workOrderId);
}
