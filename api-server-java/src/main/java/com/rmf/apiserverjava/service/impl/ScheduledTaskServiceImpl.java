package com.rmf.apiserverjava.service.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskScheduleRequestDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskSearchCondition;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.repository.ScheduledTaskRepository;
import com.rmf.apiserverjava.repository.ScheduledTaskScheduleRepository;
import com.rmf.apiserverjava.service.ScheduledTaskService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * ScheduledTaskServiceImpl
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ScheduledTaskServiceImpl implements ScheduledTaskService {

	private static final String SCHEDULED_TASK_POST_FAILED = "Failed to save ScheduledTask: {}";

	private final ScheduledTaskRepository scheduledTaskRepository;

	private final ScheduledTaskScheduleRepository scheduledTaskScheduleRepository;

	/**
	 * getScheduledTasks
	 */
	@Override
	public List<ScheduledTask> getScheduledTasks(ScheduledTaskSearchCondition condition) {
		return scheduledTaskRepository.searchStartBeforeUntilAfter(condition);
	}

	@Override
	@Transactional
	public Optional<ScheduledTask> postScheduledTask(CreateScheduledTaskDto createScheduledTaskDto, User user) {
		ScheduledTask newScheduledTask = CreateScheduledTaskDto.MapStruct.INSTANCE
			.toEntity(createScheduledTaskDto, user);
		for (ScheduledTaskSchedule schedule : newScheduledTask.getSchedules()) {
			schedule.setScheduledTaskWith(newScheduledTask);
		}
		try {
			ScheduledTask savedScheduledTask = scheduledTaskRepository.save(newScheduledTask);
			scheduledTaskScheduleRepository.saveAll(savedScheduledTask.getSchedules());
			scheduleTask(savedScheduledTask);
			return Optional.of(savedScheduledTask);
		} catch (Exception e) {
			log.error(SCHEDULED_TASK_POST_FAILED, newScheduledTask);
			log.error("{}", e.getMessage());
			return Optional.empty();
		}
	}

	@Override
	public void scheduleTask(ScheduledTask scheduledTask) {
		// TODO: add Scheduler
	}
}
