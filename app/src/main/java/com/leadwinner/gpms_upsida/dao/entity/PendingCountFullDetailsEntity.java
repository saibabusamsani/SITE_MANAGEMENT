package com.leadwinner.gpms_upsida.dao.entity;

public class PendingCountFullDetailsEntity{
	private String fileNumber;
	private String clientName;
	private String currentStatus;
	private boolean isPreliminaryEstimate;
	private String nextApproverDesignation;
	private String winCode;
	private String workName;
	private String currentApproverDesignation;
	private String ulbCode;
	private String nextApproverEmployeeId;
	private String mainCategory;
	private String currentApproverName;
	private String ulbName;
	private boolean isDEItemWise;
	private String nextApproverName;
	private Object estimatedAmount;
	private String status;

	public void setFileNumber(String fileNumber){
		this.fileNumber = fileNumber;
	}

	public String getFileNumber(){
		return fileNumber;
	}

	public void setClientName(String clientName){
		this.clientName = clientName;
	}

	public String getClientName(){
		return clientName;
	}

	public void setCurrentStatus(String currentStatus){
		this.currentStatus = currentStatus;
	}

	public String getCurrentStatus(){
		return currentStatus;
	}

	public void setIsPreliminaryEstimate(boolean isPreliminaryEstimate){
		this.isPreliminaryEstimate = isPreliminaryEstimate;
	}

	public boolean isIsPreliminaryEstimate(){
		return isPreliminaryEstimate;
	}

	public void setNextApproverDesignation(String nextApproverDesignation){
		this.nextApproverDesignation = nextApproverDesignation;
	}

	public String getNextApproverDesignation(){
		return nextApproverDesignation;
	}

	public void setWinCode(String winCode){
		this.winCode = winCode;
	}

	public String getWinCode(){
		return winCode;
	}

	public void setWorkName(String workName){
		this.workName = workName;
	}

	public String getWorkName(){
		return workName;
	}

	public void setCurrentApproverDesignation(String currentApproverDesignation){
		this.currentApproverDesignation = currentApproverDesignation;
	}

	public String getCurrentApproverDesignation(){
		return currentApproverDesignation;
	}

	public void setUlbCode(String ulbCode){
		this.ulbCode = ulbCode;
	}

	public String getUlbCode(){
		return ulbCode;
	}

	public void setNextApproverEmployeeId(String nextApproverEmployeeId){
		this.nextApproverEmployeeId = nextApproverEmployeeId;
	}

	public String getNextApproverEmployeeId(){
		return nextApproverEmployeeId;
	}

	public void setMainCategory(String mainCategory){
		this.mainCategory = mainCategory;
	}

	public String getMainCategory(){
		return mainCategory;
	}

	public void setCurrentApproverName(String currentApproverName){
		this.currentApproverName = currentApproverName;
	}

	public String getCurrentApproverName(){
		return currentApproverName;
	}

	public void setUlbName(String ulbName){
		this.ulbName = ulbName;
	}

	public String getUlbName(){
		return ulbName;
	}

	public void setIsDEItemWise(boolean isDEItemWise){
		this.isDEItemWise = isDEItemWise;
	}

	public boolean isIsDEItemWise(){
		return isDEItemWise;
	}

	public void setNextApproverName(String nextApproverName){
		this.nextApproverName = nextApproverName;
	}

	public String getNextApproverName(){
		return nextApproverName;
	}

	public void setEstimatedAmount(Object estimatedAmount){
		this.estimatedAmount = estimatedAmount;
	}

	public Object getEstimatedAmount(){
		return estimatedAmount;
	}

	public void setStatus(String status){
		this.status = status;
	}

	public String getStatus(){
		return status;
	}
}
