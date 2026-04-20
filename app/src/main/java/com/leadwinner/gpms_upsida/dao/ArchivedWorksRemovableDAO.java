package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.utils.DBUtils;

import java.util.List;


public class ArchivedWorksRemovableDAO {

    public static void removeWorks(Context context, List<String> archivedWinCode, long syncTime) {
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
        for (String winCode : archivedWinCode) {
            gpmsRoomDataBase.workDAO().deleteWorkByWorkIdentififcationNumber(winCode);
            gpmsRoomDataBase.boqRoomDao().deleteByWorkOrderId(winCode);
            gpmsRoomDataBase.mileStoneDAORoom().deleteMilestone(winCode);
            gpmsRoomDataBase.mBookRecordingRoomDAONew().deleteByWinCode(winCode, DBUtils.SYNC_PENDING);
            gpmsRoomDataBase.partialMBookRecordingDAONewRoom().deleteByWinCode(winCode);
            gpmsRoomDataBase.mBookHierarchyDAO().deleteMBookHierarchiesByWorkOrder(winCode);
            gpmsRoomDataBase.unapprovedBOQRoomDAO().deleteByWorkOrderId(winCode);
            gpmsRoomDataBase.addedToWatchlistRoomDao().deleteByWorkOrderId(winCode);
            gpmsRoomDataBase.milestoneReadStatusDAORoom().deleteByWorkOrderId(winCode);
        }
    }
}
