package com.leadwinner.gpms_upsida.dao.entity;

public class WithHeldTaxEntity{
	private String taxOrDeduction;
	private boolean isEligibleForDelete;
	private boolean withHeldTax;
	private int percentage;
	private int taxesOrDeductionsorder;
	private Object description;
	private int uptoDateAmount;
	private boolean eligibleForDelete;
	private boolean isWithHeldTax;
	private boolean isAddition;
	private boolean addition;

	public void setTaxOrDeduction(String taxOrDeduction){
		this.taxOrDeduction = taxOrDeduction;
	}

	public String getTaxOrDeduction(){
		return taxOrDeduction;
	}

	public void setIsEligibleForDelete(boolean isEligibleForDelete){
		this.isEligibleForDelete = isEligibleForDelete;
	}

	public boolean isIsEligibleForDelete(){
		return isEligibleForDelete;
	}

	public void setWithHeldTax(boolean withHeldTax){
		this.withHeldTax = withHeldTax;
	}

	public boolean isWithHeldTax(){
		return withHeldTax;
	}

	public void setPercentage(int percentage){
		this.percentage = percentage;
	}

	public int getPercentage(){
		return percentage;
	}

	public void setTaxesOrDeductionsorder(int taxesOrDeductionsorder){
		this.taxesOrDeductionsorder = taxesOrDeductionsorder;
	}

	public int getTaxesOrDeductionsorder(){
		return taxesOrDeductionsorder;
	}

	public void setDescription(Object description){
		this.description = description;
	}

	public Object getDescription(){
		return description;
	}

	public void setUptoDateAmount(int uptoDateAmount){
		this.uptoDateAmount = uptoDateAmount;
	}

	public int getUptoDateAmount(){
		return uptoDateAmount;
	}

	public void setEligibleForDelete(boolean eligibleForDelete){
		this.eligibleForDelete = eligibleForDelete;
	}

	public boolean isEligibleForDelete(){
		return eligibleForDelete;
	}

	public void setIsWithHeldTax(boolean isWithHeldTax){
		this.isWithHeldTax = isWithHeldTax;
	}

	public boolean isIsWithHeldTax(){
		return isWithHeldTax;
	}

	public void setIsAddition(boolean isAddition){
		this.isAddition = isAddition;
	}

	public boolean isIsAddition(){
		return isAddition;
	}

	public void setAddition(boolean addition){
		this.addition = addition;
	}

	public boolean isAddition(){
		return addition;
	}
}
