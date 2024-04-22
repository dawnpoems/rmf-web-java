package com.rmf.apiserverjava.rosmsgs.buildingmap;

public class ParamMsg {
	// name: str = ""  # string
	// type: pydantic.conint(ge=0, le=4294967295) = 0  # uint32
	// value_int: pydantic.conint(ge=-2147483648, le=2147483647) = 0  # int32
	// value_float: float = 0  # float32
	// value_string: str = ""  # string
	// value_bool: bool = False  # bool

	private String name;

	// uint32 (ge=0, le=4294967295)
	private long type;

	// int32 (ge=-2147483648, le=2147483647)
	private int valueInt;

	// float32
	private float valueFloat;

	private String valueString;

	private boolean valueBool;
}
