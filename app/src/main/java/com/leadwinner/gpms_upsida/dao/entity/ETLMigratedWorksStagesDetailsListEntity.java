package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class ETLMigratedWorksStagesDetailsListEntity {
	private Object mapResults;
	private Object listMapResult;
	private int totalRecords;
	private int offset;
	private int pageSize;
	private List<ETLMigratedWorksStagesDetailsEntity> results;

	public void setMapResults(Object mapResults){
		this.mapResults = mapResults;
	}

	public Object getMapResults(){
		return mapResults;
	}

	public void setListMapResult(Object listMapResult){
		this.listMapResult = listMapResult;
	}

	public Object getListMapResult(){
		return listMapResult;
	}

	public void setTotalRecords(int totalRecords){
		this.totalRecords = totalRecords;
	}

	public int getTotalRecords(){
		return totalRecords;
	}

	public void setOffset(int offset){
		this.offset = offset;
	}

	public int getOffset(){
		return offset;
	}

	public void setPageSize(int pageSize){
		this.pageSize = pageSize;
	}

	public int getPageSize(){
		return pageSize;
	}

	public void setResults(List<ETLMigratedWorksStagesDetailsEntity> results){
		this.results = results;
	}

	public List<ETLMigratedWorksStagesDetailsEntity> getResults(){
		return results;
	}

	@Override
 	public String toString(){
		return 
			"ETLMigratedWorksStagesDetailsListEntity{" +
			"mapResults = '" + mapResults + '\'' + 
			",listMapResult = '" + listMapResult + '\'' + 
			",totalRecords = '" + totalRecords + '\'' + 
			",offset = '" + offset + '\'' + 
			",pageSize = '" + pageSize + '\'' + 
			",results = '" + results + '\'' + 
			"}";
		}
}