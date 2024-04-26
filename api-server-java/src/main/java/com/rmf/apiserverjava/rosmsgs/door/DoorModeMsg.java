package com.rmf.apiserverjava.rosmsgs.door;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DoorModeMsg {
	// value: pydantic.conint(ge=0, le=4294967295) = 0  # uint32

	// uint32
	@JsonProperty("value")
	private long value;

	public DoorModeMsg(long value) {
		this.value = value;
	}
}
