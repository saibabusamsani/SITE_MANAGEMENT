package com.leadwinner.gpms_upsida.dao;

import android.content.ContentValues;

import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

/**
 * The type Inception drafts dao.
 */
public class InceptionDraftsDAO {

    /**
     * Save or update inception.
     *
     * @param resolver            the resolver
     * @param workInceptionEntity the work inception entity
     */
    /*
     * Saving single  Inception  record as draft with temperory reference number.
     * */
//	public static void saveOrUpdateInception(ContentResolver resolver, WorkInceptionEntity workInceptionEntity) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		if (workInceptionEntity.getWinCode() != null) {
//			resolver.delete(uri, InceptionDraft.SYNC_STATUS + "=? and " + InceptionDraft.WINCODE + "=?", new String[]{"" + DBUtils.SYNC_SENT_ITEMS, workInceptionEntity.getWinCode()});
//			InceptionLocationDAO.deleteLocations(resolver, workInceptionEntity.getWinCode());
//			workInceptionEntity.setReferenceNumber(workInceptionEntity.getWinCode());
//		} else {
//			resolver.delete(uri, InceptionDraft.REFERENCE_NUMBER + "=?", new String[]{"" + workInceptionEntity.getReferenceNumber()});
//			InceptionLocationDAO.deleteLocations(resolver, workInceptionEntity.getReferenceNumber());
//
//		}
//		resolver.insert(uri, entityToValuesContentValues(workInceptionEntity, false));
//		Cursor cursor = resolver.query(uri, null,
//				null, null, null);
//		Log.i("INCPSubmission", "save + " + DatabaseUtils.dumpCursorToString(cursor));
//
//		InceptionLocationDAO.saveLocations(resolver, workInceptionEntity.getReferenceNumber(), workInceptionEntity.getLocations(), false);
//	}

    /**
     * Save or update inception list.
     *
     * @param resolver                the resolver
     * @param workInceptionEntityList the work inception entity list
     */
    /*
     * Saving multiple   Inception  records  as draft .
     * Getting the list data from sync setup API
     * */
//	public static void saveOrUpdateInceptionList(ContentResolver resolver, List<WorkInceptionEntity> workInceptionEntityList) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		List<ContentValues> contentValues = new ArrayList<>();
//
//		for (WorkInceptionEntity workInceptionEntity : workInceptionEntityList) {
//
//			resolver.delete(uri, InceptionDraft.SYNC_STATUS + "=? ", new String[]{"" + DBUtils.SYNC_SENT_ITEMS});
//			InceptionLocationDAO.deleteLocations(resolver, workInceptionEntity.getWinCode());
//
//			ContentValues values = entityToValuesContentValues(workInceptionEntity, true);
//			values.put(InceptionDraft.REFERENCE_NUMBER, workInceptionEntity.getWinCode());
//			contentValues.add(values);
//			InceptionLocationDAO.saveLocations(resolver, workInceptionEntity.getReferenceNumber(), workInceptionEntity.getLocations(), true);
//
//		}
//		ContentValues[] values = contentValues.toArray(new ContentValues[contentValues.size()]);
//		resolver.bulkInsert(uri, values);
//	}

    /*
     * Converting Entity data to Content values to store in the local DB*
     *  @param isFromSync                flag to check whether it is from sync
     *
     * @param workInceptionEntity     the work inception entity
     * @return the contentValues record

     * */
    private static ContentValues entityToValuesContentValues(WorkInceptionEntity workInceptionEntity, boolean isFromSync) {
        ContentValues values = new ContentValues();
        values.put(InceptionDraft.WORK_NAME, workInceptionEntity.getWorkName());
        values.put(InceptionDraft.REFERENCE_NUMBER, workInceptionEntity.getReferenceNumber());
        values.put(InceptionDraft.MAIN_CATEGORY, workInceptionEntity.getMainCategory());
        values.put(InceptionDraft.CLIENT_CODE, workInceptionEntity.getClientCode());
        values.put(InceptionDraft.CLIENT_NAME, workInceptionEntity.getClientName());
        values.put(InceptionDraft.DESCRIPTION, workInceptionEntity.getDescription());
        values.put(InceptionDraft.CREATED_AT, workInceptionEntity.getCreatedAt());
        values.put(InceptionDraft.GPS_LOCATION, workInceptionEntity.getGpsLocation());
        values.put(InceptionDraft.EMPLOYEE_ID, workInceptionEntity.getEmployeeId());
        values.put(InceptionDraft.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
        values.put(InceptionDraft.ENGI_SIGNATURE, workInceptionEntity.getEngineerSignature());
        values.put(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID, workInceptionEntity.getNextApproverEmployeeId());
        values.put(InceptionDraft.COMMENTS, workInceptionEntity.getComments());
        values.put(InceptionDraft.SCHEME_CODE, workInceptionEntity.getSchemeCode());
        values.put(InceptionDraft.SCHEME_NAME, workInceptionEntity.getScheme());
        if (workInceptionEntity.getWinCode() != null) {
            values.put(InceptionDraft.WINCODE, workInceptionEntity.getWinCode());
            values.put(InceptionDraft.SYNC_STATUS, DBUtils.SYNC_SENT_ITEMS);

        }
        if (workInceptionEntity.isInceptionInDraft()) {
            values.put(InceptionDraft.IS_INCEPTION_IN_DRAFT, DBUtils.BOOLEAN_TRUE);
            if (isFromSync) {
                String encodedURL = Utils.convertUrlToBase64(HttpHelper.IMAGE_URL + workInceptionEntity.getEngineerSignature());
                values.put(InceptionDraft.ENGI_SIGNATURE, encodedURL);
            }
        }
        if (workInceptionEntity.isFromInceptionPage()) {
            values.put(InceptionDraft.IS_FROM_INCEPTION_PAGE, DBUtils.BOOLEAN_TRUE);
        } else {
            values.put(InceptionDraft.IS_FROM_INCEPTION_PAGE, DBUtils.BOOLEAN_FALSE);

        }
        if (workInceptionEntity.isEdited()) {
            values.put(InceptionDraft.IS_EDITED, DBUtils.BOOLEAN_TRUE);
        } else {
            values.put(InceptionDraft.IS_EDITED, DBUtils.BOOLEAN_FALSE);
        }
        return values;
    }

    /**
     * Gets inception record with wincode filter if wincode is null then takes reference number filter
     *
     * @param resolver the resolver
     * @param winCode  the win code
     * @param recordID the record id
     * @return the inception record
     *
    /**/
//	public static WorkInceptionEntity getInceptionRecord(ContentResolver resolver, String winCode, String recordID) {
//		WorkInceptionEntity entity = new WorkInceptionEntity();
//		Cursor cursor;
//		if (winCode != null) {
//			cursor = resolver.query(OperationsProvider.CONTENT_URI_INCEPTION_DRAFT, null,
//					InceptionDraft.WINCODE + "=?", new String[]{winCode}, null);
//		} else {
//			cursor = resolver.query(OperationsProvider.CONTENT_URI_INCEPTION_DRAFT, null,
//					InceptionDraft.REFERENCE_NUMBER + "=?", new String[]{recordID}, null);
//
//		}
//
//		if (cursor != null && cursor.getCount() > 0) {
//			cursor.moveToFirst();
//
//			entity.setReferenceNumber(cursor.getString(cursor.getColumnIndex(InceptionDraft.REFERENCE_NUMBER)));
//			entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(InceptionDraft.CREATED_AT)));
//			entity.setDescription(cursor.getString(cursor.getColumnIndex(InceptionDraft.DESCRIPTION)));
//			entity.setMainCategory(cursor.getString(cursor.getColumnIndex(InceptionDraft.MAIN_CATEGORY)));
//			entity.setClientCode(cursor.getInt(cursor.getColumnIndex(InceptionDraft.CLIENT_CODE)));
//			entity.setClientName(cursor.getString(cursor.getColumnIndex(InceptionDraft.CLIENT_NAME)));
//			entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(InceptionDraft.EMPLOYEE_ID)));
//			entity.setWorkName(cursor.getString(cursor.getColumnIndex(InceptionDraft.WORK_NAME)));
//			entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(InceptionDraft.GPS_LOCATION)));
//			entity.setWinCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//			entity.setSchemeCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.SCHEME_CODE)));
//			entity.setScheme(cursor.getString(cursor.getColumnIndex(InceptionDraft.SCHEME_NAME)));
//
//			if (entity.getWinCode() != null) {
//				entity.setLocations(InceptionLocationDAO.getLocations(resolver, entity.getWinCode()));
//			} else {
//				entity.setLocations(InceptionLocationDAO.getLocations(resolver, entity.getReferenceNumber()));
//			}
//				entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(InceptionDraft.ENGI_SIGNATURE)));
//
//			if (cursor.getString(cursor.getColumnIndex(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID)) != null) {
//				entity.setNextApproverEmployeeId(cursor.getString(cursor.getColumnIndex(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID)));
//			}
//			if (cursor.getString(cursor.getColumnIndex(InceptionDraft.COMMENTS)) != null) {
//				entity.setComments(cursor.getString(cursor.getColumnIndex(InceptionDraft.COMMENTS)));
//			}
//			if (cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)) != null) {
//				entity.setWinCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//			}
//			if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_INCEPTION_IN_DRAFT)) == 1) {
//				entity.setInceptionInDraft(true);
//			} else {
//				entity.setInceptionInDraft(false);
//			}
//			if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_FROM_INCEPTION_PAGE)) == 1) {
//				entity.setFromInceptionPage(true);
//			} else {
//				entity.setFromInceptionPage(false);
//
//			}
//			if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_EDITED)) == 1) {
//				entity.setEdited(true);
//			} else {
//				entity.setEdited(false);
//
//			}
//			cursor.close();
//		}
//		return entity;
//	}

    /**
     * Load all inception records list.
     * This method will be called in Draft inception list page to show all inceptions
     *
     * @param contentResolver the content resolver
     * @param synStatus       the syn status
     * @param type            the type
     * @return the list
     */
//	public static List<WorkInceptionEntity> loadAllInceptionRecords(ContentResolver contentResolver, int synStatus, int type) {
//		List<WorkInceptionEntity> workInceptionEntityList = new ArrayList<>();
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		Cursor cursor;
//		cursor = contentResolver.query(uri, null,
//				null, null, null);
//
//		if (cursor != null) {
//			while (cursor.moveToNext()) {
//				WorkInceptionEntity entity = new WorkInceptionEntity();
//				entity.setReferenceNumber(cursor.getString(cursor.getColumnIndex(InceptionDraft.REFERENCE_NUMBER)));
//				entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(InceptionDraft.CREATED_AT)));
//				entity.setDescription(cursor.getString(cursor.getColumnIndex(InceptionDraft.DESCRIPTION)));
//				entity.setMainCategory(cursor.getString(cursor.getColumnIndex(InceptionDraft.MAIN_CATEGORY)));
//				entity.setClientCode(cursor.getInt(cursor.getColumnIndex(InceptionDraft.CLIENT_CODE)));
//				entity.setClientName(cursor.getString(cursor.getColumnIndex(InceptionDraft.CLIENT_NAME)));
//				entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(InceptionDraft.EMPLOYEE_ID)));
//				entity.setWorkName(cursor.getString(cursor.getColumnIndex(InceptionDraft.WORK_NAME)));
//				entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(InceptionDraft.GPS_LOCATION)));
//				entity.setWinCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//				entity.setSchemeCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.SCHEME_CODE)));
//				entity.setScheme(cursor.getString(cursor.getColumnIndex(InceptionDraft.SCHEME_NAME)));
//				if (cursor.getInt(cursor.getColumnIndex(Inception.CLIENT_CODE)) == 0) {
//					entity.setClientName(null);
//					entity.setClientCode(null);
//				} else {
//					entity.setClientName(cursor.getString(cursor.getColumnIndex(Inception.CLIENT_NAME)));
//					entity.setClientCode(cursor.getInt(cursor.getColumnIndex(Inception.CLIENT_CODE)));
//				}
//				if (entity.getWinCode() != null) {
//					entity.setLocations(InceptionLocationDAO.getLocations(contentResolver, entity.getWinCode()));
//				} else {
//					entity.setLocations(InceptionLocationDAO.getLocations(contentResolver, entity.getReferenceNumber()));
//				}
//				entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(InceptionDraft.ENGI_SIGNATURE)));
//
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID)) != null) {
//					entity.setNextApproverEmployeeId(cursor.getString(cursor.getColumnIndex(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID)));
//				}
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.COMMENTS)) != null) {
//					entity.setComments(cursor.getString(cursor.getColumnIndex(InceptionDraft.COMMENTS)));
//				}
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)) != null) {
//					entity.setWinCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//				}
//				if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_INCEPTION_IN_DRAFT)) == 1) {
//					entity.setInceptionInDraft(true);
//				} else {
//					entity.setInceptionInDraft(false);
//
//				}
//				if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_FROM_INCEPTION_PAGE)) == 1) {
//					entity.setFromInceptionPage(true);
//				} else {
//					entity.setFromInceptionPage(false);
//
//				}
//				if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_EDITED)) == 1) {
//					entity.setEdited(true);
//				} else {
//					entity.setEdited(false);
//
//				}
//				workInceptionEntityList.add(entity);
//				Log.i("INCPSubmission", "1");
//			}
//			cursor.close();
//		}
//		Log.i("INCPSubmission", "12");
//
//		return workInceptionEntityList;
//	}

    /**
     * Load draft inception records list.
     * This method will be called in Sync Adapter to send Inception records to server.
     *
     * @param contentResolver the content resolver
     * @param synStatus       the syn status
     * @param type            the type
     * @return the list
     */
//	public static List<WorkInceptionEntity> loadDraftInceptionRecords(ContentResolver contentResolver, int synStatus, int type) {
//		List<WorkInceptionEntity> workInceptionEntityList = new ArrayList<>();
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		Cursor cursor;
//		cursor = contentResolver.query(uri, null,
//				InceptionDraft.IS_INCEPTION_IN_DRAFT + "=?", new String[]{"" + DBUtils.BOOLEAN_TRUE}, null);
//
//		if (cursor != null) {
//			while (cursor.moveToNext()) {
//				WorkInceptionEntity entity = new WorkInceptionEntity();
//				entity.setReferenceNumber(cursor.getString(cursor.getColumnIndex(InceptionDraft.REFERENCE_NUMBER)));
//				entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(InceptionDraft.CREATED_AT)));
//				entity.setDescription(cursor.getString(cursor.getColumnIndex(InceptionDraft.DESCRIPTION)));
//				entity.setMainCategory(cursor.getString(cursor.getColumnIndex(InceptionDraft.MAIN_CATEGORY)));
//				entity.setClientCode(cursor.getInt(cursor.getColumnIndex(InceptionDraft.CLIENT_CODE)));
//				entity.setClientName(cursor.getString(cursor.getColumnIndex(InceptionDraft.CLIENT_NAME)));
//				entity.setEmployeeId(cursor.getString(cursor.getColumnIndex(InceptionDraft.EMPLOYEE_ID)));
//				entity.setWorkName(cursor.getString(cursor.getColumnIndex(InceptionDraft.WORK_NAME)));
//				entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(InceptionDraft.GPS_LOCATION)));
//				entity.setWinCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//				entity.setSchemeCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.SCHEME_CODE)));
//				entity.setScheme(cursor.getString(cursor.getColumnIndex(InceptionDraft.SCHEME_NAME)));
//
//				if (entity.getWinCode() != null) {
//					entity.setLocations(InceptionLocationDAO.getLocations(contentResolver, entity.getWinCode()));
//				} else {
//					entity.setLocations(InceptionLocationDAO.getLocations(contentResolver, entity.getReferenceNumber()));
//
//				}
//				entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(InceptionDraft.ENGI_SIGNATURE)));
//
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID)) != null) {
//					entity.setNextApproverEmployeeId(cursor.getString(cursor.getColumnIndex(InceptionDraft.NEXT_APPROVER_EMPLOYEE_ID)));
//				}
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.COMMENTS)) != null) {
//					entity.setComments(cursor.getString(cursor.getColumnIndex(InceptionDraft.COMMENTS)));
//				}
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)) != null) {
//					entity.setWinCode(cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//				}
//				if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_INCEPTION_IN_DRAFT)) == 1) {
//					entity.setInceptionInDraft(true);
//				} else {
//					entity.setInceptionInDraft(false);
//
//				}
//				if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_FROM_INCEPTION_PAGE)) == 1) {
//					entity.setFromInceptionPage(true);
//				} else {
//					entity.setFromInceptionPage(false);
//
//				}
//				if (cursor.getInt(cursor.getColumnIndex(InceptionDraft.IS_EDITED)) == 1) {
//					entity.setEdited(true);
//				} else {
//					entity.setEdited(false);
//
//				}
//				workInceptionEntityList.add(entity);
//				Log.i("INCPSubmission", "1");
//
//			}
//			cursor.close();
//		}
//		Log.i("INCPSubmission", "12");
//
//		return workInceptionEntityList;
//	}

    /**
     * Update inception sync status.
     * sync status is a flag based on which the data transfer
     * to server happens.
     *
     * @param contentResolver the content resolver
     * @param referenceNumber the reference number
     * @param entity          the entity
     */
//	public static void updateInception(ContentResolver contentResolver, String referenceNumber, WorkInceptionEntity entity) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		Log.i("INCPSubmission", "123" + referenceNumber);
//
//		ContentValues values = new ContentValues();
//		values.put(InceptionDraft.SYNC_STATUS, DBUtils.SYNC_SENT_ITEMS);
//		if (entity.getWinCode() != null) values.put(InceptionDraft.WINCODE, entity.getWinCode());
//		try {
//			if (entity.isFromInceptionPage())
//				values.put(InceptionDraft.IS_FROM_INCEPTION_PAGE, DBUtils.BOOLEAN_FALSE);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		contentResolver.update(uri, values,
//				InceptionDraft.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//		InceptionLocationDAO.updateInception(contentResolver, referenceNumber, entity);
//		Log.i("INCPSubmission", "1234");
//
//	}

    /**
     * Update edit status.
     * isEdited is a flag based on which the records will be filtered out whether to send data to server or not
     * if flag is true it
     *
     * @param contentResolver the content resolver
     * @param referenceNumber the reference number
     * @param entity          the entity
     */
//	public static void updateEditStatus(ContentResolver contentResolver, String referenceNumber, WorkInceptionEntity entity) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		Log.i("INCPSubmission", "123" + referenceNumber);
//
//		ContentValues values = new ContentValues();
//		values.put(InceptionDraft.IS_EDITED, DBUtils.BOOLEAN_FALSE);
//		contentResolver.update(uri, values,
//				InceptionDraft.REFERENCE_NUMBER + "=?", new String[]{referenceNumber});
//		InceptionLocationDAO.updateInception(contentResolver, referenceNumber, entity);
//		Log.i("INCPSubmission", "1234");
//	}

    /**
     * Delete multiple inception records.
     *
     * @param contentResolver the content resolver
     */
//	public static void deleteInception(ContentResolver contentResolver) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		Log.i("INCPSubmission", "123");
//		Cursor cursor = contentResolver.query(uri, null,
//				InceptionDraft.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_SENT_ITEMS}, null);
//		if (cursor != null && cursor.getCount() > 0) {
//			while (cursor.moveToNext()) {
//				if (cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)) != null) {
//					/*deletion happens if wincode is available*/
//					contentResolver.delete(uri, InceptionDraft.WINCODE + "=?", new String[]{cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE))});
//					InceptionLocationDAO.deleteLocations(contentResolver, cursor.getString(cursor.getColumnIndex(InceptionDraft.WINCODE)));
//				} else {
//					/*deletion happens with reference number if wincode is not available*/
//					contentResolver.delete(uri, InceptionDraft.SYNC_STATUS + "=? and " + InceptionDraft.REFERENCE_NUMBER + "=?", new String[]{"" + DBUtils.SYNC_SENT_ITEMS, cursor.getString(cursor.getColumnIndex(InceptionDraft.REFERENCE_NUMBER))});
//					InceptionLocationDAO.deleteLocations(contentResolver, cursor.getString(cursor.getColumnIndex(InceptionDraft.REFERENCE_NUMBER)));
//
//				}
//			}
//			cursor.close();
//		}
//		Log.i("INCPSubmission", "1234");
//	}

    /**
     * Delete single inception record.
     *
     * @param resolver            the resolver
     * @param workInceptionEntity the work inception entity
     */
//	public static void deleteSingleInception(ContentResolver resolver, WorkInceptionEntity workInceptionEntity) {
//		Uri uri = OperationsProvider.CONTENT_URI_INCEPTION_DRAFT;
//		Log.i("INCPSubmission", "1200000000");
//
//		if (workInceptionEntity.getWinCode() != null) {
//			/*deletion happens if wincode is available*/
//			resolver.delete(uri, InceptionDraft.SYNC_STATUS + "=? and " + InceptionDraft.WINCODE + "=?", new String[]{"" + DBUtils.SYNC_SENT_ITEMS, workInceptionEntity.getWinCode()});
//			InceptionLocationDAO.deleteLocations(resolver, workInceptionEntity.getWinCode());
//			workInceptionEntity.setReferenceNumber(workInceptionEntity.getWinCode());
//		} else {
//			/*deletion happens with reference number if wincode is not available*/
//			resolver.delete(uri, InceptionDraft.REFERENCE_NUMBER + "=?", new String[]{"" + workInceptionEntity.getReferenceNumber()});
//			InceptionLocationDAO.deleteLocations(resolver, workInceptionEntity.getReferenceNumber());
//		}
//		Log.i("INCPSubmission", "000000000");
//
//	}

}
