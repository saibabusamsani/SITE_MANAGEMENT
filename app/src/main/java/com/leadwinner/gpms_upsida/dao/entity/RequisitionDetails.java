package com.leadwinner.gpms_upsida.dao.entity;

import java.util.LinkedHashMap;
import java.util.List;

public class RequisitionDetails {
	LinkedHashMap<String, String> areas;
	private boolean isRequisitionCompleted;
	private String ulbCode;
	private long requisitionDate;
	private String memoNumber;
	private String clientName;
	private String department;
	private String recommendedBy;
	private String natureOfWork;
	private List<String> typeOfWorks;
	private String scheme;
	private String mainCategory;
	private int clientCode;
	private String winCode;
	private Object inceptionCreatedAt;
	private String workName;
	private int type;
	private boolean isFromInception;
	private String fileNumber;
	private String ward;

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getRecommendedBy() {
		return recommendedBy;
	}

	public void setRecommendedBy(String recommendedBy) {
		this.recommendedBy = recommendedBy;
	}

	public String getNatureOfWork() {
		return natureOfWork;
	}

	public void setNatureOfWork(String natureOfWork) {
		this.natureOfWork = natureOfWork;
	}

	public String getMemoNumber() {
		return memoNumber;
	}

	public void setMemoNumber(String memoNumber) {
		this.memoNumber = memoNumber;
	}

	public List<String> getTypeOfWorks() {
		return typeOfWorks;
	}

	public void setTypeOfWorks(List<String> typeOfWorks) {
		this.typeOfWorks = typeOfWorks;
	}

	public String getScheme() {
		return scheme;
	}

	public void setScheme(String scheme) {
		this.scheme = scheme;
	}

	public String getMainCategory() {
		return mainCategory;
	}

	public void setMainCategory(String mainCategory) {
		this.mainCategory = mainCategory;
	}

	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public String getFileNumber() {
		return fileNumber;
	}

	public void setFileNumber(String fileNumber) {
		this.fileNumber = fileNumber;
	}

	public LinkedHashMap<String, String> getAreas() {
		return areas;
	}

	public void setAreas(LinkedHashMap<String, String> areas) {
		this.areas = areas;
	}

	public boolean isIsRequisitionCompleted() {
		return isRequisitionCompleted;
	}

	public void setIsRequisitionCompleted(boolean isRequisitionCompleted) {
		this.isRequisitionCompleted = isRequisitionCompleted;
	}

	public String getUlbCode() {
		return ulbCode;
	}

	public void setUlbCode(String ulbCode) {
		this.ulbCode = ulbCode;
	}

	public long getRequisitionDate() {
		return requisitionDate;
	}

	public void setRequisitionDate(long requisitionDate) {
		this.requisitionDate = requisitionDate;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public int getClientCode() {
		return clientCode;
	}

	public void setClientCode(int clientCode) {
		this.clientCode = clientCode;
	}

	public String getWinCode() {
		return winCode;
	}

	public void setWinCode(String winCode) {
		this.winCode = winCode;
	}

	public Object getInceptionCreatedAt() {
		return inceptionCreatedAt;
	}

	public void setInceptionCreatedAt(Object inceptionCreatedAt) {
		this.inceptionCreatedAt = inceptionCreatedAt;
	}

	public String getWorkName() {
		return workName;
	}

	public void setWorkName(String workName) {
		this.workName = workName;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public boolean isIsFromInception() {
		return isFromInception;
	}

	public void setIsFromInception(boolean isFromInception) {
		this.isFromInception = isFromInception;
	}

	@Override
	public String toString() {
		return
				"RequisitionDetails{" +
						"isRequisitionCompleted = '" + isRequisitionCompleted + '\'' +
						",ulbCode = '" + ulbCode + '\'' +
						",requisitionDate = '" + requisitionDate + '\'' +
						",memoNumber = '" + memoNumber + '\'' +
						",clientName = '" + clientName + '\'' +
						",clientCode = '" + clientCode + '\'' +
						",winCode = '" + winCode + '\'' +
						",inceptionCreatedAt = '" + inceptionCreatedAt + '\'' +
						",workName = '" + workName + '\'' +
						",type = '" + type + '\'' +
						",isFromInception = '" + isFromInception + '\'' +
						"}";
	}
}
