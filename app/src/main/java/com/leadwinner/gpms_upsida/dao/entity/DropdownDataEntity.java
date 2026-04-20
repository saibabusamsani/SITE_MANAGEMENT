package com.leadwinner.gpms_upsida.dao.entity;

public class DropdownDataEntity{
	private String code;
	private String name;

	public String getDesignationName() {
		return designationName;
	}

	public void setDesignationName(String designationName) {
		this.designationName = designationName;
	}

	private String designationName;
	private String description;
	private int type;

	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return code;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return name;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return description;
	}

	public void setType(int type){
		this.type = type;
	}

	public int getType(){
		return type;
	}

	@Override
 	public String toString(){
		return 
			"DropdownDataEntity{" + 
			"code = '" + code + '\'' + 
			",name = '" + name + '\'' + 
			",description = '" + description + '\'' + 
			",type = '" + type + '\'' + 
			"}";
		}
}
