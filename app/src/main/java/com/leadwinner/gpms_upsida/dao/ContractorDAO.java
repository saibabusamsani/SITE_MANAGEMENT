package com.leadwinner.gpms_upsida.dao;

import android.content.Context;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.ContractorRoomEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class ContractorDAO {
    // saveOrUpdateContractor method
    public static void saveOrUpdateContractor(Context context, List<ContractorEntity> contractorsList, long syncTime) {
        if (syncTime == 0) {
            // Insert contractors in bulk
            GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().insertContractors(fromContractorEntityListToContractorRoomEntityList(contractorsList));
            Log.w("ContractorDAO", "Contractors Saved...");
        } else {
            for (ContractorEntity entity : contractorsList) {
                ContractorRoomEntity existingContractor = GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().loadContractorInfo(entity.getCode());
                if (existingContractor != null) {
                    // Update existing contractor
                    GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().updateContractor(fromContractorEntityToContractorRoomEntity(entity));
                    Log.w("ContractorDAO", "Contractors Updated...");
                } else {
                    // Insert new contractor
                    GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().insertContractor(fromContractorEntityToContractorRoomEntity(entity));
                    Log.w("ContractorDAO", "Contractors Saved...");
                }
            }
        }
    }

    // loadContractorInfo method
    public static ContractorEntity loadContractorInfo(Context context, String contractorCode) {
        return fromContractorRoomEntityToContractorEntity(GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().loadContractorInfo(contractorCode));
    }

    // loadContractorName method
    public static String loadContractorName(Context context, String contractorCode) {
        return GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().loadContractorName(contractorCode);
    }

    // deleteContractors method
    public static void deleteContractors(Context context) {
        GPMSRoomDataBase.getDatabase(context).contractorRoomDAO().deleteAllContractors();
    }

    // Convert a single ContractorEntity to ContractorRoomEntity
    public static ContractorRoomEntity fromContractorEntityToContractorRoomEntity(ContractorEntity entity) {
        ContractorRoomEntity roomEntity = new ContractorRoomEntity();
        roomEntity.setContractorCode(entity.getCode());
        roomEntity.setName(entity.getName());
        roomEntity.setAddress(entity.getAddress());
        roomEntity.setEmail(entity.getEmail());
        roomEntity.setMobileNumber(entity.getMobileNumber());
        roomEntity.setPanNumber(entity.getPan());
        roomEntity.setTinNumber(entity.getTinNumber());
        roomEntity.setAadharNumber(entity.getAadharNumber());
        roomEntity.setRegistrationNumber(entity.getRegistrationNumber());
        roomEntity.setDescription(entity.getDescription());
        roomEntity.setDeleted(entity.isDeleted());
        roomEntity.setCode(entity.getCode());
        return roomEntity;
    }

    // Convert a list of ContractorEntity to a list of ContractorRoomEntity
    public static List<ContractorRoomEntity> fromContractorEntityListToContractorRoomEntityList(List<ContractorEntity> entityList) {
        List<ContractorRoomEntity> roomEntityList = new ArrayList<>();
        for (ContractorEntity entity : entityList) {
            roomEntityList.add(fromContractorEntityToContractorRoomEntity(entity));
        }
        return roomEntityList;
    }

    // Convert a single ContractorRoomEntity to ContractorEntity
    public static ContractorEntity fromContractorRoomEntityToContractorEntity(ContractorRoomEntity roomEntity) {
        ContractorEntity entity = new ContractorEntity();
        entity.setCode(roomEntity.getContractorCode());  // Assuming 'contractorCode' in Room entity is mapped to id
        entity.setName(roomEntity.getName());
        entity.setAddress(roomEntity.getAddress());
        entity.setEmail(roomEntity.getEmail());
        entity.setMobileNumber(roomEntity.getMobileNumber());
        entity.setPan(roomEntity.getPanNumber());
        entity.setTinNumber(roomEntity.getTinNumber());
        entity.setAadharNumber(roomEntity.getAadharNumber());
        entity.setRegistrationNumber(roomEntity.getRegistrationNumber());
        entity.setDescription(roomEntity.getDescription());
        entity.setDeleted(roomEntity.isDeleted());  // Converting int to boolean (1 for true, 0 for false)
        entity.setCode(roomEntity.getCode());
        return entity;
    }

    // Convert a list of ContractorRoomEntity to a list of ContractorEntity
    public static List<ContractorEntity> fromContractorRoomEntityListToContractorEntityList(List<ContractorRoomEntity> roomEntityList) {
        List<ContractorEntity> entityList = new ArrayList<>();
        for (ContractorRoomEntity roomEntity : roomEntityList) {
            entityList.add(fromContractorRoomEntityToContractorEntity(roomEntity));
        }
        return entityList;
    }

}
