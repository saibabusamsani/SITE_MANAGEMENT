package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class DelayReasonDAO {

    public static void deleteDelayReasons(Context context) {
       GPMSRoomDataBase.getDatabase(context).delayReasonsRoomDAO().deleteDelayReasons();
    }
    public static void saveDelayReasons(Context context,List<DelayReasonListEntity> delayReasonListEntities){
        GPMSRoomDataBase.getDatabase(context).delayReasonsRoomDAO().saveDelayReasons(delayReasonListEntities);

    }
    @RequiresApi(api = Build.VERSION_CODES.N)
    public static List<DelayReasonListEntity> getDelayReasons(Context context){
        List<DelayReasonListEntity> delayReasons;

        delayReasons = GPMSRoomDataBase.getDatabase(context).delayReasonsRoomDAO().getDelayReasons();
        delayReasons.forEach(delayReasonListEntity -> {
            DelayReasonListEntity entity = new DelayReasonListEntity();
            entity.setDelayReasonsId(delayReasonListEntity.getDelayReasonsId());
            entity.setDelayReasonsName(delayReasonListEntity.getDelayReasonsName());
            delayReasons.add(entity);
        });
        return delayReasons;
    }

}

