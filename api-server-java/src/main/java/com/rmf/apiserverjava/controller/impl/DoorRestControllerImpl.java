package com.rmf.apiserverjava.controller.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.DoorRestController;
import com.rmf.apiserverjava.dto.health.HealthResponseDto;
import com.rmf.apiserverjava.entity.doors.DoorHealth;
import com.rmf.apiserverjava.entity.doors.DoorState;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.rosmsgs.door.DoorStateMsg;
import com.rmf.apiserverjava.service.DoorService;

import lombok.RequiredArgsConstructor;

/**
 * DoorRestControllerImpl
 *
 * <p>
 *     DoorRestController의 구현체.
 * </p>
 */
@RestController
@RequestMapping("/doors")
@RequiredArgsConstructor
public class DoorRestControllerImpl implements DoorRestController {

	private static final String DOOR_WITH_ID_NOT_FOUND = "Door with ID %s not found";

	private final DoorService doorService;

	/**
	 * getDoors
	 *
	 * <p>
	 *     서비스에 DoorState의 전체 조회를 요청한다.
	 * </p>
	 */
	@Override
	@GetMapping()
	public ResponseEntity<List<DoorStateMsg>> getDoorStates() {
		List<DoorState> doorStates = doorService.getDoorStates();
		List<DoorStateMsg> doorStateMsgs = doorStates.stream().map(DoorState::getData).toList();
		return ResponseEntity.ok(doorStateMsgs);
	}

	/**
	 * getDoorState
	 *
	 * <p>
	 *     서비스에 DoorState의 조회를 요청한다. DoorState가 존재하지 않을 경우 NotFoundException을 발생시킨다.
	 * </p>
	 */
	@Override
	@GetMapping("/{doorName}/state")
	public ResponseEntity<DoorStateMsg> getDoorState(@PathVariable String doorName) {
		DoorState doorState = doorService.getDoorState(doorName)
			.orElseThrow(() -> new NotFoundException(String.format(DOOR_WITH_ID_NOT_FOUND, doorName)));
		return ResponseEntity.ok(doorState.getData());
	}

	/**
	 * getDoorHealth
	 *
	 * <p>
	 *     서비스에 DoorHealth의 조회를 요청한다. DoorHealth가 존재하지 않을 경우 NotFoundException을 발생시킨다.
	 * </p>
	 */
	@Override
	@GetMapping("/{doorName}/health")
	public ResponseEntity<HealthResponseDto> getDoorHealth(@PathVariable String doorName) {
		DoorHealth doorHealth = doorService.getDoorHealth(doorName)
			.orElseThrow(() -> new NotFoundException(String.format(DOOR_WITH_ID_NOT_FOUND, doorName)));
		return ResponseEntity.ok(HealthResponseDto.MapStruct.INSTANCE.toDto(doorHealth));
	}
}
