package com.rmf.apiserverjava.rosmsgs.builtin;

public class TimeMsg {
	// sec: pydantic.conint(ge=-2147483648, le=2147483647) = 0  # int32
	// nanosec: pydantic.conint(ge=0, le=4294967295) = 0  # uint32

	// int32 (ge=-2147483648, le=2147483647)
	private int sec;

	// uint32 (ge=0, le=4294967295)
	private long nanoSec;
}
