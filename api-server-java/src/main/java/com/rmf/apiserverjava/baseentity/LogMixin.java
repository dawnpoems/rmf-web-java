package com.rmf.apiserverjava.baseentity;

import com.rmf.apiserverjava.rmfapi.Tier;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class LogMixin {

	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int seq;

	@Column
	private long unixMillisTime;

	@Column
	@Enumerated(EnumType.STRING)
	private Tier tier;

	@Column
	private String text;
}
