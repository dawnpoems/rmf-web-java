package com.rmf.apiserverjava.controller.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.FleetRestController;
import com.rmf.apiserverjava.dto.fleets.GetFleetLogsDto;
import com.rmf.apiserverjava.dto.time.TimeRangeDto;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.global.parser.LogBetweenParser;
import com.rmf.apiserverjava.rmfapi.fleet.FleetLogApi;
import com.rmf.apiserverjava.rmfapi.fleet.FleetStateApi;
import com.rmf.apiserverjava.service.FleetService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * FleetRestControllerImpl.
 *
 * <p>
 *	FleetRestController의 구현체.
 * </p>
 */
@Tag(name = "Fleets")
@RestController
@RequestMapping("/fleets")
@RequiredArgsConstructor
public class FleetRestControllerImpl implements FleetRestController {
	public static final String FLEET_WITH_NAME_NOT_FOUND = "FleetState with ID %s not found";
	public static final String LOG_NOT_FOUND = "FleetLog with ID %s not found";
	public static final String DEFAULT_LOG_BETWEEN = "-60000";
	private final FleetService fleetService;
	private final LogBetweenParser logBetweenParser;

	/**
	 * 모든 FleetState를 조회한다.
	 */
	@Override
	@GetMapping
	public ResponseEntity<List<FleetStateApi>> getFleets() {
		return ResponseEntity.ok(fleetService.getAllFleets());
	}

	/**
	 * PK에 해당하는 FleetState를 조회하며, 존재하지 않으면 NotFoundException을 발생시킨다.
	 */
	@Override
	@GetMapping("/{fleetStateName}/state")
	public ResponseEntity<FleetStateApi> getFleetState(@PathVariable String fleetStateName) {
		FleetStateApi fleetStateApi = fleetService.getFleetState(fleetStateName)
			.orElseThrow(() -> new NotFoundException(String.format(FLEET_WITH_NAME_NOT_FOUND, fleetStateName)));
		return ResponseEntity.ok(fleetStateApi);
	}

	/**
	 * FleetLog에 PK에 해당하는 FleetState의 로그를 between 조건에 따라 조회하며, 존재하지 않으면 NotFoundException을 발생시킨다.
	 */
	@Override
	@GetMapping("/{fleetLogName}/log")
	public ResponseEntity<FleetLogApi> getFleetLog(
		@PathVariable String fleetLogName,
		@RequestParam(required = false, defaultValue = DEFAULT_LOG_BETWEEN) String between) {
		TimeRangeDto range = logBetweenParser.parseBetween(between);
		GetFleetLogsDto LogDto = GetFleetLogsDto.builder().timeRange(range).fleetStateName(fleetLogName).build();
		FleetLogApi fleetLogApi = fleetService.getFleetLog(LogDto)
			.orElseThrow(() -> new NotFoundException(String.format(LOG_NOT_FOUND, fleetLogName)));
		return ResponseEntity.ok(fleetLogApi);
	}
}
