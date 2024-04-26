package com.rmf.apiserverjava.controller.impl;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.BeaconsRestController;
import com.rmf.apiserverjava.dto.beacons.BeaconStateDto;
import com.rmf.apiserverjava.entity.beacons.BeaconState;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.service.BeaconsService;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of the BeaconsRestController
 * */
@RestController
@RequestMapping("/beacons")
@RequiredArgsConstructor
public class BeaconsRestControllerImpl implements BeaconsRestController {

	private static final String BEACON_ID_NOT_FOUND = "Beacon with ID %s not found";
	private final BeaconsService beaconsService;

	//get all BeaconsStates by beaconService
	@Override
	@GetMapping("")
	public List<BeaconStateDto> getBeacons() {
		List<BeaconState> beaconStateList = beaconsService.getAll();
		List<BeaconStateDto> BeaconStateDtoList = beaconStateList.stream()
			.map(BeaconStateDto.MapStruct.INSTANCE::toDto).collect(Collectors.toList());
		return BeaconStateDtoList;
	}

	//get BeaconState by beaconId by beaconService
	@Override
	@GetMapping("/{beaconId}")
	public BeaconStateDto getBeacon(@PathVariable String beaconId) {
		BeaconState beaconState = beaconsService.getOrNone(beaconId).orElseThrow(
			(() -> new NotFoundException(String.format(BEACON_ID_NOT_FOUND, beaconId))));
		return BeaconStateDto.MapStruct.INSTANCE.toDto(beaconState);
	}

	//save BeaconState by beaconService
	@Override
	@PostMapping("")
	public ResponseEntity<BeaconStateDto> saveBeaconState(@RequestParam("beacon_id") String beaconId,
		@ModelAttribute BeaconStateDto beaconStateDto) {
		beaconStateDto.setId(beaconId);
		BeaconState created = beaconsService.updateOrCreate(beaconStateDto);
		return ResponseEntity.created(null)
			.body(BeaconStateDto.MapStruct.INSTANCE.toDto(created));
	}
}
