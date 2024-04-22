package com.rmf.apiserverjava.rosmsgs.buildingmap;

public class DoorMsg {
	// name: str = ""  # string
	// v1_x: float = 0  # float32
	// v1_y: float = 0  # float32
	// v2_x: float = 0  # float32
	// v2_y: float = 0  # float32
	// door_type: pydantic.conint(ge=0, le=255) = 0  # uint8
	// motion_range: float = 0  # float32
	// motion_direction: pydantic.conint(ge=-2147483648, le=2147483647) = 0  # int32

	private String name;

	// float32
	private float v1X;

	// float32
	private float v1Y;

	// float32
	private float v2X;

	// float32
	private float v2Y;

	// uint8 (ge=0, le=255)
	private short doorType;

	// float32
	private float motionRange;

	// int32 (ge=-2147483648, le=2147483647)
	private int motionDirection;
}
