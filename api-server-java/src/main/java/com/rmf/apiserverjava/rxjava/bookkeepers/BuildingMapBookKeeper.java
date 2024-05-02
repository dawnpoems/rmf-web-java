package com.rmf.apiserverjava.rxjava.bookkeepers;

import org.springframework.stereotype.Component;

import com.rmf.apiserverjava.entity.buildingmaps.BuildingMap;
import com.rmf.apiserverjava.rxjava.eventbus.RmfEvents;
import com.rmf.apiserverjava.service.BuildingMapService;

import io.reactivex.rxjava3.disposables.Disposable;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class BuildingMapBookKeeper {

	private final BuildingMapService buildingMapService;

	private final Disposable disposable;

	public BuildingMapBookKeeper(RmfEvents rmfEvents, BuildingMapService buildingMapService) {
		this.buildingMapService = buildingMapService;
		disposable = rmfEvents.getBuildingMapEvent().subscribe(this::recordBuildingMap);
	}

	@PreDestroy
	public void destroy() {
		disposable.dispose();
	}

	private void recordBuildingMap(BuildingMap buildingMap) {
		log.info("Building Map replaced: {}", buildingMap.getId());
		buildingMapService.updateOrCreate(buildingMap);
	}
}
