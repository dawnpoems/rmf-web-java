package com.rmf.apiserverjava.rosmsgs.buildingmap;

public class AffineImageMsg {
	// name: str = ""  # string
	// x_offset: float = 0  # float32
	// y_offset: float = 0  # float32
	// yaw: float = 0  # float32
	// scale: float = 0  # float32
	// encoding: str = ""  # string
	// data: bytes = bytes()  # uint8

	private String name;

	// float32
	private float xOffset;

	// float32
	private float yOffset;

	// float32
	private float yaw;

	// float32
	private float scale;

	private String encoding;

	// uint8 bytes()
	private short data;
}
