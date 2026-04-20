package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class SetupSyncResponseEntity implements Serializable {

//comment

    private static final long serialVersionUID = 1960212706467567827L;
    List<DelayReasonListEntity> delayReasons;
    //    private List<ULBEntity> ulbsList;
    private List<WorkEntity> worksList;

    public void setWorksList(List<WorkEntity> worksList) {
        this.worksList = worksList;
    }

    private List<ContractorEntity> contractorsList;
    private List<BOQEntity> boqsList;
    private List<ChecklistEntity> checkList;
    private List<MilestoneEntity> milestonesList;
    private List<MBookRecordingEntity> mBookRecordingsList;
    private List<String> mainCategoryList;
    private List<WardEntity> wardsList;
    private LoginResponseEntity mobileLoginResponseEntity;
    private List<UnreadCountForAllEntity> unReadCountDTOs;
    private List<FunctionariesEntity> functionariesAssignedToWorks;
    private long syncTime;
    private List<QCChecklistEntity> inspectionChecklist;
    private List<BOQEntity> newBOQsList;        //For unapproved boqs created in mobile by the person who is logged in
    private List<String> modules;
    private List<String> approvalFlows;
    private List<FunctionariesEntity> employeeDetailsDTOs;
    private List<MileStonesReadStatusEntity> mileStonesReadStatusEntities;
    private List<String> archivedWorksWincodes;
    private List<MbookHierarchyEntity> employeeInMBookHierarchyOrderStatusDTOs;
    private List<MbookHierarchyEntity> employeeWatchlistStatus;
    private List<String> approvedBOQItemNumbers;
    private List<MbookHierarchyEntity> transferedWorksWincodes;
    private List<MBookRecordingEntity> draftMbRecordings;
    private List<MileStoneBOQEntity> milestoneBOQsList;
    private List<String> checkMeasuredMbRecords;
    private List<ClientEntity> clientEntities;
    private List<UomEntity> uoms;
    private List<RequisitionEntity> requisitionsList;
    private List<IpwaListEntity> ipwalist;
    private List<WorkInceptionEntity> inceptionDraftWorks;
    private List<StageEntity> masterStages;
    private List<ModeOfAllotmentEntity> modeOfAllotmentList;

    public List<StageEntity> getMasterStages() {
        return masterStages;
    }
    public boolean isRequisitionModuleEnabled() {
        return requisitionModuleEnabled;
    }

    public void setRequisitionModuleEnabled(boolean requisitionModuleEnabled) {
        requisitionModuleEnabled = requisitionModuleEnabled;
    }

    private boolean requisitionModuleEnabled;
    public void setMasterStages(List<StageEntity> masterStages) {
        this.masterStages = masterStages;
    }

    public List<WorkInceptionEntity> getInceptionDraftWorks() {
        return inceptionDraftWorks;
    }

    public void setInceptionDraftWorks(List<WorkInceptionEntity> inceptionDraftWorks) {
        this.inceptionDraftWorks = inceptionDraftWorks;
    }

    public List<FunctionariesEntity> getFunctionariesAssignedToWorks() {
        return functionariesAssignedToWorks;
    }

    public void setFunctionariesAssignedToWorks(List<FunctionariesEntity> functionariesAssignedToWorks) {
        this.functionariesAssignedToWorks = functionariesAssignedToWorks;
    }

    public List<String> getModules() {
        return modules;
    }

    public void setModules(List<String> modules) {
        this.modules = modules;
    }

    public List<String> getApprovalFlows() {
        return approvalFlows;
    }

    public void setApprovalFlows(List<String> approvalFlows) {
        this.approvalFlows = approvalFlows;
    }

    public List<UomEntity> getUoms() {
        return uoms;
    }

    public void setUoms(List<UomEntity> uoms) {
        this.uoms = uoms;
    }

    public List<DelayReasonListEntity> getDelayReasons() {
        return delayReasons;
    }

    public void setDelayReasons(List<DelayReasonListEntity> delayReasons) {
        this.delayReasons = delayReasons;
    }

    public List<IpwaListEntity> getIPWAList() {
        return ipwalist;
    }

    public void setIPWAList(List<IpwaListEntity> IPWAList) {
        this.ipwalist = IPWAList;
    }

    public List<MbookHierarchyEntity> getTransferedWorksWincodes() {
        return transferedWorksWincodes;
    }

    public List<String> getArchivedWorksWincodes() {
        return archivedWorksWincodes;
    }

    public List<MileStonesReadStatusEntity> getMileStonesReadStatusEntities() {
        return mileStonesReadStatusEntities;
    }

    public List<WorkEntity> getWorksList() {
        return worksList;
    }

    public List<ContractorEntity> getContractorsList() {
        return contractorsList;
    }

    public List<BOQEntity> getBoqsList() {
        return boqsList;
    }

    public List<MilestoneEntity> getMilestonesList() {
        return milestonesList;
    }

    public List<MBookRecordingEntity> getmBookRecordingsList() {
        return mBookRecordingsList;
    }

    public List<String> getMainCategoryList() {
        return mainCategoryList;
    }

    public LoginResponseEntity getMobileLoginResponseEntity() {
        return mobileLoginResponseEntity;
    }

    public long getSyncTime() {
        return syncTime;
    }


    public List<WardEntity> getWardsList() {
        return wardsList;
    }

    public List<QCChecklistEntity> getInspectionChecklist() {
        return inspectionChecklist;
    }

    public List<BOQEntity> getNewBOQsList() {
        return newBOQsList;
    }

    public List<UnreadCountForAllEntity> getUnReadCountDTOs() {
        return unReadCountDTOs;
    }

    public List<FunctionariesEntity> getEmployeeDetailsDTOs() {
        return employeeDetailsDTOs;
    }

    public List<MbookHierarchyEntity> getEmployeeInMBookHierarchyOrderStatusDTOs() {
        return employeeInMBookHierarchyOrderStatusDTOs;
    }

    public List<MbookHierarchyEntity> getEmployeeWatchlistStatus() {
        return employeeWatchlistStatus;
    }


    public List<String> getApprovedBOQItemNumbers() {
        return approvedBOQItemNumbers;
    }

    public List<MBookRecordingEntity> getDraftMbRecordings() {
        return draftMbRecordings;
    }

    public List<MileStoneBOQEntity> getMilestoneBOQsList() {
        return milestoneBOQsList;
    }

    public List<String> getCheckMeasuredMbRecords() {
        return checkMeasuredMbRecords;
    }

    public List<ClientEntity> getClientEntities() {
        return clientEntities;
    }

    public void setClientEntities(List<ClientEntity> clientEntities) {
        this.clientEntities = clientEntities;
    }

    public List<RequisitionEntity> getRequisitionEntityList() {
        return requisitionsList;
    }

    public void setRequisitionEntityList(List<RequisitionEntity> requisitionEntityList) {
        this.requisitionsList = requisitionEntityList;
    }

    public List<ModeOfAllotmentEntity> getModeOfAllotmentList() {
        return modeOfAllotmentList;
    }

    public void setModeOfAllotmentList(List<ModeOfAllotmentEntity> modeOfAllotmentList) {
        this.modeOfAllotmentList = modeOfAllotmentList;
    }

    @Override
    public String toString() {
        return "SetupSyncResponseEntity{" +
                "worksList=" + worksList +
                ", contractorsList=" + contractorsList +
                ", boqsList=" + boqsList +
                ", checkList=" + checkList +
                ", milestonesList=" + milestonesList +
                ", mBookRecordingsList=" + mBookRecordingsList +
                ", mainCategoryList=" + mainCategoryList +
                ", wardsList=" + wardsList +
                ", mobileLoginResponseEntity=" + mobileLoginResponseEntity +
                ", unReadCountDTOs=" + unReadCountDTOs +
                ", syncTime=" + syncTime +
                ", inspectionChecklist=" + inspectionChecklist +
                ", newBOQsList=" + newBOQsList +
                ", employeeDetailsDTOs=" + employeeDetailsDTOs +
                ", mileStonesReadStatusEntities=" + mileStonesReadStatusEntities +
                ", archivedWorksWincodes=" + archivedWorksWincodes +
                ", employeeInMBookHierarchyOrderStatusDTOs=" + employeeInMBookHierarchyOrderStatusDTOs +
                ", employeeWatchlistStatus=" + employeeWatchlistStatus +
                ", approvedBOQItemNumbers=" + approvedBOQItemNumbers +
                ", transferedWorksWincodes=" + transferedWorksWincodes +
                ", draftMbRecordings=" + draftMbRecordings +
                ", milestoneBOQsList=" + milestoneBOQsList +
                '}';
    }
}
