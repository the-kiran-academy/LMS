package com.lms.api.constants;

public enum General {

	DATE_FORMAT("yyyy-MM-dd HH:mm:ss");

	private final String value;

	private General(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}

}
