package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * The type Unread count for all entity.
 */
@Entity(tableName = "unreadCountAll")
public class UnreadCountForAllEntity {

	@PrimaryKey(autoGenerate = true)
	@ColumnInfo(name = "_id")
	private int id;

	private String employeeDesignationId;
	private int unreadEstimatesCount;
	private int unreadDetailedEstimatesCount;
	private int unreadProcurementsCount;
	private int unreadTsnCount;
	private int unreadAsnCount;
	private int unreadAuthorityCount;
	private int toBeGeneratedLOACount;
	private int unreadTESCount;
	private int unreadFBCount;
	private int unreadNominationCount;
	private int inprinciplesCount;
	private int asnOrGOsCount;
	private int loaCount;
	private int woCount;
	private int unreadRequisitionCount;
	private int inceptionCount;

	// Getters and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmployeeDesignationId() {
		return employeeDesignationId;
	}

	public void setEmployeeDesignationId(String employeeDesignationId) {
		this.employeeDesignationId = employeeDesignationId;
	}

	public int getUnreadEstimatesCount() {
		return unreadEstimatesCount;
	}

	public void setUnreadEstimatesCount(int unreadEstimatesCount) {
		this.unreadEstimatesCount = unreadEstimatesCount;
	}

	public int getUnreadDetailedEstimatesCount() {
		return unreadDetailedEstimatesCount;
	}

	public void setUnreadDetailedEstimatesCount(int unreadDetailedEstimatesCount) {
		this.unreadDetailedEstimatesCount = unreadDetailedEstimatesCount;
	}

	public int getUnreadProcurementsCount() {
		return unreadProcurementsCount;
	}

	public void setUnreadProcurementsCount(int unreadProcurementsCount) {
		this.unreadProcurementsCount = unreadProcurementsCount;
	}

	public int getUnreadTsnCount() {
		return unreadTsnCount;
	}

	public void setUnreadTsnCount(int unreadTsnCount) {
		this.unreadTsnCount = unreadTsnCount;
	}

	public int getUnreadAsnCount() {
		return unreadAsnCount;
	}

	public void setUnreadAsnCount(int unreadAsnCount) {
		this.unreadAsnCount = unreadAsnCount;
	}

	public int getUnreadAuthorityCount() {
		return unreadAuthorityCount;
	}

	public void setUnreadAuthorityCount(int unreadAuthorityCount) {
		this.unreadAuthorityCount = unreadAuthorityCount;
	}

	public int getToBeGeneratedLOACount() {
		return toBeGeneratedLOACount;
	}

	public void setToBeGeneratedLOACount(int toBeGeneratedLOACount) {
		this.toBeGeneratedLOACount = toBeGeneratedLOACount;
	}

	public int getUnreadTESCount() {
		return unreadTESCount;
	}

	public void setUnreadTESCount(int unreadTESCount) {
		this.unreadTESCount = unreadTESCount;
	}

	public int getUnreadFBCount() {
		return unreadFBCount;
	}

	public void setUnreadFBCount(int unreadFBCount) {
		this.unreadFBCount = unreadFBCount;
	}

	public int getUnreadNominationCount() {
		return unreadNominationCount;
	}

	public void setUnreadNominationCount(int unreadNominationCount) {
		this.unreadNominationCount = unreadNominationCount;
	}

	public int getInprinciplesCount() {
		return inprinciplesCount;
	}

	public void setInprinciplesCount(int inprinciplesCount) {
		this.inprinciplesCount = inprinciplesCount;
	}

	public int getAsnOrGOsCount() {
		return asnOrGOsCount;
	}

	public void setAsnOrGOsCount(int asnOrGOsCount) {
		this.asnOrGOsCount = asnOrGOsCount;
	}

	public int getLoaCount() {
		return loaCount;
	}

	public void setLoaCount(int loaCount) {
		this.loaCount = loaCount;
	}

	public int getWoCount() {
		return woCount;
	}

	public void setWoCount(int woCount) {
		this.woCount = woCount;
	}

	public int getUnreadRequisitionCount() {
		return unreadRequisitionCount;
	}

	public void setUnreadRequisitionCount(int unreadRequisitionCount) {
		this.unreadRequisitionCount = unreadRequisitionCount;
	}

	public int getInceptionCount() {
		return inceptionCount;
	}

	public void setInceptionCount(int inceptionCount) {
		this.inceptionCount = inceptionCount;
	}

    @Override
    public String toString() {
        return "UnreadCountForAllEntity{" +
                "employeeDesignationId='" + employeeDesignationId + '\'' +
                ", unreadEstimatesCount=" + unreadEstimatesCount +
                ", unreadDetailedEstimatesCount=" + unreadDetailedEstimatesCount +
                ", unreadProcurementsCount=" + unreadProcurementsCount +
                ", unreadTsnCount=" + unreadTsnCount +
                ", unreadAsnCount=" + unreadAsnCount +
                ", unreadAuthorityCount=" + unreadAuthorityCount +
                ", toBeGeneratedLOACount=" + toBeGeneratedLOACount +
                '}';
    }
}
