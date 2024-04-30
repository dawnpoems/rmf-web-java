package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.dto.beacons.BeaconStateDto;
import com.rmf.apiserverjava.entity.beacons.BeaconState;
import com.rmf.apiserverjava.repository.BeaconsRepository;
import com.rmf.apiserverjava.rxjava.eventbus.BeaconEvents;
import com.rmf.apiserverjava.service.BeaconsService;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of the BeaconsService
 * */
@Service
@RequiredArgsConstructor
public class BeaconsServiceImpl implements BeaconsService {

	private final BeaconsRepository beaconsRepository;
	private final BeaconEvents beaconEvents;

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
		BeaconState beaconState;

		Optional<BeaconState> beaconStateOptional = beaconsRepository.findById(beaconStateDto.getId());
		if (beaconStateOptional.isPresent()) {
			BeaconState existing = beaconStateOptional.get();
			existing.updateBeaconState(
				beaconStateDto.isOnline() ? 1 : 0,
				beaconStateDto.getCategory(),
				beaconStateDto.isActivated() ? 1 : 0,
				beaconStateDto.getLevel());
			beaconState = existing;
		} else {
			BeaconState newBeaconState = BeaconState.builder()
				.id(beaconStateDto.getId())
				.online(beaconStateDto.isOnline() ? 1 : 0)
				.category(beaconStateDto.getCategory())
				.activated(beaconStateDto.isActivated() ? 1 : 0)
				.level(beaconStateDto.getLevel())
				.build();
			beaconsRepository.save(newBeaconState);
			beaconState = newBeaconState;
		}
		beaconEvents.getBeaconsEvent().onNext(BeaconStateDto.MapStruct.INSTANCE.toDto(beaconState));
		return beaconState;
	}
}
