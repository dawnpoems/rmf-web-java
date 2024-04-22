package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

public class GraphMsg {
	// name: str = ""  # string
	// vertices: List[GraphNode] = []  # rmf_building_map_msgs/GraphNode
	// edges: List[GraphEdge] = []  # rmf_building_map_msgs/GraphEdge
	// params: List[Param] = []  # rmf_building_map_msgs/Param

	private String name;

	private List<GraphNodeMsg> vertices;

	private List<GraphEdgeMsg> edges;

	private List<ParamMsg> params;
}
