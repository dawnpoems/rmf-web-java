package com.rmf.apiserverjava.service;

import java.util.List;
import java.util.Optional;

import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryRequestDto;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;

/**
 * Task와 관련된 비즈니스 로직을 정의한다.
 * */
public interface TaskService {

	/*
	 * TaskId를 기준으로 TaskRequest를 조회한다.
	 * */
	public Optional<TaskRequestApi> getTaskRequest(String taskId);

	/*
	* 쿼리파라미터를 기준으로 TaskState의 목록을 조회한다.
	* */
	public List<TaskStateApi> getTaskStateList(TaskStatesQueryRequestDto taskStatesQueryRequestDto);

	/*
	* TaskId를 기준으로 TaskState를 조회한다.
	* */
	public Optional<TaskStateApi> getTaskState(String taskId);
	//
	// public Optional<TaskEventLog> getTaskLog(TaskLogRequestDto taskLogRequestDto);

	void postDispatchTask(TaskRequestApi taskRequest);
}
