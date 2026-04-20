package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.QCChecklistRoomEntity;

import java.util.List;

@Dao
public interface QCChecklistDAORoom {
    @Insert
    void insert(QCChecklistRoomEntity checkList);

    @Insert
    void insertBulk(List<QCChecklistRoomEntity> checkList);

    @Update
    void update(QCChecklistRoomEntity checkListEntity);

    @Query("SELECT * FROM qcChecklist WHERE typeOfWorks IN (:typeOfWorks)")
    List<QCChecklistRoomEntity> loadAllChecklistByTypeOfWorks(List<String> typeOfWorks);

    @Query("SELECT * FROM qcChecklist WHERE typeOfWorkId = :workTypeId")
    List<QCChecklistRoomEntity> loadChecklistByWorkTypeId(String workTypeId);

    @Query("SELECT EXISTS (SELECT 1 FROM qcChecklist WHERE typeOfWorks IN (:typeOfWorks))")
    boolean isChecklistAvailable(List<String> typeOfWorks);

    @Query("SELECT EXISTS (SELECT 1 FROM qcChecklist WHERE typeOfWorkId = :workTypeId)")
    boolean isChecklistAvailableByWorkTypeId(String workTypeId);

    @Query("SELECT * FROM qcChecklist WHERE name = :name LIMIT 1")
    QCChecklistRoomEntity findByName(String name);

    @Query("DELETE FROM qcChecklist")
    void deleteAll();
}
