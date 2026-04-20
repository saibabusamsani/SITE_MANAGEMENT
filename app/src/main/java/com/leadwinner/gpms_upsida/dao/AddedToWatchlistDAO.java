package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AddedToWatchlistRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookHierarchyEntity;

import java.util.List;

/**
 * Created by Lopamudra on 16/01/2018.
 */

public class AddedToWatchlistDAO {

    public static void saveAddToWatchlist(Context context, List<MbookHierarchyEntity> addedToWatchlist, long syncTime) {
        if (syncTime == 0) {
            for (MbookHierarchyEntity entity : addedToWatchlist) {
                AddedToWatchlistRoomEntity addedToWatchlistRoomEntity = getAddedToWatchlistRoomEntity(entity);
                GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().insert(addedToWatchlistRoomEntity);
                Log.w("AddedToWatchlistDAO", "Entity Saved...");
            }
        } else {
            for (MbookHierarchyEntity entity : addedToWatchlist) {
                int couunt = GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().isAddedToWatchlist(entity.getWorkOrderId(),
                        entity.getEmployeeDesignationId());
                if (couunt != 0) {
                    GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().update(getAddedToWatchlistRoomEntity(entity));
                    Log.w("AddedToWatchlistDAO", "Entity Updated...");
                } else {
                    GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().insert(getAddedToWatchlistRoomEntity(entity));
                    Log.w("AddedToWatchlistDAO", "Entity Saved...");
                }
            }
        }
    }

private static AddedToWatchlistRoomEntity getAddedToWatchlistRoomEntity(MbookHierarchyEntity entity) {
    AddedToWatchlistRoomEntity addedToWatchlistRoomEntity = new AddedToWatchlistRoomEntity();
    addedToWatchlistRoomEntity.setWorkOrderId(entity.getWorkOrderId());
    addedToWatchlistRoomEntity.setEmployeeDesignationId(entity.getEmployeeDesignationId());
    return addedToWatchlistRoomEntity;
}

public static boolean isAddedToWatchList(String workOrderId, String employeeId, Context context) {
        int count =  GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().isAddedToWatchlist(workOrderId, employeeId);
        return count > 0;
    }

    public static void addedToWatchlist(MbookHierarchyEntity entity, Context context) {

        GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().insert(getAddedToWatchlistRoomEntity(entity));
        Log.w("AddedToWatchlistDAO", "Entity Added to Watchlist...");
    }

    public static void removeFromWatchlist(String workOrderId, String employeeId, Context context) {
        AddedToWatchlistRoomEntity entity = GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().getAddedToWatchlist(workOrderId, employeeId);
        if (entity != null) {
            GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().delete(entity);
            Log.w("AddedToWatchlistDAO", "Entity Removed from Watchlist...");
        }
    }

    public static void deleteAddedToWatchlist(Context context) {
        GPMSRoomDataBase.getDatabase(context).addedToWatchlistRoomDao().deleteAll();
        Log.w("AddedToWatchlistDAO", "All entities removed from Watchlist...");
    }
}
