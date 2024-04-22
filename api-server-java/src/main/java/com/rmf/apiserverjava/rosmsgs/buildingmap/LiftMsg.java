package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

public class LiftMsg {
	// name: str = ""  # string
	// levels: List[str] = []  # string
	// doors: List[Door] = []  # rmf_building_map_msgs/Door
	// wall_graph: Graph = Graph()  # rmf_building_map_msgs/Graph
	// ref_x: float = 0  # float32
	// ref_y: float = 0  # float32
	// ref_yaw: float = 0  # float32
	// width: float = 0  # float32
	// depth: float = 0  # float32

	private String name;

	private List<String> levels;

	private List<DoorMsg> doors;

	private GraphMsg wallGraph;

	// float32
	private float refX;

	// float32
	private float refY;

	// float32
	private float refYaw;

	// float32
	private float width;

	// float32
	private float depth;
}
