package com.rmf.apiserverjava.jobs;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.repository.ScheduledTaskRepository;
import com.rmf.apiserverjava.service.TaskService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * ScheduledTaskJob
 *
 * <p>
 *     ScheduledTask를 실행하는 Job 클래스
 * </p>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ScheduledTaskJob implements Job {

	public static final String KEY = "SCHEDULED_TASK_KEY";

	public static final String GROUP = "SCHEDULED_TASK_GROUP";

	private final TaskService taskService;

	private final ScheduledTaskRepository scheduledTaskRepository;

	/**
	 * execute
	 *
	 * <p>
	 *     TaskService의 postDispatchTask를 호출하여 ScheduledTask를 실행합니다.
	 *     ScheduledTask의 마지막 실행 시간을 업데이트합니다.
	 *     예외 날짜에 포함되어 있으면 실행하지 않습니다. (exceptDates는 ISO 8601 형식의 날짜 문자열)
	 * </p>
	 */
	@Override
	public void execute(JobExecutionContext jobExecutionContext) {
		JobDataMap jobDataMap = jobExecutionContext.getJobDetail().getJobDataMap();
		int scheduledTaskId = jobDataMap.getIntValue(ScheduledTaskJob.KEY);
		ScheduledTask scheduledTask = scheduledTaskRepository.findById(scheduledTaskId)
			.orElseThrow(() -> new NotFoundException("ScheduledTask not found"));
		LocalDateTime now = LocalDateTime.now();
		List<String> exceptDates = scheduledTask.getExceptDates();
		if (exceptDates != null && exceptDates.contains(now.format(DateTimeFormatter.ISO_DATE))) {
			log.info("ScheduledTask is in exceptDates");
			return;
		}
		log.info("Executing ScheduledTask");
		taskService.postDispatchTask(scheduledTask.getTaskRequest());
		scheduledTask.updateLastRun(now);
		scheduledTaskRepository.save(scheduledTask);
	}
}
