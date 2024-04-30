package com.rmf.apiserverjava.rxjava.eventbus;

import org.springframework.stereotype.Component;

import com.rmf.apiserverjava.entity.buildingmaps.BuildingMap;
import com.rmf.apiserverjava.entity.doors.DoorHealth;
import com.rmf.apiserverjava.entity.doors.DoorState;

import io.reactivex.rxjava3.subjects.BehaviorSubject;
import io.reactivex.rxjava3.subjects.PublishSubject;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

/**
 * RmfEvents.
 *
 * <p>
 *  RMF Core와 연관된 이벤트를 발행하는 이벤트 버스
 * </p>
 */
@Component
@Getter
public class RmfEvents {
	private final PublishSubject<DoorState> doorStateEvent;
	private final PublishSubject<DoorHealth> doorHealthEvent;
	private final PublishSubject<String> liftStatesEvent;
	private final PublishSubject<String> liftHealthEvent;
	private final PublishSubject<String> dispenserStatesEvent;
	private final PublishSubject<String> dispenserHealthEvent;
	private final PublishSubject<String> ingestorStatesEvent;
	private final PublishSubject<String> ingestorHealthEvent;
	private final PublishSubject<String> fleetStatesEvent;
	private final PublishSubject<String> robotHealthEvent;
	private final @NotNull BehaviorSubject<BuildingMap> buildingMapEvent;

	public RmfEvents() {
		doorStateEvent = PublishSubject.create();
		doorHealthEvent = PublishSubject.create();
		liftStatesEvent = PublishSubject.create();
		liftHealthEvent = PublishSubject.create();
		dispenserStatesEvent = PublishSubject.create();
		dispenserHealthEvent = PublishSubject.create();
		ingestorStatesEvent = PublishSubject.create();
		ingestorHealthEvent = PublishSubject.create();
		fleetStatesEvent = PublishSubject.create();
		robotHealthEvent = PublishSubject.create();
		buildingMapEvent = BehaviorSubject.create();
	}
}
