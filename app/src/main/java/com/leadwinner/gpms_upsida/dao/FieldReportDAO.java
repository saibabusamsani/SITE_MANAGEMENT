package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class FieldReportDAO {

    public static void saveOrUpdateFR(Context context, List<DPRStatusListEntity> boqList, long syncTime) {
        Uri uri = OperationsProvider.CONTENT_URI_FR;
        ContentResolver resolver = context.getContentResolver();
        if (syncTime == 0) {
            List<ContentValues> valuesArray = new ArrayList<>();
            for (DPRStatusListEntity firework : boqList) {
                ContentValues values = boqToValues(firework);
                valuesArray.add(values);
            }
            ContentValues[] values = valuesArray.toArray(new ContentValues[boqList.size()]);
            resolver.bulkInsert(uri, values);
        } else {
            for (DPRStatusListEntity entity : boqList) {
                Cursor cursor = resolver.query(uri, null, FieldReport.FR_REFERENCE_NUMBER + "=?", new String[]{entity.getBoqItemNumber()}, null);
                if (cursor != null && cursor.getCount() > 0) {
                    resolver.update(uri, boqToValues(entity), FieldReport.FR_REFERENCE_NUMBER + "=?", new String[]{entity.getBoqItemNumber()});
                } else {
                    resolver.insert(uri, boqToValues(entity));
                }
                assert cursor != null;
                cursor.close();
            }
        }
      //  viewTableDate(resolver);
    }


    private static ContentValues boqToValues(DPRStatusListEntity entity) {
        ContentValues values = new ContentValues();
        values.put(FieldReport.WINCODE, entity.getWinCode());
        values.put(FieldReport.FR_REFERENCE_NUMBER, entity.getDprReferenceNumber());
        values.put(FieldReport.DELAY_REASONS_NAME, entity.getDelayReasons());
        values.put(FieldReport.DELAY_REASONS_ID, entity.getDelayReasonsId());
        values.put(FieldReport.PHYSICAL_STATUS, entity.getPhysicalStatus());
        values.put(FieldReport.ENGINEER_SIGNATURE, entity.getEngineerSignature());
        values.put(FieldReport.ENGINEER_EMPLOYEENAME, entity.getEngineerEmployeeName());
        values.put(FieldReport.CONTRACTOR_NAME, entity.getContractorName());
        values.put(FieldReport.CONTRACTOR_SIGNATURE, entity.getContractorSignature());
        values.put(FieldReport.NEXT_APPROVER_EMPLOYEE_ID, entity.getNextApproverEmployeeId());
        values.put(FieldReport.NEXT_APPROVER_DESIGNATION, entity.getNextApproverDesignation());
        values.put(FieldReport.NEXT_APPROVER_EMPLOYEE_NAME, entity.getNextApproverEmployeeName());
        values.put(FieldReport.CREATED_BY_EMPLOYEE_DESIGNATION, entity.getCreatedByEmployeeDesignation());
        values.put(FieldReport.CREATED_BY_EMPLOYEE_NAME, entity.getCreatedByEmployeeName());
        values.put(FieldReport.CREATED_AT, entity.getCreatedAt());
        values.put(FieldReport.MODIFIED_AT, entity.getModifiedAt());
        values.put(FieldReport.STATUS, entity.getStatus());
        values.put(FieldReport.SENDER, entity.getSender());
        values.put(FieldReport.NEXT_APPROVER_ID, entity.getNextApproverId());
        values.put(FieldReport.GPS_LOCATION, entity.getGpsLocation());
        values.put(FieldReport.COMMENTS, entity.getComments());

        return values;
    }

    public static List<DPRStatusListEntity> loadFieldReports(Cursor cursor, ContentResolver resolver) {
        assert cursor != null;
        if (cursor == null && cursor.getCount() == 0) {
            return Collections.emptyList();
        }
        List<DPRStatusListEntity> boqsList = new ArrayList<>(cursor.getCount());
        while (cursor.moveToNext()) {
            DPRStatusListEntity entity = new DPRStatusListEntity();
            entity.setWinCode(cursor.getString(cursor.getColumnIndex(FieldReport.WINCODE)));
            entity.setDprReferenceNumber(cursor.getString(cursor.getColumnIndex(FieldReport.FR_REFERENCE_NUMBER)));
            entity.setDelayReasons(cursor.getString(cursor.getColumnIndex(FieldReport.DELAY_REASONS_NAME)));
            entity.setDelayReasonsId(cursor.getString(cursor.getColumnIndex(FieldReport.DELAY_REASONS_ID)));
            entity.setPhysicalStatus(cursor.getString(cursor.getColumnIndex(FieldReport.PHYSICAL_STATUS)));
            entity.setEngineerSignature(cursor.getString(cursor.getColumnIndex(FieldReport.ENGINEER_SIGNATURE)));
            entity.setEngineerEmployeeName(cursor.getString(cursor.getColumnIndex(FieldReport.ENGINEER_EMPLOYEENAME)));
            entity.setContractorName(cursor.getString(cursor.getColumnIndex(FieldReport.CONTRACTOR_NAME)));
            entity.setContractorSignature(cursor.getString(cursor.getColumnIndex(FieldReport.CONTRACTOR_SIGNATURE)));
            entity.setNextApproverEmployeeId(cursor.getString(cursor.getColumnIndex(FieldReport.NEXT_APPROVER_EMPLOYEE_ID)));
            entity.setNextApproverDesignation(cursor.getString(cursor.getColumnIndex(FieldReport.NEXT_APPROVER_DESIGNATION)));
            entity.setNextApproverEmployeeName(cursor.getString(cursor.getColumnIndex(FieldReport.NEXT_APPROVER_EMPLOYEE_NAME)));
            entity.setCreatedByEmployeeDesignation(cursor.getString(cursor.getColumnIndex(FieldReport.CREATED_BY_EMPLOYEE_DESIGNATION)));
            entity.setCreatedByEmployeeName(cursor.getString(cursor.getColumnIndex(FieldReport.CREATED_BY_EMPLOYEE_NAME)));
            entity.setCreatedAt(cursor.getLong(cursor.getColumnIndex(FieldReport.CREATED_AT)));
            entity.setStatus(cursor.getString(cursor.getColumnIndex(FieldReport.STATUS)));
            entity.setSender(cursor.getString(cursor.getColumnIndex(FieldReport.SENDER)));
            entity.setModifiedAt(cursor.getLong(cursor.getColumnIndex(FieldReport.MODIFIED_AT)));
            entity.setDprImagesEntities(FieldReportImagesDAO.getImages(resolver, entity.getDprReferenceNumber()));
            entity.setGpsLocation(cursor.getString(cursor.getColumnIndex(FieldReport.GPS_LOCATION)));
            entity.setComments(cursor.getString(cursor.getColumnIndex(FieldReport.COMMENTS)));

            boqsList.add(entity);
        }
        Log.e("DPRList", DatabaseUtils.dumpCursorToString(cursor));
        cursor.close();
        return boqsList;
    }

    public static void saveFR(ContentResolver resolver, DPRFormEntity entity) {
        ContentValues values = new ContentValues();
        values.put(FieldReport.WINCODE, entity.getWinCode());
        values.put(FieldReport.FR_REFERENCE_NUMBER, entity.getDprReferenceNumber());
        values.put(FieldReport.DELAY_REASONS_NAME, entity.getDelayReasons());
        values.put(FieldReport.DELAY_REASONS_ID, entity.getDelayReasonsId());
        values.put(FieldReport.PHYSICAL_STATUS, entity.getPhysicalStatus());
        values.put(FieldReport.ENGINEER_SIGNATURE, entity.getEngineerSignature());
        values.put(FieldReport.ENGINEER_EMPLOYEENAME, entity.getEngineerEmployeeName());
        values.put(FieldReport.CONTRACTOR_NAME, entity.getContractorName());
        values.put(FieldReport.CONTRACTOR_SIGNATURE, entity.getContractorSignature());
        values.put(FieldReport.NEXT_APPROVER_EMPLOYEE_ID, entity.getNextApproverEmployeeId());
        values.put(FieldReport.NEXT_APPROVER_DESIGNATION, entity.getNextApproverDesignation());
        values.put(FieldReport.NEXT_APPROVER_EMPLOYEE_NAME, entity.getNextApproverEmployeeName());
        values.put(FieldReport.CREATED_BY_EMPLOYEE_DESIGNATION, entity.getCreatedByEmployeeDesignation());
        values.put(FieldReport.CREATED_BY_EMPLOYEE_NAME, entity.getCreatedByEmployeeName());
        values.put(FieldReport.CREATED_AT, entity.getCreatedAt());
        values.put(FieldReport.STATUS, entity.getStatus());
        values.put(FieldReport.SENDER, entity.getSender());
        values.put(FieldReport.SYNC_STATUS, DBUtils.SYNC_OUTBOX);
        values.put(FieldReport.GPS_LOCATION, entity.getGpsLocation());
        values.put(FieldReport.COMMENTS, entity.getComments());
        resolver.insert(OperationsProvider.CONTENT_URI_FR, values);
        FieldReportImagesDAO.saveInceptionImages(resolver, entity.getDprReferenceNumber(), entity.getDprImagesEntities());
    }
    public static void viewTableDate(ContentResolver resolver) {
        Uri uri = OperationsProvider.CONTENT_URI_FR;
        Cursor cursor = resolver.query(uri, null, null, null, null);
        cursor.close();
    }
}
