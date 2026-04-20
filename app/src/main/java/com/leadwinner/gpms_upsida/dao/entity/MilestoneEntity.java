package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;
import java.util.Set;
@Entity(tableName = "milestone")
public class MilestoneEntity implements Serializable {

//    private String id; //Id is using as milestoneNumber
//
//    private String workOrderId;//workOrderId changed to winCode
//
//    private String winCode;
//
//    private String milestoneNumber;
//
//    private String milestoneName;
//
//    private String description;
//
//    private float weightagePercentage;
//
//    private float progressPercentage;
//
//    private long startDate;
//
//    private long endDate;
//
//    public int getStageId() {
//        return stageId;
//    }
//
//    public void setStageId(int stageId) {
//        this.stageId = stageId;
//    }
//
//    private int  stageId;
//
//    private List<String> checkListIds;
//
//    private List<ChecklistEntity> checklist;    //for view purpose
//
//    private Set<MilestoneStatusHistoryEntity> mileStoneStatusHistories;
//
//    //for initial milestone purpose
//    private int milestoneType;
//
//    private boolean isInspectionCompleted;
//
//    //for milestone inspection in case of admin and super admin
//    private String contractorName;
//
//    private String milestoneStatus;     //Newly added after linking to boqs
//
//    private int mileStoneReadStatus;
//
//    private int readStatus;
//
//    private List<String> boqItemNumbers;
//
//    private List<MilestoneBoqQuantityEntity> boqsWithQuantities;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;

    @ColumnInfo(name = "milestoneId")
    private String milestoneId;

    @ColumnInfo(name = "workOrderId")
    private String workOrderId;

    @ColumnInfo(name = "winCode")
    private String winCode;

    @ColumnInfo(name = "milestoneNumber")
    private String milestoneNumber;

    @ColumnInfo(name = "milestoneName")
    private String milestoneName;

    @ColumnInfo(name = "description")
    private String description;

    @ColumnInfo(name = "weightagePercentage")
    private float weightagePercentage;

    @ColumnInfo(name = "progressPercentage")
    private float progressPercentage;

    @ColumnInfo(name = "startDate")
    private long startDate;

    @ColumnInfo(name = "endDate")
    private long endDate;

    @ColumnInfo(name = "milestoneType")
    private int milestoneType;

    @ColumnInfo(name = "isInspectionCompleted")
    private boolean isInspectionCompleted;

    @ColumnInfo(name = "mileStoneReadStatus")
    private int mileStoneReadStatus;

    @ColumnInfo(name = "readStatusSent")
    private int readStatus;

    @ColumnInfo(name = "milestoneStatus")
    private String milestoneStatus;

    @ColumnInfo(name = "stageId")
    private int stageId;

    @Ignore
    private List<String> checkListIds; // Ignored for Room

    @Ignore
    private List<ChecklistEntity> checklist; // Ignored for Room

    @Ignore
    private Set<MilestoneStatusHistoryEntity> mileStoneStatusHistories; // Ignored for Room

    @Ignore
    private String contractorName; // Ignored for Room

    @Ignore
    private List<String> boqItemNumbers; // Ignored for Room

    @Ignore
    private List<MilestoneBoqQuantityEntity> boqsWithQuantities; // Ignored for Room

    public int getMileStoneReadStatus() {
        return mileStoneReadStatus;
    }

    public void setMileStoneReadStatus(int mileStoneReadStatus) {
        this.mileStoneReadStatus = mileStoneReadStatus;
    }

    public int getId() {
        return id;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public void setInspectionCompleted(boolean inspectionCompleted) {
        isInspectionCompleted = inspectionCompleted;
    }

    public String getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(String workOrderId) {
        this.workOrderId = workOrderId;
    }


    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float getWeightagePercentage() {
        return weightagePercentage;
    }

    public void setWeightagePercentage(float weightagePercentage) {
        this.weightagePercentage = weightagePercentage;
    }

    public float getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(float progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public List<String> getCheckListIds() {
        return checkListIds;
    }

    public List<ChecklistEntity> getChecklist() {
        return checklist;
    }

    public int getMilestoneType() {
        return milestoneType;
    }

    public void setMilestoneType(int milestoneType) {
        this.milestoneType = milestoneType;
    }

    public boolean isInspectionCompleted() {
        return isInspectionCompleted;
    }

    public String getMilestoneStatus() {
        return milestoneStatus;
    }

    public void setMilestoneStatus(String milestoneStatus) {
        this.milestoneStatus = milestoneStatus;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public void setReadStatus(int readStatus) {
        this.readStatus = readStatus;
    }

    public List<String> getBoqItemNumbers() {
        return boqItemNumbers;
    }

    public void setBoqItemNumbers(List<String> boqItemNumbers) {
        this.boqItemNumbers = boqItemNumbers;
    }

    public List<MilestoneBoqQuantityEntity> getBoqsWithQuantities() {
        return boqsWithQuantities;
    }

    public void setBoqsWithQuantities(List<MilestoneBoqQuantityEntity> boqsWithQuantities) {
        this.boqsWithQuantities = boqsWithQuantities;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public int getStageId() {
        return stageId;
    }

    public void setStageId(int stageId) {
        this.stageId = stageId;
    }

    public void setCheckListIds(List<String> checkListIds) {
        this.checkListIds = checkListIds;
    }

    public void setChecklist(List<ChecklistEntity> checklist) {
        this.checklist = checklist;
    }

    public Set<MilestoneStatusHistoryEntity> getMileStoneStatusHistories() {
        return mileStoneStatusHistories;
    }

    public void setMileStoneStatusHistories(Set<MilestoneStatusHistoryEntity> mileStoneStatusHistories) {
        this.mileStoneStatusHistories = mileStoneStatusHistories;
    }

    public String getContractorName() {
        return contractorName;
    }

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    @Override
    public String toString() {
        return "MilestoneEntity{" +
                "id='" + id + '\'' +
                ", workOrderId='" + workOrderId + '\'' +
                ", winCode='" + winCode + '\'' +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", milestoneName='" + milestoneName + '\'' +
                ", description='" + description + '\'' +
                ", weightagePercentage=" + weightagePercentage +
                ", progressPercentage=" + progressPercentage +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", checkListIds=" + checkListIds +
                ", checklist=" + checklist +
                ", mileStoneStatusHistories=" + mileStoneStatusHistories +
                ", milestoneType=" + milestoneType +
                ", isInspectionCompleted=" + isInspectionCompleted +
                ", contractorName='" + contractorName + '\'' +
                ", milestoneStatus='" + milestoneStatus + '\'' +
                ", mileStoneReadStatus=" + mileStoneReadStatus +
                ", readStatus=" + readStatus +
                ", boqItemNumbers=" + boqItemNumbers +
                ", boqsWithQuantities=" + boqsWithQuantities +
                '}';
    }
}
