package com.rmf.apiserverjava.baseentity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class LogMixin {

	@Column
	private int seq;

	@Column
	private long unixMillisTime;

	@Column
	private String tier;

	@Column
	private String text;
}
