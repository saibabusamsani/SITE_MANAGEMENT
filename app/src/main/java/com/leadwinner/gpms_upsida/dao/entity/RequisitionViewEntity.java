package com.leadwinner.gpms_upsida.dao.entity;

public class RequisitionViewEntity {
	private long requisitionDate;
	private long inceptionCreatedAt;
	private boolean isFromInception;
	private boolean isRequisitionCompleted;
	private byte type;
	private String ulbCode;
	private int clientCode;
	private String clientName;
	private String mainCategory;

	public String getMainCategory() {
		return mainCategory;
	}

	public void setMainCategory(String mainCategory) {
		this.mainCategory = mainCategory;
	}

	public long getRequisitionDate() {
		return requisitionDate;
	}

	public void setRequisitionDate(long requisitionDate) {
		this.requisitionDate = requisitionDate;
	}

	public long getInceptionCreatedAt() {
		return inceptionCreatedAt;
	}

	public void setInceptionCreatedAt(long inceptionCreatedAt) {
		this.inceptionCreatedAt = inceptionCreatedAt;
	}

	public boolean isFromInception() {
		return isFromInception;
	}

	public void setFromInception(boolean fromInception) {
		isFromInception = fromInception;
	}

	public boolean isRequisitionCompleted() {
		return isRequisitionCompleted;
	}

	public void setRequisitionCompleted(boolean requisitionCompleted) {
		isRequisitionCompleted = requisitionCompleted;
	}

	public byte getType() {
		return type;
	}

	public void setType(byte type) {
		this.type = type;
	}

	public String getUlbCode() {
		return ulbCode;
	}

	public void setUlbCode(String ulbCode) {
		this.ulbCode = ulbCode;
	}

	public int getClientCode() {
		return clientCode;
	}

	public void setClientCode(int clientCode) {
		this.clientCode = clientCode;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}
}
