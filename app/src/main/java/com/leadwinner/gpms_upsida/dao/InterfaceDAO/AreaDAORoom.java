package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.AreaEntity;

import java.util.List;

@Dao
public interface AreaDAORoom {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAreas(AreaEntity areaEntity);

    @Query("SELECT work_id FROM WorkAreas WHERE area_key = :key AND area_value = :value")
    List<String> getWorkId(String key, String value);

    @Query("SELECT area_key FROM WorkAreas WHERE work_id = :workId")
    List<String> getAreaIdList(String workId);

    @Query("DELETE FROM WorkAreas")
    void deleteWorkAreas();

}
