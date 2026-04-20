package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class InceptionDAO {

//	public static CONTENT_URI_ADHOC_MBOOK_RECORDING_NEWvoid saveInception(ContentResolver resolver, WorkInceptionEntity workInceptionEntity) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION;
//		ContentValues values = new ContentValues();
//		values.put(Inception.WORK_NAME, workInceptionEntity.getWorkName());
//		values.put(Inception.REFERENCE_NUMBER, workInceptionEntity.getReferenceNumber());
//		values.put(Inception.MAIN_CATEGORY, workInceptionEntity.getMainCategory());
//		values.put(Inception.CLIENT_CODE, workInceptionEntity.getClientCode());
//		values.put(Inception.CLIENT_NAME, workInceptionEntity.getClientName());
//		values.put(Inception.DESCRIPTION, workInceptionEntity.getDescription());
//		values.put(Inception.CREATED_AT, workInceptionEntity.getCreatedAt());
//		values.put(Inception.GPS_LOCATION, workInceptionEntity.getGpsLocation());
//		values.put(Inception.EMPLOYEE_ID, workInceptionEntity.getEmployeeId());
//		values.put(Inception.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
//		values.put(Inception.ENGI_SIGNATURE, workInceptionEntity.getEngineerSignature());
//		values.put(Inception.NEXT_APPROVER_EMPLOYEE_ID, workInceptionEntity.getNextApproverEmployeeId());
//		values.put(Inception.COMMENTS, workInceptionEntity.getComments());
//		values.put(Inception.SCHEME_CODE, workInceptionEntity.getSchemeCode());
//		values.put(Inception.SCHEME_NAME, workInceptionEntity.getScheme());
//		if (workInceptionEntity.getWinCode() != null) {
//			values.put(Inception.WINCODE, workInceptionEntity.getWinCode());
//		}
//		if (workInceptionEntity.isInceptionInDraft()) {
//			values.put(Inception.IS_INCEPTION_IN_DRAFT, DBUtils.BOOLEAN_TRUE);
//		} else {
//			values.put(Inception.IS_INCEPTION_IN_DRAFT, DBUtils.BOOLEAN_FALSE);
//		}
//		resolver.insert(uri, values);
//		Cursor cursor = resolver.query(uri, null, null, null, null);
//		Log.i("dbResults00", DatabaseUtils.dumpCursorToString(cursor));
//
//		InceptionLocationDAO.saveLocations(resolver, workInceptionEntity.getReferenceNumber(), workInceptionEntity.getLocations(), false);
//	}


//	public static List<WorkInceptionEntity> loadAllInceptionRecords(ContentResolver contentResolver, int synStatus, int type) {
//		List<WorkInceptionEntity> workInceptionEntityList = new ArrayList<>();
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION;
//		Cursor cursor = null;
//		if (type == 1) {
//			cursor = contentResolver.query(uri, null,
//					Inception.IS_INCEPTION_IN_DRAFT + "=? ", new String[]{"" + type}, null);
//		} else {
//			cursor = contentResolver.query(uri, null,
//					Inception.SYNC_STATUS + "=?", new String[]{"" + synStatus}, null);
//		}
//		while (cursor.moveToNext()) {
//			WorkInceptionEntity entity = new WorkInceptionEntity();
//			entity.setReferenceNumber(cursor.getString(cursor.getColumnIndex(Inception.REFERENCE_NUMBER)));
//			entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(Inception.CREATED_AT)));
//			entity.setDescription(cursor.getString(cursor.getColumnIndex(Inception.DESCRIPTION)));
//			entity.setMainCategory(cursor.getString(cursor.getColumnIndex(Inception.MAIN_CATEGORY)));
//			entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(Inception.EMPLOYEE_ID)));
//			entity.setWorkName(cursor.getString(cursor.getColumnIndex(Inception.WORK_NAME)));
//			entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(Inception.GPS_LOCATION)));
//			entity.setLocations(InceptionLocationDAO.getLocations(contentResolver, entity.getReferenceNumber()));
////			entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(String.valueOf(Inception.ENGI_SIGNATURE.getBytes(StandardCharsets.UTF_8)))));
//			entity.setClientCode(cursor.getInt(cursor.getColumnIndex(Inception.CLIENT_CODE)));
//			entity.setClientName(cursor.getString(cursor.getColumnIndex(Inception.CLIENT_NAME)));
//			entity.setSchemeCode(cursor.getString(cursor.getColumnIndex(Inception.SCHEME_CODE)));
//			entity.setScheme(cursor.getString(cursor.getColumnIndex(Inception.SCHEME_NAME)));
//
//			if (cursor.getInt(cursor.getColumnIndex(Inception.CLIENT_CODE)) == 0) {
//				entity.setClientName(null);
//				entity.setClientCode(null);
//			} else {
//				entity.setClientName(cursor.getString(cursor.getColumnIndex(Inception.CLIENT_NAME)));
//				entity.setClientCode(cursor.getInt(cursor.getColumnIndex(Inception.CLIENT_CODE)));
//			}
//
//			if (cursor.getString(cursor.getColumnIndex(Inception.NEXT_APPROVER_EMPLOYEE_ID)) != null) {
//				entity.setNextApproverEmployeeId(cursor.getString(cursor.getColumnIndex(Inception.NEXT_APPROVER_EMPLOYEE_ID)));
//			}
//			if (cursor.getString(cursor.getColumnIndex(Inception.COMMENTS)) != null) {
//				entity.setComments(cursor.getString(cursor.getColumnIndex(Inception.COMMENTS)));
//			}
//			if (cursor.getString(cursor.getColumnIndex(Inception.WINCODE)) != null) {
//				entity.setWinCode(cursor.getString(cursor.getColumnIndex(Inception.WINCODE)));
//			}
//			if (cursor.getInt(cursor.getColumnIndex(Inception.IS_INCEPTION_IN_DRAFT)) == 1) {
//				entity.setInceptionInDraft(true);
//			} else {
//				entity.setInceptionInDraft(false);
//
//			}
//
//			workInceptionEntityList.add(entity);
//		}
//		Log.i("dbResults", workInceptionEntityList.size() + "\n" + DatabaseUtils.dumpCursorToString(cursor));
//		cursor.close();
//		return workInceptionEntityList;
//	}
//
//	public static void updateInception(ContentResolver contentResolver, String referenceNumber, WorkInceptionEntity entity) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION;
//		InceptionLocationDAO.deleteLocations(contentResolver, referenceNumber);
//
//		ContentValues values = new ContentValues();
//		values.put(Inception.SYNC_STATUS, DBUtils.SYNC_SENT_ITEMS);
//		contentResolver.update(uri, values,
//				Inception.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//
//		//  contentResolver.delete(uri, Inception.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//
//	}
}
