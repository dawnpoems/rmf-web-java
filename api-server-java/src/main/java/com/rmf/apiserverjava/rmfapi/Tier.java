package com.rmf.apiserverjava.rmfapi;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Tier {
	UNINITIALIZED("uninitialized"),
	INFO("info"),
	WARNING("warning"),
	ERROR("error");

	private final String value;
}
