package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionLocationAssociation;

import java.util.List;
/*
   created By AnjiKumar 08-03-2022
 */

@Dao
public interface InceptionDraftDAORoom {

    //for Inception Save

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<WorkInceptionEntity> workInceptionEntities);

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Long insert(WorkInceptionEntity workInceptionEntity);

    @Query("delete from workinceptionentity where syncStatus=:syncStatus and winCode=:wincode")
    void delete(int syncStatus,String wincode);

    @Query("select * from WorkInceptionEntity where isInceptionInDraft =:status")
    List<WorkInceptionEntity> getInceptionDraftLoad(int status);

    //for Inception Location

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Long insertLocation(InceptionLocationEntity inceptionLocationEntity);

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertLocationList(List<InceptionLocationEntity> inceptionLocationEntity);

    @Query("select * from InceptionLocationEntity where inceptionParentId=:id")
    List<InceptionLocationEntity> getLocations(int id);

    @Query("select * from InceptionLocationEntity where referenceNumber=:id")
    List<InceptionLocationEntity> getInceptionLocations(String id);

    @Query("delete from workinceptionentity where referenceNumber=:wincode")
    void deleteLocation(String wincode);

    @Query("delete from InceptionLocationEntity where inceptionParentId=:inceptionId")
    void deleteWorkInceptionLocation(Long inceptionId);

    @Query("delete from InceptionLocationEntity")
    void deleteAllLocations();

    //for image

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertImages(List<Images> imageEntity);

    @Transaction
    @Insert
    void insertImages(Images imageEntity);

    @Query("delete from Images where imageRefrenceNumber=:id")
    void deleteImages(String id);

    @Query("delete from Images")
    void deleteAllImages();

    @Query("delete from Images where imageId=:id")
    void deleteImagesBasedOnLocationId(Long id);

    // get Inception List

    @Query("select * from WorkInceptionEntity where winCode=:wincode OR referenceNumber=:recordID")
    WorkInceptionEntity getIncetpion(String wincode,String recordID);

    @Transaction
    @Query("select * from WorkInceptionEntity where winCode=:wincode OR referenceNumber=:recordID")
    WorkInceptionLocationAssociation getInceptionView(String wincode,String recordID);

    @Transaction
    @Query("select * from WorkInceptionEntity")
    List<WorkInceptionLocationAssociation> getInceptionList();

    @Transaction
    @Query("select * from WorkInceptionEntity where syncStatus=:syncStatus AND isInceptionInDraft=:type")
    List<WorkInceptionLocationAssociation> getIncetionListData(int syncStatus,int type);

    @Transaction
    @Query("select * from WorkInceptionEntity where isInceptionInDraft=:type")
    List<WorkInceptionLocationAssociation> getDraftIncetionListData(int type);

    @Query("update workinceptionentity set syncStatus=:syncstatus where referenceNumber=:refrenceNumber")
    void update(int syncstatus,String refrenceNumber);

    @Query("select * from WorkInceptionEntity")
    List<WorkInceptionEntity> getAllInceptionRecord();

    @Query("select * from workinceptionentity where isInceptionInDraft=:Status")
    List<WorkInceptionEntity> gellAllDraftInceptionRecords(boolean Status);

    //get update Inception

    @Query("update WorkInceptionEntity set syncStatus=:syncStatus,isFromInception=:isFrominception where referenceNumber=:referenceNumber")
    void update(int syncStatus,boolean isFrominception,String referenceNumber);

    @Query("update workinceptionentity set syncStatus=:syncSentItems,winCode=:wincode,isFromInceptionPage=:isFromInceptionPage where referenceNumber=:refrenceNumber")
    void updateInception(int syncSentItems,String wincode,int isFromInceptionPage,String refrenceNumber);

    @Query("update InceptionLocationEntity set referenceNumber=:wincode where referenceNumber=:refrenceNumber")
    void updateLocation(String wincode,String refrenceNumber);

    @Query("update WorkInceptionEntity set isEdited=:isEdited where referenceNumber=:refrenceNumber")
    void isEditedstatus(String refrenceNumber,boolean isEdited);

    //delete Inception

    @Query("delete from WorkInceptionEntity where winCode=:wincode OR referenceNumber=:refrenceNumber")
    void delete(String wincode,String refrenceNumber);

    @Query("delete from WorkInceptionEntity where syncStatus=:syncStatus AND winCode=:wincode")
    void deleteSingleInception(int syncStatus,String wincode);

    @Query("delete from WorkInceptionEntity")
    void deleteInceptionDraft();

}
