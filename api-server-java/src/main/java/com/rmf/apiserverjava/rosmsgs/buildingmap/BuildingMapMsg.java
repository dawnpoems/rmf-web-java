package com.rmf.apiserverjava.rosmsgs.buildingmap;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BuildingMapMsg {
	// name: str = ""  # string
	// levels: List[Level] = []  # rmf_building_map_msgs/Level
	// lifts: List[Lift] = []  # rmf_building_map_msgs/Lift

	@JsonProperty("name")
	private String name;

	@JsonProperty("levels")
	private List<LevelMsg> levels;

	@JsonProperty("lifts")
	private List<LiftMsg> lifts;

	@Builder
	public BuildingMapMsg(String name, List<LevelMsg> levels, List<LiftMsg> lifts) {
		this.name = name;
		this.levels = levels;
		this.lifts = lifts;
	}
}
