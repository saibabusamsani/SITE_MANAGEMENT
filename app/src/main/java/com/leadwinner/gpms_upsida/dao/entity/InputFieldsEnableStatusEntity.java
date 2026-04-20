package com.leadwinner.gpms_upsida.dao.entity;

public class InputFieldsEnableStatusEntity
{
	private boolean isHeightEtEnabled = false;

	private boolean isLengthEtEnabled = false;

	public boolean isHeightEtEnabled() {
		return isHeightEtEnabled;
	}

	public void setHeightEtEnabled(boolean heightEtEnabled) {
		isHeightEtEnabled = heightEtEnabled;
	}

	public boolean isLengthEtEnabled() {
		return isLengthEtEnabled;
	}

	public void setLengthEtEnabled(boolean lengthEtEnabled) {
		isLengthEtEnabled = lengthEtEnabled;
	}

	public boolean isBreadthEtEnabled() {
		return isBreadthEtEnabled;
	}

	public void setBreadthEtEnabled(boolean breadthEtEnabled) {
		isBreadthEtEnabled = breadthEtEnabled;
	}

	private boolean isBreadthEtEnabled = false;

	public boolean isHasDiameter() {
		return hasDiameter;
	}

	public void setHasDiameter(boolean hasDiameter) {
		this.hasDiameter = hasDiameter;
	}

	private boolean hasDiameter = false;

}
