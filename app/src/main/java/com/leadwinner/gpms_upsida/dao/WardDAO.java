package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.entity.WardEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Chandana Dara on 2/15/2017.
 */
public class WardDAO {

    public static void saveOrUpdateWard(ContentResolver resolver, List<WardEntity> wardList, long syncTime) {
        Uri uri = OperationsProvider.CONTENT_URI_WARD;

        if (syncTime == 0) {
            List<ContentValues> valuesArray = new ArrayList<>();
            for (WardEntity entity : wardList) {
                ContentValues values = wardListToValues(entity);
                valuesArray.add(values);
            }
            ContentValues[] values = valuesArray.toArray(new ContentValues[wardList.size()]);
            resolver.bulkInsert(uri, values);
            Log.w("WardListDAO", "ward Saved...");
        } else {
            for (WardEntity entity : wardList) {
                Cursor cursor = resolver.query(uri, null, Ward.NAME + "=?", new String[]{entity.getWardName()}, null);
                if (cursor != null && cursor.getCount() > 0) {
                    resolver.update(uri, wardListToValues(entity), Ward.NAME + "=?", new String[]{entity.getWardName()});
                    Log.w("WardListDAO", "ward Updated...");
                } else {
                    resolver.insert(uri, wardListToValues(entity));
                    Log.w("WardListDAO", "ward Saved..." + wardList.size());
                }
                assert cursor != null;
                cursor.close();
            }
        }
    }

    public static void saveOrUpdateWardAdmin(ContentResolver contentResolver, List<String> wardsList) {
        Uri uri = OperationsProvider.CONTENT_URI_WARD;
        for (String wards : wardsList) {
            contentResolver.insert(uri, wardListToValuesAdmin(wards));
        }
    }

    private static ContentValues wardListToValuesAdmin(String entity) {
        ContentValues values = new ContentValues();

        values.put(Ward.NAME, entity);

        return values;
    }

    private static ContentValues wardListToValues(WardEntity entity) {
        ContentValues values = new ContentValues();
        values.put(Ward.WARD_ID, entity.getWardCode());
        values.put(Ward.NAME, entity.getWardName());
        values.put(Ward.ULB_ID, entity.getUlbCode());
        // Log.w("ULB wards","w" +entity.getId()+","+entity.getName()+"," +entity.getUlbId());
        return values;
    }


    public static List<WardEntity> loadAllWards(ContentResolver resolver) {
        List<WardEntity> wardsList = new ArrayList<>();
        Uri uri = OperationsProvider.CONTENT_URI_WARD;
        Cursor cursor = resolver.query(uri, null, null, null, null);
        Log.w("Wards", "cursor size : " + cursor.getCount());
        while (cursor.moveToNext()) {
            WardEntity entity = new WardEntity();
            entity.setWardCode(cursor.getString(cursor.getColumnIndex(Ward.WARD_ID)));
            entity.setWardName(cursor.getString(cursor.getColumnIndex(Ward.NAME)));
            entity.setUlbCode(cursor.getString(cursor.getColumnIndex(Ward.ULB_ID)));

            wardsList.add(entity);
        }
        cursor.close();
        return wardsList;
    }

    //Vizualization Filter we are using  this method
    //TODO load wards ulb wise
    public static List<WardEntity> loadULBWards(ContentResolver resolver, String ulbId) {
        List<WardEntity> wardsList = new ArrayList<>();
        Uri uri = OperationsProvider.CONTENT_URI_WARD;

        Cursor cursor = resolver.query(uri, null, Ward.ULB_ID + "=?", new String[]{ulbId}, null);
        Log.w("WardListDAO", "cursor size : " + cursor.getCount());
        while (cursor.moveToNext()) {
            WardEntity entity = new WardEntity();
            entity.setWardCode(cursor.getString(cursor.getColumnIndex(Ward.WARD_ID)));
            entity.setWardName(cursor.getString(cursor.getColumnIndex(Ward.NAME)));
            entity.setUlbCode(cursor.getString(cursor.getColumnIndex(Ward.ULB_ID)));

            wardsList.add(entity);
        }
        cursor.close();
        return wardsList;
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteWards(ContentResolver resolver) {
        Uri uri = OperationsProvider.CONTENT_URI_WARD;
        resolver.delete(uri, null, null);
    }


}
