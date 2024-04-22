package com.rmf.apiserverjava.rosmsgs.door;

import com.rmf.apiserverjava.rosmsgs.builtin.TimeMsg;

public class DoorStateMsg {
	// door_time: Time = Time()  # builtin_interfaces/Time
	// door_name: str = ""  # string
	// current_mode: DoorMode = DoorMode()  # rmf_door_msgs/DoorMode

	private TimeMsg doorTime;

	private String doorName;

	private DoorModeMsg currentMode;
}
