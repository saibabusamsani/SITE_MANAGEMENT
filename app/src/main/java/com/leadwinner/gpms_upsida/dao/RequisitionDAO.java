package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionRoomEntity;

import java.util.ArrayList;
import java.util.List;

public class RequisitionDAO {

//	public static void saveOrUpdateRequisition(Context context, List<RequisitionEntity> requisitionList, long syncTime) {
//		Uri uri = OperationsProvider.CONTENT_URI_REQUISITION;
//		if (syncTime == 0) {
//			List<ContentValues> valuesArray = new ArrayList<>();
//			for (RequisitionEntity entity : requisitionList) {
//				ContentValues values = requisitionListToValues(entity);
//				valuesArray.add(values);
//				if (entity.getFunctionaries() != null && !entity.getFunctionaries().isEmpty()) {
//					RequisitionFunctinariesDAO.saveFunctionaries(context, entity.getWinCode(), entity.getFunctionaries());
//				}
//			}
//			ContentValues[] values = valuesArray.toArray(new ContentValues[requisitionList.size()]);
//			resolver.bulkInsert(uri, values);
//		} else {
//			deleteRequisition(resolver);
//			List<ContentValues> valuesArray = new ArrayList<>();
//			for (RequisitionEntity entity : requisitionList) {
//				ContentValues values = requisitionListToValues(entity);
//				valuesArray.add(values);
//				if (entity.getFunctionaries() != null && !entity.getFunctionaries().isEmpty()) {
//					RequisitionFunctinariesDAO.saveFunctionaries(context, entity.getWinCode(), entity.getFunctionaries());
//				}
//			}
//			ContentValues[] values = valuesArray.toArray(new ContentValues[requisitionList.size()]);
//			resolver.bulkInsert(uri, values);
//
//		}
//
//	}

    public static void saveOrUpdateRequisition(Context context, List<RequisitionEntity> requisitionList, long syncTime) {
        RequisitionDAORoom dao = GPMSRoomDataBase.getDatabase(context).requisitionDAORoom();
        if (syncTime == 0) {
            List<RequisitionRoomEntity> entityList = new ArrayList<>();
            for (RequisitionEntity entity : requisitionList) {
                if (entity.getFunctionaries() != null && !entity.getFunctionaries().isEmpty()) {
                    RequisitionFunctinariesDAO.saveFunctionaries(context, entity.getWinCode(), entity.getFunctionaries());
                }
                entityList.add(requisitionListToValues(entity));
            }
            dao.insertAll(entityList);
        } else {
            dao.deleteAll();
            List<RequisitionRoomEntity> entityList = new ArrayList<>();
            for (RequisitionEntity entity : requisitionList) {
                if (entity.getFunctionaries() != null && !entity.getFunctionaries().isEmpty()) {
                    RequisitionFunctinariesDAO.saveFunctionaries(context, entity.getWinCode(), entity.getFunctionaries());
                }
                entityList.add(requisitionListToValues(entity));
            }
            dao.insertAll(entityList);
        }
    }


    private static RequisitionRoomEntity requisitionListToValues(RequisitionEntity entity) {
        RequisitionRoomEntity values = new RequisitionRoomEntity();
        values.setClientName(entity.getClientName());
        values.setMainCategory(entity.getMainCategory());
        values.setWinCode(entity.getWinCode());
        values.setMemoNumber(entity.getMemoNumber());
        values.setWorkName(entity.getWorkName());
        values.setUlbCode(entity.getUlbCode());
        values.setRequisitionDate(entity.getRequisitionDate());
        values.setUlbName(entity.getUlbName());
        values.setIsInceptionCreated(0);
        values.setScheme(entity.getScheme());
        values.setSchemeCode(entity.getSchemeCode());
        values.setFileNumber(entity.getFileNumber());
        values.setWard(entity.getWard());
        values.setTypeOfWorks(new Gson().toJson(entity.getTypeOfWorks()));
        values.setRequisitionDescription(entity.getRequisitionDescription());
        values.setAreas(entity.getAreas().toString());
        values.setDepartment(entity.getDepartment());
        values.setRecommendedBy(entity.getRecommendedBy());
        values.setNatureOfWork(entity.getNatureOfWork());
        return values;
    }


//	public static List<RequisitionEntity> loadAllRequisation(Cursor cursor) {
//		if (cursor == null && cursor.getCount() == 0) {
//			return Collections.emptyList();
//		}
//		List<RequisitionEntity> requisitionList = new ArrayList<>(cursor.getCount());
//		while (cursor.moveToNext()) {
//			RequisitionEntity entity = new RequisitionEntity();
//			entity.setClientName(cursor.getString(cursor.getColumnIndex(Requisition.CLIENT_NAME)));
//			entity.setUlbCode(cursor.getString(cursor.getColumnIndex(Requisition.ULB_CODE)));
//			entity.setMemoNumber(cursor.getString(cursor.getColumnIndex(Requisition.MEMO_NUMBER)));
//			entity.setRequisitionDate(cursor.getLong(cursor.getColumnIndex(Requisition.REQUISITION_DATE)));
//			entity.setWorkName(cursor.getString(cursor.getColumnIndex(Requisition.WORK_NAME)));
//			entity.setWinCode(cursor.getString(cursor.getColumnIndex(Requisition.WIN_CODE)));
//			entity.setUlbName(cursor.getString(cursor.getColumnIndex(Requisition.ULB_NAME)));
//			requisitionList.add(entity);
//		}
//		cursor.close();
//		return requisitionList;
//	}


    public static List<RequisitionEntity> loadAllWorksEmpWise(List<String> workIds, Context context, String empId) {
        List<RequisitionRoomEntity> requisitions = GPMSRoomDataBase.getDatabase(context).requisitionDAORoom()
                .loadRequisitionsByWorkIds(workIds);

        List<RequisitionEntity> filteredRequisitions = new ArrayList<>();
        for (RequisitionRoomEntity requisitionRoomEntity : requisitions) {
            if (requisitionRoomEntity.getIsInceptionCreated() == 0) {
                RequisitionEntity entity = new RequisitionEntity();
                entity.setClientName(requisitionRoomEntity.getClientName());
                entity.setMainCategory(requisitionRoomEntity.getMainCategory());
                entity.setUlbCode(requisitionRoomEntity.getUlbCode());
                entity.setMemoNumber(requisitionRoomEntity.getMemoNumber());
                entity.setRequisitionDate(requisitionRoomEntity.getRequisitionDate());
                entity.setWorkName(requisitionRoomEntity.getWorkName());
                entity.setWinCode(requisitionRoomEntity.getWinCode());
                entity.setUlbName(requisitionRoomEntity.getUlbName());
                entity.setScheme(requisitionRoomEntity.getScheme());
                entity.setSchemeCode(requisitionRoomEntity.getSchemeCode());
                entity.setFileNumber(requisitionRoomEntity.getFileNumber());
                entity.setWard(requisitionRoomEntity.getWard());
                entity.setis_inception_created(requisitionRoomEntity.getIsInceptionCreated());
                entity.setDepartment(requisitionRoomEntity.getDepartment());
                entity.setRecommendedBy(requisitionRoomEntity.getRecommendedBy());
                entity.setNatureOfWork(requisitionRoomEntity.getNatureOfWork());
                entity.setRequisitionDescription(requisitionRoomEntity.getRequisitionDescription());
                try {
                    entity.setTypeOfWorks(new Gson().fromJson(requisitionRoomEntity.getTypeOfWorks(), new TypeToken<List<String>>() {
                    }.getType()));
                } catch (Exception e) {
                }
                entity.setAreas(new Gson().fromJson(requisitionRoomEntity.getAreas(), JsonObject.class));
                filteredRequisitions.add(entity);
            }
        }
        Log.w("RequisitionList", " " + filteredRequisitions);
        Log.w("RequisitionList", " " + filteredRequisitions.size());

        return filteredRequisitions;
    }


//	public static List<RequisitionEntity> loadAllWorksEmpWise(List<String> workId, ContentResolver resolver, String empId, Context context) {
//		List<RequisitionEntity> requisitionList = new ArrayList<>();
//
//		StringBuilder inList = new StringBuilder(workId.size() * 2);
//		for (int i = 0; i < workId.size(); i++) {
//			if (i > 0) {
//				inList.append(",");
//			}
//			inList.append("?");
//		}
//		Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_REQUISITION, null,
//				Requisition.WIN_CODE + " IN (" + inList.toString() + ")", workId.toArray(new String[workId.size()]), Requisition.REQUISITION_DATE + " DESC");
//		while (cursor.moveToNext()) {
//			if (cursor.getInt(cursor.getColumnIndex(Requisition.IS_INCEPTION_CREATED)) == 0) {
//				RequisitionEntity entity = new RequisitionEntity();
//				entity.setClientName(cursor.getString(cursor.getColumnIndex(Requisition.CLIENT_NAME)));
//				entity.setMainCategory(cursor.getString(cursor.getColumnIndex(Requisition.MAINCATEGORY)));
//				entity.setUlbCode(cursor.getString(cursor.getColumnIndex(Requisition.ULB_CODE)));
//				entity.setMemoNumber(cursor.getString(cursor.getColumnIndex(Requisition.MEMO_NUMBER)));
//				entity.setRequisitionDate(cursor.getLong(cursor.getColumnIndex(Requisition.REQUISITION_DATE)));
//				entity.setWorkName(cursor.getString(cursor.getColumnIndex(Requisition.WORK_NAME)));
//				entity.setWinCode(cursor.getString(cursor.getColumnIndex(Requisition.WIN_CODE)));
//				entity.setUlbName(cursor.getString(cursor.getColumnIndex(Requisition.ULB_NAME)));
//				entity.setScheme(cursor.getString(cursor.getColumnIndex(Requisition.SCHEME)));
//				entity.setSchemeCode(cursor.getString(cursor.getColumnIndex(Requisition.SCHEME_CODE)));
//				entity.setFileNumber(cursor.getString(cursor.getColumnIndex(Requisition.FILE_NUMBER)));
//				entity.setWard(cursor.getString(cursor.getColumnIndex(Requisition.WARD)));
//				entity.setis_inception_created(cursor.getInt(cursor.getColumnIndex(Requisition.IS_INCEPTION_CREATED)));
//				entity.setDepartment(cursor.getString(cursor.getColumnIndex(Requisition.DEPARTMENT)));
//				entity.setRecommendedBy(cursor.getString(cursor.getColumnIndex(Requisition.RECOMMENDED_BY)));
//				entity.setNatureOfWork(cursor.getString(cursor.getColumnIndex(Requisition.NATURE_OF_WORK)));
//				entity.setRequisitionDescription(cursor.getString(cursor.getColumnIndex(Requisition.REQUISITION_DESCRIPTION)));
//				try {
//					entity.setTypeOfWorks((List<String>) new Gson().fromJson(cursor.getString(cursor.getColumnIndex(Requisition.TYPE_OF_WORKS)), new TypeToken<List<String>>() {
//					}.getType()));
//				} catch (Exception e) {
//				}
//
//				entity.setAreas(new Gson().fromJson(cursor.getString(cursor.getColumnIndex(Requisition.AREAS)), JsonObject.class));
//				requisitionList.add(entity);
//
//
//			}
//		}
//		cursor.close();
//		Log.w("RequistionList"," "+requisitionList.toString());
//		Log.w("RequistionList"," "+requisitionList.size());
//		return requisitionList;
//	}


    public static void updateRequisition(Context context, String winCode, int isInceptionCreated) {
        GPMSRoomDataBase.getDatabase(context).requisitionDAORoom().updateInceptionStatus(winCode, isInceptionCreated);
    }

//	public static void updateRequisition(ContentResolver contentResolver, String referenceNumber, int isInceptionCreate) {
//		Uri uri = OperationsProvider.CONTENT_URI_REQUISITION;
//		InceptionLocationDAO.deleteLocations(contentResolver, referenceNumber);
//
//		ContentValues values = new ContentValues();
//		values.put(Requisition.IS_INCEPTION_CREATED, isInceptionCreate);
//		contentResolver.update(uri, values,
//				Requisition.WIN_CODE + "=?", new String[]{referenceNumber});
//
//
//	}


//	public static boolean isInceptionCreatedFromRequisition(ContentResolver contentResolver, String winCode) {
//		Uri uri = OperationsProvider.CONTENT_URI_REQUISITION;
//
//		Cursor cursor = contentResolver.query(OperationsProvider.CONTENT_URI_REQUISITION, null,
//				Requisition.WIN_CODE + "=?", new String[]{winCode}, null);
//		if (cursor.getCount() > 0) {
//			return true;
//		} else return false;
//
//	}

    /**
     * This method will delete the data in the table
     */
//	public static void deleteRequisition(ContentResolver resolver) {
//		Uri uri = OperationsProvider.CONTENT_URI_REQUISITION;
//		resolver.delete(uri, null, null);
//	}
}
