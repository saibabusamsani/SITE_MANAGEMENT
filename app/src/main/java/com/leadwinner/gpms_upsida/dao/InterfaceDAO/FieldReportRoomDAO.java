package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.leadwinner.gpms_upsida.dao.DPREntityHelper;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity;

import java.util.List;

@Dao
public
interface FieldReportRoomDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Long saveFR(DPRFormEntity dprFormEntities);

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveFrImages(List<DPRImageEntity> imageEntities);

    @Transaction
    @Query("DELETE FROM DPRFormEntity")
    void deleteDprRecords();

    @Transaction
    @Query("SELECT * FROM DPRFormEntity where status=:status")
    List<DPREntityHelper> getDprData(String status);

    @Query("update DPRFormEntity set status=:syncStatus where dprReferenceNumber=:referanceNumber")
    void update(int syncStatus,String referanceNumber);


}
