package com.rmf.apiserverjava.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.dto.tasks.TaskLogRequestDto;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryDto;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryRequestDto;
import com.rmf.apiserverjava.entity.tasks.TaskEventLog;
import com.rmf.apiserverjava.entity.tasks.TaskEventLogPhases;
import com.rmf.apiserverjava.entity.tasks.TaskEventLogPhasesEvents;
import com.rmf.apiserverjava.entity.tasks.TaskEventLogPhasesLog;
import com.rmf.apiserverjava.entity.tasks.TaskRequest;
import com.rmf.apiserverjava.entity.tasks.TaskState;
import com.rmf.apiserverjava.global.parser.LogBetweenParser;
import com.rmf.apiserverjava.repository.TaskEventLogLogRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesEventsRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesLogRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesRepository;
import com.rmf.apiserverjava.repository.TaskEventLogRepository;
import com.rmf.apiserverjava.repository.TaskRequestRepository;
import com.rmf.apiserverjava.repository.TaskStateQueryRepository;
import com.rmf.apiserverjava.repository.TaskStateRepository;
import com.rmf.apiserverjava.rmfapi.tasks.PhasesApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskEventLogApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;
import com.rmf.apiserverjava.service.TaskService;

import lombok.RequiredArgsConstructor;

/**
 * TaskService 인터페이스를 구현한다.
 * */
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

	private final TaskRequestRepository taskRequestRepository;
	private final TaskStateRepository taskStateRepository;
	private final TaskEventLogRepository logRepository;
	private final TaskEventLogLogRepository logLogRepository;
	private final TaskEventLogPhasesRepository logPhasesRepository;
	private final TaskEventLogPhasesLogRepository logPhasesLogRepository;
	private final TaskEventLogPhasesEventsRepository logPhasesEventsRepository;
	private final TaskStateQueryRepository taskStateQueryRepository;
	private final LogBetweenParser logBetweenParser;

	/*
	 * TaskId를 기준으로 TaskRequest를 조회, TaskRequestApi로 변환하여 반환한다.
	 * */
	@Override
	public Optional<TaskRequestApi> getTaskRequest(String taskId) {
		return taskRequestRepository.findById(taskId).map(TaskRequest::getRequest);
	}

	/*
	 * TaskStateQueryRequestDto를 기준으로 TaskStatesQueryDto를 생성하여
	 * TaskState의 목록을 조회, TaskStateApi로 변환하여 반환한다.
	 * */
	@Override
	public List<TaskStateApi> getTaskStateList(TaskStatesQueryRequestDto taskStatesQueryRequestDto) {
		TaskStatesQueryDto.TaskStatesQueryDtoBuilder builder = TaskStatesQueryDto.builder();
		if (taskStatesQueryRequestDto.getTaskId() != null) {
			builder.taskId(List.of(taskStatesQueryRequestDto.getTaskId().split(",")));
		}
		if (taskStatesQueryRequestDto.getCategory() != null) {
			builder.category(List.of(taskStatesQueryRequestDto.getCategory().split(",")));
		}
		if (taskStatesQueryRequestDto.getAssignedTo() != null) {
			builder.assignedTo(List.of(taskStatesQueryRequestDto.getAssignedTo().split(",")));
		}
		if (taskStatesQueryRequestDto.getStartTimeBetween() != null) {
			builder.startTimeBetween(logBetweenParser.parseBetween(taskStatesQueryRequestDto.getStartTimeBetween()));
		}
		if (taskStatesQueryRequestDto.getFinishTimeBetween() != null) {
			builder.finishTimeBetween(logBetweenParser.parseBetween(taskStatesQueryRequestDto.getFinishTimeBetween()));
		}
		if (taskStatesQueryRequestDto.getStatus() != null) {
			builder.status(List.of(taskStatesQueryRequestDto.getStatus().split(",")));
		}
		TaskStatesQueryDto statesQueryDto = builder.build();
		return taskStateQueryRepository.findAllTaskStateByQuery(statesQueryDto)
			.stream().map(TaskState::getData).toList();
	}

	@Override
	public Optional<TaskStateApi> getTaskState(String taskId) {
		return taskStateRepository.findById(taskId).map(TaskState::getData);
	}

	/*
	 * task_id에 해당하는 데이터가 없으면 Optional.empty()를 반환한다.
	 * 존재할 경우 TaskEventLogApi 객체를 반환한다.
	 * */
	@Override
	public Optional<TaskEventLogApi> getTaskLog(TaskLogRequestDto taskLogRequestDto) {
		String id = taskLogRequestDto.getTaskId();
		long start = taskLogRequestDto.getTimeRange().getStartTimeMillis();
		long end = taskLogRequestDto.getTimeRange().getEndTimeMillis();

		Optional<TaskEventLog> taskEventLogOptional = logRepository.findByIdFetchPhases(id);
		if (taskEventLogOptional.isEmpty()) {
			return Optional.empty();
		}
		TaskEventLogApi.TaskEventLogApiBuilder logApiBuilder = TaskEventLogApi.builder();
		TaskEventLog taskEventLog = taskEventLogOptional.get();
		logApiBuilder.taskEventLog(taskEventLog);
		logApiBuilder.log(logLogRepository.findTaskEventLogLogByIdAndTimeRangeFetch(id, start, end));
		Map<String, PhasesApi> phasesApiMap = new HashMap<>();
		List<TaskEventLogPhases> Phases = logPhasesRepository.findByIdFetchEvents(taskEventLog.getTaskId());
		for (TaskEventLogPhases phase : Phases) {
			PhasesApi.PhasesApiBuilder phasesApiBuilder = PhasesApi.builder();
			List<TaskEventLogPhasesLog> phasesLogs
				= logPhasesLogRepository.findLogPhasesLogByLogPhasesIdAndTimeRangeFetch(phase.getId(), start,
				end);
			List<TaskEventLogPhasesEvents> phasesEvents
				= logPhasesEventsRepository.findLogPhasesEventsLogByLogPhasesIdAndTimeRangeFetch(
				phase.getId(), start, end);

			phasesApiBuilder.phases(phase);
			phasesApiBuilder.log(phasesLogs);
			phasesApiBuilder.events(phasesEvents);
			phasesApiMap.put(phase.getPhase(), phasesApiBuilder.build());
		}
		logApiBuilder.phases(phasesApiMap);
		TaskEventLogApi logApi = logApiBuilder.build();
		return Optional.of(logApi);
	}

	@Override
	public void postDispatchTask(TaskRequestApi taskRequest) {
		// TODO: Implement this method
	}
}
