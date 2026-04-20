package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Query;

@Dao
public interface SMSDeliveryRoomDAO {

    @Query("DELETE FROM smsDelivery")
    void deleteAll();

}
