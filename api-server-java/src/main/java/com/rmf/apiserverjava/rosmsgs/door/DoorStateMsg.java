package com.rmf.apiserverjava.rosmsgs.door;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rmf.apiserverjava.rosmsgs.builtin.TimeMsg;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DoorStateMsg {
	// door_time: Time = Time()  # builtin_interfaces/Time
	// door_name: str = ""  # string
	// current_mode: DoorMode = DoorMode()  # rmf_door_msgs/DoorMode

	@JsonProperty("door_time")
	private TimeMsg doorTime;

	@JsonProperty("door_name")
	private String doorName;

	@JsonProperty("current_mode")
	private DoorModeMsg currentMode;

	@Builder
	public DoorStateMsg(TimeMsg doorTime, String doorName, DoorModeMsg currentMode) {
		this.doorTime = doorTime;
		this.doorName = doorName;
		this.currentMode = currentMode;
	}
}
