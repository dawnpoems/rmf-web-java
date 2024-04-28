package com.rmf.apiserverjava.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.entity.tasks.TaskRequest;
import com.rmf.apiserverjava.entity.tasks.TaskState;
import com.rmf.apiserverjava.repository.TaskRequestRepository;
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


	@Override
	public Optional<TaskRequestApi> getTaskRequest(String taskId) {
		return taskRequestRepository.findById(taskId).map(TaskRequest::getRequest);
	}

	// @Override
	// public List<TaskState> getTaskStateList(TaskStatesQueryDto taskStatesQueryDto) {
	// 	return null;
	// }
	//
	@Override
	public Optional<TaskStateApi> getTaskState(String taskId) {
		return taskStateRepository.findById(taskId).map(TaskState::getData);
	}

	// @Override
	// public Optional<TaskEventLog> getTaskLog(TaskLogRequestDto taskLogRequestDto) {
	// 	return Optional.empty();
	// }
}
