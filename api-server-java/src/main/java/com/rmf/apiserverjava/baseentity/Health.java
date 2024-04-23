package com.rmf.apiserverjava.baseentity;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@MappedSuperclass
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class Health {

	@Id
	@Column(name = "id", nullable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String id;

	@Enumerated(EnumType.STRING)
	@Column(name = "health_status", columnDefinition = "VARCHAR(255)")
	private HealthStatus healthStatus;

	@Column(name = "health_message", columnDefinition = "TEXT")
	private String healthMessage;
}
