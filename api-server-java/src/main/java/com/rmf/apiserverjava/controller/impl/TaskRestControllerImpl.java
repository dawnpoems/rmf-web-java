package com.rmf.apiserverjava.controller.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.TaskRestController;
import com.rmf.apiserverjava.entity.tasks.TaskRequest;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;
import com.rmf.apiserverjava.service.TaskService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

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

	// @Override
	// @GetMapping("")
	// public List<TaskState> queryTaskState(@PathVariable String taskId) {
	// 	return null;
	// }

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
