package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryDto;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryRequestDto;
import com.rmf.apiserverjava.dto.time.TimeRangeDto;
import com.rmf.apiserverjava.entity.tasks.TaskRequest;
import com.rmf.apiserverjava.entity.tasks.TaskState;
import com.rmf.apiserverjava.global.parser.LogBetweenParser;
import com.rmf.apiserverjava.repository.TaskRequestRepository;
import com.rmf.apiserverjava.repository.TaskStateQueryRepository;
import com.rmf.apiserverjava.repository.TaskStateRepository;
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

	// @Override
	// public Optional<TaskEventLog> getTaskLog(TaskLogRequestDto taskLogRequestDto) {
	// 	return Optional.empty();
	// }

	@Override
	public void postDispatchTask(TaskRequestApi taskRequest) {
		// TODO: Implement this method
	}
}
