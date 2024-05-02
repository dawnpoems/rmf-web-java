package com.rmf.apiserverjava.rxjava.bookkeepers;

import org.springframework.stereotype.Component;

import com.rmf.apiserverjava.entity.doors.DoorHealth;
import com.rmf.apiserverjava.rxjava.eventbus.RmfEvents;
import com.rmf.apiserverjava.service.DoorService;

import io.reactivex.rxjava3.disposables.Disposable;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DoorHealthBookKeeper {

	private final DoorService doorService;

	private final Disposable disposable;

	public DoorHealthBookKeeper(RmfEvents rmfEvents, DoorService doorService) {
		this.doorService = doorService;
		disposable = rmfEvents.getDoorHealthEvent().subscribe(this::recordDoorHealth);
	}

	@PreDestroy
	public void destroy() {
		disposable.dispose();
	}

	private void recordDoorHealth(DoorHealth doorHealth) {
		log.info("DoorHealth replaced: {}", doorHealth.getId());
		doorService.updateOrCreateDoorHealth(doorHealth);
	}
}
