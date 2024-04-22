package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

public class LevelMsg {
	// name: str = ""  # string
	// elevation: float = 0  # float32
	// images: List[AffineImage] = []  # rmf_building_map_msgs/AffineImage
	// places: List[Place] = []  # rmf_building_map_msgs/Place
	// doors: List[Door] = []  # rmf_building_map_msgs/Door
	// nav_graphs: List[Graph] = []  # rmf_building_map_msgs/Graph
	// wall_graph: Graph = Graph()  # rmf_building_map_msgs/Graph

	private String name;

	private float elevation;

	private List<AffineImageMsg> images;

	private List<PlaceMsg> places;

	private List<DoorMsg> doors;

	private List<GraphMsg> navGraphs;

	private GraphMsg wallGraph;
}
