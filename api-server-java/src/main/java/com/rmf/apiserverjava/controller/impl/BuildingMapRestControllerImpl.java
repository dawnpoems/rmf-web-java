package com.rmf.apiserverjava.controller.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.BuildingMapRestController;
import com.rmf.apiserverjava.entity.buildingmaps.BuildingMap;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.global.utils.ObjectMapperUtils;
import com.rmf.apiserverjava.rosmsgs.buildingmap.BuildingMapMsg;
import com.rmf.apiserverjava.service.impl.BuildingMapServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * BuildingMapRestControllerImpl
 *
 * <p>
 *     BuildingMapRestController의 구현체.
 * </p>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/building_map")
public class BuildingMapRestControllerImpl implements BuildingMapRestController {

	private static final String NO_BUILDING_MAP = "No BuildingMap Exist";

	private final BuildingMapServiceImpl buildingMapService;

	/**
	 * getBuildingMap
	 *
	 * <p>
	 *     서비스에 건물 맵의 조회를 요청한다.
	 *     건물 맵이 존재하지 않을 경우 NotFouncExecption을 발생시킨다.
	 * </p>
	 */
	@Override
	@GetMapping()
	public ResponseEntity<BuildingMapMsg> getBuildingMap() {
		BuildingMap buildingMap = buildingMapService.getBuildingMap()
			.orElseThrow(() -> new NotFoundException(NO_BUILDING_MAP));
		return ResponseEntity.ok(buildingMap.getData());
	}
}
