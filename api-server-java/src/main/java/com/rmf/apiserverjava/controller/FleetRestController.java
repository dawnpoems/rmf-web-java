package com.rmf.apiserverjava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.rmfapi.fleet.FleetStateApi;

/**
 * FleetRestController.
 *
 * <p>
 *	Fleet에 대한 REST API 엔드포인트를 정의한다.
 * </p>
 */
public interface FleetRestController {
	ResponseEntity<List<FleetStateApi>> getFleets();

	ResponseEntity<FleetStateApi> getFleetState(String fleetStateName);
}
