package com.leadwinner.gpms_upsida.dao.InterfaceDAO;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.WorkFunctinariesRoomEntity;

import java.util.List;

    @Dao
    public interface WorkFunctonariesRoomDAO {

        @Insert
        void insertFunctionaries(List<WorkFunctinariesRoomEntity> functionariesList);

        @Insert
        void insertFunctionary(WorkFunctinariesRoomEntity functionariesList);

        @Update
        void updateFunctionary(WorkFunctinariesRoomEntity functionary);

//        @Query("SELECT * FROM workFunctinaries WHERE employee_id = :employee_id")
//        List<WorkFunctinariesRoomEntity> getFunctionariesByEmployeeId(String employee_id);
//
//        @Query("SELECT * FROM workFunctinaries WHERE winCode = :winCode")
//        List<WorkFunctinariesRoomEntity> getFunctionariesByWinCode(String winCode);
//
//        @Query("DELETE FROM workFunctinaries WHERE winCode = :winCode AND employee_id = :employee_id")
//        void deleteFunctionaryByWinCodeAndEmployeeId(String winCode, String employee_id);

        @Query("DELETE FROM workFunctinaries")
        void deleteAllWorkFunctionaries();


        @Query("SELECT * FROM workFunctinaries WHERE workId = :workId AND employee_id = :employee_id")
        WorkFunctinariesRoomEntity findByWorkIdAndEmployeeId(String workId, String employee_id);

        @Query("DELETE FROM workFunctinaries WHERE workId = :workId AND employee_id = :employee_id")
        void deleteByWorkIdAndEmployeeId(String workId, String employee_id);

        @Query("SELECT COUNT(*) FROM workFunctinaries")
        int getULBCount(); // Assuming this retrieves the ULB count

        @Query("SELECT workId FROM workFunctinaries WHERE employee_id = :empId")
        List<String> getWorkIdsByEmployeeId(String empId);

        @Query("SELECT employee_id FROM workFunctinaries WHERE workId = :workId")
        List<String> getEmployeeIdsByWorkId(String workId);

    }



