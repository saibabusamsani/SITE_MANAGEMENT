package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.BOQRoomEntity;

import java.util.List;

@Dao
public interface BOQRoomDao {

    @Query("SELECT * FROM boq WHERE boqItemNumber = :boqItemNumber")
    BOQRoomEntity findByBoqItemNumber(String boqItemNumber);

    @Insert
    void insert(BOQRoomEntity boq);

    @Update
    void update(BOQRoomEntity boq);

    // Delete by workOrderId
    @Query("DELETE FROM boq WHERE workOrderId = :workOrderId")
    void deleteByWorkOrderId(String workOrderId);

    // Delete by boqItemNumber
    @Query("DELETE FROM boq WHERE boqItemNumber = :boqItemNumber")
    void deleteByBoqItemNumber(String boqItemNumber);

    @Query("SELECT * FROM boq WHERE workOrderId = :workOrderId")
    List<BOQRoomEntity> loadAllBOQs(String workOrderId);

    @Query("SELECT uomName FROM boq WHERE boqItemNumber = :boqItemNumber LIMIT 1")
    String getUOMTypeByBoqItemNumber(String boqItemNumber);

    @Query("DELETE FROM boq")
    void deleteAll();

    @Query("SELECT isNewBoq FROM boq WHERE boqId = :boqId LIMIT 1")
    boolean isNewBoqById(String boqId);

    @Query("SELECT * FROM boq WHERE boqItemNumber IN (:boqItemNumbers)")
    List<BOQRoomEntity> getBoqsByItemNumbers(List<String> boqItemNumbers);
}
