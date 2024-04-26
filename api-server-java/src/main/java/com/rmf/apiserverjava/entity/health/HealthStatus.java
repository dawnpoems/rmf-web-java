package com.rmf.apiserverjava.entity.health;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum HealthStatus {
	Healthy("Healthy"),
	Unhealthy("Unhealthy"),
	Dead("Dead");

	private final String value;
}
