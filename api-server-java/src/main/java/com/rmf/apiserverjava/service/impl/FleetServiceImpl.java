package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.entity.fleets.FleetState;
import com.rmf.apiserverjava.repository.FleetStateRepository;
import com.rmf.apiserverjava.rmfapi.fleet.FleetStateApi;
import com.rmf.apiserverjava.service.FleetService;

import lombok.RequiredArgsConstructor;

/**
 * FleetServiceImpl.
 *
 * <p>
 *	FleetService의 구현체.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class FleetServiceImpl implements FleetService {
	private final FleetStateRepository fleetStateRepository;
	@Override
	public List<FleetStateApi> getAllFleets() {
		return fleetStateRepository.findAll().stream().map(FleetState::getData).toList();
	}

	@Override
	public Optional<FleetStateApi> getFleetState(String fleetStateName) {
		return fleetStateRepository.findById(fleetStateName).map(FleetState::getData);
	}
}
