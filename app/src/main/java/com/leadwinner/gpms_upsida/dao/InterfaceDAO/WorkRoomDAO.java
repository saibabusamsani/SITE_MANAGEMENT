package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.WorkRoomEntity;

import java.util.List;

@Dao
public interface WorkRoomDAO {

    @Insert
    void insertWorks(List<WorkRoomEntity> works);

    @Insert
    void insertWork(WorkRoomEntity work);

    @Query("SELECT * FROM work WHERE workIdentificationNumber = :workIdentificationNumber LIMIT 1")
    WorkRoomEntity getWorkByWorkIdentificationNumber(String workIdentificationNumber);

    @Update
    void updateWork(WorkRoomEntity work);

//    @Delete
//    void deleteWork(WorkRoomEntity work);

    @Query("DELETE FROM work")
    void deleteAllWorks();

//    @Query("SELECT * FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    WorkRoomEntity getWorkByWinCode(String workIdentificationNumber);

//    @Query("SELECT * FROM work WHERE workId = :workId")
//    WorkRoomEntity getWorkByWorkId(String workId);

//    @Query("SELECT * FROM work WHERE mainCategory = :mainCategory")
//    List<WorkRoomEntity> getWorksByMainCategory(String mainCategory);

    @Query("SELECT * FROM work ORDER BY createdAt DESC")
    List<WorkRoomEntity> getAllWorks();

    @Query("SELECT * FROM work WHERE isActive = 1")
    List<WorkRoomEntity> getActiveWorks();

//    @Query("UPDATE work SET initialInspectionCompleted = 1 WHERE workIdentificationNumber = :workIdentificationNumber")
//    void updateInitialInspectionStatus(String workIdentificationNumber);

    @Query("SELECT * FROM work WHERE workIdentificationNumber IN (:workIds) ORDER BY createdAt DESC")
    List<WorkRoomEntity> getWorksByWorkIds(List<String> workIds);

    @Query("SELECT * FROM work WHERE workIdentificationNumber = :workId")
    WorkRoomEntity getWorkDetailsByWinCode(String workId);

    @Query("SELECT workIdentificationNumber FROM work WHERE workId = :workId")
    String getWinCodeByWorkId(String workId);

    @Query("SELECT subject FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
    String getWorkNameByWinCode(String workIdentificationNumber);

//    @Query("SELECT isActive FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    boolean isWorkActive(String workIdentificationNumber);
//
//    @Query("SELECT isFinalBillGenerated FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    boolean isFinalBillGenerated(String workIdentificationNumber);
//
//
//    @Query("SELECT ulbId FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    String getUlbIdByWinCode(String workIdentificationNumber);


    @Query("DELETE FROM work WHERE workId = :workId")
    void deleteWorkById(String workId);

//    @Query("UPDATE work SET initialInspectionCompleted = :status WHERE workIdentificationNumber = :workId")
//    void updateInitialInspectionStatus(String workId, boolean status);
//
//    @Query("SELECT mainCategory FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    String getMainCategoryByWinCode(String workIdentificationNumber);

    @Query("SELECT subject FROM work WHERE workId = :workId")
    String getWorkNameByWorkId(String workId);

    @Query("DELETE FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
    void deleteWorkByWorkIdentififcationNumber(String workIdentificationNumber);

    @Query("SELECT contractorCode FROM work WHERE workId = :workId")
    String getContractorCode(String workId);

    @Query("UPDATE work SET addedToWatchlist = :addedToWatchlist WHERE workIdentificationNumber = :workIdentificationNumber")
    void updateAddToWatchList(int addedToWatchlist, String workIdentificationNumber);

//    @Query("SELECT isMigratedFromTransitional FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    boolean isMigratedFromTransitional(String workIdentificationNumber);

//    @Query("SELECT migrationStage FROM work WHERE workIdentificationNumber = :workIdentificationNumber")
//    String getMigrationStageByWinCode(String workIdentificationNumber);

}
