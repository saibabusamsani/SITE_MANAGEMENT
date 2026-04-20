package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;

import java.util.List;
@Dao
public interface DelayReasonsRoomDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void saveDelayReasons(List<DelayReasonListEntity> delayReasonListEntity);

    @Transaction
    @Query("SELECT * FROM DelayReasonListEntity")
    List<DelayReasonListEntity> getDelayReasons();

    @Query("DELETE FROM delayreasonlistentity")
    void deleteDelayReasons();
}
