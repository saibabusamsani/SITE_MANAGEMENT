package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class ETLMigratedWorksStagesDetailsEntity {
	private String natureOfWork;
	private String budgetCode;
	private List<String> typeOfWorks;
	private double estimatedContractValue;
	private String mainCategory;
	private String winCode;
	private String workName;
	private int type;
	private double estimatedAmount;
	private String budget;
	private String migrationStage;

	public void setNatureOfWork(String natureOfWork){
		this.natureOfWork = natureOfWork;
	}

	public String getNatureOfWork(){
		return natureOfWork;
	}

	public void setBudgetCode(String budgetCode){
		this.budgetCode = budgetCode;
	}

	public String getBudgetCode(){
		return budgetCode;
	}

	public void setTypeOfWorks(List<String> typeOfWorks){
		this.typeOfWorks = typeOfWorks;
	}

	public List<String> getTypeOfWorks(){
		return typeOfWorks;
	}

	public void setEstimatedContractValue(double estimatedContractValue){
		this.estimatedContractValue = estimatedContractValue;
	}

	public double getEstimatedContractValue(){
		return estimatedContractValue;
	}

	public void setMainCategory(String mainCategory){
		this.mainCategory = mainCategory;
	}

	public String getMainCategory(){
		return mainCategory;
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

	public void setType(int type){
		this.type = type;
	}

	public int getType(){
		return type;
	}

	public void setEstimatedAmount(double estimatedAmount){
		this.estimatedAmount = estimatedAmount;
	}

	public double getEstimatedAmount(){
		return estimatedAmount;
	}

	public void setBudget(String budget){
		this.budget = budget;
	}

	public String getBudget(){
		return budget;
	}

	public void setMigrationStage(String migrationStage){
		this.migrationStage = migrationStage;
	}

	public String getMigrationStage(){
		return migrationStage;
	}

	@Override
 	public String toString(){
		return 
			"ETLMigratedWorksStagesDetailsEntity{" +
			"natureOfWork = '" + natureOfWork + '\'' + 
			",budgetCode = '" + budgetCode + '\'' + 
			",typeOfWorks = '" + typeOfWorks + '\'' + 
			",estimatedContractValue = '" + estimatedContractValue + '\'' + 
			",mainCategory = '" + mainCategory + '\'' + 
			",winCode = '" + winCode + '\'' + 
			",workName = '" + workName + '\'' + 
			",type = '" + type + '\'' + 
			",estimatedAmount = '" + estimatedAmount + '\'' + 
			",budget = '" + budget + '\'' + 
			",migrationStage = '" + migrationStage + '\'' + 
			"}";
		}
}