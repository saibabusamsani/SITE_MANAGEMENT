package com.leadwinner.gpms_upsida.dao.InterfaceDAO;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.leadwinner.gpms_upsida.dao.TypeConvetors.ArrayListToStringTypeConvetor;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LocationImagesDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionLocationAssociation;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@SuppressWarnings("unchecked")
public final class InceptionDraftDAORoom_Impl implements InceptionDraftDAORoom {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfWorkInceptionEntity;

  private final EntityInsertionAdapter __insertionAdapterOfInceptionLocationEntity;

  private final ArrayListToStringTypeConvetor __arrayListToStringTypeConvetor = new ArrayListToStringTypeConvetor();

  private final EntityInsertionAdapter __insertionAdapterOfImages;

  private final EntityInsertionAdapter __insertionAdapterOfImages_1;

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  private final SharedSQLiteStatement __preparedStmtOfDeleteLocation;

  private final SharedSQLiteStatement __preparedStmtOfDeleteWorkInceptionLocation;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllLocations;

  private final SharedSQLiteStatement __preparedStmtOfDeleteImages;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllImages;

  private final SharedSQLiteStatement __preparedStmtOfDeleteImagesBasedOnLocationId;

  private final SharedSQLiteStatement __preparedStmtOfUpdate;

  private final SharedSQLiteStatement __preparedStmtOfUpdate_1;

  private final SharedSQLiteStatement __preparedStmtOfUpdateInception;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLocation;

  private final SharedSQLiteStatement __preparedStmtOfIsEditedstatus;

  private final SharedSQLiteStatement __preparedStmtOfDelete_1;

  private final SharedSQLiteStatement __preparedStmtOfDeleteSingleInception;

  private final SharedSQLiteStatement __preparedStmtOfDeleteInceptionDraft;

  public InceptionDraftDAORoom_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorkInceptionEntity = new EntityInsertionAdapter<WorkInceptionEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `WorkInceptionEntity`(`id`,`createdAt`,`workModifiedAt`,`gpsLocation`,`isInceptionApproved`,`isInceptionInDraft`,`subject`,`workName`,`mainCategoryId`,`mainCategory`,`mainCategoryName`,`designation`,`firstName`,`lastName`,`ulbName`,`description`,`engineerSignature`,`ulbId`,`employeeName`,`winCode`,`schemeCode`,`nextApproverDesignation`,`currentApproverDesignation`,`currentStatus`,`currentApproverEmployeeName`,`currentApproverEmployeeId`,`nextApproverEmployee`,`referenceNumber`,`employeeId`,`name`,`clientCode`,`clientName`,`nextApproverEmployeeId`,`comments`,`isEdited`,`isFromInceptionPage`,`scheme`,`fileNumber`,`isFromInception`,`syncStatus`,`submitStatus`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, WorkInceptionEntity value) {
        if (value.getId() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindLong(1, value.getId());
        }
        stmt.bindLong(2, value.getCreatedAt());
        stmt.bindLong(3, value.getWorkModifiedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsLocation());
        }
        final int _tmp;
        _tmp = value.isInceptionApproved() ? 1 : 0;
        stmt.bindLong(5, _tmp);
        final int _tmp_1;
        _tmp_1 = value.isInceptionInDraft() ? 1 : 0;
        stmt.bindLong(6, _tmp_1);
        if (value.getSubject() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getSubject());
        }
        if (value.getWorkName() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getWorkName());
        }
        if (value.getMainCategoryId() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getMainCategoryId());
        }
        if (value.getMainCategory() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getMainCategory());
        }
        if (value.getMainCategoryName() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getMainCategoryName());
        }
        if (value.getDesignation() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getDesignation());
        }
        if (value.getFirstName() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getFirstName());
        }
        if (value.getLastName() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getLastName());
        }
        if (value.getUlbName() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getUlbName());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getDescription());
        }
        if (value.getEngineerSignature() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getEngineerSignature());
        }
        if (value.getUlbId() == null) {
          stmt.bindNull(18);
        } else {
          stmt.bindString(18, value.getUlbId());
        }
        if (value.getEmployeeName() == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindString(19, value.getEmployeeName());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getWinCode());
        }
        if (value.getSchemeCode() == null) {
          stmt.bindNull(21);
        } else {
          stmt.bindString(21, value.getSchemeCode());
        }
        if (value.getNextApproverDesignation() == null) {
          stmt.bindNull(22);
        } else {
          stmt.bindString(22, value.getNextApproverDesignation());
        }
        if (value.getCurrentApproverDesignation() == null) {
          stmt.bindNull(23);
        } else {
          stmt.bindString(23, value.getCurrentApproverDesignation());
        }
        if (value.getCurrentStatus() == null) {
          stmt.bindNull(24);
        } else {
          stmt.bindString(24, value.getCurrentStatus());
        }
        if (value.getCurrentApproverEmployeeName() == null) {
          stmt.bindNull(25);
        } else {
          stmt.bindString(25, value.getCurrentApproverEmployeeName());
        }
        if (value.getCurrentApproverEmployeeId() == null) {
          stmt.bindNull(26);
        } else {
          stmt.bindString(26, value.getCurrentApproverEmployeeId());
        }
        if (value.getNextApproverEmployee() == null) {
          stmt.bindNull(27);
        } else {
          stmt.bindString(27, value.getNextApproverEmployee());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(28);
        } else {
          stmt.bindString(28, value.getReferenceNumber());
        }
        if (value.getEmployeeId() == null) {
          stmt.bindNull(29);
        } else {
          stmt.bindString(29, value.getEmployeeId());
        }
        if (value.getName() == null) {
          stmt.bindNull(30);
        } else {
          stmt.bindString(30, value.getName());
        }
        if (value.getClientCode() == null) {
          stmt.bindNull(31);
        } else {
          stmt.bindLong(31, value.getClientCode());
        }
        if (value.getClientName() == null) {
          stmt.bindNull(32);
        } else {
          stmt.bindString(32, value.getClientName());
        }
        if (value.getNextApproverEmployeeId() == null) {
          stmt.bindNull(33);
        } else {
          stmt.bindString(33, value.getNextApproverEmployeeId());
        }
        if (value.getComments() == null) {
          stmt.bindNull(34);
        } else {
          stmt.bindString(34, value.getComments());
        }
        final int _tmp_2;
        _tmp_2 = value.isEdited() ? 1 : 0;
        stmt.bindLong(35, _tmp_2);
        final int _tmp_3;
        _tmp_3 = value.isFromInceptionPage() ? 1 : 0;
        stmt.bindLong(36, _tmp_3);
        if (value.getScheme() == null) {
          stmt.bindNull(37);
        } else {
          stmt.bindString(37, value.getScheme());
        }
        if (value.getFileNumber() == null) {
          stmt.bindNull(38);
        } else {
          stmt.bindString(38, value.getFileNumber());
        }
        final int _tmp_4;
        _tmp_4 = value.isFromInception() ? 1 : 0;
        stmt.bindLong(39, _tmp_4);
        stmt.bindLong(40, value.getSyncStatus());
        final int _tmp_5;
        _tmp_5 = value.isSubmitStatus() ? 1 : 0;
        stmt.bindLong(41, _tmp_5);
      }
    };
    this.__insertionAdapterOfInceptionLocationEntity = new EntityInsertionAdapter<InceptionLocationEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `InceptionLocationEntity`(`id`,`inceptionParentId`,`createdAt`,`gpsLocation`,`sequence`,`accuracy`,`imageIdentificationReferenceNumber`,`imageFileNames`,`gpsAddress`,`winCode`,`referenceNumber`,`imageName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, InceptionLocationEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getInceptionParentId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindLong(2, value.getInceptionParentId());
        }
        stmt.bindLong(3, value.getCreatedAt());
        if (value.getGpsLocation() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGpsLocation());
        }
        stmt.bindLong(5, value.getSequence());
        stmt.bindDouble(6, value.getAccuracy());
        if (value.getImageIdentificationReferenceNumber() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getImageIdentificationReferenceNumber());
        }
        final String _tmp;
        _tmp = __arrayListToStringTypeConvetor.getString(value.getImageFileNames());
        if (_tmp == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, _tmp);
        }
        if (value.getGpsAddress() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getGpsAddress());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getWinCode());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getReferenceNumber());
        }
        final String _tmp_1;
        _tmp_1 = __arrayListToStringTypeConvetor.getString(value.getImageName());
        if (_tmp_1 == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, _tmp_1);
        }
      }
    };
    this.__insertionAdapterOfImages = new EntityInsertionAdapter<Images>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `Images`(`id`,`imageId`,`imageRefrenceNumber`,`imageFileName`,`imageFileNameInStorage`,`referenceNumber`,`winCode`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Images value) {
        stmt.bindLong(1, value.getId());
        if (value.getImageId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindLong(2, value.getImageId());
        }
        if (value.getImageRefrenceNumber() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getImageRefrenceNumber());
        }
        if (value.getImageFileName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getImageFileName());
        }
        if (value.getImageFileNameInStorage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImageFileNameInStorage());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getReferenceNumber());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getWinCode());
        }
      }
    };
    this.__insertionAdapterOfImages_1 = new EntityInsertionAdapter<Images>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `Images`(`id`,`imageId`,`imageRefrenceNumber`,`imageFileName`,`imageFileNameInStorage`,`referenceNumber`,`winCode`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Images value) {
        stmt.bindLong(1, value.getId());
        if (value.getImageId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindLong(2, value.getImageId());
        }
        if (value.getImageRefrenceNumber() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getImageRefrenceNumber());
        }
        if (value.getImageFileName() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getImageFileName());
        }
        if (value.getImageFileNameInStorage() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImageFileNameInStorage());
        }
        if (value.getReferenceNumber() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getReferenceNumber());
        }
        if (value.getWinCode() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getWinCode());
        }
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from workinceptionentity where syncStatus=? and winCode=?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteLocation = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from workinceptionentity where referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteWorkInceptionLocation = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from InceptionLocationEntity where inceptionParentId=?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllLocations = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from InceptionLocationEntity";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteImages = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from Images where imageRefrenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllImages = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from Images";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteImagesBasedOnLocationId = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from Images where imageId=?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdate = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "update workinceptionentity set syncStatus=? where referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdate_1 = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "update WorkInceptionEntity set syncStatus=?,isFromInception=? where referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateInception = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "update workinceptionentity set syncStatus=?,winCode=?,isFromInceptionPage=? where referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateLocation = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "update InceptionLocationEntity set referenceNumber=? where referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfIsEditedstatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "update WorkInceptionEntity set isEdited=? where referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfDelete_1 = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from WorkInceptionEntity where winCode=? OR referenceNumber=?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteSingleInception = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from WorkInceptionEntity where syncStatus=? AND winCode=?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteInceptionDraft = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "delete from WorkInceptionEntity";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(List<WorkInceptionEntity> workInceptionEntities) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfWorkInceptionEntity.insert(workInceptionEntities);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public Long insert(WorkInceptionEntity workInceptionEntity) {
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfWorkInceptionEntity.insertAndReturnId(workInceptionEntity);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public Long insertLocation(InceptionLocationEntity inceptionLocationEntity) {
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfInceptionLocationEntity.insertAndReturnId(inceptionLocationEntity);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertLocationList(List<InceptionLocationEntity> inceptionLocationEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfInceptionLocationEntity.insert(inceptionLocationEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertImages(List<Images> imageEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfImages.insert(imageEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertImages(Images imageEntity) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfImages_1.insert(imageEntity);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(int syncStatus, String wincode) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      if (wincode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, wincode);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDelete.release(_stmt);
    }
  }

  @Override
  public void deleteLocation(String wincode) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteLocation.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (wincode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, wincode);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteLocation.release(_stmt);
    }
  }

  @Override
  public void deleteWorkInceptionLocation(Long inceptionId) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteWorkInceptionLocation.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (inceptionId == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindLong(_argIndex, inceptionId);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteWorkInceptionLocation.release(_stmt);
    }
  }

  @Override
  public void deleteAllLocations() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllLocations.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllLocations.release(_stmt);
    }
  }

  @Override
  public void deleteImages(String id) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteImages.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (id == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, id);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteImages.release(_stmt);
    }
  }

  @Override
  public void deleteAllImages() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllImages.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllImages.release(_stmt);
    }
  }

  @Override
  public void deleteImagesBasedOnLocationId(Long id) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteImagesBasedOnLocationId.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (id == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindLong(_argIndex, id);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteImagesBasedOnLocationId.release(_stmt);
    }
  }

  @Override
  public void update(int syncstatus, String refrenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdate.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncstatus);
      _argIndex = 2;
      if (refrenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, refrenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdate.release(_stmt);
    }
  }

  @Override
  public void update(int syncStatus, boolean isFrominception, String referenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdate_1.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      final int _tmp;
      _tmp = isFrominception ? 1 : 0;
      _stmt.bindLong(_argIndex, _tmp);
      _argIndex = 3;
      if (referenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, referenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdate_1.release(_stmt);
    }
  }

  @Override
  public void updateInception(int syncSentItems, String wincode, int isFromInceptionPage,
      String refrenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateInception.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncSentItems);
      _argIndex = 2;
      if (wincode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, wincode);
      }
      _argIndex = 3;
      _stmt.bindLong(_argIndex, isFromInceptionPage);
      _argIndex = 4;
      if (refrenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, refrenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateInception.release(_stmt);
    }
  }

  @Override
  public void updateLocation(String wincode, String refrenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLocation.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (wincode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, wincode);
      }
      _argIndex = 2;
      if (refrenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, refrenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateLocation.release(_stmt);
    }
  }

  @Override
  public void isEditedstatus(String refrenceNumber, boolean isEdited) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfIsEditedstatus.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      final int _tmp;
      _tmp = isEdited ? 1 : 0;
      _stmt.bindLong(_argIndex, _tmp);
      _argIndex = 2;
      if (refrenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, refrenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfIsEditedstatus.release(_stmt);
    }
  }

  @Override
  public void delete(String wincode, String refrenceNumber) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDelete_1.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      if (wincode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, wincode);
      }
      _argIndex = 2;
      if (refrenceNumber == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, refrenceNumber);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDelete_1.release(_stmt);
    }
  }

  @Override
  public void deleteSingleInception(int syncStatus, String wincode) {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteSingleInception.acquire();
    __db.beginTransaction();
    try {
      int _argIndex = 1;
      _stmt.bindLong(_argIndex, syncStatus);
      _argIndex = 2;
      if (wincode == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindString(_argIndex, wincode);
      }
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteSingleInception.release(_stmt);
    }
  }

  @Override
  public void deleteInceptionDraft() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteInceptionDraft.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteInceptionDraft.release(_stmt);
    }
  }

  @Override
  public List<WorkInceptionEntity> getInceptionDraftLoad(int status) {
    final String _sql = "select * from WorkInceptionEntity where isInceptionInDraft =?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, status);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
      final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
      final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
      final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
      final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
      final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
      final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
      final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
      final List<WorkInceptionEntity> _result = new ArrayList<WorkInceptionEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkInceptionEntity _item;
        _item = new WorkInceptionEntity();
        final Long _tmpId;
        if (_cursor.isNull(_cursorIndexOfId)) {
          _tmpId = null;
        } else {
          _tmpId = _cursor.getLong(_cursorIndexOfId);
        }
        _item.setId(_tmpId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpWorkModifiedAt;
        _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
        _item.setWorkModifiedAt(_tmpWorkModifiedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final boolean _tmpIsInceptionApproved;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
        _tmpIsInceptionApproved = _tmp != 0;
        _item.setInceptionApproved(_tmpIsInceptionApproved);
        final boolean _tmpIsInceptionInDraft;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
        _tmpIsInceptionInDraft = _tmp_1 != 0;
        _item.setInceptionInDraft(_tmpIsInceptionInDraft);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _item.setSubject(_tmpSubject);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _item.setMainCategoryId(_tmpMainCategoryId);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryName;
        _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
        _item.setMainCategoryName(_tmpMainCategoryName);
        final String _tmpDesignation;
        _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
        _item.setDesignation(_tmpDesignation);
        final String _tmpFirstName;
        _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
        _item.setFirstName(_tmpFirstName);
        final String _tmpLastName;
        _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
        _item.setLastName(_tmpLastName);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _item.setUlbName(_tmpUlbName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final String _tmpEmployeeName;
        _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
        _item.setEmployeeName(_tmpEmployeeName);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpSchemeCode;
        _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
        _item.setSchemeCode(_tmpSchemeCode);
        final String _tmpNextApproverDesignation;
        _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
        _item.setNextApproverDesignation(_tmpNextApproverDesignation);
        final String _tmpCurrentApproverDesignation;
        _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
        _item.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _item.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpCurrentApproverEmployeeName;
        _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
        _item.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _item.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployee;
        _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
        _item.setNextApproverEmployee(_tmpNextApproverEmployee);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final Integer _tmpClientCode;
        if (_cursor.isNull(_cursorIndexOfClientCode)) {
          _tmpClientCode = null;
        } else {
          _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
        }
        _item.setClientCode(_tmpClientCode);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _item.setClientName(_tmpClientName);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _item.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final boolean _tmpIsEdited;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
        _tmpIsEdited = _tmp_2 != 0;
        _item.setEdited(_tmpIsEdited);
        final boolean _tmpIsFromInceptionPage;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
        _tmpIsFromInceptionPage = _tmp_3 != 0;
        _item.setFromInceptionPage(_tmpIsFromInceptionPage);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item.setScheme(_tmpScheme);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final boolean _tmpIsFromInception;
        final int _tmp_4;
        _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
        _tmpIsFromInception = _tmp_4 != 0;
        _item.setFromInception(_tmpIsFromInception);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final boolean _tmpSubmitStatus;
        final int _tmp_5;
        _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
        _tmpSubmitStatus = _tmp_5 != 0;
        _item.setSubmitStatus(_tmpSubmitStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<InceptionLocationEntity> getLocations(int id) {
    final String _sql = "select * from InceptionLocationEntity where inceptionParentId=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfInceptionParentId = _cursor.getColumnIndexOrThrow("inceptionParentId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfSequence = _cursor.getColumnIndexOrThrow("sequence");
      final int _cursorIndexOfAccuracy = _cursor.getColumnIndexOrThrow("accuracy");
      final int _cursorIndexOfImageIdentificationReferenceNumber = _cursor.getColumnIndexOrThrow("imageIdentificationReferenceNumber");
      final int _cursorIndexOfImageFileNames = _cursor.getColumnIndexOrThrow("imageFileNames");
      final int _cursorIndexOfGpsAddress = _cursor.getColumnIndexOrThrow("gpsAddress");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfImageName = _cursor.getColumnIndexOrThrow("imageName");
      final List<InceptionLocationEntity> _result = new ArrayList<InceptionLocationEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final InceptionLocationEntity _item;
        _item = new InceptionLocationEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final Long _tmpInceptionParentId;
        if (_cursor.isNull(_cursorIndexOfInceptionParentId)) {
          _tmpInceptionParentId = null;
        } else {
          _tmpInceptionParentId = _cursor.getLong(_cursorIndexOfInceptionParentId);
        }
        _item.setInceptionParentId(_tmpInceptionParentId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final int _tmpSequence;
        _tmpSequence = _cursor.getInt(_cursorIndexOfSequence);
        _item.setSequence(_tmpSequence);
        final float _tmpAccuracy;
        _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
        _item.setAccuracy(_tmpAccuracy);
        final String _tmpImageIdentificationReferenceNumber;
        _tmpImageIdentificationReferenceNumber = _cursor.getString(_cursorIndexOfImageIdentificationReferenceNumber);
        _item.setImageIdentificationReferenceNumber(_tmpImageIdentificationReferenceNumber);
        final List<String> _tmpImageFileNames;
        final String _tmp;
        _tmp = _cursor.getString(_cursorIndexOfImageFileNames);
        _tmpImageFileNames = __arrayListToStringTypeConvetor.getList(_tmp);
        _item.setImageFileNames(_tmpImageFileNames);
        final String _tmpGpsAddress;
        _tmpGpsAddress = _cursor.getString(_cursorIndexOfGpsAddress);
        _item.setGpsAddress(_tmpGpsAddress);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final List<String> _tmpImageName;
        final String _tmp_1;
        _tmp_1 = _cursor.getString(_cursorIndexOfImageName);
        _tmpImageName = __arrayListToStringTypeConvetor.getList(_tmp_1);
        _item.setImageName(_tmpImageName);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<InceptionLocationEntity> getInceptionLocations(String id) {
    final String _sql = "select * from InceptionLocationEntity where referenceNumber=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfInceptionParentId = _cursor.getColumnIndexOrThrow("inceptionParentId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfSequence = _cursor.getColumnIndexOrThrow("sequence");
      final int _cursorIndexOfAccuracy = _cursor.getColumnIndexOrThrow("accuracy");
      final int _cursorIndexOfImageIdentificationReferenceNumber = _cursor.getColumnIndexOrThrow("imageIdentificationReferenceNumber");
      final int _cursorIndexOfImageFileNames = _cursor.getColumnIndexOrThrow("imageFileNames");
      final int _cursorIndexOfGpsAddress = _cursor.getColumnIndexOrThrow("gpsAddress");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfImageName = _cursor.getColumnIndexOrThrow("imageName");
      final List<InceptionLocationEntity> _result = new ArrayList<InceptionLocationEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final InceptionLocationEntity _item;
        _item = new InceptionLocationEntity();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final Long _tmpInceptionParentId;
        if (_cursor.isNull(_cursorIndexOfInceptionParentId)) {
          _tmpInceptionParentId = null;
        } else {
          _tmpInceptionParentId = _cursor.getLong(_cursorIndexOfInceptionParentId);
        }
        _item.setInceptionParentId(_tmpInceptionParentId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final int _tmpSequence;
        _tmpSequence = _cursor.getInt(_cursorIndexOfSequence);
        _item.setSequence(_tmpSequence);
        final float _tmpAccuracy;
        _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
        _item.setAccuracy(_tmpAccuracy);
        final String _tmpImageIdentificationReferenceNumber;
        _tmpImageIdentificationReferenceNumber = _cursor.getString(_cursorIndexOfImageIdentificationReferenceNumber);
        _item.setImageIdentificationReferenceNumber(_tmpImageIdentificationReferenceNumber);
        final List<String> _tmpImageFileNames;
        final String _tmp;
        _tmp = _cursor.getString(_cursorIndexOfImageFileNames);
        _tmpImageFileNames = __arrayListToStringTypeConvetor.getList(_tmp);
        _item.setImageFileNames(_tmpImageFileNames);
        final String _tmpGpsAddress;
        _tmpGpsAddress = _cursor.getString(_cursorIndexOfGpsAddress);
        _item.setGpsAddress(_tmpGpsAddress);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final List<String> _tmpImageName;
        final String _tmp_1;
        _tmp_1 = _cursor.getString(_cursorIndexOfImageName);
        _tmpImageName = __arrayListToStringTypeConvetor.getList(_tmp_1);
        _item.setImageName(_tmpImageName);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public WorkInceptionEntity getIncetpion(String wincode, String recordID) {
    final String _sql = "select * from WorkInceptionEntity where winCode=? OR referenceNumber=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (wincode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, wincode);
    }
    _argIndex = 2;
    if (recordID == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, recordID);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
      final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
      final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
      final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
      final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
      final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
      final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
      final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
      final WorkInceptionEntity _result;
      if(_cursor.moveToFirst()) {
        _result = new WorkInceptionEntity();
        final Long _tmpId;
        if (_cursor.isNull(_cursorIndexOfId)) {
          _tmpId = null;
        } else {
          _tmpId = _cursor.getLong(_cursorIndexOfId);
        }
        _result.setId(_tmpId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final long _tmpWorkModifiedAt;
        _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
        _result.setWorkModifiedAt(_tmpWorkModifiedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _result.setGpsLocation(_tmpGpsLocation);
        final boolean _tmpIsInceptionApproved;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
        _tmpIsInceptionApproved = _tmp != 0;
        _result.setInceptionApproved(_tmpIsInceptionApproved);
        final boolean _tmpIsInceptionInDraft;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
        _tmpIsInceptionInDraft = _tmp_1 != 0;
        _result.setInceptionInDraft(_tmpIsInceptionInDraft);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _result.setSubject(_tmpSubject);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _result.setWorkName(_tmpWorkName);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _result.setMainCategoryId(_tmpMainCategoryId);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _result.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryName;
        _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
        _result.setMainCategoryName(_tmpMainCategoryName);
        final String _tmpDesignation;
        _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
        _result.setDesignation(_tmpDesignation);
        final String _tmpFirstName;
        _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
        _result.setFirstName(_tmpFirstName);
        final String _tmpLastName;
        _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
        _result.setLastName(_tmpLastName);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _result.setUlbName(_tmpUlbName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _result.setDescription(_tmpDescription);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _result.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _result.setUlbId(_tmpUlbId);
        final String _tmpEmployeeName;
        _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
        _result.setEmployeeName(_tmpEmployeeName);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _result.setWinCode(_tmpWinCode);
        final String _tmpSchemeCode;
        _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
        _result.setSchemeCode(_tmpSchemeCode);
        final String _tmpNextApproverDesignation;
        _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
        _result.setNextApproverDesignation(_tmpNextApproverDesignation);
        final String _tmpCurrentApproverDesignation;
        _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
        _result.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _result.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpCurrentApproverEmployeeName;
        _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
        _result.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _result.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployee;
        _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
        _result.setNextApproverEmployee(_tmpNextApproverEmployee);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _result.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _result.setEmployeeId(_tmpEmployeeId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _result.setName(_tmpName);
        final Integer _tmpClientCode;
        if (_cursor.isNull(_cursorIndexOfClientCode)) {
          _tmpClientCode = null;
        } else {
          _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
        }
        _result.setClientCode(_tmpClientCode);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _result.setClientName(_tmpClientName);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _result.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _result.setComments(_tmpComments);
        final boolean _tmpIsEdited;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
        _tmpIsEdited = _tmp_2 != 0;
        _result.setEdited(_tmpIsEdited);
        final boolean _tmpIsFromInceptionPage;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
        _tmpIsFromInceptionPage = _tmp_3 != 0;
        _result.setFromInceptionPage(_tmpIsFromInceptionPage);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _result.setScheme(_tmpScheme);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _result.setFileNumber(_tmpFileNumber);
        final boolean _tmpIsFromInception;
        final int _tmp_4;
        _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
        _tmpIsFromInception = _tmp_4 != 0;
        _result.setFromInception(_tmpIsFromInception);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _result.setSyncStatus(_tmpSyncStatus);
        final boolean _tmpSubmitStatus;
        final int _tmp_5;
        _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
        _tmpSubmitStatus = _tmp_5 != 0;
        _result.setSubmitStatus(_tmpSubmitStatus);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public WorkInceptionLocationAssociation getInceptionView(String wincode, String recordID) {
    final String _sql = "select * from WorkInceptionEntity where winCode=? OR referenceNumber=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (wincode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, wincode);
    }
    _argIndex = 2;
    if (recordID == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, recordID);
    }
    __db.beginTransaction();
    try {
      final Cursor _cursor = __db.query(_statement);
      try {
        final ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>> _collectionInceptionLocationEntities = new ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>>();
        final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
        final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
        final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
        final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
        final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
        final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
        final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
        final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
        final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
        final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
        final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
        final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
        final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
        final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
        final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
        final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
        final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
        final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
        final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
        final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
        final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
        final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
        final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
        final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
        final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
        final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
        final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
        final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
        final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
        final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
        final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
        final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
        final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
        final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
        final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
        final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
        final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
        final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
        final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
        final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
        final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
        final WorkInceptionLocationAssociation _result;
        if(_cursor.moveToFirst()) {
          final WorkInceptionEntity _tmpWorkInceptionEntity;
          if (! (_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfCreatedAt) && _cursor.isNull(_cursorIndexOfWorkModifiedAt) && _cursor.isNull(_cursorIndexOfGpsLocation) && _cursor.isNull(_cursorIndexOfIsInceptionApproved) && _cursor.isNull(_cursorIndexOfIsInceptionInDraft) && _cursor.isNull(_cursorIndexOfSubject) && _cursor.isNull(_cursorIndexOfWorkName) && _cursor.isNull(_cursorIndexOfMainCategoryId) && _cursor.isNull(_cursorIndexOfMainCategory) && _cursor.isNull(_cursorIndexOfMainCategoryName) && _cursor.isNull(_cursorIndexOfDesignation) && _cursor.isNull(_cursorIndexOfFirstName) && _cursor.isNull(_cursorIndexOfLastName) && _cursor.isNull(_cursorIndexOfUlbName) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfEngineerSignature) && _cursor.isNull(_cursorIndexOfUlbId) && _cursor.isNull(_cursorIndexOfEmployeeName) && _cursor.isNull(_cursorIndexOfWinCode) && _cursor.isNull(_cursorIndexOfSchemeCode) && _cursor.isNull(_cursorIndexOfNextApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentStatus) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeName) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeId) && _cursor.isNull(_cursorIndexOfNextApproverEmployee) && _cursor.isNull(_cursorIndexOfReferenceNumber) && _cursor.isNull(_cursorIndexOfEmployeeId) && _cursor.isNull(_cursorIndexOfName) && _cursor.isNull(_cursorIndexOfClientCode) && _cursor.isNull(_cursorIndexOfClientName) && _cursor.isNull(_cursorIndexOfNextApproverEmployeeId) && _cursor.isNull(_cursorIndexOfComments) && _cursor.isNull(_cursorIndexOfIsEdited) && _cursor.isNull(_cursorIndexOfIsFromInceptionPage) && _cursor.isNull(_cursorIndexOfScheme) && _cursor.isNull(_cursorIndexOfFileNumber) && _cursor.isNull(_cursorIndexOfIsFromInception) && _cursor.isNull(_cursorIndexOfSyncStatus) && _cursor.isNull(_cursorIndexOfSubmitStatus))) {
            _tmpWorkInceptionEntity = new WorkInceptionEntity();
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            _tmpWorkInceptionEntity.setId(_tmpId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _tmpWorkInceptionEntity.setCreatedAt(_tmpCreatedAt);
            final long _tmpWorkModifiedAt;
            _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
            _tmpWorkInceptionEntity.setWorkModifiedAt(_tmpWorkModifiedAt);
            final String _tmpGpsLocation;
            _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
            _tmpWorkInceptionEntity.setGpsLocation(_tmpGpsLocation);
            final boolean _tmpIsInceptionApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
            _tmpIsInceptionApproved = _tmp != 0;
            _tmpWorkInceptionEntity.setInceptionApproved(_tmpIsInceptionApproved);
            final boolean _tmpIsInceptionInDraft;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
            _tmpIsInceptionInDraft = _tmp_1 != 0;
            _tmpWorkInceptionEntity.setInceptionInDraft(_tmpIsInceptionInDraft);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            _tmpWorkInceptionEntity.setSubject(_tmpSubject);
            final String _tmpWorkName;
            _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
            _tmpWorkInceptionEntity.setWorkName(_tmpWorkName);
            final String _tmpMainCategoryId;
            _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
            _tmpWorkInceptionEntity.setMainCategoryId(_tmpMainCategoryId);
            final String _tmpMainCategory;
            _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
            _tmpWorkInceptionEntity.setMainCategory(_tmpMainCategory);
            final String _tmpMainCategoryName;
            _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
            _tmpWorkInceptionEntity.setMainCategoryName(_tmpMainCategoryName);
            final String _tmpDesignation;
            _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            _tmpWorkInceptionEntity.setDesignation(_tmpDesignation);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            _tmpWorkInceptionEntity.setFirstName(_tmpFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            _tmpWorkInceptionEntity.setLastName(_tmpLastName);
            final String _tmpUlbName;
            _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
            _tmpWorkInceptionEntity.setUlbName(_tmpUlbName);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _tmpWorkInceptionEntity.setDescription(_tmpDescription);
            final String _tmpEngineerSignature;
            _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
            _tmpWorkInceptionEntity.setEngineerSignature(_tmpEngineerSignature);
            final String _tmpUlbId;
            _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
            _tmpWorkInceptionEntity.setUlbId(_tmpUlbId);
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            _tmpWorkInceptionEntity.setEmployeeName(_tmpEmployeeName);
            final String _tmpWinCode;
            _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
            _tmpWorkInceptionEntity.setWinCode(_tmpWinCode);
            final String _tmpSchemeCode;
            _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
            _tmpWorkInceptionEntity.setSchemeCode(_tmpSchemeCode);
            final String _tmpNextApproverDesignation;
            _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
            _tmpWorkInceptionEntity.setNextApproverDesignation(_tmpNextApproverDesignation);
            final String _tmpCurrentApproverDesignation;
            _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
            _tmpWorkInceptionEntity.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
            final String _tmpCurrentStatus;
            _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
            _tmpWorkInceptionEntity.setCurrentStatus(_tmpCurrentStatus);
            final String _tmpCurrentApproverEmployeeName;
            _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
            final String _tmpCurrentApproverEmployeeId;
            _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
            final String _tmpNextApproverEmployee;
            _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
            _tmpWorkInceptionEntity.setNextApproverEmployee(_tmpNextApproverEmployee);
            final String _tmpReferenceNumber;
            _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
            _tmpWorkInceptionEntity.setReferenceNumber(_tmpReferenceNumber);
            final String _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            _tmpWorkInceptionEntity.setEmployeeId(_tmpEmployeeId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            _tmpWorkInceptionEntity.setName(_tmpName);
            final Integer _tmpClientCode;
            if (_cursor.isNull(_cursorIndexOfClientCode)) {
              _tmpClientCode = null;
            } else {
              _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
            }
            _tmpWorkInceptionEntity.setClientCode(_tmpClientCode);
            final String _tmpClientName;
            _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
            _tmpWorkInceptionEntity.setClientName(_tmpClientName);
            final String _tmpNextApproverEmployeeId;
            _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
            _tmpWorkInceptionEntity.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            _tmpWorkInceptionEntity.setComments(_tmpComments);
            final boolean _tmpIsEdited;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp_2 != 0;
            _tmpWorkInceptionEntity.setEdited(_tmpIsEdited);
            final boolean _tmpIsFromInceptionPage;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
            _tmpIsFromInceptionPage = _tmp_3 != 0;
            _tmpWorkInceptionEntity.setFromInceptionPage(_tmpIsFromInceptionPage);
            final String _tmpScheme;
            _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
            _tmpWorkInceptionEntity.setScheme(_tmpScheme);
            final String _tmpFileNumber;
            _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
            _tmpWorkInceptionEntity.setFileNumber(_tmpFileNumber);
            final boolean _tmpIsFromInception;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
            _tmpIsFromInception = _tmp_4 != 0;
            _tmpWorkInceptionEntity.setFromInception(_tmpIsFromInception);
            final int _tmpSyncStatus;
            _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
            _tmpWorkInceptionEntity.setSyncStatus(_tmpSyncStatus);
            final boolean _tmpSubmitStatus;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
            _tmpSubmitStatus = _tmp_5 != 0;
            _tmpWorkInceptionEntity.setSubmitStatus(_tmpSubmitStatus);
          }  else  {
            _tmpWorkInceptionEntity = null;
          }
          _result = new WorkInceptionLocationAssociation();
          if (!_cursor.isNull(_cursorIndexOfId)) {
            final Long _tmpKey = _cursor.getLong(_cursorIndexOfId);
            ArrayList<LocationImagesDetailsEntity> _tmpCollection = _collectionInceptionLocationEntities.get(_tmpKey);
            if(_tmpCollection == null) {
              _tmpCollection = new ArrayList<LocationImagesDetailsEntity>();
              _collectionInceptionLocationEntities.put(_tmpKey, _tmpCollection);
            }
            _result.inceptionLocationEntities = _tmpCollection;
          }
          _result.setWorkInceptionEntity(_tmpWorkInceptionEntity);
        } else {
          _result = null;
        }
        __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(_collectionInceptionLocationEntities);
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<WorkInceptionLocationAssociation> getInceptionList() {
    final String _sql = "select * from WorkInceptionEntity";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.beginTransaction();
    try {
      final Cursor _cursor = __db.query(_statement);
      try {
        final ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>> _collectionInceptionLocationEntities = new ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>>();
        final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
        final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
        final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
        final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
        final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
        final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
        final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
        final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
        final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
        final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
        final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
        final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
        final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
        final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
        final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
        final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
        final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
        final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
        final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
        final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
        final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
        final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
        final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
        final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
        final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
        final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
        final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
        final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
        final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
        final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
        final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
        final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
        final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
        final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
        final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
        final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
        final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
        final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
        final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
        final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
        final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
        final List<WorkInceptionLocationAssociation> _result = new ArrayList<WorkInceptionLocationAssociation>(_cursor.getCount());
        while(_cursor.moveToNext()) {
          final WorkInceptionLocationAssociation _item;
          final WorkInceptionEntity _tmpWorkInceptionEntity;
          if (! (_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfCreatedAt) && _cursor.isNull(_cursorIndexOfWorkModifiedAt) && _cursor.isNull(_cursorIndexOfGpsLocation) && _cursor.isNull(_cursorIndexOfIsInceptionApproved) && _cursor.isNull(_cursorIndexOfIsInceptionInDraft) && _cursor.isNull(_cursorIndexOfSubject) && _cursor.isNull(_cursorIndexOfWorkName) && _cursor.isNull(_cursorIndexOfMainCategoryId) && _cursor.isNull(_cursorIndexOfMainCategory) && _cursor.isNull(_cursorIndexOfMainCategoryName) && _cursor.isNull(_cursorIndexOfDesignation) && _cursor.isNull(_cursorIndexOfFirstName) && _cursor.isNull(_cursorIndexOfLastName) && _cursor.isNull(_cursorIndexOfUlbName) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfEngineerSignature) && _cursor.isNull(_cursorIndexOfUlbId) && _cursor.isNull(_cursorIndexOfEmployeeName) && _cursor.isNull(_cursorIndexOfWinCode) && _cursor.isNull(_cursorIndexOfSchemeCode) && _cursor.isNull(_cursorIndexOfNextApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentStatus) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeName) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeId) && _cursor.isNull(_cursorIndexOfNextApproverEmployee) && _cursor.isNull(_cursorIndexOfReferenceNumber) && _cursor.isNull(_cursorIndexOfEmployeeId) && _cursor.isNull(_cursorIndexOfName) && _cursor.isNull(_cursorIndexOfClientCode) && _cursor.isNull(_cursorIndexOfClientName) && _cursor.isNull(_cursorIndexOfNextApproverEmployeeId) && _cursor.isNull(_cursorIndexOfComments) && _cursor.isNull(_cursorIndexOfIsEdited) && _cursor.isNull(_cursorIndexOfIsFromInceptionPage) && _cursor.isNull(_cursorIndexOfScheme) && _cursor.isNull(_cursorIndexOfFileNumber) && _cursor.isNull(_cursorIndexOfIsFromInception) && _cursor.isNull(_cursorIndexOfSyncStatus) && _cursor.isNull(_cursorIndexOfSubmitStatus))) {
            _tmpWorkInceptionEntity = new WorkInceptionEntity();
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            _tmpWorkInceptionEntity.setId(_tmpId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _tmpWorkInceptionEntity.setCreatedAt(_tmpCreatedAt);
            final long _tmpWorkModifiedAt;
            _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
            _tmpWorkInceptionEntity.setWorkModifiedAt(_tmpWorkModifiedAt);
            final String _tmpGpsLocation;
            _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
            _tmpWorkInceptionEntity.setGpsLocation(_tmpGpsLocation);
            final boolean _tmpIsInceptionApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
            _tmpIsInceptionApproved = _tmp != 0;
            _tmpWorkInceptionEntity.setInceptionApproved(_tmpIsInceptionApproved);
            final boolean _tmpIsInceptionInDraft;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
            _tmpIsInceptionInDraft = _tmp_1 != 0;
            _tmpWorkInceptionEntity.setInceptionInDraft(_tmpIsInceptionInDraft);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            _tmpWorkInceptionEntity.setSubject(_tmpSubject);
            final String _tmpWorkName;
            _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
            _tmpWorkInceptionEntity.setWorkName(_tmpWorkName);
            final String _tmpMainCategoryId;
            _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
            _tmpWorkInceptionEntity.setMainCategoryId(_tmpMainCategoryId);
            final String _tmpMainCategory;
            _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
            _tmpWorkInceptionEntity.setMainCategory(_tmpMainCategory);
            final String _tmpMainCategoryName;
            _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
            _tmpWorkInceptionEntity.setMainCategoryName(_tmpMainCategoryName);
            final String _tmpDesignation;
            _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            _tmpWorkInceptionEntity.setDesignation(_tmpDesignation);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            _tmpWorkInceptionEntity.setFirstName(_tmpFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            _tmpWorkInceptionEntity.setLastName(_tmpLastName);
            final String _tmpUlbName;
            _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
            _tmpWorkInceptionEntity.setUlbName(_tmpUlbName);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _tmpWorkInceptionEntity.setDescription(_tmpDescription);
            final String _tmpEngineerSignature;
            _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
            _tmpWorkInceptionEntity.setEngineerSignature(_tmpEngineerSignature);
            final String _tmpUlbId;
            _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
            _tmpWorkInceptionEntity.setUlbId(_tmpUlbId);
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            _tmpWorkInceptionEntity.setEmployeeName(_tmpEmployeeName);
            final String _tmpWinCode;
            _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
            _tmpWorkInceptionEntity.setWinCode(_tmpWinCode);
            final String _tmpSchemeCode;
            _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
            _tmpWorkInceptionEntity.setSchemeCode(_tmpSchemeCode);
            final String _tmpNextApproverDesignation;
            _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
            _tmpWorkInceptionEntity.setNextApproverDesignation(_tmpNextApproverDesignation);
            final String _tmpCurrentApproverDesignation;
            _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
            _tmpWorkInceptionEntity.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
            final String _tmpCurrentStatus;
            _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
            _tmpWorkInceptionEntity.setCurrentStatus(_tmpCurrentStatus);
            final String _tmpCurrentApproverEmployeeName;
            _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
            final String _tmpCurrentApproverEmployeeId;
            _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
            final String _tmpNextApproverEmployee;
            _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
            _tmpWorkInceptionEntity.setNextApproverEmployee(_tmpNextApproverEmployee);
            final String _tmpReferenceNumber;
            _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
            _tmpWorkInceptionEntity.setReferenceNumber(_tmpReferenceNumber);
            final String _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            _tmpWorkInceptionEntity.setEmployeeId(_tmpEmployeeId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            _tmpWorkInceptionEntity.setName(_tmpName);
            final Integer _tmpClientCode;
            if (_cursor.isNull(_cursorIndexOfClientCode)) {
              _tmpClientCode = null;
            } else {
              _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
            }
            _tmpWorkInceptionEntity.setClientCode(_tmpClientCode);
            final String _tmpClientName;
            _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
            _tmpWorkInceptionEntity.setClientName(_tmpClientName);
            final String _tmpNextApproverEmployeeId;
            _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
            _tmpWorkInceptionEntity.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            _tmpWorkInceptionEntity.setComments(_tmpComments);
            final boolean _tmpIsEdited;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp_2 != 0;
            _tmpWorkInceptionEntity.setEdited(_tmpIsEdited);
            final boolean _tmpIsFromInceptionPage;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
            _tmpIsFromInceptionPage = _tmp_3 != 0;
            _tmpWorkInceptionEntity.setFromInceptionPage(_tmpIsFromInceptionPage);
            final String _tmpScheme;
            _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
            _tmpWorkInceptionEntity.setScheme(_tmpScheme);
            final String _tmpFileNumber;
            _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
            _tmpWorkInceptionEntity.setFileNumber(_tmpFileNumber);
            final boolean _tmpIsFromInception;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
            _tmpIsFromInception = _tmp_4 != 0;
            _tmpWorkInceptionEntity.setFromInception(_tmpIsFromInception);
            final int _tmpSyncStatus;
            _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
            _tmpWorkInceptionEntity.setSyncStatus(_tmpSyncStatus);
            final boolean _tmpSubmitStatus;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
            _tmpSubmitStatus = _tmp_5 != 0;
            _tmpWorkInceptionEntity.setSubmitStatus(_tmpSubmitStatus);
          }  else  {
            _tmpWorkInceptionEntity = null;
          }
          _item = new WorkInceptionLocationAssociation();
          if (!_cursor.isNull(_cursorIndexOfId)) {
            final Long _tmpKey = _cursor.getLong(_cursorIndexOfId);
            ArrayList<LocationImagesDetailsEntity> _tmpCollection = _collectionInceptionLocationEntities.get(_tmpKey);
            if(_tmpCollection == null) {
              _tmpCollection = new ArrayList<LocationImagesDetailsEntity>();
              _collectionInceptionLocationEntities.put(_tmpKey, _tmpCollection);
            }
            _item.inceptionLocationEntities = _tmpCollection;
          }
          _item.setWorkInceptionEntity(_tmpWorkInceptionEntity);
          _result.add(_item);
        }
        __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(_collectionInceptionLocationEntities);
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<WorkInceptionLocationAssociation> getIncetionListData(int syncStatus, int type) {
    final String _sql = "select * from WorkInceptionEntity where syncStatus=? AND isInceptionInDraft=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, syncStatus);
    _argIndex = 2;
    _statement.bindLong(_argIndex, type);
    __db.beginTransaction();
    try {
      final Cursor _cursor = __db.query(_statement);
      try {
        final ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>> _collectionInceptionLocationEntities = new ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>>();
        final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
        final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
        final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
        final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
        final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
        final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
        final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
        final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
        final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
        final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
        final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
        final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
        final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
        final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
        final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
        final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
        final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
        final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
        final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
        final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
        final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
        final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
        final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
        final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
        final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
        final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
        final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
        final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
        final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
        final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
        final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
        final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
        final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
        final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
        final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
        final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
        final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
        final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
        final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
        final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
        final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
        final List<WorkInceptionLocationAssociation> _result = new ArrayList<WorkInceptionLocationAssociation>(_cursor.getCount());
        while(_cursor.moveToNext()) {
          final WorkInceptionLocationAssociation _item;
          final WorkInceptionEntity _tmpWorkInceptionEntity;
          if (! (_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfCreatedAt) && _cursor.isNull(_cursorIndexOfWorkModifiedAt) && _cursor.isNull(_cursorIndexOfGpsLocation) && _cursor.isNull(_cursorIndexOfIsInceptionApproved) && _cursor.isNull(_cursorIndexOfIsInceptionInDraft) && _cursor.isNull(_cursorIndexOfSubject) && _cursor.isNull(_cursorIndexOfWorkName) && _cursor.isNull(_cursorIndexOfMainCategoryId) && _cursor.isNull(_cursorIndexOfMainCategory) && _cursor.isNull(_cursorIndexOfMainCategoryName) && _cursor.isNull(_cursorIndexOfDesignation) && _cursor.isNull(_cursorIndexOfFirstName) && _cursor.isNull(_cursorIndexOfLastName) && _cursor.isNull(_cursorIndexOfUlbName) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfEngineerSignature) && _cursor.isNull(_cursorIndexOfUlbId) && _cursor.isNull(_cursorIndexOfEmployeeName) && _cursor.isNull(_cursorIndexOfWinCode) && _cursor.isNull(_cursorIndexOfSchemeCode) && _cursor.isNull(_cursorIndexOfNextApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentStatus) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeName) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeId) && _cursor.isNull(_cursorIndexOfNextApproverEmployee) && _cursor.isNull(_cursorIndexOfReferenceNumber) && _cursor.isNull(_cursorIndexOfEmployeeId) && _cursor.isNull(_cursorIndexOfName) && _cursor.isNull(_cursorIndexOfClientCode) && _cursor.isNull(_cursorIndexOfClientName) && _cursor.isNull(_cursorIndexOfNextApproverEmployeeId) && _cursor.isNull(_cursorIndexOfComments) && _cursor.isNull(_cursorIndexOfIsEdited) && _cursor.isNull(_cursorIndexOfIsFromInceptionPage) && _cursor.isNull(_cursorIndexOfScheme) && _cursor.isNull(_cursorIndexOfFileNumber) && _cursor.isNull(_cursorIndexOfIsFromInception) && _cursor.isNull(_cursorIndexOfSyncStatus) && _cursor.isNull(_cursorIndexOfSubmitStatus))) {
            _tmpWorkInceptionEntity = new WorkInceptionEntity();
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            _tmpWorkInceptionEntity.setId(_tmpId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _tmpWorkInceptionEntity.setCreatedAt(_tmpCreatedAt);
            final long _tmpWorkModifiedAt;
            _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
            _tmpWorkInceptionEntity.setWorkModifiedAt(_tmpWorkModifiedAt);
            final String _tmpGpsLocation;
            _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
            _tmpWorkInceptionEntity.setGpsLocation(_tmpGpsLocation);
            final boolean _tmpIsInceptionApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
            _tmpIsInceptionApproved = _tmp != 0;
            _tmpWorkInceptionEntity.setInceptionApproved(_tmpIsInceptionApproved);
            final boolean _tmpIsInceptionInDraft;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
            _tmpIsInceptionInDraft = _tmp_1 != 0;
            _tmpWorkInceptionEntity.setInceptionInDraft(_tmpIsInceptionInDraft);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            _tmpWorkInceptionEntity.setSubject(_tmpSubject);
            final String _tmpWorkName;
            _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
            _tmpWorkInceptionEntity.setWorkName(_tmpWorkName);
            final String _tmpMainCategoryId;
            _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
            _tmpWorkInceptionEntity.setMainCategoryId(_tmpMainCategoryId);
            final String _tmpMainCategory;
            _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
            _tmpWorkInceptionEntity.setMainCategory(_tmpMainCategory);
            final String _tmpMainCategoryName;
            _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
            _tmpWorkInceptionEntity.setMainCategoryName(_tmpMainCategoryName);
            final String _tmpDesignation;
            _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            _tmpWorkInceptionEntity.setDesignation(_tmpDesignation);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            _tmpWorkInceptionEntity.setFirstName(_tmpFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            _tmpWorkInceptionEntity.setLastName(_tmpLastName);
            final String _tmpUlbName;
            _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
            _tmpWorkInceptionEntity.setUlbName(_tmpUlbName);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _tmpWorkInceptionEntity.setDescription(_tmpDescription);
            final String _tmpEngineerSignature;
            _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
            _tmpWorkInceptionEntity.setEngineerSignature(_tmpEngineerSignature);
            final String _tmpUlbId;
            _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
            _tmpWorkInceptionEntity.setUlbId(_tmpUlbId);
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            _tmpWorkInceptionEntity.setEmployeeName(_tmpEmployeeName);
            final String _tmpWinCode;
            _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
            _tmpWorkInceptionEntity.setWinCode(_tmpWinCode);
            final String _tmpSchemeCode;
            _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
            _tmpWorkInceptionEntity.setSchemeCode(_tmpSchemeCode);
            final String _tmpNextApproverDesignation;
            _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
            _tmpWorkInceptionEntity.setNextApproverDesignation(_tmpNextApproverDesignation);
            final String _tmpCurrentApproverDesignation;
            _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
            _tmpWorkInceptionEntity.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
            final String _tmpCurrentStatus;
            _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
            _tmpWorkInceptionEntity.setCurrentStatus(_tmpCurrentStatus);
            final String _tmpCurrentApproverEmployeeName;
            _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
            final String _tmpCurrentApproverEmployeeId;
            _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
            final String _tmpNextApproverEmployee;
            _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
            _tmpWorkInceptionEntity.setNextApproverEmployee(_tmpNextApproverEmployee);
            final String _tmpReferenceNumber;
            _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
            _tmpWorkInceptionEntity.setReferenceNumber(_tmpReferenceNumber);
            final String _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            _tmpWorkInceptionEntity.setEmployeeId(_tmpEmployeeId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            _tmpWorkInceptionEntity.setName(_tmpName);
            final Integer _tmpClientCode;
            if (_cursor.isNull(_cursorIndexOfClientCode)) {
              _tmpClientCode = null;
            } else {
              _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
            }
            _tmpWorkInceptionEntity.setClientCode(_tmpClientCode);
            final String _tmpClientName;
            _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
            _tmpWorkInceptionEntity.setClientName(_tmpClientName);
            final String _tmpNextApproverEmployeeId;
            _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
            _tmpWorkInceptionEntity.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            _tmpWorkInceptionEntity.setComments(_tmpComments);
            final boolean _tmpIsEdited;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp_2 != 0;
            _tmpWorkInceptionEntity.setEdited(_tmpIsEdited);
            final boolean _tmpIsFromInceptionPage;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
            _tmpIsFromInceptionPage = _tmp_3 != 0;
            _tmpWorkInceptionEntity.setFromInceptionPage(_tmpIsFromInceptionPage);
            final String _tmpScheme;
            _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
            _tmpWorkInceptionEntity.setScheme(_tmpScheme);
            final String _tmpFileNumber;
            _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
            _tmpWorkInceptionEntity.setFileNumber(_tmpFileNumber);
            final boolean _tmpIsFromInception;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
            _tmpIsFromInception = _tmp_4 != 0;
            _tmpWorkInceptionEntity.setFromInception(_tmpIsFromInception);
            final int _tmpSyncStatus;
            _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
            _tmpWorkInceptionEntity.setSyncStatus(_tmpSyncStatus);
            final boolean _tmpSubmitStatus;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
            _tmpSubmitStatus = _tmp_5 != 0;
            _tmpWorkInceptionEntity.setSubmitStatus(_tmpSubmitStatus);
          }  else  {
            _tmpWorkInceptionEntity = null;
          }
          _item = new WorkInceptionLocationAssociation();
          if (!_cursor.isNull(_cursorIndexOfId)) {
            final Long _tmpKey = _cursor.getLong(_cursorIndexOfId);
            ArrayList<LocationImagesDetailsEntity> _tmpCollection = _collectionInceptionLocationEntities.get(_tmpKey);
            if(_tmpCollection == null) {
              _tmpCollection = new ArrayList<LocationImagesDetailsEntity>();
              _collectionInceptionLocationEntities.put(_tmpKey, _tmpCollection);
            }
            _item.inceptionLocationEntities = _tmpCollection;
          }
          _item.setWorkInceptionEntity(_tmpWorkInceptionEntity);
          _result.add(_item);
        }
        __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(_collectionInceptionLocationEntities);
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<WorkInceptionLocationAssociation> getDraftIncetionListData(int type) {
    final String _sql = "select * from WorkInceptionEntity where isInceptionInDraft=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, type);
    __db.beginTransaction();
    try {
      final Cursor _cursor = __db.query(_statement);
      try {
        final ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>> _collectionInceptionLocationEntities = new ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>>();
        final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
        final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
        final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
        final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
        final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
        final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
        final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
        final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
        final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
        final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
        final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
        final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
        final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
        final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
        final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
        final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
        final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
        final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
        final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
        final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
        final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
        final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
        final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
        final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
        final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
        final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
        final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
        final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
        final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
        final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
        final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
        final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
        final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
        final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
        final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
        final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
        final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
        final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
        final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
        final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
        final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
        final List<WorkInceptionLocationAssociation> _result = new ArrayList<WorkInceptionLocationAssociation>(_cursor.getCount());
        while(_cursor.moveToNext()) {
          final WorkInceptionLocationAssociation _item;
          final WorkInceptionEntity _tmpWorkInceptionEntity;
          if (! (_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfCreatedAt) && _cursor.isNull(_cursorIndexOfWorkModifiedAt) && _cursor.isNull(_cursorIndexOfGpsLocation) && _cursor.isNull(_cursorIndexOfIsInceptionApproved) && _cursor.isNull(_cursorIndexOfIsInceptionInDraft) && _cursor.isNull(_cursorIndexOfSubject) && _cursor.isNull(_cursorIndexOfWorkName) && _cursor.isNull(_cursorIndexOfMainCategoryId) && _cursor.isNull(_cursorIndexOfMainCategory) && _cursor.isNull(_cursorIndexOfMainCategoryName) && _cursor.isNull(_cursorIndexOfDesignation) && _cursor.isNull(_cursorIndexOfFirstName) && _cursor.isNull(_cursorIndexOfLastName) && _cursor.isNull(_cursorIndexOfUlbName) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfEngineerSignature) && _cursor.isNull(_cursorIndexOfUlbId) && _cursor.isNull(_cursorIndexOfEmployeeName) && _cursor.isNull(_cursorIndexOfWinCode) && _cursor.isNull(_cursorIndexOfSchemeCode) && _cursor.isNull(_cursorIndexOfNextApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentApproverDesignation) && _cursor.isNull(_cursorIndexOfCurrentStatus) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeName) && _cursor.isNull(_cursorIndexOfCurrentApproverEmployeeId) && _cursor.isNull(_cursorIndexOfNextApproverEmployee) && _cursor.isNull(_cursorIndexOfReferenceNumber) && _cursor.isNull(_cursorIndexOfEmployeeId) && _cursor.isNull(_cursorIndexOfName) && _cursor.isNull(_cursorIndexOfClientCode) && _cursor.isNull(_cursorIndexOfClientName) && _cursor.isNull(_cursorIndexOfNextApproverEmployeeId) && _cursor.isNull(_cursorIndexOfComments) && _cursor.isNull(_cursorIndexOfIsEdited) && _cursor.isNull(_cursorIndexOfIsFromInceptionPage) && _cursor.isNull(_cursorIndexOfScheme) && _cursor.isNull(_cursorIndexOfFileNumber) && _cursor.isNull(_cursorIndexOfIsFromInception) && _cursor.isNull(_cursorIndexOfSyncStatus) && _cursor.isNull(_cursorIndexOfSubmitStatus))) {
            _tmpWorkInceptionEntity = new WorkInceptionEntity();
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            _tmpWorkInceptionEntity.setId(_tmpId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _tmpWorkInceptionEntity.setCreatedAt(_tmpCreatedAt);
            final long _tmpWorkModifiedAt;
            _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
            _tmpWorkInceptionEntity.setWorkModifiedAt(_tmpWorkModifiedAt);
            final String _tmpGpsLocation;
            _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
            _tmpWorkInceptionEntity.setGpsLocation(_tmpGpsLocation);
            final boolean _tmpIsInceptionApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
            _tmpIsInceptionApproved = _tmp != 0;
            _tmpWorkInceptionEntity.setInceptionApproved(_tmpIsInceptionApproved);
            final boolean _tmpIsInceptionInDraft;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
            _tmpIsInceptionInDraft = _tmp_1 != 0;
            _tmpWorkInceptionEntity.setInceptionInDraft(_tmpIsInceptionInDraft);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            _tmpWorkInceptionEntity.setSubject(_tmpSubject);
            final String _tmpWorkName;
            _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
            _tmpWorkInceptionEntity.setWorkName(_tmpWorkName);
            final String _tmpMainCategoryId;
            _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
            _tmpWorkInceptionEntity.setMainCategoryId(_tmpMainCategoryId);
            final String _tmpMainCategory;
            _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
            _tmpWorkInceptionEntity.setMainCategory(_tmpMainCategory);
            final String _tmpMainCategoryName;
            _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
            _tmpWorkInceptionEntity.setMainCategoryName(_tmpMainCategoryName);
            final String _tmpDesignation;
            _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            _tmpWorkInceptionEntity.setDesignation(_tmpDesignation);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            _tmpWorkInceptionEntity.setFirstName(_tmpFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            _tmpWorkInceptionEntity.setLastName(_tmpLastName);
            final String _tmpUlbName;
            _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
            _tmpWorkInceptionEntity.setUlbName(_tmpUlbName);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _tmpWorkInceptionEntity.setDescription(_tmpDescription);
            final String _tmpEngineerSignature;
            _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
            _tmpWorkInceptionEntity.setEngineerSignature(_tmpEngineerSignature);
            final String _tmpUlbId;
            _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
            _tmpWorkInceptionEntity.setUlbId(_tmpUlbId);
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            _tmpWorkInceptionEntity.setEmployeeName(_tmpEmployeeName);
            final String _tmpWinCode;
            _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
            _tmpWorkInceptionEntity.setWinCode(_tmpWinCode);
            final String _tmpSchemeCode;
            _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
            _tmpWorkInceptionEntity.setSchemeCode(_tmpSchemeCode);
            final String _tmpNextApproverDesignation;
            _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
            _tmpWorkInceptionEntity.setNextApproverDesignation(_tmpNextApproverDesignation);
            final String _tmpCurrentApproverDesignation;
            _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
            _tmpWorkInceptionEntity.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
            final String _tmpCurrentStatus;
            _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
            _tmpWorkInceptionEntity.setCurrentStatus(_tmpCurrentStatus);
            final String _tmpCurrentApproverEmployeeName;
            _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
            final String _tmpCurrentApproverEmployeeId;
            _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
            _tmpWorkInceptionEntity.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
            final String _tmpNextApproverEmployee;
            _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
            _tmpWorkInceptionEntity.setNextApproverEmployee(_tmpNextApproverEmployee);
            final String _tmpReferenceNumber;
            _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
            _tmpWorkInceptionEntity.setReferenceNumber(_tmpReferenceNumber);
            final String _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            _tmpWorkInceptionEntity.setEmployeeId(_tmpEmployeeId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            _tmpWorkInceptionEntity.setName(_tmpName);
            final Integer _tmpClientCode;
            if (_cursor.isNull(_cursorIndexOfClientCode)) {
              _tmpClientCode = null;
            } else {
              _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
            }
            _tmpWorkInceptionEntity.setClientCode(_tmpClientCode);
            final String _tmpClientName;
            _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
            _tmpWorkInceptionEntity.setClientName(_tmpClientName);
            final String _tmpNextApproverEmployeeId;
            _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
            _tmpWorkInceptionEntity.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            _tmpWorkInceptionEntity.setComments(_tmpComments);
            final boolean _tmpIsEdited;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp_2 != 0;
            _tmpWorkInceptionEntity.setEdited(_tmpIsEdited);
            final boolean _tmpIsFromInceptionPage;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
            _tmpIsFromInceptionPage = _tmp_3 != 0;
            _tmpWorkInceptionEntity.setFromInceptionPage(_tmpIsFromInceptionPage);
            final String _tmpScheme;
            _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
            _tmpWorkInceptionEntity.setScheme(_tmpScheme);
            final String _tmpFileNumber;
            _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
            _tmpWorkInceptionEntity.setFileNumber(_tmpFileNumber);
            final boolean _tmpIsFromInception;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
            _tmpIsFromInception = _tmp_4 != 0;
            _tmpWorkInceptionEntity.setFromInception(_tmpIsFromInception);
            final int _tmpSyncStatus;
            _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
            _tmpWorkInceptionEntity.setSyncStatus(_tmpSyncStatus);
            final boolean _tmpSubmitStatus;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
            _tmpSubmitStatus = _tmp_5 != 0;
            _tmpWorkInceptionEntity.setSubmitStatus(_tmpSubmitStatus);
          }  else  {
            _tmpWorkInceptionEntity = null;
          }
          _item = new WorkInceptionLocationAssociation();
          if (!_cursor.isNull(_cursorIndexOfId)) {
            final Long _tmpKey = _cursor.getLong(_cursorIndexOfId);
            ArrayList<LocationImagesDetailsEntity> _tmpCollection = _collectionInceptionLocationEntities.get(_tmpKey);
            if(_tmpCollection == null) {
              _tmpCollection = new ArrayList<LocationImagesDetailsEntity>();
              _collectionInceptionLocationEntities.put(_tmpKey, _tmpCollection);
            }
            _item.inceptionLocationEntities = _tmpCollection;
          }
          _item.setWorkInceptionEntity(_tmpWorkInceptionEntity);
          _result.add(_item);
        }
        __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(_collectionInceptionLocationEntities);
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<WorkInceptionEntity> getAllInceptionRecord() {
    final String _sql = "select * from WorkInceptionEntity";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
      final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
      final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
      final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
      final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
      final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
      final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
      final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
      final List<WorkInceptionEntity> _result = new ArrayList<WorkInceptionEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkInceptionEntity _item;
        _item = new WorkInceptionEntity();
        final Long _tmpId;
        if (_cursor.isNull(_cursorIndexOfId)) {
          _tmpId = null;
        } else {
          _tmpId = _cursor.getLong(_cursorIndexOfId);
        }
        _item.setId(_tmpId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpWorkModifiedAt;
        _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
        _item.setWorkModifiedAt(_tmpWorkModifiedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final boolean _tmpIsInceptionApproved;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
        _tmpIsInceptionApproved = _tmp != 0;
        _item.setInceptionApproved(_tmpIsInceptionApproved);
        final boolean _tmpIsInceptionInDraft;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
        _tmpIsInceptionInDraft = _tmp_1 != 0;
        _item.setInceptionInDraft(_tmpIsInceptionInDraft);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _item.setSubject(_tmpSubject);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _item.setMainCategoryId(_tmpMainCategoryId);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryName;
        _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
        _item.setMainCategoryName(_tmpMainCategoryName);
        final String _tmpDesignation;
        _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
        _item.setDesignation(_tmpDesignation);
        final String _tmpFirstName;
        _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
        _item.setFirstName(_tmpFirstName);
        final String _tmpLastName;
        _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
        _item.setLastName(_tmpLastName);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _item.setUlbName(_tmpUlbName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final String _tmpEmployeeName;
        _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
        _item.setEmployeeName(_tmpEmployeeName);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpSchemeCode;
        _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
        _item.setSchemeCode(_tmpSchemeCode);
        final String _tmpNextApproverDesignation;
        _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
        _item.setNextApproverDesignation(_tmpNextApproverDesignation);
        final String _tmpCurrentApproverDesignation;
        _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
        _item.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _item.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpCurrentApproverEmployeeName;
        _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
        _item.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _item.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployee;
        _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
        _item.setNextApproverEmployee(_tmpNextApproverEmployee);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final Integer _tmpClientCode;
        if (_cursor.isNull(_cursorIndexOfClientCode)) {
          _tmpClientCode = null;
        } else {
          _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
        }
        _item.setClientCode(_tmpClientCode);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _item.setClientName(_tmpClientName);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _item.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final boolean _tmpIsEdited;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsEdited);
        _tmpIsEdited = _tmp_2 != 0;
        _item.setEdited(_tmpIsEdited);
        final boolean _tmpIsFromInceptionPage;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
        _tmpIsFromInceptionPage = _tmp_3 != 0;
        _item.setFromInceptionPage(_tmpIsFromInceptionPage);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item.setScheme(_tmpScheme);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final boolean _tmpIsFromInception;
        final int _tmp_4;
        _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInception);
        _tmpIsFromInception = _tmp_4 != 0;
        _item.setFromInception(_tmpIsFromInception);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final boolean _tmpSubmitStatus;
        final int _tmp_5;
        _tmp_5 = _cursor.getInt(_cursorIndexOfSubmitStatus);
        _tmpSubmitStatus = _tmp_5 != 0;
        _item.setSubmitStatus(_tmpSubmitStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<WorkInceptionEntity> gellAllDraftInceptionRecords(boolean Status) {
    final String _sql = "select * from workinceptionentity where isInceptionInDraft=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final int _tmp;
    _tmp = Status ? 1 : 0;
    _statement.bindLong(_argIndex, _tmp);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfWorkModifiedAt = _cursor.getColumnIndexOrThrow("workModifiedAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfIsInceptionApproved = _cursor.getColumnIndexOrThrow("isInceptionApproved");
      final int _cursorIndexOfIsInceptionInDraft = _cursor.getColumnIndexOrThrow("isInceptionInDraft");
      final int _cursorIndexOfSubject = _cursor.getColumnIndexOrThrow("subject");
      final int _cursorIndexOfWorkName = _cursor.getColumnIndexOrThrow("workName");
      final int _cursorIndexOfMainCategoryId = _cursor.getColumnIndexOrThrow("mainCategoryId");
      final int _cursorIndexOfMainCategory = _cursor.getColumnIndexOrThrow("mainCategory");
      final int _cursorIndexOfMainCategoryName = _cursor.getColumnIndexOrThrow("mainCategoryName");
      final int _cursorIndexOfDesignation = _cursor.getColumnIndexOrThrow("designation");
      final int _cursorIndexOfFirstName = _cursor.getColumnIndexOrThrow("firstName");
      final int _cursorIndexOfLastName = _cursor.getColumnIndexOrThrow("lastName");
      final int _cursorIndexOfUlbName = _cursor.getColumnIndexOrThrow("ulbName");
      final int _cursorIndexOfDescription = _cursor.getColumnIndexOrThrow("description");
      final int _cursorIndexOfEngineerSignature = _cursor.getColumnIndexOrThrow("engineerSignature");
      final int _cursorIndexOfUlbId = _cursor.getColumnIndexOrThrow("ulbId");
      final int _cursorIndexOfEmployeeName = _cursor.getColumnIndexOrThrow("employeeName");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfSchemeCode = _cursor.getColumnIndexOrThrow("schemeCode");
      final int _cursorIndexOfNextApproverDesignation = _cursor.getColumnIndexOrThrow("nextApproverDesignation");
      final int _cursorIndexOfCurrentApproverDesignation = _cursor.getColumnIndexOrThrow("currentApproverDesignation");
      final int _cursorIndexOfCurrentStatus = _cursor.getColumnIndexOrThrow("currentStatus");
      final int _cursorIndexOfCurrentApproverEmployeeName = _cursor.getColumnIndexOrThrow("currentApproverEmployeeName");
      final int _cursorIndexOfCurrentApproverEmployeeId = _cursor.getColumnIndexOrThrow("currentApproverEmployeeId");
      final int _cursorIndexOfNextApproverEmployee = _cursor.getColumnIndexOrThrow("nextApproverEmployee");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfEmployeeId = _cursor.getColumnIndexOrThrow("employeeId");
      final int _cursorIndexOfName = _cursor.getColumnIndexOrThrow("name");
      final int _cursorIndexOfClientCode = _cursor.getColumnIndexOrThrow("clientCode");
      final int _cursorIndexOfClientName = _cursor.getColumnIndexOrThrow("clientName");
      final int _cursorIndexOfNextApproverEmployeeId = _cursor.getColumnIndexOrThrow("nextApproverEmployeeId");
      final int _cursorIndexOfComments = _cursor.getColumnIndexOrThrow("comments");
      final int _cursorIndexOfIsEdited = _cursor.getColumnIndexOrThrow("isEdited");
      final int _cursorIndexOfIsFromInceptionPage = _cursor.getColumnIndexOrThrow("isFromInceptionPage");
      final int _cursorIndexOfScheme = _cursor.getColumnIndexOrThrow("scheme");
      final int _cursorIndexOfFileNumber = _cursor.getColumnIndexOrThrow("fileNumber");
      final int _cursorIndexOfIsFromInception = _cursor.getColumnIndexOrThrow("isFromInception");
      final int _cursorIndexOfSyncStatus = _cursor.getColumnIndexOrThrow("syncStatus");
      final int _cursorIndexOfSubmitStatus = _cursor.getColumnIndexOrThrow("submitStatus");
      final List<WorkInceptionEntity> _result = new ArrayList<WorkInceptionEntity>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final WorkInceptionEntity _item;
        _item = new WorkInceptionEntity();
        final Long _tmpId;
        if (_cursor.isNull(_cursorIndexOfId)) {
          _tmpId = null;
        } else {
          _tmpId = _cursor.getLong(_cursorIndexOfId);
        }
        _item.setId(_tmpId);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpWorkModifiedAt;
        _tmpWorkModifiedAt = _cursor.getLong(_cursorIndexOfWorkModifiedAt);
        _item.setWorkModifiedAt(_tmpWorkModifiedAt);
        final String _tmpGpsLocation;
        _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
        _item.setGpsLocation(_tmpGpsLocation);
        final boolean _tmpIsInceptionApproved;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsInceptionApproved);
        _tmpIsInceptionApproved = _tmp_1 != 0;
        _item.setInceptionApproved(_tmpIsInceptionApproved);
        final boolean _tmpIsInceptionInDraft;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsInceptionInDraft);
        _tmpIsInceptionInDraft = _tmp_2 != 0;
        _item.setInceptionInDraft(_tmpIsInceptionInDraft);
        final String _tmpSubject;
        _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        _item.setSubject(_tmpSubject);
        final String _tmpWorkName;
        _tmpWorkName = _cursor.getString(_cursorIndexOfWorkName);
        _item.setWorkName(_tmpWorkName);
        final String _tmpMainCategoryId;
        _tmpMainCategoryId = _cursor.getString(_cursorIndexOfMainCategoryId);
        _item.setMainCategoryId(_tmpMainCategoryId);
        final String _tmpMainCategory;
        _tmpMainCategory = _cursor.getString(_cursorIndexOfMainCategory);
        _item.setMainCategory(_tmpMainCategory);
        final String _tmpMainCategoryName;
        _tmpMainCategoryName = _cursor.getString(_cursorIndexOfMainCategoryName);
        _item.setMainCategoryName(_tmpMainCategoryName);
        final String _tmpDesignation;
        _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
        _item.setDesignation(_tmpDesignation);
        final String _tmpFirstName;
        _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
        _item.setFirstName(_tmpFirstName);
        final String _tmpLastName;
        _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
        _item.setLastName(_tmpLastName);
        final String _tmpUlbName;
        _tmpUlbName = _cursor.getString(_cursorIndexOfUlbName);
        _item.setUlbName(_tmpUlbName);
        final String _tmpDescription;
        _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        _item.setDescription(_tmpDescription);
        final String _tmpEngineerSignature;
        _tmpEngineerSignature = _cursor.getString(_cursorIndexOfEngineerSignature);
        _item.setEngineerSignature(_tmpEngineerSignature);
        final String _tmpUlbId;
        _tmpUlbId = _cursor.getString(_cursorIndexOfUlbId);
        _item.setUlbId(_tmpUlbId);
        final String _tmpEmployeeName;
        _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
        _item.setEmployeeName(_tmpEmployeeName);
        final String _tmpWinCode;
        _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
        _item.setWinCode(_tmpWinCode);
        final String _tmpSchemeCode;
        _tmpSchemeCode = _cursor.getString(_cursorIndexOfSchemeCode);
        _item.setSchemeCode(_tmpSchemeCode);
        final String _tmpNextApproverDesignation;
        _tmpNextApproverDesignation = _cursor.getString(_cursorIndexOfNextApproverDesignation);
        _item.setNextApproverDesignation(_tmpNextApproverDesignation);
        final String _tmpCurrentApproverDesignation;
        _tmpCurrentApproverDesignation = _cursor.getString(_cursorIndexOfCurrentApproverDesignation);
        _item.setCurrentApproverDesignation(_tmpCurrentApproverDesignation);
        final String _tmpCurrentStatus;
        _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
        _item.setCurrentStatus(_tmpCurrentStatus);
        final String _tmpCurrentApproverEmployeeName;
        _tmpCurrentApproverEmployeeName = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeName);
        _item.setCurrentApproverEmployeeName(_tmpCurrentApproverEmployeeName);
        final String _tmpCurrentApproverEmployeeId;
        _tmpCurrentApproverEmployeeId = _cursor.getString(_cursorIndexOfCurrentApproverEmployeeId);
        _item.setCurrentApproverEmployeeId(_tmpCurrentApproverEmployeeId);
        final String _tmpNextApproverEmployee;
        _tmpNextApproverEmployee = _cursor.getString(_cursorIndexOfNextApproverEmployee);
        _item.setNextApproverEmployee(_tmpNextApproverEmployee);
        final String _tmpReferenceNumber;
        _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
        _item.setReferenceNumber(_tmpReferenceNumber);
        final String _tmpEmployeeId;
        _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
        _item.setEmployeeId(_tmpEmployeeId);
        final String _tmpName;
        _tmpName = _cursor.getString(_cursorIndexOfName);
        _item.setName(_tmpName);
        final Integer _tmpClientCode;
        if (_cursor.isNull(_cursorIndexOfClientCode)) {
          _tmpClientCode = null;
        } else {
          _tmpClientCode = _cursor.getInt(_cursorIndexOfClientCode);
        }
        _item.setClientCode(_tmpClientCode);
        final String _tmpClientName;
        _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        _item.setClientName(_tmpClientName);
        final String _tmpNextApproverEmployeeId;
        _tmpNextApproverEmployeeId = _cursor.getString(_cursorIndexOfNextApproverEmployeeId);
        _item.setNextApproverEmployeeId(_tmpNextApproverEmployeeId);
        final String _tmpComments;
        _tmpComments = _cursor.getString(_cursorIndexOfComments);
        _item.setComments(_tmpComments);
        final boolean _tmpIsEdited;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsEdited);
        _tmpIsEdited = _tmp_3 != 0;
        _item.setEdited(_tmpIsEdited);
        final boolean _tmpIsFromInceptionPage;
        final int _tmp_4;
        _tmp_4 = _cursor.getInt(_cursorIndexOfIsFromInceptionPage);
        _tmpIsFromInceptionPage = _tmp_4 != 0;
        _item.setFromInceptionPage(_tmpIsFromInceptionPage);
        final String _tmpScheme;
        _tmpScheme = _cursor.getString(_cursorIndexOfScheme);
        _item.setScheme(_tmpScheme);
        final String _tmpFileNumber;
        _tmpFileNumber = _cursor.getString(_cursorIndexOfFileNumber);
        _item.setFileNumber(_tmpFileNumber);
        final boolean _tmpIsFromInception;
        final int _tmp_5;
        _tmp_5 = _cursor.getInt(_cursorIndexOfIsFromInception);
        _tmpIsFromInception = _tmp_5 != 0;
        _item.setFromInception(_tmpIsFromInception);
        final int _tmpSyncStatus;
        _tmpSyncStatus = _cursor.getInt(_cursorIndexOfSyncStatus);
        _item.setSyncStatus(_tmpSyncStatus);
        final boolean _tmpSubmitStatus;
        final int _tmp_6;
        _tmp_6 = _cursor.getInt(_cursorIndexOfSubmitStatus);
        _tmpSubmitStatus = _tmp_6 != 0;
        _item.setSubmitStatus(_tmpSubmitStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  private void __fetchRelationshipImagesAscomLeadwinnerGpmsUpsidaDaoEntityImages(
      final ArrayMap<Long, ArrayList<Images>> _map) {
    final Set<Long> __mapKeySet = _map.keySet();
    if (__mapKeySet.isEmpty()) {
      return;
    }
    // check if the size is too big, if so divide;
    if(_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      ArrayMap<Long, ArrayList<Images>> _tmpInnerMap = new ArrayMap<Long, ArrayList<Images>>(androidx.room.RoomDatabase.MAX_BIND_PARAMETER_CNT);
      int _mapIndex = 0;
      int _tmpIndex = 0;
      final int _limit = _map.size();
      while(_mapIndex < _limit) {
        _tmpInnerMap.put(_map.keyAt(_mapIndex), _map.valueAt(_mapIndex));
        _mapIndex++;
        _tmpIndex++;
        if(_tmpIndex == RoomDatabase.MAX_BIND_PARAMETER_CNT) {
          __fetchRelationshipImagesAscomLeadwinnerGpmsUpsidaDaoEntityImages(_tmpInnerMap);
          _tmpInnerMap = new ArrayMap<Long, ArrayList<Images>>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
          _tmpIndex = 0;
        }
      }
      if(_tmpIndex > 0) {
        __fetchRelationshipImagesAscomLeadwinnerGpmsUpsidaDaoEntityImages(_tmpInnerMap);
      }
      return;
    }
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`imageId`,`imageRefrenceNumber`,`imageFileName`,`imageFileNameInStorage`,`referenceNumber`,`winCode` FROM `Images` WHERE `imageId` IN (");
    final int _inputSize = __mapKeySet.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (Long _item : __mapKeySet) {
      if (_item == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindLong(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_stmt);
    try {
      final int _itemKeyIndex = _cursor.getColumnIndex("imageId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfImageId = _cursor.getColumnIndexOrThrow("imageId");
      final int _cursorIndexOfImageRefrenceNumber = _cursor.getColumnIndexOrThrow("imageRefrenceNumber");
      final int _cursorIndexOfImageFileName = _cursor.getColumnIndexOrThrow("imageFileName");
      final int _cursorIndexOfImageFileNameInStorage = _cursor.getColumnIndexOrThrow("imageFileNameInStorage");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      while(_cursor.moveToNext()) {
        if (!_cursor.isNull(_itemKeyIndex)) {
          final Long _tmpKey = _cursor.getLong(_itemKeyIndex);
          ArrayList<Images> _tmpCollection = _map.get(_tmpKey);
          if (_tmpCollection != null) {
            final Images _item_1;
            _item_1 = new Images();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item_1.setId(_tmpId);
            final Long _tmpImageId;
            if (_cursor.isNull(_cursorIndexOfImageId)) {
              _tmpImageId = null;
            } else {
              _tmpImageId = _cursor.getLong(_cursorIndexOfImageId);
            }
            _item_1.setImageId(_tmpImageId);
            final String _tmpImageRefrenceNumber;
            _tmpImageRefrenceNumber = _cursor.getString(_cursorIndexOfImageRefrenceNumber);
            _item_1.setImageRefrenceNumber(_tmpImageRefrenceNumber);
            final String _tmpImageFileName;
            _tmpImageFileName = _cursor.getString(_cursorIndexOfImageFileName);
            _item_1.setImageFileName(_tmpImageFileName);
            final String _tmpImageFileNameInStorage;
            _tmpImageFileNameInStorage = _cursor.getString(_cursorIndexOfImageFileNameInStorage);
            _item_1.setImageFileNameInStorage(_tmpImageFileNameInStorage);
            final String _tmpReferenceNumber;
            _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
            _item_1.setReferenceNumber(_tmpReferenceNumber);
            final String _tmpWinCode;
            _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
            _item_1.setWinCode(_tmpWinCode);
            _tmpCollection.add(_item_1);
          }
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(
      final ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>> _map) {
    final Set<Long> __mapKeySet = _map.keySet();
    if (__mapKeySet.isEmpty()) {
      return;
    }
    // check if the size is too big, if so divide;
    if(_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>> _tmpInnerMap = new ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>>(androidx.room.RoomDatabase.MAX_BIND_PARAMETER_CNT);
      int _mapIndex = 0;
      int _tmpIndex = 0;
      final int _limit = _map.size();
      while(_mapIndex < _limit) {
        _tmpInnerMap.put(_map.keyAt(_mapIndex), _map.valueAt(_mapIndex));
        _mapIndex++;
        _tmpIndex++;
        if(_tmpIndex == RoomDatabase.MAX_BIND_PARAMETER_CNT) {
          __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(_tmpInnerMap);
          _tmpInnerMap = new ArrayMap<Long, ArrayList<LocationImagesDetailsEntity>>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
          _tmpIndex = 0;
        }
      }
      if(_tmpIndex > 0) {
        __fetchRelationshipInceptionLocationEntityAscomLeadwinnerGpmsUpsidaDaoEntityLocationImagesDetailsEntity(_tmpInnerMap);
      }
      return;
    }
    StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`inceptionParentId`,`createdAt`,`gpsLocation`,`sequence`,`accuracy`,`imageIdentificationReferenceNumber`,`imageFileNames`,`gpsAddress`,`winCode`,`referenceNumber`,`imageName` FROM `InceptionLocationEntity` WHERE `inceptionParentId` IN (");
    final int _inputSize = __mapKeySet.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (Long _item : __mapKeySet) {
      if (_item == null) {
        _stmt.bindNull(_argIndex);
      } else {
        _stmt.bindLong(_argIndex, _item);
      }
      _argIndex ++;
    }
    final Cursor _cursor = __db.query(_stmt);
    try {
      final int _itemKeyIndex = _cursor.getColumnIndex("inceptionParentId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final ArrayMap<Long, ArrayList<Images>> _collectionImages = new ArrayMap<Long, ArrayList<Images>>();
      final int _cursorIndexOfId = _cursor.getColumnIndexOrThrow("id");
      final int _cursorIndexOfInceptionParentId = _cursor.getColumnIndexOrThrow("inceptionParentId");
      final int _cursorIndexOfCreatedAt = _cursor.getColumnIndexOrThrow("createdAt");
      final int _cursorIndexOfGpsLocation = _cursor.getColumnIndexOrThrow("gpsLocation");
      final int _cursorIndexOfSequence = _cursor.getColumnIndexOrThrow("sequence");
      final int _cursorIndexOfAccuracy = _cursor.getColumnIndexOrThrow("accuracy");
      final int _cursorIndexOfImageIdentificationReferenceNumber = _cursor.getColumnIndexOrThrow("imageIdentificationReferenceNumber");
      final int _cursorIndexOfImageFileNames = _cursor.getColumnIndexOrThrow("imageFileNames");
      final int _cursorIndexOfGpsAddress = _cursor.getColumnIndexOrThrow("gpsAddress");
      final int _cursorIndexOfWinCode = _cursor.getColumnIndexOrThrow("winCode");
      final int _cursorIndexOfReferenceNumber = _cursor.getColumnIndexOrThrow("referenceNumber");
      final int _cursorIndexOfImageName = _cursor.getColumnIndexOrThrow("imageName");
      while(_cursor.moveToNext()) {
        if (!_cursor.isNull(_itemKeyIndex)) {
          final Long _tmpKey = _cursor.getLong(_itemKeyIndex);
          ArrayList<LocationImagesDetailsEntity> _tmpCollection = _map.get(_tmpKey);
          if (_tmpCollection != null) {
            final LocationImagesDetailsEntity _item_1;
            final InceptionLocationEntity _tmpInceptionLocationEntity;
            if (! (_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfInceptionParentId) && _cursor.isNull(_cursorIndexOfCreatedAt) && _cursor.isNull(_cursorIndexOfGpsLocation) && _cursor.isNull(_cursorIndexOfSequence) && _cursor.isNull(_cursorIndexOfAccuracy) && _cursor.isNull(_cursorIndexOfImageIdentificationReferenceNumber) && _cursor.isNull(_cursorIndexOfImageFileNames) && _cursor.isNull(_cursorIndexOfGpsAddress) && _cursor.isNull(_cursorIndexOfWinCode) && _cursor.isNull(_cursorIndexOfReferenceNumber) && _cursor.isNull(_cursorIndexOfImageName))) {
              _tmpInceptionLocationEntity = new InceptionLocationEntity();
              final int _tmpId;
              _tmpId = _cursor.getInt(_cursorIndexOfId);
              _tmpInceptionLocationEntity.setId(_tmpId);
              final Long _tmpInceptionParentId;
              if (_cursor.isNull(_cursorIndexOfInceptionParentId)) {
                _tmpInceptionParentId = null;
              } else {
                _tmpInceptionParentId = _cursor.getLong(_cursorIndexOfInceptionParentId);
              }
              _tmpInceptionLocationEntity.setInceptionParentId(_tmpInceptionParentId);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              _tmpInceptionLocationEntity.setCreatedAt(_tmpCreatedAt);
              final String _tmpGpsLocation;
              _tmpGpsLocation = _cursor.getString(_cursorIndexOfGpsLocation);
              _tmpInceptionLocationEntity.setGpsLocation(_tmpGpsLocation);
              final int _tmpSequence;
              _tmpSequence = _cursor.getInt(_cursorIndexOfSequence);
              _tmpInceptionLocationEntity.setSequence(_tmpSequence);
              final float _tmpAccuracy;
              _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
              _tmpInceptionLocationEntity.setAccuracy(_tmpAccuracy);
              final String _tmpImageIdentificationReferenceNumber;
              _tmpImageIdentificationReferenceNumber = _cursor.getString(_cursorIndexOfImageIdentificationReferenceNumber);
              _tmpInceptionLocationEntity.setImageIdentificationReferenceNumber(_tmpImageIdentificationReferenceNumber);
              final List<String> _tmpImageFileNames;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfImageFileNames);
              _tmpImageFileNames = __arrayListToStringTypeConvetor.getList(_tmp);
              _tmpInceptionLocationEntity.setImageFileNames(_tmpImageFileNames);
              final String _tmpGpsAddress;
              _tmpGpsAddress = _cursor.getString(_cursorIndexOfGpsAddress);
              _tmpInceptionLocationEntity.setGpsAddress(_tmpGpsAddress);
              final String _tmpWinCode;
              _tmpWinCode = _cursor.getString(_cursorIndexOfWinCode);
              _tmpInceptionLocationEntity.setWinCode(_tmpWinCode);
              final String _tmpReferenceNumber;
              _tmpReferenceNumber = _cursor.getString(_cursorIndexOfReferenceNumber);
              _tmpInceptionLocationEntity.setReferenceNumber(_tmpReferenceNumber);
              final List<String> _tmpImageName;
              final String _tmp_1;
              _tmp_1 = _cursor.getString(_cursorIndexOfImageName);
              _tmpImageName = __arrayListToStringTypeConvetor.getList(_tmp_1);
              _tmpInceptionLocationEntity.setImageName(_tmpImageName);
            }  else  {
              _tmpInceptionLocationEntity = null;
            }
            _item_1 = new LocationImagesDetailsEntity();
            if (!_cursor.isNull(_cursorIndexOfId)) {
              final Long _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              ArrayList<Images> _tmpCollection_1 = _collectionImages.get(_tmpKey_1);
              if(_tmpCollection_1 == null) {
                _tmpCollection_1 = new ArrayList<Images>();
                _collectionImages.put(_tmpKey_1, _tmpCollection_1);
              }
              _item_1.images = _tmpCollection_1;
            }
            _item_1.setInceptionLocationEntity(_tmpInceptionLocationEntity);
            _tmpCollection.add(_item_1);
          }
        }
      }
      __fetchRelationshipImagesAscomLeadwinnerGpmsUpsidaDaoEntityImages(_collectionImages);
    } finally {
      _cursor.close();
    }
  }
}
