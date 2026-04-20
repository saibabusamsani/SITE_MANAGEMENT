package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;

import java.util.List;

@Dao
public interface MainCategoryDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<MainCategoryEntity> mainCategoryEntity);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(MainCategoryEntity mainCategoryEntity);

    @Query("select * from maincategoryentity")
    List<MainCategoryEntity> getAll();

    @Update(onConflict = OnConflictStrategy.ROLLBACK)
    void update(MainCategoryEntity mainCategoryEntity);

    @Query("delete from maincategoryentity")
    void deleteAll();
}
