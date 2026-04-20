package com.leadwinner.gpms_upsida.dao.entity;

public class ActiveCountsItem{
	private int etlMigratedCount;
	private String ulbName;
	private int count;
	private int etlEnteredCount;

	public void setEtlMigratedCount(int etlMigratedCount){
		this.etlMigratedCount = etlMigratedCount;
	}

	public int getEtlMigratedCount(){
		return etlMigratedCount;
	}

	public void setUlbName(String ulbName){
		this.ulbName = ulbName;
	}

	public String getUlbName(){
		return ulbName;
	}

	public void setCount(int count){
		this.count = count;
	}

	public int getCount(){
		return count;
	}

	public void setEtlEnteredCount(int etlEnteredCount){
		this.etlEnteredCount = etlEnteredCount;
	}

	public int getEtlEnteredCount(){
		return etlEnteredCount;
	}
}
