package com.rmf.apiserverjava.baseentity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum HealthStatus {
	HEALTHY("Healthy"),
	UNHEALTHY("Unhealthy"),
	DEAD("Dead");

	private final String value;
}
