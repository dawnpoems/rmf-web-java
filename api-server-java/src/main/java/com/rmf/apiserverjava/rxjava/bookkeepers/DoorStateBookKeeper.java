package com.rmf.apiserverjava.rxjava.bookkeepers;

import org.springframework.stereotype.Component;

import com.rmf.apiserverjava.entity.doors.DoorState;
import com.rmf.apiserverjava.rxjava.eventbus.RmfEvents;
import com.rmf.apiserverjava.service.DoorService;

import io.reactivex.rxjava3.disposables.Disposable;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DoorStateBookKeeper {

	private final DoorService doorService;

	private final Disposable disposable;

	public DoorStateBookKeeper(RmfEvents rmfEvents, DoorService doorService) {
		this.doorService = doorService;
		disposable = rmfEvents.getDoorStateEvent().subscribe(this::recordDoorState);
	}

	@PreDestroy
	public void destroy() {
		disposable.dispose();
	}

	private void recordDoorState(DoorState doorState) {
		log.info("DoorState replaced: {}", doorState.getId());
		doorService.updateOrCreateDoorState(doorState);
	}
}
