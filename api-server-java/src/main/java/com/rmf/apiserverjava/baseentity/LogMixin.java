package com.rmf.apiserverjava.baseentity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class LogMixin {

	@Column(nullable = false)
	private int seq;

	@Column(nullable = false)
	private long unixMillisTime;

	@Column(nullable = false)
	private String tier;

	@Column(nullable = false)
	private String text;
}
