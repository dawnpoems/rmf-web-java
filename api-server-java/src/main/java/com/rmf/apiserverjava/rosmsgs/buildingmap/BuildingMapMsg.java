package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

public class BuildingMapMsg {
	// name: str = ""  # string
	// levels: List[Level] = []  # rmf_building_map_msgs/Level
	// lifts: List[Lift] = []  # rmf_building_map_msgs/Lift

	private String name;

	private List<LevelMsg> levels;

	private List<LiftMsg> lifts;
}
