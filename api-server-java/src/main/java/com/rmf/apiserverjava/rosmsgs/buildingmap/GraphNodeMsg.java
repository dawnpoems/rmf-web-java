package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

public class GraphNodeMsg {
	// x: float = 0  # float32
	// y: float = 0  # float32
	// name: str = ""  # string
	// params: List[Param] = []  # rmf_building_map_msgs/Param

	// float32
	@SuppressWarnings("checkstyle:MemberName")
	private float x;

	// float32
	@SuppressWarnings("checkstyle:MemberName")
	private float y;

	private String name;

	private List<ParamMsg> params;
}
