package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.SMSRoomEntity;

import java.util.List;

@Dao
public interface SMSDAORoom {

    @Insert
    void insertSMS(SMSRoomEntity entity);

    @Update
    int updateSMS(SMSRoomEntity smsEntity);

    @Query("SELECT * FROM sms WHERE messageReferenceNumber = :referenceNumber AND employeeId = :empId")
    SMSRoomEntity getSMS(String referenceNumber, String empId);

    @Query("SELECT * FROM sms")
    List<SMSRoomEntity> getSMSByWinCodeAndEmployeeId();

    @Query("DELETE FROM sms")
    void deleteAllSMS(); // Delete all SMS records

    @Query("UPDATE sms SET syncStatus = :syncStatus WHERE messageReferenceNumber = :messageReferenceNumber")
    void updateSyncStatus(String messageReferenceNumber, int syncStatus);
}
