package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;

import java.util.List;

public class InceptionLocationDAORoom {


        public static void saveLocations(Context context,String refrenceNumber, List<InceptionLocationEntity> locations, boolean isFromSync)
        {
                for (int i=0;i<=locations.size();i++)
                {
//                        InceptionLocationEntity inceptionLocationEntity=new InceptionLocationEntity();
//                        inceptionLocationEntity.setGpsLocation(locations.get(i).getGpsLocation());
//                        inceptionLocationEntity.setCreatedAt(locations.get(i).getCreatedAt());
//                        inceptionLocationEntity.setAccuracy(locations.get(i).getAccuracy());
//                        inceptionLocationEntity.setSequence(locations.get(i).getSequence());
//                        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertLocation(inceptionLocationEntity);
                }
        }

}
