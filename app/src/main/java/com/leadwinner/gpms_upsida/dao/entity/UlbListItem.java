package com.leadwinner.gpms_upsida.dao.entity;

public class UlbListItem{
	private String ulbCode;
	private String name;

	public void setUlbCode(String ulbCode){
		this.ulbCode = ulbCode;
	}

	public String getUlbCode(){
		return ulbCode;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return name;
	}

	@Override
 	public String toString(){
		return 
			"UlbListItem{" + 
			"ulbCode = '" + ulbCode + '\'' + 
			",name = '" + name + '\'' + 
			"}";
		}
}
