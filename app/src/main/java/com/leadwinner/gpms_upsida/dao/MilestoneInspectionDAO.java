package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionRoomEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class MilestoneInspectionDAO {

    public static void saveMilestoneInspection(Context context, MilestoneInspectionEntity milestoneEntity) {
        String workName = WorkDAO.getWorkName(milestoneEntity.getWinCode(), context);
        MilestoneInspectionRoomEntity milestoneInspectionRoomEntity = milestoneToValues(milestoneEntity, workName);
        GPMSRoomDataBase.getDatabase(context).milestoneInspectionDAORoom().insertMilestoneInspection(milestoneInspectionRoomEntity);
        MilestoneInspectionImagesDAO.saveMilestoneInspectionImages(context, milestoneEntity.getReferenceNumber(),
                milestoneEntity.getProgressImageFileNames(), DBUtils.INSPECTION_PROGRESS_IMAGE);

        MilestoneInspectionImagesDAO.saveMilestoneInspectionImages(context, milestoneEntity.getReferenceNumber(),
                milestoneEntity.getDefectsImageFileNames(), DBUtils.INSPECTION_DEFECTS_IMAGE);

        MilestoneInspectionImagesDAO.saveMilestoneInspectionImages(context, milestoneEntity.getReferenceNumber(),
                milestoneEntity.getItemsImageFileNames(), DBUtils.INSPECTION_ITEMS_IMAGE);

        MilestoneInspectionChecklistDAO.saveMilestoneInspectionChecklist(context, milestoneEntity.getReferenceNumber(),
                milestoneEntity.getMileStonesInspectionsCheckListEntities());

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (!(loginDetails.isAdmin() || loginDetails.isSuperAdmin())) {
            if (milestoneEntity.getStatusId() != null && milestoneEntity.getStatusId().equals("INITIALIZED")) {
                MilestoneDAO.updateInitialMilestoneInspectionStatus(context, milestoneEntity.getMilestoneId());
                if (MilestoneDAO.getWorkId(context, milestoneEntity.getMilestoneId()) != null) {
                    WorkDAO.updateInitialInspectionStatus(context, MilestoneDAO.getWorkId(context, milestoneEntity.getMilestoneId()));
                    Log.w("MilestoneInspectionDAO", "initial inspection status updated for work");
                }
            }
        }
        Log.w("MilestoneInspectionDAO", "MilestoneInspection Saved...");
    }

    private static MilestoneInspectionRoomEntity milestoneToValues(MilestoneInspectionEntity entity, String workName) {
        MilestoneInspectionRoomEntity values = new MilestoneInspectionRoomEntity();
        values.setCreatedAt(entity.getCreatedAt());
        values.setEmployeeId(entity.getEmployeeId());
        values.setGpsLocation(entity.getGpsLocation());
        values.setMilestoneId(entity.getMilestoneId());
        values.setMilestoneName(entity.getMileStoneName());
        values.setInspectionTime(entity.getInspectionTime());
        values.setWorkProgressPercentage(entity.getWorkProgressPercentage());
        values.setItemsDescription(entity.getItemsDescription());
        values.setDefectsDescription(entity.getDefectsDescription());
        values.setActionToBeTaken(entity.getActionToBeTaken());
        values.setContractorSignature(entity.getContractorSignature());
        values.setEngineerSignature(entity.getEngineerSignature());
        values.setReferenceNumber(entity.getReferenceNumber());
        values.setSyncStatus(DBUtils.SYNC_OUTBOX);
        values.setStatusId(entity.getStatusId());
        values.setWinCode(entity.getWinCode());
        values.setWorkName(workName);
        values.setCreatedBy(entity.getCreatedBy());
        values.setContractorCode(entity.getContractorCode());
        return values;
    }

    public static List<MilestoneInspectionEntity> loadAllMilestoneInspections(Context context) {
        List<MilestoneInspectionRoomEntity>  inspectionRoomEntities = GPMSRoomDataBase.getDatabase(context).milestoneInspectionDAORoom().loadAllMilestoneInspections();
        if (inspectionRoomEntities == null) {
            return Collections.emptyList();
        }
        List<MilestoneInspectionEntity> inspectionList = new ArrayList<>();
        for (MilestoneInspectionRoomEntity inspectionRoomEntity : inspectionRoomEntities) {
            MilestoneInspectionEntity entity = new MilestoneInspectionEntity();
            String referenceNumber = inspectionRoomEntity.getReferenceNumber();
            entity.setCreatedAt(inspectionRoomEntity.getCreatedAt());
            entity.setEmployeeId(inspectionRoomEntity.getEmployeeId());
            entity.setGpsLocation(inspectionRoomEntity.getGpsLocation());
            entity.setMilestoneId(inspectionRoomEntity.getMilestoneId());
            //     entity.setMileStoneName(cursor.getString(cursor.getColumnIndex(MilestoneInspection.MILESTONE_NAME)));
            entity.setInspectionTime(inspectionRoomEntity.getInspectionTime());
            entity.setWorkProgressPercentage(inspectionRoomEntity.getWorkProgressPercentage());
            entity.setItemsDescription(inspectionRoomEntity.getItemsDescription());
            entity.setDefectsDescription(inspectionRoomEntity.getDefectsDescription());
            entity.setActionToBeTaken(inspectionRoomEntity.getActionToBeTaken());
            entity.setContractorSignature(inspectionRoomEntity.getContractorSignature());
            entity.setEngineerSignature(inspectionRoomEntity.getEngineerSignature());
            entity.setReferenceNumber(referenceNumber);
            entity.setCreatedBy(inspectionRoomEntity.getCreatedBy());
            entity.setStatusId(inspectionRoomEntity.getStatusId());
            entity.setProgressImageFileNames(MilestoneInspectionImagesDAO.loadMilestoneInspectionImages(context,
                    referenceNumber, DBUtils.INSPECTION_PROGRESS_IMAGE));
            entity.setDefectsImageFileNames(MilestoneInspectionImagesDAO.loadMilestoneInspectionImages(context,
                    referenceNumber, DBUtils.INSPECTION_DEFECTS_IMAGE));
            entity.setItemsImageFileNames(MilestoneInspectionImagesDAO.loadMilestoneInspectionImages(context,
                    referenceNumber, DBUtils.INSPECTION_ITEMS_IMAGE));
            entity.setMileStonesInspectionsCheckListEntities(MilestoneInspectionChecklistDAO
                    .loadMilestoneInspectionChecklist(context,referenceNumber));
            entity.setWinCode(inspectionRoomEntity.getWinCode());
            entity.setContractorCode(inspectionRoomEntity.getWinCode());
            inspectionList.add(entity);
        }
        return inspectionList;
    }



    /**
     * This method will delete the data in the tabel
     */
    public static void deleteMilestoneInspections(Context context) {
        GPMSRoomDataBase.getDatabase(context).milestoneInspectionDAORoom().deleteAllMilestoneInspections();
    }

}
