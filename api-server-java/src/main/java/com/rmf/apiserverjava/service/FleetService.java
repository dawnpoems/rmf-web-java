package com.rmf.apiserverjava.service;

import java.util.List;
import java.util.Optional;

import com.rmf.apiserverjava.rmfapi.fleet.FleetStateApi;

/**
 * FleetService.
 *
 * <p>
 *	Fleet에 대한 비즈니스 로직을 정의한다.
 * </p>
 */
public interface FleetService {
	List<FleetStateApi> getAllFleets();

	Optional<FleetStateApi> getFleetState(String fleetStateName);
}
