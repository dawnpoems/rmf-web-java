package com.rmf.apiserverjava.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.entity.buildingmaps.BuildingMap;
import com.rmf.apiserverjava.repository.BuildingMapRepository;
import com.rmf.apiserverjava.service.BuildingMapService;

import lombok.RequiredArgsConstructor;

/**
 * BuildingMapServiceImpl
 *
 * <p>
 *     BuildingMapService의 구현체.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class BuildingMapServiceImpl implements BuildingMapService {

	private final BuildingMapRepository buildingMapRepository;

	/**
	 * getBuildingMap
	 *
	 * <p>
	 *     건물 맵을 전체 조회하여 첫 번째 값을 반환한다.
	 * </p>
	 */
	@Override
	public Optional<BuildingMap> getBuildingMap() {
		return buildingMapRepository.findAll().stream().findFirst();
	}
}
