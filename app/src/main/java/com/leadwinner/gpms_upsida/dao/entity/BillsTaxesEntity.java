package com.leadwinner.gpms_upsida.dao.entity;

public class BillsTaxesEntity{
	private String name;
	private String winCode;
	private double totalVal;
	private Object contractorSelectionId;
	private boolean addition;

	public String getName(){
		return name;
	}

	public String getWinCode(){
		return winCode;
	}

	public double getTotalVal(){
		return totalVal;
	}

	public Object getContractorSelectionId(){
		return contractorSelectionId;
	}

	public boolean isAddition(){
		return addition;
	}
}
