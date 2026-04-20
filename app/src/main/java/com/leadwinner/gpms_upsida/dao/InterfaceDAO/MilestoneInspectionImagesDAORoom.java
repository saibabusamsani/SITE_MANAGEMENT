package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionImagesEntity;

import java.util.List;

@Dao
public interface MilestoneInspectionImagesDAORoom {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveMilestoneInspectionImages(MilestoneInspectionImagesEntity imageEntities);

    @Query("SELECT imageFileName FROM milestoneInspectionImages WHERE milestoneId = :milestoneId AND imageType = :type")
    List<String> getMilestoneInspectionImagesByType(String milestoneId, int type);

    @Query("DELETE FROM milestoneInspectionImages")
    void deleteAllMilestoneInspectionImages();

    @Query("SELECT imageFileName FROM milestoneInspectionImages WHERE milestoneId = :milestoneId")
    List<String> getImageFileName(String milestoneId);
}
