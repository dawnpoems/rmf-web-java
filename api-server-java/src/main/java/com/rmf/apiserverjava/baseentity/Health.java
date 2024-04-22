package com.rmf.apiserverjava.baseentity;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class Health {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column
	@Enumerated(EnumType.STRING)
	private HealthStatus healthStatus;

	@Column
	private String healthMessage;
}
