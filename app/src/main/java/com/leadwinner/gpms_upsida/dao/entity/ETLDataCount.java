package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class ETLDataCount{
	private int toatalEtlMigratedCount;
	private int toatalEtlEnteredCount;
	private List<ActiveCountsItem> activeCounts;
	private int toatalCount;

	public void setToatalEtlMigratedCount(int toatalEtlMigratedCount){
		this.toatalEtlMigratedCount = toatalEtlMigratedCount;
	}

	public int getToatalEtlMigratedCount(){
		return toatalEtlMigratedCount;
	}

	public void setToatalEtlEnteredCount(int toatalEtlEnteredCount){
		this.toatalEtlEnteredCount = toatalEtlEnteredCount;
	}

	public int getToatalEtlEnteredCount(){
		return toatalEtlEnteredCount;
	}

	public void setActiveCounts(List<ActiveCountsItem> activeCounts){
		this.activeCounts = activeCounts;
	}

	public List<ActiveCountsItem> getActiveCounts(){
		return activeCounts;
	}

	public void setToatalCount(int toatalCount){
		this.toatalCount = toatalCount;
	}

	public int getToatalCount(){
		return toatalCount;
	}
}