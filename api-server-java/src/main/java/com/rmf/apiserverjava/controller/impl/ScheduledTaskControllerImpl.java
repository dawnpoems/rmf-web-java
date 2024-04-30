package com.rmf.apiserverjava.controller.impl;

import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.ScheduledTaskController;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskRequestDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskPaginationDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskResponseDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskSearchCondition;
import com.rmf.apiserverjava.dto.scheduledtasks.UpdateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.UpdateScheduledTaskRequestDto;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.global.exception.custom.BusinessException;
import com.rmf.apiserverjava.global.exception.custom.DateTimeParseException;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.service.ScheduledTaskService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * ScheduledTaskControllerImpl
 *
 * <p>
 *     ScheduledTaskController의 구현체
 * </p>
 */
@Slf4j
@RestController
@RequestMapping("/scheduled_tasks")
@RequiredArgsConstructor
public class ScheduledTaskControllerImpl implements ScheduledTaskController {

	public static final String CREATE_SCHEDULED_FAILED = "Failed to create ScheduledTask ";

	public static final String SCHEDULED_TASK_NOT_FOUND = "ScheduledTask not found";

	public static final String INVALID_ISO_FORMAT = "올바른 ISO-8601 날짜 형식이 아닙니다: ";

	private final ScheduledTaskService scheduledTaskService;

	/**
	 * getScheduledTasks
	 *
	 * <p>
	 *
	 * </p>
	 */
	@Override
	@GetMapping
	public List<ScheduledTaskResponseDto> getScheduledTasks(
		@ModelAttribute ScheduledTaskPaginationDto scheduledTaskPaginationDto) {
		ScheduledTaskSearchCondition condition = ScheduledTaskSearchCondition.MapStruct.INSTANCE
			.toDto(scheduledTaskPaginationDto);
		return scheduledTaskService.getScheduledTasks(condition)
			.stream()
			.map(ScheduledTaskResponseDto.MapStruct.INSTANCE::toDto)
			.toList();
	}

	@Override
	@PostMapping
	public ResponseEntity<ScheduledTaskResponseDto> postScheduledTask(
		@RequestBody CreateScheduledTaskRequestDto createScheduledTaskRequestDto) {
		CreateScheduledTaskDto createScheduledTaskDto = CreateScheduledTaskDto.MapStruct.INSTANCE
			.toDto(createScheduledTaskRequestDto);
		User user = User.builder().username("stub").isAdmin(true).build();    // TODO: 쿠키에서 사용자 정보 추출
		ScheduledTask scheduledTask = scheduledTaskService.postScheduledTask(createScheduledTaskDto, user)
			.orElseThrow(() -> new BusinessException(CREATE_SCHEDULED_FAILED));
		return ResponseEntity.ok(ScheduledTaskResponseDto.MapStruct.INSTANCE.toDto(scheduledTask));
	}

	/**
	 * getScheduledTask
	 *
	 * <p>
	 *     task_id에 해당하는 ScheduledTask를 반환합니다.
	 * </p>
	 */
	@Override
	@GetMapping("/{task_id}")
	public ResponseEntity<ScheduledTaskResponseDto> getScheduledTask(@PathVariable("task_id") int scheduledTaskId) {
		ScheduledTask scheduledTask = scheduledTaskService.getScheduledTask(scheduledTaskId)
			.orElseThrow(() -> new NotFoundException(SCHEDULED_TASK_NOT_FOUND));
		return ResponseEntity.ok(ScheduledTaskResponseDto.MapStruct.INSTANCE.toDto(scheduledTask));
	}

	/**
	 * deleteScheduledTask
	 *
	 * <p>
	 *     task_id에 해당하는 ScheduledTask를 삭제합니다.
	 * </p>
	 */
	@Override
	@DeleteMapping("/{task_id}")
	public ResponseEntity<String> deleteScheduledTask(@PathVariable("task_id") int scheduledTaskId) {
		scheduledTaskService.deleteScheduledTask(scheduledTaskId);
		return ResponseEntity.ok("success");
	}

	/**
	 * updateScheduledTask
	 *
	 * <p>
	 *     task_id에 해당하는 ScheduledTask를 업데이트합니다.
	 * </p>
	 */
	@Override
	@PostMapping("/{task_id}/update")
	public ResponseEntity<ScheduledTaskResponseDto> updateScheduledTask(@PathVariable("task_id") int scheduledTaskId,
		@RequestParam("except_date") String exceptDate,
		@RequestBody UpdateScheduledTaskRequestDto updateScheduledTaskRequestDto) {
		if (isNotIsoFormat(exceptDate)) {
			throw new DateTimeParseException(INVALID_ISO_FORMAT + exceptDate);
		}
		UpdateScheduledTaskDto updateScheduledTaskDto = UpdateScheduledTaskDto.MapStruct.INSTANCE
			.toDto(updateScheduledTaskRequestDto);
		ScheduledTask scheduledTask = scheduledTaskService.updateScheduledTask(
				scheduledTaskId, exceptDate, updateScheduledTaskDto)
			.orElseThrow(() -> new NotFoundException(SCHEDULED_TASK_NOT_FOUND));
		return ResponseEntity.ok(ScheduledTaskResponseDto.MapStruct.INSTANCE.toDto(scheduledTask));
	}

	/**
	 * clearScheduledTaskEvent
	 *
	 * <p>
	 *     scheduledTaskService를 호출하여 task_id에 해당하는 ScheduledTask의 스케줄을 삭제하고,
	 *     eventDate를 exceptDates에 추가하여 스케줄링을 다시 등록합니다.
	 *     eventDate는 ISO 8601 형식의 날짜 문자열입니다.
	 * </p>
	 */
	@Override
	@PutMapping("/{task_id}/clear")
	public ResponseEntity<String> clearScheduledTaskEvent(@PathVariable("task_id") int scheduledTaskId,
		@RequestParam("event_date") String eventDate) {
		if (isNotIsoFormat(eventDate)) {
			throw new DateTimeParseException(INVALID_ISO_FORMAT + eventDate);
		}
		scheduledTaskService.clearScheduledTaskEvent(scheduledTaskId, eventDate);
		return ResponseEntity.ok("success");
	}

	private boolean isNotIsoFormat(String format) {
		try {
			DateTimeFormatter.ISO_DATE.parse(format);
			return false;
		} catch (DateTimeException e) {
			return true;
		}
	}
}
