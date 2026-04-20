package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;

import java.util.ArrayList;
import java.util.List;

public class MainCategoryDaoRoom {

    public static void saveOrUpdate(Context context, List<String> mainCategoryEntities,int syncTime)
    {
        if(syncTime==0)
        {
            List<MainCategoryEntity> mainCategoryEntities1=new ArrayList<>();
            for (String name:mainCategoryEntities) {
                MainCategoryEntity mainCategory=new MainCategoryEntity();
                mainCategory.setName(name);
                mainCategoryEntities1.add(mainCategory);
            }
            GPMSRoomDataBase.getDatabase(context).mainCategoryDAO().insertAll(mainCategoryEntities1);
        }else
        {
            delete(context);
            List<MainCategoryEntity> mainCategoryEntities1=new ArrayList<>();
            MainCategoryEntity mainCategory=new MainCategoryEntity();
            for (String name:mainCategoryEntities) {
                mainCategory.setName(name);
                mainCategoryEntities1.add(mainCategory);
            }
            GPMSRoomDataBase.getDatabase(context).mainCategoryDAO().insertAll(mainCategoryEntities1);
        }
    }
    public static List<MainCategoryEntity> loadAllMainCategories(Context context)
    {
        List<MainCategoryEntity> mainCategoryEntities;
        mainCategoryEntities=GPMSRoomDataBase.getDatabase(context).mainCategoryDAO().getAll();
        return mainCategoryEntities;
    }
    public static void delete(Context context){
        GPMSRoomDataBase.getDatabase(context).mainCategoryDAO().deleteAll();
    }
}
