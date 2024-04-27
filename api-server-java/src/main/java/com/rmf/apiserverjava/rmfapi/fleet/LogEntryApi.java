package com.rmf.apiserverjava.rmfapi.fleet;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rmf.apiserverjava.baseentity.LogMixin;
import com.rmf.apiserverjava.rmfapi.Tier;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class LogEntryApi {
	// conint ge=0, lt=4294967296
	// Sequence number for this entry.
	// Each entry has a unique sequence number which monotonically increase, until integer overflow causes a wrap around
	private int seq;
	// The importance level of the log entry
	private Tier tier;
	@JsonProperty("unix_millis_time")
	private long unixMillisTime;
	// The text of the log entry
	private String text;

	public LogEntryApi(LogMixin log) {
		this.seq = log.getSeq();
		this.tier = log.getTier();
		this.unixMillisTime = log.getUnixMillisTime();
		this.text = log.getText();
	}
}
