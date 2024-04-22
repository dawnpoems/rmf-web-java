package com.rmf.apiserverjava.rmfapi;

import lombok.Getter;

@Getter
public enum Tier {
	UNINITIALIZED("uninitialized"),
	INFO("info"),
	WARNING("warning"),
	ERROR("error");

	private final String value;

	Tier(String value) {
		this.value = value;
	}
}
