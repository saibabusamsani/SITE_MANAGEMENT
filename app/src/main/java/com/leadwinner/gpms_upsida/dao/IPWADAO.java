package com.leadwinner.gpms_upsida.dao;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.IPWAListRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by user1 on 9/29/2016.
 */
public class IPWADAO {
    public static void saveOrUpdateIPWA(Context context, List<IpwaListEntity> ipwaList, long syncTime) {
        List<IPWAListRoomEntity> ipwaListRoomEntities = mapToRoomEntities(ipwaList);
        // If syncTime == 0, insert or update all records
        if (syncTime == 0) {
            for (IpwaListEntity entity : ipwaList) {
                if (entity.isInPrincipleWorkApproved()) {
                    // Insert if approved
                    IPWAListRoomEntity ipwaListRoomEntity = mapIpwaListEntityToRoomEntity(entity);
                    GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().insertIpwaList(ipwaListRoomEntity);
                }
            }
        } else {
            for (IpwaListEntity entity : ipwaList) {
                IPWAListRoomEntity existingEntity = GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().loadIpwaByWinCode(entity.getWinCode());
                IPWAListRoomEntity ipwaListRoomEntity = mapIpwaListEntityToRoomEntity(entity);
                if (existingEntity != null) {
                    GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().updateIpwaList(ipwaListRoomEntity);
                } else if (entity.isInPrincipleWorkApproved()) {
                    GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().insertIpwaList(ipwaListRoomEntity);
                }
            }
        }
    }

    public static List<IpwaListEntity> loadIPWAList(Context context, String empId) {
        return mapToDomainEntities(GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().loadIPWAList(empId));
    }

    public boolean isInceptionCreatedFromIPWA(Context context, String winCode) {
        IpwaListEntity entity = mapRoomEntityToIpwaListEntity(GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().loadIpwaByWinCode(winCode));
        return entity != null;
    }

    public static void deleteIPWARecord(Context context, String winCode) {
        GPMSRoomDataBase.getDatabase(context).ipwaListRoomDao().deleteIPWARecord(winCode);
    }


    // Method to map Room Entity to regular Entity
    public static IpwaListEntity mapRoomEntityToIpwaListEntity(IPWAListRoomEntity roomEntity) {
        IpwaListEntity entity = new IpwaListEntity();
        entity.setWorkName(roomEntity.getWorkName());
        entity.setMainCategory(roomEntity.getMainCategory());
        entity.setEmployeeId(roomEntity.getEmployeeId());
        entity.setWinCode(roomEntity.getWinCode());
        entity.setInPrincipleWorkApprovalName(roomEntity.getInPrincipleWorkApprovalName());
        entity.setInPrincipleWorkApprovalNumber(roomEntity.getInPrincipleWorkApprovalNumber());
        entity.setInPrincipleWorkApprovalDate(roomEntity.getInPrincipleWorkApprovalDate());
        entity.setInPrincipleWorkApproved(roomEntity.getIsInPrincipleWorkApproved() == 1);
        entity.setInPrincipleWorkApprovalComment(roomEntity.getInPrincipleWorkApprovalComment());
        entity.setNextApproverEmployeeId(roomEntity.getNextApproverEmployeeId());
        entity.setCurrentStatus(roomEntity.getCurrentStatus());
        entity.setCurrentApproverDesignation(roomEntity.getCurrentApproverDesignation());
        entity.setCurrentApproverEmployeeName(roomEntity.getCurrentApproverEmployeeName());
        return entity;
    }

    // Method to map regular Entity to Room Entity
    public static IPWAListRoomEntity mapIpwaListEntityToRoomEntity(IpwaListEntity entity) {
        IPWAListRoomEntity roomEntity = new IPWAListRoomEntity();
        roomEntity.setWorkName(entity.getWorkName());
        roomEntity.setMainCategory(entity.getMainCategory());
        roomEntity.setEmployeeId(entity.getEmployeeId());
        roomEntity.setWinCode(entity.getWinCode());
        roomEntity.setInPrincipleWorkApprovalName(entity.getInPrincipleWorkApprovalName());
        roomEntity.setInPrincipleWorkApprovalNumber(entity.getInPrincipleWorkApprovalNumber());
        roomEntity.setInPrincipleWorkApprovalDate(entity.getInPrincipleWorkApprovalDate());
        roomEntity.setIsInPrincipleWorkApproved(entity.isInPrincipleWorkApproved() ? 1 : 0);
        roomEntity.setInPrincipleWorkApprovalComment(entity.getInPrincipleWorkApprovalComment());
        roomEntity.setNextApproverEmployeeId(entity.getNextApproverEmployeeId());
        roomEntity.setCurrentStatus(entity.getCurrentStatus());
        roomEntity.setCurrentApproverDesignation(entity.getCurrentApproverDesignation());
        roomEntity.setCurrentApproverEmployeeName(entity.getCurrentApproverEmployeeName());
        return roomEntity;
    }

    public static List<IPWAListRoomEntity> mapToRoomEntities(List<IpwaListEntity> ipwaListEntities) {
        List<IPWAListRoomEntity> ipwaListRoomEntities = new ArrayList<>();
        for (IpwaListEntity stageEntity : ipwaListEntities) {
            ipwaListRoomEntities.add(mapIpwaListEntityToRoomEntity(stageEntity));
        }
        return ipwaListRoomEntities;
    }

    // Map list of IPWAListRoomEntity to IpwaListEntity
    public static List<IpwaListEntity> mapToDomainEntities(List<IPWAListRoomEntity> ipwaListRoomEntities) {
        List<IpwaListEntity> ipwaListEntities = new ArrayList<>();
        for (IPWAListRoomEntity workStageEntity : ipwaListRoomEntities) {
            ipwaListEntities.add(mapRoomEntityToIpwaListEntity(workStageEntity));
        }
        return ipwaListEntities;
    }

}