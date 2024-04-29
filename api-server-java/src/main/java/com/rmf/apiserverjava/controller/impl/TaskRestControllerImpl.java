package com.rmf.apiserverjava.controller.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.TaskRestController;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryRequestDto;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;
import com.rmf.apiserverjava.service.TaskService;

import lombok.RequiredArgsConstructor;

@Controller
@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskRestControllerImpl implements TaskRestController {

	private static final String NOT_FOUND = "Not found";
	private final TaskService taskService;

	@Override
	@GetMapping("/{taskId}/request")
	public ResponseEntity<TaskRequestApi> getTaskRequest(@PathVariable String taskId) {
		TaskRequestApi taskRequestApi = taskService.getTaskRequest(taskId)
			.orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND, taskId)));
		return ResponseEntity.ok(taskRequestApi);
	}

	@Override
	@GetMapping("")
	public List<TaskStateApi> queryTaskState(
		@RequestParam(name = "task_id", required = false) String taskId,
		@RequestParam(name = "assigned_to", required = false) String assignedTo,
		@RequestParam(name = "start_time_between", required = false) String startTimeBetween,
		@RequestParam(name = "finish_time_between", required = false) String finishTimeBetween,
		@ModelAttribute TaskStatesQueryRequestDto taskStatesQueryRequestDto) {
		taskStatesQueryRequestDto.setTaskId(taskId);
		taskStatesQueryRequestDto.setAssignedTo(assignedTo);
		taskStatesQueryRequestDto.setStartTimeBetween(startTimeBetween);
		taskStatesQueryRequestDto.setFinishTimeBetween(finishTimeBetween);
		return taskService.getTaskStateList(taskStatesQueryRequestDto);
	}

	@Override
	@GetMapping("/{taskId}/state")
	public ResponseEntity<TaskStateApi> getTaskState(@PathVariable String taskId) {
		TaskStateApi taskStateApi = taskService.getTaskState(taskId)
			.orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND, taskId)));
		return ResponseEntity.ok(taskStateApi);
	}

	// @Override
	// @GetMapping("/{task_id}/log")
	// public ResponseEntity<TaskEventLog> getTaskLog(@PathVariable String taskId) {
	// 	return null;
	// }
}
