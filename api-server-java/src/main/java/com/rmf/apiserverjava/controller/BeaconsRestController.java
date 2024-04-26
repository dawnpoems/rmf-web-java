package com.rmf.apiserverjava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.dto.beacons.BeaconStateDto;
import com.rmf.apiserverjava.entity.beacons.BeaconState;

/**
 * Rest controller for beacons
 * */
public interface BeaconsRestController {

	// get all beacon states endpoint(get : /beacons)
	public List<BeaconStateDto> getBeacons();

	// get all states by beacon_id endpoint(get : /beacons/{beaconId})
	public BeaconStateDto getBeacon(String beaconId);

	// save beacon state endpoint(post : /beacons)
	public ResponseEntity<BeaconStateDto> saveBeaconState(String beaconId, BeaconStateDto beaconStateDto);
}
