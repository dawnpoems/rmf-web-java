package com.rmf.apiserverjava.controller.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.FleetRestController;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.rmfapi.fleet.FleetStateApi;
import com.rmf.apiserverjava.service.FleetService;

import lombok.RequiredArgsConstructor;

/**
 * FleetRestControllerImpl.
 *
 * <p>
 *	FleetRestController의 구현체.
 * </p>
 */
@RestController
@RequestMapping("/fleets")
@RequiredArgsConstructor
public class FleetRestControllerImpl implements FleetRestController {
	public static final String FLEET_WITH_NAME_NOT_FOUND = "FleetState with ID %s not found";
	private final FleetService fleetService;

	@Override
	@GetMapping
	public ResponseEntity<List<FleetStateApi>> getFleets() {
		return ResponseEntity.ok(fleetService.getAllFleets());
	}

	@Override
	@GetMapping("/{fleetStateName}/state")
	public ResponseEntity<FleetStateApi> getFleetState(@PathVariable String fleetStateName) {
		FleetStateApi fleetStateApi = fleetService.getFleetState(fleetStateName)
			.orElseThrow(() -> new NotFoundException(String.format(FLEET_WITH_NAME_NOT_FOUND, fleetStateName)));
		return ResponseEntity.ok(fleetStateApi);
	}
}
