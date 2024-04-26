package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.dto.beacons.BeaconStateDto;
import com.rmf.apiserverjava.entity.beacons.BeaconState;
import com.rmf.apiserverjava.repository.BeaconsRepository;
import com.rmf.apiserverjava.service.BeaconsService;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of the BeaconsService
 * */
@Service
@RequiredArgsConstructor
public class BeaconsServiceImpl implements BeaconsService {

	private final BeaconsRepository beaconsRepository;

	// get all beacon states by calling the repository
	@Override
	public List<BeaconState> getAll() {
		List<BeaconState> all = beaconsRepository.findAll();
		return all;
	}

	// get all states by beacon_id by calling the repository
	@Override
	public Optional<BeaconState> getOrNone(String beaconId) {
		return beaconsRepository.findById(beaconId);
	}

	// find beacon state by id and update it, otherwise save new one
	@Override
	@Transactional
	public BeaconState updateOrCreate(BeaconStateDto beaconStateDto) {
		BeaconState beaconState = beaconsRepository.findById(beaconStateDto.getId()).orElse(null);
		if (beaconState != null) {
			beaconState.updateBeaconState(
				beaconStateDto.isOnline() ? 1 : 0,
				beaconStateDto.getCategory(),
				beaconStateDto.isActivated() ? 1 : 0,
				beaconStateDto.getLevel()
			);
		} else {
			beaconState = BeaconState.builder()
				.id(beaconStateDto.getId())
				.online(beaconStateDto.isOnline() ? 1 : 0)
				.category(beaconStateDto.getCategory())
				.activated(beaconStateDto.isActivated() ? 1 : 0)
				.level(beaconStateDto.getLevel())
				.build();
			beaconsRepository.save(beaconState);
		}
		return beaconState;
	}
}
