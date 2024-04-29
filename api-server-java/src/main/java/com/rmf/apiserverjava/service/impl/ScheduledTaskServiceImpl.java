package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskSearchCondition;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.repository.ScheduledTaskRepository;
import com.rmf.apiserverjava.repository.ScheduledTaskScheduleRepository;
import com.rmf.apiserverjava.service.QuartzService;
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

	private final QuartzService quartzService;

	/**
	 * getScheduledTasks
	 *
	 * <p>
	 *     ScheduledTask의 시작 시간이 startBefore보다 이전이고 종료 시간이 untilAfter보다 이후인 ScheduledTask를 검색합니다.
	 * </p>
	 */
	@Override
	public List<ScheduledTask> getScheduledTasks(ScheduledTaskSearchCondition condition) {
		return scheduledTaskRepository.searchStartBeforeUntilAfter(condition);
	}

	/**
	 * postScheduledTask
	 *
	 * <p>
	 *     ScheduledTask를 저장하고 스케줄러에 등록합니다.
	 *     ScheduledTask를 저장할 때 ScheduledTaskSchedule도 함께 저장합니다.
	 * </p>
	 */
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
			quartzService.scheduleTask(savedScheduledTask);
			return Optional.of(savedScheduledTask);
		} catch (Exception e) {
			log.error(SCHEDULED_TASK_POST_FAILED, newScheduledTask);
			log.error("{}", e.getMessage());
			return Optional.empty();
		}
	}
}
