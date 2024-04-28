package com.rmf.apiserverjava.controller.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.ScheduledTaskController;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskRequestDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskPaginationDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskResponseDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskSearchCondition;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.global.exception.custom.BusinessException;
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
}
