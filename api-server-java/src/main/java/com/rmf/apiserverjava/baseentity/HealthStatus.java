package com.rmf.apiserverjava.baseentity;

import lombok.Getter;

@Getter
public enum HealthStatus {
	HEALTHY("Healthy"),
	UNHEALTHY("Unhealthy"),
	DEAD("Dead");

	private final String value;

	HealthStatus(String value) {
		this.value = value;
	}
}
