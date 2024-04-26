package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.entity.doors.DoorHealth;
import com.rmf.apiserverjava.entity.doors.DoorState;
import com.rmf.apiserverjava.repository.DoorHealthRepository;
import com.rmf.apiserverjava.repository.DoorStateRepository;
import com.rmf.apiserverjava.service.DoorService;

import lombok.RequiredArgsConstructor;

/**
 * DoorServiceImpl
 *
 * <p>
 *     DoorService의 구현체
 * </p>
 */
@Service
@RequiredArgsConstructor
public class DoorServiceImpl implements DoorService {

	private final DoorStateRepository doorStateRepository;

	private final DoorHealthRepository doorHealthRepository;

	/**
	 * repository에 DoorState 전체 조회를 요청한다.
	 */
	@Override
	public List<DoorState> getDoorStates() {
		return doorStateRepository.findAll();
	}

	/**
	 * repository에 DoorState 단일 조회를 요청한다.
	 */
	@Override
	public Optional<DoorState> getDoorState(String doorName) {
		return doorStateRepository.findById(doorName);
	}

	/**
	 * repository에 DoorHealth 단일 조회를 요청한다.
	 */
	@Override
	public Optional<DoorHealth> getDoorHealth(String doorName) {
		return doorHealthRepository.findById(doorName);
	}
}
