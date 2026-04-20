package com.leadwinner.gpms_upsida.dao;


import android.content.Context;


import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Unread count dao.
 */
public class UnreadCountDAO {

	/**
	 * Save or update unread count all.
	 *
	 * @param resolver        the resolver
	 * @param unreadCountList the unread count list
	 * @param syncTime        the sync time
	 */
//	public static void saveOrUpdateUnreadCountAll(ContentResolver resolver, List<UnreadCountForAllEntity> unreadCountList, long syncTime) {
//		Uri uri = OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL;
//
//		if (syncTime == 0) {
//			List<ContentValues> valuesArray = new ArrayList<>();
//			for (UnreadCountForAllEntity entity : unreadCountList) {
//				ContentValues values = unreadCountListToValues(entity);
//				valuesArray.add(values);
//			}
//			ContentValues[] values = valuesArray.toArray(new ContentValues[unreadCountList.size()]);
//			resolver.bulkInsert(uri, values);
//			Log.w("Unreadcount", "Count Saved...");
//		} else {
//			for (UnreadCountForAllEntity entity : unreadCountList) {
//				Cursor cursor = resolver.query(uri, null, UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{entity.getEmployeeDesignationId()}, null);
//				if (cursor != null && cursor.getCount() > 0) {
//					resolver.update(uri, unreadCountListToValues(entity), UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{entity.getEmployeeDesignationId()});
//					Log.w("Unreadcount", " Updated...");
//				} else {
//					resolver.insert(uri, unreadCountListToValues(entity));
//					Log.w("Unreadcount", " Saved..." + unreadCountList.size());
//				}
//				assert cursor != null;
//				cursor.close();
//			}
//		}
//	}


	public static void saveOrUpdateUnreadCountAll(Context context, List<UnreadCountForAllEntity> unreadCountList, long syncTime) {
		UnreadCountDAORoom dao = GPMSRoomDataBase.getDatabase(context).unreadCountDAORoom();
		if (syncTime == 0) {
			dao.insertAll(unreadCountList);
		} else {
			for (UnreadCountForAllEntity entity : unreadCountList) {
				UnreadCountForAllEntity existingEntity = dao.getUnreadCount(entity.getEmployeeDesignationId());
				if (existingEntity != null) {
					dao.update(entity);
				} else {
					dao.insert(entity);
				}
			}
		}
	}

	/**
	 * Save or update unread count admin.
	 *
	 * @param contentResolver the content resolver
	 * @param unReadCounts    the un read counts
	 */
//	public static void saveOrUpdateUnreadCountAdmin(ContentResolver contentResolver, UnreadCountForAllEntity unReadCounts) {
//		Uri uri = OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL;
//
//       /* contentResolver.insert(uri, unreadCountListToValues(unReadCounts));
//        Log.w("Unreadcount", " Saved..." + unReadCounts.toString());*/
//
//		try {
//			Cursor cursor = contentResolver.query(uri, null, UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{unReadCounts.getEmployeeDesignationId()}, null);
//			if (cursor != null && cursor.getCount() > 0) {
//				contentResolver.update(uri, unreadCountListToValues(unReadCounts), UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{unReadCounts.getEmployeeDesignationId()});
//				Log.w("Unreadcount", " Updated...");
//			} else {
//				contentResolver.insert(uri, unreadCountListToValues(unReadCounts));
//				Log.w("Unreadcount", " Saved..." + unReadCounts.toString());
//			}
//			assert cursor != null;
//			cursor.close();
//		} catch (Exception e) {
//			Log.e(Utils.EXCEPTION,e.toString());
//		}
//	}

	public static void saveOrUpdateUnreadCountAdmin(Context context, UnreadCountForAllEntity unreadCount) {
		UnreadCountDAORoom dao = GPMSRoomDataBase.getDatabase(context).unreadCountDAORoom();
		UnreadCountForAllEntity existingEntity = dao.getUnreadCount(unreadCount.getEmployeeDesignationId());
		if (existingEntity != null) {
			dao.update(unreadCount);
		} else {
			dao.insert(unreadCount);
		}
	}


//	private static ContentValues unreadCountListToValues(UnreadCountForAllEntity entity) {
//		ContentValues values = new ContentValues();
//		values.put(UnreadCount.EMP_DESIGNATION_ID, entity.getEmployeeDesignationId());
//		values.put(UnreadCount.UNREAD_ESTIMATE_COUNT, entity.getUnreadEstimatesCount());
//		values.put(UnreadCount.UNREAD_DETAILED_ESTIMATE_COUNT, entity.getUnreadDetailedEstimatesCount());
//		values.put(UnreadCount.UNREAD_PROCUREMENT_COUNT, entity.getUnreadProcurementsCount());
//		values.put(UnreadCount.UNREAD_ASN_COUNT, entity.getUnreadAsnCount());
//		values.put(UnreadCount.UNREAD_TSN_COUNT, entity.getUnreadTsnCount());
//		values.put(UnreadCount.UNREAD_AUTHORITY_COUNT, entity.getUnreadAuthorityCount());
//		values.put(UnreadCount.UNREAD_LOA_GENERATE_COUNT, entity.getToBeGeneratedLOACount());
//		values.put(UnreadCount.UNREAD_TES_COUNT, entity.getUnreadTESCount());
//		values.put(UnreadCount.UNREAD_FB_COUNT, entity.getUnreadFBCount());
//		values.put(UnreadCount.UNREAD_NOMINATION_COUNT, entity.getUnreadNominationCount());
//		values.put(UnreadCount.UNREAD_ASN_OR_GO_COUNT, entity.getAsnOrGOsCount());
//		values.put(UnreadCount.UNREAD_IPWA_COUNT, entity.getInprinciplesCount());
//		values.put(UnreadCount.UNREAD_LOA_COUNT, entity.getLoaCount());
//		values.put(UnreadCount.UNREAD_WO_COUNT, entity.getWoCount());
//		values.put(UnreadCount.UNREAD_REQUISITION_COUNT, entity.getUnreadRequisitionCount());
//		values.put(UnreadCount.INCEPTION_COUNT, entity.getInceptionCount());
//
//
//		return values;
//	}

	/**
	 * Update unread count.
	 *
	 * @param resolver          the resolver
	 * @param from              the from
	 * @param baseDesignationId the base designation id
	 * @param count             the count
	 */
	/*
	 * from=1-estimate/2-detailEstimate/3-procurement/4-asn/5-tsn
	 * */
//	public static void updateUnreadCount(ContentResolver resolver, Utils.ReadStatusType from, String baseDesignationId, int count) {
//		ContentValues values = new ContentValues();
//		switch (from) {
//			case ESTIMATION:
//				values.put(UnreadCount.UNREAD_ESTIMATE_COUNT, count);
//				break;
//			case DETAILED_ESTIMATION:
//				values.put(UnreadCount.UNREAD_DETAILED_ESTIMATE_COUNT, count);
//				break;
//			case PROCUREMENT:
//				values.put(UnreadCount.UNREAD_PROCUREMENT_COUNT, count);
//				break;
//			case ADMIN_SANCTION:
//				values.put(UnreadCount.UNREAD_ASN_COUNT, count);
//				break;
//			case TECHNICAL_SANCTION:
//				values.put(UnreadCount.UNREAD_TSN_COUNT, count);
//				break;
//			case AUTHORIY_RECORD:
//				values.put(UnreadCount.UNREAD_AUTHORITY_COUNT, count);
//				break;
//			case LOA_RECORD:
//				values.put(UnreadCount.UNREAD_LOA_GENERATE_COUNT, count);
//				break;
//			case TES:
//				values.put(UnreadCount.UNREAD_TES_COUNT, count);
//				break;
//			case FINANCIAL_BIDDING:
//				values.put(UnreadCount.UNREAD_FB_COUNT, count);
//				break;
//			case NOMINATION:
//				values.put(UnreadCount.UNREAD_NOMINATION_COUNT, count);
//				break;
//			case LOA:
//				values.put(UnreadCount.UNREAD_LOA_COUNT, count);
//				break;
//			case WO:
//				values.put(UnreadCount.UNREAD_WO_COUNT, count);
//				break;
//		case REQUISITIONS:
//			values.put(UnreadCount.UNREAD_REQUISITION_COUNT, count);
//			break;
//		case IPWA:
//			values.put(UnreadCount.UNREAD_IPWA_COUNT, count);
//			break;
//		}
//		resolver.update(OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL, values,
//				UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{baseDesignationId});
//
//	}

	public static void updateUnreadCount(Context context, Utils.ReadStatusType from, String baseDesignationId, int count) {
		UnreadCountDAORoom dao = GPMSRoomDataBase.getDatabase(context).unreadCountDAORoom();
		UnreadCountForAllEntity existingEntity = dao.getUnreadCount(baseDesignationId);
		if (existingEntity != null) {
			switch (from) {
				case ESTIMATION:
					existingEntity.setUnreadEstimatesCount(count);
					break;
				case DETAILED_ESTIMATION:
					existingEntity.setUnreadDetailedEstimatesCount(count);
					break;
				case PROCUREMENT:
					existingEntity.setUnreadProcurementsCount(count);
					break;
				case ADMIN_SANCTION:
					existingEntity.setUnreadAsnCount(count);
					break;
				case TECHNICAL_SANCTION:
					existingEntity.setUnreadTsnCount(count);
					break;
				case AUTHORIY_RECORD:
					existingEntity.setUnreadAuthorityCount(count);
					break;
				case LOA_RECORD:
					existingEntity.setToBeGeneratedLOACount(count);
					break;
				case TES:
					existingEntity.setUnreadTESCount(count);
					break;
				case FINANCIAL_BIDDING:
					existingEntity.setUnreadFBCount(count);
					break;
				case NOMINATION:
					existingEntity.setUnreadNominationCount(count);
					break;
				case LOA:
					existingEntity.setLoaCount(count);
					break;
				case WO:
					existingEntity.setWoCount(count);
					break;
				case REQUISITIONS:
					existingEntity.setUnreadRequisitionCount(count);
					break;
				case IPWA:
					existingEntity.setInprinciplesCount(count);
					break;
			}
			dao.update(existingEntity);
		}
	}


	/**
	 * Load unread count unread count for all entity.
	 *
	 * @param contentResolver the content resolver
	 * @param designationId   the designation id
	 * @return the unread count for all entity
	 */
//	public static UnreadCountForAllEntity loadUnreadCount(ContentResolver contentResolver, String designationId) {
//		UnreadCountForAllEntity unreadCountEntity = null;
//
//		Cursor cursor = contentResolver.query(OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL, null,
//				UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{designationId}, null);
//		if (cursor != null && cursor.getCount() > 0) {
//			unreadCountEntity = new UnreadCountForAllEntity();
//			cursor.moveToFirst();
//			unreadCountEntity.setUnreadEstimatesCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_ESTIMATE_COUNT)));
//			unreadCountEntity.setUnreadDetailedEstimatesCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_DETAILED_ESTIMATE_COUNT)));
//			unreadCountEntity.setUnreadProcurementsCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_PROCUREMENT_COUNT)));
//			unreadCountEntity.setUnreadAsnCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_ASN_COUNT)));
//			unreadCountEntity.setUnreadTsnCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_TSN_COUNT)));
//			unreadCountEntity.setUnreadAuthorityCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_AUTHORITY_COUNT)));
//			unreadCountEntity.setToBeGeneratedLOACount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_LOA_GENERATE_COUNT)));
//			unreadCountEntity.setUnreadTESCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_TES_COUNT)));
//			unreadCountEntity.setUnreadFBCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_FB_COUNT)));
//			unreadCountEntity.setUnreadNominationCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_NOMINATION_COUNT)));
//			unreadCountEntity.setAsnOrGOsCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_ASN_OR_GO_COUNT)));
//			unreadCountEntity.setInprinciplesCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_IPWA_COUNT)));
//			unreadCountEntity.setLoaCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_LOA_COUNT)));
//			unreadCountEntity.setWoCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_WO_COUNT)));
//			unreadCountEntity.setUnreadRequisitionCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_REQUISITION_COUNT)));
//			unreadCountEntity.setInceptionCount(cursor.getInt(cursor.getColumnIndex(UnreadCount.INCEPTION_COUNT)));
//
//		}
//		if (cursor != null) {
//			cursor.close();
//		}
//		return unreadCountEntity;
//	}

	public static UnreadCountForAllEntity loadUnreadCount(Context context, String designationId) {
		UnreadCountDAORoom dao = GPMSRoomDataBase.getDatabase(context).unreadCountDAORoom();
		UnreadCountForAllEntity entity = dao.getUnreadCount(designationId);

		if (entity == null) {
			return null;
		}

		UnreadCountForAllEntity unreadCountEntity = new UnreadCountForAllEntity();
		unreadCountEntity.setUnreadEstimatesCount(entity.getUnreadEstimatesCount());
		unreadCountEntity.setUnreadDetailedEstimatesCount(entity.getUnreadDetailedEstimatesCount());
		unreadCountEntity.setUnreadProcurementsCount(entity.getUnreadProcurementsCount());
		unreadCountEntity.setUnreadAsnCount(entity.getUnreadAsnCount());
		unreadCountEntity.setUnreadTsnCount(entity.getUnreadTsnCount());
		unreadCountEntity.setUnreadAuthorityCount(entity.getUnreadAuthorityCount());
		unreadCountEntity.setToBeGeneratedLOACount(entity.getToBeGeneratedLOACount());
		unreadCountEntity.setUnreadTESCount(entity.getUnreadTESCount());
		unreadCountEntity.setUnreadFBCount(entity.getUnreadFBCount());
		unreadCountEntity.setUnreadNominationCount(entity.getUnreadNominationCount());
		unreadCountEntity.setAsnOrGOsCount(entity.getAsnOrGOsCount());
		unreadCountEntity.setInprinciplesCount(entity.getInprinciplesCount());
		unreadCountEntity.setLoaCount(entity.getLoaCount());
		unreadCountEntity.setWoCount(entity.getWoCount());
		unreadCountEntity.setUnreadRequisitionCount(entity.getUnreadRequisitionCount());
		unreadCountEntity.setInceptionCount(entity.getInceptionCount());

		return unreadCountEntity;
	}


	/**
	 * Get update loa count.
	 *
	 * @param contentResolver the content resolver
	 * @param designationId   the designation id
	 */
//	public static void getUpdateLoaCount(ContentResolver contentResolver, String designationId) {
//		Cursor cursor = contentResolver.query(OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL, null,
//				UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{designationId}, null);
//		int loaCount = 0;
//		if (cursor != null && cursor.getCount() > 0) {
//			cursor.moveToFirst();
//			loaCount = cursor.getInt(cursor.getColumnIndex(UnreadCount.UNREAD_LOA_GENERATE_COUNT));
//			if (loaCount != 0) {
//				loaCount--;
//				ContentValues values = new ContentValues();
//				values.put(UnreadCount.UNREAD_LOA_GENERATE_COUNT, loaCount);
//				contentResolver.update(OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL, values,
//						UnreadCount.EMP_DESIGNATION_ID + "=?", new String[]{designationId});
//			}
//		}
//		cursor.close();
//	}

	public static void getUpdateLoaCount(Context context, String designationId) {
		UnreadCountDAORoom dao = GPMSRoomDataBase.getDatabase(context).unreadCountDAORoom();
		UnreadCountForAllEntity entity = dao.getUnreadCount(designationId);

		if (entity != null) {
			int loaCount = entity.getToBeGeneratedLOACount();
			if (loaCount > 0) {
				entity.setToBeGeneratedLOACount(loaCount - 1);
				dao.update(entity);
			}
		}
	}

}
