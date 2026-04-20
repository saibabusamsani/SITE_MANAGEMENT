package com.leadwinner.gpms_upsida.dao.entity;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;

import java.util.List;

public class WardDaoSync {
        public static void saveOrUpdateWard(List<WardEntity> wardRoomData, long syncTime, Context context)
    {
        if(syncTime==0)
        {
            Log.d("InsertQuery", "saveOrUpdateWard: "+wardRoomData.toString());
            GPMSRoomDataBase.getDatabase(context).wardDAO().insertAll(wardRoomData);
        }else
        {
            for (WardEntity wardRoomData1: wardRoomData) {
                if (wardRoomData1.getWardName()!=null) {
                    GPMSRoomDataBase.getDatabase(context).wardDAO().update(wardRoomData1);
                }
                else{
                    GPMSRoomDataBase.getDatabase(context).wardDAO().insert(wardRoomData1);
                }
            }
        }
    }
    public static List<WardEntity> loadAllWardList(Context context)
    {
        List<WardEntity> wardRoomDataList = null;
        wardRoomDataList=GPMSRoomDataBase.getDatabase(context).wardDAO().getAll();
        return wardRoomDataList;
    }
    public static void deleteAll(Context context)
    {
        GPMSRoomDataBase.getDatabase(context).wardDAO().delete();
    }
}
