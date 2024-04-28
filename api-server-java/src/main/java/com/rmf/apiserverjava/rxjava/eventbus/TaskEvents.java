package com.rmf.apiserverjava.rxjava.eventbus;

import org.springframework.stereotype.Component;

import io.reactivex.rxjava3.subjects.PublishSubject;
import lombok.Getter;

/**
 * TaskEvents.
 *
 * <p>
 *   Task 이벤트를 발행하는 이벤트 버스
 * </p>
 */
@Component
@Getter
public class TaskEvents {
	private final PublishSubject<String> taskStatesEvent;
	private final PublishSubject<String> taskEventLogsEvent;

	public TaskEvents() {
		taskStatesEvent = PublishSubject.create();
		taskEventLogsEvent = PublishSubject.create();
	}
}
