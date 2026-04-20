package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class MessageReuestEntity {
	String message;
	String winCode;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getWinCode() {
		return winCode;
	}

	public void setWinCode(String winCode) {
		this.winCode = winCode;
	}

	public List<String> getFunctionaries() {
		return functionaries;
	}

	public void setFunctionaries(List<String> functionaries) {
		this.functionaries = functionaries;
	}

	List<String> functionaries;
}
