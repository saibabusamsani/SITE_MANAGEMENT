package com.leadwinner.gpms_upsida.dao;


import android.content.Context;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionFunctinariesDAORoom;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionFunctinariesEntity;

import java.util.ArrayList;
import java.util.List;

public class RequisitionFunctinariesDAO {

//	protected static void saveFunctionaries(ContentResolver resolver, String workId, List<String> functionariesList) {
//		Uri uri = OperationsProvider.CONTENT_URI_REQUISITION_FUNCTIONARIES;
//
//		List<ContentValues> valuesArray = new ArrayList<>();
//		for (String id : functionariesList) {
//			ContentValues values = functionariesToValues(id, workId);
//			valuesArray.add(values);
//
//		}
//		deleteFunctionaries(workId,resolver);
//		ContentValues[] values = valuesArray.toArray(new ContentValues[functionariesList.size()]);
//		resolver.bulkInsert(uri, values);
//
//		Log.w("FunctionariesDAO", "Functionaries Saved...");
//	}


	public static void saveFunctionaries(Context context, String workId, List<String> functionariesList) {
		RequisitionFunctinariesDAORoom dao = GPMSRoomDataBase.getDatabase(context).requisitionFunctinariesDAORoom();


		List<RequisitionFunctinariesEntity> entities = new ArrayList<>();
		for (String employeeId : functionariesList) {
			RequisitionFunctinariesEntity entity = new RequisitionFunctinariesEntity();
			entity.setWinCode(workId);
			entity.setEmployeeId(employeeId);
			entities.add(entity);
		}

		dao.deleteFunctionaries(workId);
		dao.insertFunctionaries(entities);
	}

//	private static ContentValues functionariesToValues(String id, String workId) {
//		ContentValues values = new ContentValues();
//		values.put(RequisitionFunctinaries.WIN_CODE, workId);
//		values.put(RequisitionFunctinaries.EMPLOYEE_ID, id);
//		return values;
//	}


	public static List<String> getWorkId(String empId, Context context) {
		return GPMSRoomDataBase.getDatabase(context).requisitionFunctinariesDAORoom()
				.getWorkIdsByEmployeeId(empId);
	}

//	public static List<String> getWorkId(String empId, ContentResolver resolver) {
//		List<String> workIdList = new ArrayList<>();
//		Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_REQUISITION_FUNCTIONARIES, null,
//				RequisitionFunctinaries.EMPLOYEE_ID + "=?", new String[]{empId}, null);
//
//		assert cursor != null;
//		while (cursor.moveToNext()) {
//			workIdList.add(cursor.getString(cursor.getColumnIndex(RequisitionFunctinaries.WIN_CODE)));
//		}
//		cursor.close();
//		return workIdList;
//	}



//	public static List<String> deleteFunctionaries(String winCode, ContentResolver resolver) {
//		List<String> functionariesList = new ArrayList<>();
//		int i = resolver.delete(OperationsProvider.CONTENT_URI_REQUISITION_FUNCTIONARIES,RequisitionFunctinaries.WIN_CODE + "=?", new String[]{winCode});
//		Log.d("FunctionariesDeleted",i+"");
//		return functionariesList;
//	}



	public static List<String> getRequisitionFunctionaries(String winCode, Context context) {
		return GPMSRoomDataBase.getDatabase(context).requisitionFunctinariesDAORoom()
				.getFunctionariesByWinCode(winCode);
	}
//	public static List<String> getRequisitionFunctionaries(String winCode, ContentResolver resolver) {
//		List<String> functionariesList = new ArrayList<>();
//		Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_REQUISITION_FUNCTIONARIES, new String[] {RequisitionFunctinaries.EMPLOYEE_ID},
//				RequisitionFunctinaries.WIN_CODE + "=?", new String[]{winCode}, null);
//
//		assert cursor != null;
//		while (cursor.moveToNext()) {
//			functionariesList.add(cursor.getString(cursor.getColumnIndex(RequisitionFunctinaries.EMPLOYEE_ID)));
//		}
//		cursor.close();
//		return functionariesList;
//	}

}
