package com.leadwinner.gpms_upsida.dao.entity;

public class DEDetails{
	private String currentStatus;
	private String winCode;
	private boolean areDEFileUpoladed;
	private String workName;
	private double estimatedAmount;
	private String detailedEstimateDocument;

	public void setCurrentStatus(String currentStatus){
		this.currentStatus = currentStatus;
	}

	public String getCurrentStatus(){
		return currentStatus;
	}

	public void setWinCode(String winCode){
		this.winCode = winCode;
	}

	public String getWinCode(){
		return winCode;
	}

	public void setAreDEFileUpoladed(boolean areDEFileUpoladed){
		this.areDEFileUpoladed = areDEFileUpoladed;
	}

	public boolean isAreDEFileUpoladed(){
		return areDEFileUpoladed;
	}

	public void setWorkName(String workName){
		this.workName = workName;
	}

	public String getWorkName(){
		return workName;
	}

	public void setEstimatedAmount(double estimatedAmount){
		this.estimatedAmount = estimatedAmount;
	}

	public double getEstimatedAmount(){
		return estimatedAmount;
	}

	public void setDetailedEstimateDocument(String detailedEstimateDocument){
		this.detailedEstimateDocument = detailedEstimateDocument;
	}

	public String getDetailedEstimateDocument(){
		return detailedEstimateDocument;
	}

	@Override
 	public String toString(){
		return 
			"DEDetails{" + 
			"currentStatus = '" + currentStatus + '\'' + 
			",winCode = '" + winCode + '\'' + 
			",areDEFileUpoladed = '" + areDEFileUpoladed + '\'' + 
			",workName = '" + workName + '\'' + 
			",estimatedAmount = '" + estimatedAmount + '\'' + 
			",detailedEstimateDocument = '" + detailedEstimateDocument + '\'' + 
			"}";
		}
}
