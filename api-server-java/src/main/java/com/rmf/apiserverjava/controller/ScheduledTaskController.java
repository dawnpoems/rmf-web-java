package com.rmf.apiserverjava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskRequestDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskPaginationDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskResponseDto;

/**
 * ScheduledTaskController
 *
 * <p>
 *
 * </p>
 */
public interface ScheduledTaskController {

	/**
	 * getScheduledTasks
	 */
	List<ScheduledTaskResponseDto> getScheduledTasks(ScheduledTaskPaginationDto scheduledTaskRequest);

	ResponseEntity<ScheduledTaskResponseDto> postScheduledTask(
		CreateScheduledTaskRequestDto createScheduledTaskRequestDto);
}
