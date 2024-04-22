package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

public class GraphEdgeMsg {
	// v1_idx: pydantic.conint(ge=0, le=4294967295) = 0  # uint32
	// v2_idx: pydantic.conint(ge=0, le=4294967295) = 0  # uint32
	// params: List[Param] = []  # rmf_building_map_msgs/Param
	// edge_type: pydantic.conint(ge=0, le=255) = 0  # uint8

	// uint32 (ge=0, le=4294967295)
	private long v1Index;

	// uint32 (ge=0, le=4294967295)
	private long v2Index;

	private List<ParamMsg> params;

	// uint8 (ge=0, le=255)
	private short edgeType;
}
