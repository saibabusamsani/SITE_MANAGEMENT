package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.IPWAListRoomEntity;

import java.util.List;

@Dao
public interface IpwaListRoomDao {

    @Insert
    void insertIpwaList(IPWAListRoomEntity ipwaListEntity);

    @Insert
    void insertIpwaList(List<IPWAListRoomEntity> ipwaListEntities);

    @Update
    void updateIpwaList(IPWAListRoomEntity ipwaListEntity);

    @Delete
    void deleteIpwaList(IPWAListRoomEntity ipwaListEntity);

    @Query("SELECT * FROM ipwaList WHERE nextApproverEmployeeId = :empId")
    List<IPWAListRoomEntity> loadIPWAList(String empId);

    @Query("SELECT * FROM ipwaList WHERE winCode = :winCode LIMIT 1")
    IPWAListRoomEntity loadIpwaByWinCode(String winCode);

    @Query("DELETE FROM ipwaList WHERE winCode = :winCode")
    void deleteIPWARecord(String winCode);

    @Query("DELETE FROM ipwaList")
    void deleteAll();

}

