package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 10/06/2016.
 */
public class BOQEntity implements Serializable {

    private String id;// id is changed to boqItemNumber

    private int serialNumber;

    private String boqItemNumber;

    //TODO remove
    private String aliasName;

    private String shortName;

    private String itemDescription;

    private boolean isNewBOQ;

    private boolean isSOR;


    private int uomId;

    private String uomName;

    private float approvedQuantity;

    private double approvedRate;

    private int units;


    public boolean isBOQInApprovalProcess() {
        return isBOQInApprovalProcess;
    }

    public void setBOQInApprovalProcess(boolean BOQInApprovalProcess) {
        isBOQInApprovalProcess = BOQInApprovalProcess;
    }

    private boolean isBOQInApprovalProcess;
    //For new boq approval
    private List<NewBOQApprovalHistoryEntity> newBOQApprovalHistoryEntities;

    private List<BOQApprovalFunctionariesEntity> functionaries;     //Functionaries involved in that work for approval of new boqs
    private String comments;
    private String boqNextApproverEmployeeId;// boqApproverId is changed to boqNextApproverEmployeeId
    private String newBOQApprovalStatus;
    private String currentStatus;
    private String workName;
    private String winCode;
    private String milestoneName;
    private List<MilestoneEntity> milestonesList;
    //For new boq creation
    private double approvedAmount;
    private long newBOQCreatedAt;
    private String gpsLocation;
    private String referenceNumber;
    private String newBOQCreatedBy;
    private String employeeId;
    private boolean isApproved;
    private boolean isDeleted;
    private String milestoneId;     //For linking milestones and boqs
    private String milestoneNumber;
    private float executedQuantity;
    private boolean isNewBOQApproved;
    private float etlExecutedQty;
    private float ExecutedQty;
    private double executedAmount;
    private float tempExecutedQuantity;
    private String contractorSelectionId;
    private double qoutedAmount;
    private double quotedRate;
    private float milestoneBOQApprovedQuantity;
    private String nextApproverEmployeeId;

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public boolean isNewBOQApproved() {
        return isNewBOQApproved;
    }

    public void setNewBOQApproved(boolean newBOQApproved) {
        isNewBOQApproved = newBOQApproved;
    }

    public float getEtlExecutedQty() {
        return etlExecutedQty;
    }

    public void setEtlExecutedQty(float etlExecutedQty) {
        this.etlExecutedQty = etlExecutedQty;
    }

    public float getExecutedQty() {
        return ExecutedQty;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    public String getId() {
        return boqItemNumber;
    }

    public void setId(String id) {
        this.boqItemNumber = id;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getBoqItemNumber() {
        return boqItemNumber;
    }

    public void setBoqItemNumber(String boqItemNumber) {
        this.boqItemNumber = boqItemNumber;
    }

    public String getAliasName() {
        return shortName;
    }

    public void setAliasName(String aliasName) {
        this.shortName = aliasName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public boolean isNewBOQ() {
        return isNewBOQ;
    }

    public void setNewBOQ(boolean newBOQ) {
        isNewBOQ = newBOQ;
    }

    public void setIsNewBOQ(boolean isNewBOQ) {
        this.isNewBOQ = isNewBOQ;
    }

    public boolean isSOR() {
        return isSOR;
    }

    public void setIsSOR(boolean isSOR) {
        this.isSOR = isSOR;
    }

    public int getUomId() {
        return uomId;
    }

    public void setUomId(int uomId) {
        this.uomId = uomId;
    }

    public String getUomName() {
        return uomName;
    }

    public void setUomName(String uomName) {
        this.uomName = uomName;
    }

    public float getApprovedQuantity() {
        return approvedQuantity;
    }

    public void setApprovedQuantity(float approvedQuantity) {
        this.approvedQuantity = approvedQuantity;
    }

    public double getApprovedRate() {
        return approvedRate;
    }

    public void setApprovedRate(double approvedRate) {
        this.approvedRate = approvedRate;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public List<NewBOQApprovalHistoryEntity> getNewBOQApprovalHistoryEntities() {
        return newBOQApprovalHistoryEntities;
    }

    public List<BOQApprovalFunctionariesEntity> getFunctionaries() {
        return functionaries;
    }

    public String getNextApproverId() {
        return boqNextApproverEmployeeId;
    }

    public void setNextApproverId(String nextApproverId) {
        this.boqNextApproverEmployeeId = nextApproverId;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getMilestoneName() {
        return milestoneName;
    }

    public List<MilestoneEntity> getMilestonesList() {
        return milestonesList;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public long getCreatedAt() {
        return newBOQCreatedAt;
    }

    public void setCreatedAt(long createdAt) {
        this.newBOQCreatedAt = createdAt;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getCreatedBy() {
        return newBOQCreatedBy;
    }

    public void setCreatedBy(String createdBy) {
        this.newBOQCreatedBy = createdBy;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getMilestoneNumber() {
        return milestoneNumber;
    }

    public void setMilestoneNumber(String milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
    }

    public String getNewBOQApprovalStatus() {
        return newBOQApprovalStatus;
    }

    public void setNewBOQApprovalStatus(String status) {
        this.newBOQApprovalStatus = status;
    }

    public float getExecutedQuantity() {
        return executedQuantity;
    }

    public void setExecutedQuantity(float executedQuantity) {
        this.executedQuantity = executedQuantity;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public float getTempExecutedQuantity() {
        return tempExecutedQuantity;
    }

    public void setTempExecutedQuantity(float tempExecutedQuantity) {
        this.tempExecutedQuantity = tempExecutedQuantity;
    }

    public String getContractorSelectionId() {
        return contractorSelectionId;
    }

    public double getQoutedAmount() {
        return qoutedAmount;
    }

    public double getQuotedRate() {
        return quotedRate;
    }

    public float getMilestoneBOQApprovedQuantity() {
        return milestoneBOQApprovedQuantity;
    }

    public void setMilestoneBOQApprovedQuantity(float milestoneBOQApprovedQuantity) {
        this.milestoneBOQApprovedQuantity = milestoneBOQApprovedQuantity;
    }

    @Override
    public String toString() {
        return "BOQEntity{" +
                "id='" + id + '\'' +
                ", serialNumber=" + serialNumber +
                ", boqItemNumber='" + boqItemNumber + '\'' +
                ", aliasName='" + aliasName + '\'' +
                ", shortName='" + shortName + '\'' +
                ", itemDescription='" + itemDescription + '\'' +
                ", isNewBOQ=" + isNewBOQ +
                ", isSOR=" + isSOR +
                ", uomId=" + uomId +
                ", uomName='" + uomName + '\'' +
                ", approvedQuantity=" + approvedQuantity +
                ", approvedRate=" + approvedRate +
                ", units=" + units +
                ", newBOQApprovalHistoryEntities=" + newBOQApprovalHistoryEntities +
                ", functionaries=" + functionaries +
                ", comments='" + comments + '\'' +
                ", boqNextApproverEmployeeId='" + boqNextApproverEmployeeId + '\'' +
                ", newBOQApprovalStatus='" + newBOQApprovalStatus + '\'' +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", milestoneName='" + milestoneName + '\'' +
                ", milestonesList=" + milestonesList +
                ", approvedAmount=" + approvedAmount +
                ", newBOQCreatedAt=" + newBOQCreatedAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", newBOQCreatedBy='" + newBOQCreatedBy + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", isApproved=" + isApproved +
                ", isDeleted=" + isDeleted +
                ", milestoneId='" + milestoneId + '\'' +
                ", milestoneNumber='" + milestoneNumber + '\'' +
                ", executedQuantity=" + executedQuantity +
                ", executedAmount=" + executedAmount +
                ", tempExecutedQuantity=" + tempExecutedQuantity +
                ", contractorSelectionId='" + contractorSelectionId + '\'' +
                ", qoutedAmount=" + qoutedAmount +
                ", quotedRate=" + quotedRate +
                ", milestoneBOQApprovedQuantity=" + milestoneBOQApprovedQuantity +
                '}';
    }
}
