package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkFunctonariesRoomDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookHierarchyEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkFunctinariesRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Lopamudra on 10/01/2018.
 */

public class WorkFunctonariesDAO {
    public static void saveFunctionaries(Context context, List<FunctionariesEntity> functionariesList, long syncTime) {
        List<WorkFunctinariesRoomEntity> valuesArray = new ArrayList<>();
        if (syncTime == 0) {
            for (FunctionariesEntity functionariesEntity : functionariesList) {
                WorkFunctinariesRoomEntity values = functionariesToValues(functionariesEntity.getEmployeeId(), functionariesEntity.getWinCode());
                valuesArray.add(values);
            }
            GPMSRoomDataBase.getDatabase(context).workFunctionariesDao().insertFunctionaries(valuesArray);
        } else {
            updateFunctionaries(context, functionariesList);
        }
        Log.w("FunctionariesDAO", "Functionaries Saved...");
    }

    public static void updateFunctionaries(Context context, List<FunctionariesEntity> functionariesList) {
        if (functionariesList != null && !functionariesList.isEmpty()) {
            for (FunctionariesEntity functionariesEntity : functionariesList) {
                WorkFunctinariesRoomEntity entity = GPMSRoomDataBase.getDatabase(context).workFunctionariesDao().findByWorkIdAndEmployeeId(functionariesEntity.getWinCode(), functionariesEntity.getEmployeeId());
                if (entity != null) {
                    WorkFunctinariesRoomEntity values = functionariesToValues(functionariesEntity.getEmployeeId(), functionariesEntity.getWinCode());
                    values.setId(entity.getId());
                    GPMSRoomDataBase.getDatabase(context).workFunctionariesDao().updateFunctionary(values);
                } else {
                    GPMSRoomDataBase.getDatabase(context).workFunctionariesDao()
                            .insertFunctionary(functionariesToValues(functionariesEntity.getEmployeeId(), functionariesEntity.getWinCode()));
                }
            }
        }
        Log.w("FunctionariesDAOUpdate", "Functionaries Updated...");
    }

    public static void updateTransferFunctionaries(Context context, List<MbookHierarchyEntity> list) {
        GPMSRoomDataBase database = GPMSRoomDataBase.getDatabase(context);
        WorkFunctonariesRoomDAO workFunctionariesDao = database.workFunctionariesDao();
        List<String> deleteWorks = new ArrayList<>();

        for (MbookHierarchyEntity entity : list) {
            // Check the number of existing ULB entries (assuming WorkFunctionariesDAO can fetch this)
            int ulbCount = workFunctionariesDao.getULBCount(); // This method needs to be added to DAO

            if (ulbCount > 1) {
                // Delete the matching work and employee entries
                workFunctionariesDao.deleteByWorkIdAndEmployeeId(entity.getWinCode(), entity.getEmployeeDesignationId());

                // Delete from another related table (assuming this method is also added to DAO)
//                database.mBookRecordingNewDAO().deleteByWinCodeAndSyncStatusAndApprover(
//                        entity.getWinCode(), DBUtils.SYNC_PENDING, entity.getEmployeeDesignationId());

                Log.w("FunctionariesDAO", "Functionaries Deleted...");
            } else {
                deleteWorks.add(entity.getWinCode());
            }
        }
        if (!deleteWorks.isEmpty()) {
            ArchivedWorksRemovableDAO.removeWorks(context, deleteWorks, 0);
            Log.w("FunctionariesDAO", "Work Deleted...");
        }

    }

    private static WorkFunctinariesRoomEntity functionariesToValues(String id, String workId) {
        WorkFunctinariesRoomEntity values = new WorkFunctinariesRoomEntity();
        values.setWorkId(workId);
        values.setEmployeeId(id);
        return values;
    }

    public static List<String> getWorkId(String empId, Context context) {
        List<String> workIdList = new ArrayList<>();
        List<String> workIdListData = GPMSRoomDataBase.getDatabase(context).workFunctionariesDao().getWorkIdsByEmployeeId(empId);

        assert workIdListData != null;
        for (String string : workIdListData) {
            workIdList.add(string);
        }
        return workIdList;
    }

    public static List<String> getFunctIdList(String workId, Context context) {
        List<String> functIdList = new ArrayList<>();
        List<String> functIdListData = GPMSRoomDataBase.getDatabase(context).workFunctionariesDao().getEmployeeIdsByWorkId(workId);

        assert functIdListData != null;
        for (String string : functIdListData) {
            functIdList.add(string);
        }
        return functIdList;
    }

    public static void deleteWorkFunctionaries(Context context) {
        GPMSRoomDataBase.getDatabase(context).workFunctionariesDao().deleteAllWorkFunctionaries();
    }
}
