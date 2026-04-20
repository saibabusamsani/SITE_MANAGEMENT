package com.leadwinner.gpms_upsida.dao;

import android.content.ContentResolver;
import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Created by office999 on 13/05/2016.
 */
public class WorkDAO {

    public static void saveOrUpdateWorks(Context context, List<WorkEntity> workList, long syncTime) {
        if (syncTime == 0) {
            List<WorkRoomEntity> valuesArray = new ArrayList<>();
            for (WorkEntity entity : workList) {
                valuesArray.add(workToValues(entity));
                if (!entity.getAreas().isJsonNull()) {
                    AreaDAO.saveAreas(context, entity.getWinCode(), entity.getAreas());
                }
            }
            GPMSRoomDataBase.getDatabase(context).workDAO().insertWorks(valuesArray);
        } else {
            for (WorkEntity entity : workList) {
                WorkRoomEntity workRoomEntity = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkByWorkIdentificationNumber(entity.getWinCode());
                if (workRoomEntity != null) {
                    WorkRoomEntity workRoom = workToValues(entity);
                    workRoom.setWorkIdentificationNumber(entity.getWinCode());
                    GPMSRoomDataBase.getDatabase(context).workDAO().updateWork(workRoom);
                    Log.w("WorkDAO", "Work Updated...");
                } else {
                    GPMSRoomDataBase.getDatabase(context).workDAO().insertWork(workToValues(entity));
                    Log.w("WorkDAO", "Work Saved...");
                }
            }
        }
    }

    private static WorkRoomEntity workToValues(WorkEntity entity) {
        WorkRoomEntity values = new WorkRoomEntity();
        values.setWorkId(entity.getId());
        values.setCreatedAt(entity.getCreatedAt());
        values.setSubject(entity.getSubject());
        values.setWorkOrderNumber(entity.getWorkOrderNumber());
        values.setWorkIdentificationNumber(entity.getWinCode());
        values.setContractorCode(entity.getContractorId());
        values.setContractorName(entity.getContractorName());
        values.setAgreementDate(entity.getAgreementDate());
        values.setAgreementAmount(entity.getAgreementAmount());
        values.setSecurityDeposit(entity.getSecurityDeposit());
        values.setTenderPercentage(entity.getTenderPercentage());
        values.setContractPeriod(entity.getContractPeriod());
        values.setDefectLiabilityPeriod(entity.getDefectLiabilityPeriod());
        values.setEngineerInChargeFirstName(entity.getEngineerInChargeFirstName());
        values.setEngineerInChargeLastName(entity.getEngineerInChargeLastName());
        values.setEngineerInChargeDesignation(entity.getEngineerInChargeDesignation());
//        values.setStatusId(Integer.parseInt(entity.getStatusId()));
        values.setStatusName(entity.getStatus());
        values.setCancellationRemarks(entity.getCancellationRemarks());
        values.setEmd2(entity.getEmdAmount());
        values.setContractPeriodInString(entity.getContractPeriodInString());
        values.setAsdAmount(entity.getAsdAmount());
        values.setEmd1Amount(entity.getEmd1Amount());
        values.setLineEstimateNumber(entity.getLineEstimateNumber());
        values.setDepartment(entity.getDepartment());
        values.setWard(entity.getWard());
        values.setWardCode(entity.getWardCode());
        values.setLocality(entity.getLocality());
        values.setNatureOfWork(entity.getNatureOfWork());
        values.setMainCategory(entity.getMainCategory());
        values.setMainCategoryId(entity.getMainCategoryId());
        values.setFileNumber(entity.getFileNumber());
        if (entity.getWorkType() != null) {
            values.setWorkType(entity.getWorkType().toString().replace(" ", " ").replace("[", "").replace("]", ""));
        } else {
            values.setWorkType("");
        }
        values.setWorkTypeId(entity.getWorkTypeId());
        values.setModeOfAllotment(entity.getModeOfAllotment());
        values.setLatitude(entity.getLatitude());
        values.setLongitude(entity.getLongitude());
        values.setEstimatedContractValue(entity.getEstimatedContractValue());
        values.setEstimateAmount(entity.getEstimateAmount());
        values.setAreas(entity.getAreas().toString());
        if (entity.isAddedToWatchlist()) {
            values.setAddedToWatchlist(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isMbookCreated()) {
            values.setMbookCreated(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isMigratedFromTransitional()) {
            values.setIsMigratedFromTransitional(DBUtils.BOOLEAN_TRUE);
        }
        values.setMigrationStage(entity.getMigrationStage());
        values.setAdminSanctionNumber(entity.getAdminSanctionNumber());
        values.setAdminSanctionAmount(entity.getAdminSanctionAmount());
        values.setAdminSanctionDate(entity.getAdminSanctionDate());
        values.setAdminSanctionBy(entity.getAdminSanctionBy());
        values.setTechnicalSanctionAmount(entity.getTechnicalSanctionAmount());
        values.setTechnicalSanctionNumber(entity.getTechnicalSanctionNumber());
        values.setTechnicalSanctionDate(entity.getTechnicalSanctionDate());
        values.setTechnicalSanctionBy(entity.getTechnicalSanctionBy());
        values.setWorkProgressPercentage(entity.getWorkProgressPercentage());
        values.setUlbId(entity.getUlbId());
        values.setRecommendedBy(entity.getRecommendedBy());
        if (entity.isInitialInspectionCompleted()) {
            values.setInitialInspectionCompleted(DBUtils.BOOLEAN_TRUE);
        }
        values.setAgreementNumber(entity.getAgreementNumber());
        values.setBillType(entity.getBillType());

        if (entity.isInMBookHierarchy()) {
            values.setInMBookHierarchy(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isAreFortNightsCreated()) {
            values.setAreFortNightsCreated(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isLatestRetenderedWork()) {
            values.setIsActive(DBUtils.BOOLEAN_TRUE);
        } else {
            values.setIsActive(DBUtils.BOOLEAN_FALSE);
        }
        if (entity.isRetenderedWork()) {
            values.setIsRetendered(DBUtils.BOOLEAN_TRUE);
        }
        if (entity.isFinalBillGenerated()) {
            values.setIsFinalBillGenerated(DBUtils.BOOLEAN_TRUE);
        }
        values.setParentWinCode(entity.getParentWinCode());
        values.setParentWorkName(entity.getParentWorkName());
        if (entity.isSkipAgreement()) {
            values.setSkipAgreement(DBUtils.BOOLEAN_TRUE);
        }
        values.setScheme(entity.getScheme());
        values.setSubScheme(entity.getSubScheme());
        values.setStartDate(entity.getStartDate());
        values.setEndDate(entity.getEndDate());
        values.setUdAsnDate(entity.getUdAsnDate());
        values.setUdAsnFile(entity.getUdAsnFile());
        values.setYearOfSanction(entity.getYearOfSanction());
        values.setUdAsnAmount(entity.getUdAsnAmount());
        values.setUdAsnNumber(entity.getUdAsnNumber());
        values.setUdAsnDescription(entity.getUdAsnDescription());
        values.setBankGuranteeAmount(entity.getBankGuranteeAmount());
        values.setPerformanceGuranteeAmount(entity.getPerformanceGuranteeAmount());
        return values;
    }

    public static List<WorksListEntity> loadAllWorks(Context context) {

        List<WorkRoomEntity> workRoomEntities = GPMSRoomDataBase.getDatabase(context).workDAO().getAllWorks();
        if (workRoomEntities == null) {
            return Collections.emptyList();
        }
        List<WorksListEntity> worksList = new ArrayList<>();
        for (WorkRoomEntity workRoomEntity : workRoomEntities) {
            WorksListEntity entity = new WorksListEntity();
            entity.setId(workRoomEntity.getWorkId());
            entity.setCreatedAt(workRoomEntity.getCreatedAt());
            entity.setSubject(workRoomEntity.getSubject());
            entity.setWinCode(workRoomEntity.getWorkIdentificationNumber());
//            entity.setStatusId(workRoomEntity.getStatusName());
            entity.setStatusName(workRoomEntity.getStatusName());
            entity.setMainCategory(workRoomEntity.getMainCategory());
            entity.setLatitude(workRoomEntity.getLatitude());
            entity.setLongitude(workRoomEntity.getLongitude());
            entity.setAddedToWatchlist(workRoomEntity.getAddedToWatchlist() != 0);
            entity.setWorkProgressPercentage((float) workRoomEntity.getWorkProgressPercentage());
            entity.setAreas(workRoomEntity.getAreas());
            entity.setStartDate(workRoomEntity.getStartDate());
            entity.setEndDate(workRoomEntity.getEndDate());
            entity.setFileNumber(workRoomEntity.getFileNumber());
            entity.setAgreementNumber(workRoomEntity.getAgreementNumber());
            entity.setBillType(workRoomEntity.getBillType());
            entity.setContractorName(workRoomEntity.getContractorName());
            entity.setModeOfAllotment(workRoomEntity.getModeOfAllotment());
            worksList.add(entity);
        }
        return worksList;
    }

    public static List<WorksListEntity> loadAllWorksEmpWise(List<String> workId, ContentResolver resolver, String empId, Context context) {
        List<WorksListEntity> worksList = new ArrayList<>();
        List<WorkRoomEntity> workRoomEntities = GPMSRoomDataBase.getDatabase(context).workDAO().getWorksByWorkIds(workId);

        for (WorkRoomEntity workRoomEntity : workRoomEntities) {
            WorksListEntity entity = new WorksListEntity();

            entity.setId(workRoomEntity.getWorkId());
            entity.setCreatedAt(workRoomEntity.getCreatedAt());
            entity.setSubject(workRoomEntity.getSubject());
            entity.setWinCode(workRoomEntity.getWorkIdentificationNumber());
            entity.setStatusId(workRoomEntity.getStatusId());
            entity.setStatusName(workRoomEntity.getStatusName());
            entity.setMainCategory(workRoomEntity.getMainCategory());
            entity.setLatitude(workRoomEntity.getLatitude());
            entity.setLongitude(workRoomEntity.getLongitude());
            entity.setAddedToWatchlist(
                    AddedToWatchlistDAO.isAddedToWatchList(
                            workRoomEntity.getWorkIdentificationNumber(), empId, context));
            entity.setWorkProgressPercentage((float) workRoomEntity.getWorkProgressPercentage());

            entity.setLocality(workRoomEntity.getLocality());
            entity.setWard(workRoomEntity.getWard());
            entity.setLatestRetenderedWork(workRoomEntity.getIsActive() != 0);
            entity.setRetenderedWork(workRoomEntity.getIsRetendered() != 0);
            entity.setMigratedFromTransitional(workRoomEntity.getIsMigratedFromTransitional() != 0);
            entity.setAreas(workRoomEntity.getAreas());
            entity.setStartDate(workRoomEntity.getStartDate());
            entity.setEndDate(workRoomEntity.getEndDate());
            entity.setFileNumber(workRoomEntity.getFileNumber());
            entity.setAgreementNumber(workRoomEntity.getAgreementNumber());
            entity.setBillType(workRoomEntity.getBillType());
            entity.setContractorName(workRoomEntity.getContractorName());
            entity.setModeOfAllotment(workRoomEntity.getModeOfAllotment());
            worksList.add(entity);
        }
        return worksList;
    }

    public static WorkEntity loadWorkDetails(String workId,  Context context) {
        WorkEntity entity = null;
        WorkRoomEntity workRoomEntity = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(workId);

        if (workRoomEntity != null) {
            entity = new WorkEntity();
            entity.setId(workRoomEntity.getWorkId());
            entity.setCreatedAt(workRoomEntity.getCreatedAt());
            entity.setSubject(workRoomEntity.getSubject());
            entity.setWorkOrderNumber(workRoomEntity.getWorkOrderNumber());
            entity.setWinCode(workRoomEntity.getWorkIdentificationNumber());
            entity.setContractorId(workRoomEntity.getContractorCode());
            entity.setContractor(ContractorDAO.loadContractorInfo(context, workRoomEntity.getContractorCode()));
            entity.setAgreementDate(workRoomEntity.getAgreementDate());
            entity.setAgreementAmount(workRoomEntity.getAgreementAmount());
            entity.setSecurityDeposit(workRoomEntity.getSecurityDeposit());
            entity.setTenderPercentage((float) workRoomEntity.getTenderPercentage());
            entity.setDefectLiabilityPeriod((float) workRoomEntity.getDefectLiabilityPeriod());
            entity.setEngineerInChargeFirstName(workRoomEntity.getEngineerInChargeFirstName());
            entity.setEngineerInChargeLastName(workRoomEntity.getEngineerInChargeLastName());
            entity.setEngineerInChargeDesignation(workRoomEntity.getEngineerInChargeDesignation());
            entity.setStatusName(workRoomEntity.getStatusName());
            entity.setCancellationRemarks(workRoomEntity.getCancellationRemarks());
            entity.setEmdAmount(workRoomEntity.getEmd2());
            entity.setContractPeriodInString(workRoomEntity.getContractPeriodInString());
            entity.setAsdAmount((float) workRoomEntity.getAsdAmount());
            entity.setEmd1Amount(workRoomEntity.getEmd1Amount());
            entity.setLineEstimateNumber(workRoomEntity.getLineEstimateNumber());
            entity.setDepartment(workRoomEntity.getDepartment());
            entity.setWard(workRoomEntity.getWard());
            entity.setWardCode(workRoomEntity.getWardCode());
            entity.setLocality(workRoomEntity.getLocality());
            entity.setNatureOfWork(workRoomEntity.getNatureOfWork());
            entity.setMainCategory(workRoomEntity.getMainCategory());
            entity.setModeOfAllotment(workRoomEntity.getModeOfAllotment());
            entity.setLatitude(workRoomEntity.getLatitude());
            entity.setLongitude(workRoomEntity.getLongitude());
            entity.setEstimatedContractValue(workRoomEntity.getEstimatedContractValue());
            entity.setEstimateAmount(workRoomEntity.getEstimateAmount());
            entity.setAddedToWatchlist(workRoomEntity.getAddedToWatchlist() != 0);
            entity.setMbookCreated(workRoomEntity.getMbookCreated() != 0);
            entity.setFunctionaries(WorkFunctonariesDAO.getFunctIdList(workRoomEntity.getWorkId(), context));
            entity.setAdminSanctionNumber(workRoomEntity.getAdminSanctionNumber());
            entity.setAdminSanctionAmount(workRoomEntity.getAdminSanctionAmount());
            entity.setAdminSanctionDate(workRoomEntity.getAdminSanctionDate());
            entity.setAdminSanctionBy(workRoomEntity.getAdminSanctionBy());
            entity.setTechnicalSanctionNumber(workRoomEntity.getTechnicalSanctionNumber());
            entity.setTechnicalSanctionAmount(workRoomEntity.getTechnicalSanctionAmount());
            entity.setTechnicalSanctionDate(workRoomEntity.getTechnicalSanctionDate());
            entity.setTechnicalSanctionBy(workRoomEntity.getTechnicalSanctionBy());
            entity.setWorkProgressPercentage((float) workRoomEntity.getWorkProgressPercentage());
            entity.setInitialInspectionCompleted(workRoomEntity.getInitialInspectionCompleted() != 0);
            entity.setAgreementNumber(workRoomEntity.getAgreementNumber());
            entity.setBillType(workRoomEntity.getBillType());
            entity.setInMBookHierarchy(workRoomEntity.getInMBookHierarchy() != 0);
            entity.setLatestRetenderedWork(workRoomEntity.getIsActive() != 0);
            entity.setRetenderedWork(workRoomEntity.getIsRetendered() != 0);
            entity.setFinalBillGenerated(workRoomEntity.getIsFinalBillGenerated() != 0);
            entity.setRecommendedBy(workRoomEntity.getRecommendedBy());
            entity.setContractorName(workRoomEntity.getContractorName());
            entity.setFileNumber(workRoomEntity.getFileNumber());

            entity.setUdAsnDate(workRoomEntity.getUdAsnDate());
            entity.setUdAsnFile(workRoomEntity.getUdAsnFile());
            entity.setYearOfSanction(workRoomEntity.getYearOfSanction());
            entity.setUdAsnAmount(workRoomEntity.getUdAsnAmount());
            entity.setUdAsnNumber(workRoomEntity.getUdAsnNumber());
            entity.setUdAsnDescription(workRoomEntity.getUdAsnDescription());
            if (workRoomEntity.getWorkType() != null) {
                entity.setWorkType(Arrays.asList(workRoomEntity.getWorkType().split(",")));
            }
            String hj = workRoomEntity.getAreas();
            JsonObject jsonObject1 = new Gson().fromJson(hj, JsonObject.class);
            entity.setAreas(jsonObject1);
            entity.setParentWinCode(workRoomEntity.getParentWinCode());
            entity.setParentWorkName(workRoomEntity.getParentWorkName());
            entity.setSkipAgreement(workRoomEntity.getSkipAgreement() != 0);
            entity.setScheme(workRoomEntity.getScheme());
            entity.setSubScheme(workRoomEntity.getSubScheme());
            entity.setStartDate(workRoomEntity.getStartDate());
            entity.setEndDate(workRoomEntity.getEndDate());
            entity.setBankGuranteeAmount(workRoomEntity.getBankGuranteeAmount());
            entity.setPerformanceGuranteeAmount(workRoomEntity.getPerformanceGuranteeAmount());
        }
        return entity;
    }

    public static String getWinCode(String workId, Context context) {
        return GPMSRoomDataBase.getDatabase(context).workDAO().getWinCodeByWorkId(workId);
    }

    public static String getWorkName(String winCode, Context context) {
        return GPMSRoomDataBase.getDatabase(context).workDAO().getWorkNameByWinCode(winCode);
    }

    public static boolean allowForRecording(Context context, String winCode) {
        boolean isAllowToRecord = false;
        boolean isActive = true;
        boolean isBillGenerated = false;
        boolean isActiveUser = true;
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(winCode);
        if (workRoom != null) {
            isActive = workRoom.getIsActive() != 0;
            isBillGenerated = workRoom.getIsFinalBillGenerated() != 0;
        }
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails.getEmployeeDesignationIds().size() != 1) {
            isActiveUser = SPHelper.getActiveUserSP(context, "isActiveUser");
        }
        if (isActive && !isBillGenerated && isActiveUser) {
            isAllowToRecord = true;
        }
        return isAllowToRecord;
    }

    public static boolean allowForRecordingforVisual(Context context, String winCode, ContentResolver resolver) {
        boolean isAllowToRecord = false;
        boolean isActive = true;
        boolean isActiveUser = true;
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(winCode);
        if (workRoom != null) {
            isActive = workRoom.getIsActive() != 0;
        }
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails.getEmployeeDesignationIds().size() != 1) {
            isActiveUser = SPHelper.getActiveUserSP(context, "isActiveUser");
        }
        if (isActive && isActiveUser) {
            isAllowToRecord = true;
        }
        return isAllowToRecord;
    }

    public static int messageForValidation(Context context, String winCode) {
        int messageType = 0;
        boolean isActive = true;
        boolean isBillGenerated = false;
        boolean isActiveUser = true;
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(winCode);
        if (workRoom != null) {
            isActive = workRoom.getIsActive() != 0;
            isBillGenerated = workRoom.getIsFinalBillGenerated() != 0;
            ;
        }
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails.getEmployeeDesignationIds().size() != 1) {
            isActiveUser = SPHelper.getActiveUserSP(context, "isActiveUser");
        }
        if (!isActive) {
            messageType = DBUtils.MESSAGE_ISACTIVE;
        } else if (isBillGenerated) {
            messageType = DBUtils.MESSAGE_ISBILLGENERATED;
        } else if (!isActiveUser) {
            messageType = DBUtils.MESSAGE_ISACTIVEUSER;
        }
        return messageType;
    }

    public static String getUlbId(String winCode, Context context) {
        String ulbId = null;
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(winCode);
        if (workRoom != null) {
            ulbId = workRoom.getUlbId();
        }
        return ulbId;
    }

    public static boolean isMBookCreated(String workId, Context context) {
        boolean isMookCreated = false;
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(workId);
        if (workRoom != null) {
            isMookCreated = workRoom.getMbookCreated() != 0;
        }
        return isMookCreated;
    }

//    public static boolean isSkipAgreement(String workId, ContentResolver resolver) {
//        boolean isSkipAgreement = false;
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_WORK_ORDER, new String[]{Work.IS_SKIP_AGREEMENT},
//                Work.WORK_ID + "=?", new String[]{workId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            isSkipAgreement = DBUtils.getBooleanField(cursor, Work.IS_SKIP_AGREEMENT);
//        }
//        return isSkipAgreement;
//    }

//    public static boolean isActive(String workId, ContentResolver resolver) {
//        boolean isMookCreated = false;
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_WORK_ORDER, new String[]{Work.IS_ACTIVE},
//                Work.WORK_ID + "=?", new String[]{workId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            isMookCreated = DBUtils.getBooleanField(cursor, Work.IS_ACTIVE);
//        }
//        return isMookCreated;
//    }

//    public static boolean isRetendered(String workId, ContentResolver resolver) {
//        boolean isMookCreated = false;
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_WORK_ORDER, new String[]{Work.IS_RETENDERED},
//                Work.WORK_ID + "=?", new String[]{workId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            isMookCreated = DBUtils.getBooleanField(cursor, Work.IS_RETENDERED);
//        }
//        return isMookCreated;
//    }
//
//    public static boolean isInitialInspectionCompleted(String workId, ContentResolver resolver) {
//        boolean isInitialInspectionCompleted = false;
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_WORK_ORDER, new String[]{Work.INITIAL_INSPECTION_COMPLETED},
//                Work.WORK_ID + "=?", new String[]{workId}, null);
//        if (cursor != null && cursor.getCount() > 0) {
//            cursor.moveToFirst();
//            isInitialInspectionCompleted = DBUtils.getBooleanField(cursor, Work.INITIAL_INSPECTION_COMPLETED);
//        }
//        return isInitialInspectionCompleted;
//    }

    /**
     * This method will delete the data in the table
     */
    public static void deleteWorks(Context context) {
        GPMSRoomDataBase.getDatabase(context).workDAO().deleteAllWorks();
    }

    /**
     * This method will delete the data in the tabel
     */
    public static void deleteWork(Context context, String workId) {
        FunctionariesDAO.deleteFunctionary(context, workId);
        BOQDAO.deleteBoq(context, workId);
        MilestoneDAO.deleteMilestone(context, workId);
        GPMSRoomDataBase.getDatabase(context).workDAO().deleteWorkById(workId);
    }

    public static void updateInitialInspectionStatus(Context context, String workId) {

        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(workId);
        if (workRoom != null) {
            workRoom.setInitialInspectionCompleted(DBUtils.BOOLEAN_TRUE);
            GPMSRoomDataBase.getDatabase(context).workDAO().updateWork(workRoom);
            String isInitialisedOffline;
            isInitialisedOffline = SPHelper.getSP(context, "isInitialisedOffline");
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<String>>() {
            }.getType();
            ArrayList<String> arrayList = new ArrayList<>();
            if (!isInitialisedOffline.equals("-1")) {
                arrayList = gson.fromJson(isInitialisedOffline, type);
            }
            if (arrayList.contains(workId)) {
                arrayList.remove(workId);
                String json = gson.toJson(arrayList);
                SPHelper.setSP(context, "isInitialisedOffline", json);
            }
        }
    }

    public static String getMainCategory(String winCode, Context context) {
        String workType = "";
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(winCode);
        if (workRoom != null) {
            workType = workRoom.getMainCategory();
        }
        return workType;
    }

    public static String getWorkNameFromWorkId(Context context, String workId) {
        String workName = null;
        workName = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkNameByWorkId(workId);
        return workName;
    }

    public static boolean isETLWork(Context context, String winCode) {
        boolean isEtl = false;
        String migrationStage = "";
        WorkRoomEntity workRoom = GPMSRoomDataBase.getDatabase(context).workDAO().getWorkDetailsByWinCode(winCode);
        if (workRoom != null) {
            isEtl = workRoom.getIsMigratedFromTransitional() != 0;
            migrationStage = workRoom.getMigrationStage();
        }
        if (migrationStage != null && migrationStage.equals("FINAL_STAGE") && isEtl) {
            return true;
        } else return false;


    }
}