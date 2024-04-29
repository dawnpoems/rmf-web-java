package com.rmf.apiserverjava.service.impl;

import java.util.List;

import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.stereotype.Service;

import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.global.exception.custom.InvalidClientArgumentException;
import com.rmf.apiserverjava.jobs.ScheduledTaskJob;
import com.rmf.apiserverjava.service.QuartzService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * QuartzServiceImpl
 *
 * <p>
 *     QuartzService 구현체
 * </p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class QuartzServiceImpl implements QuartzService {

	private static final String SCHEDULE_NEVER_RUN = "Task is never going to run";

	private final SchedulerFactoryBean schedulerFactoryBean;

	/**
	 * scheduleTask
	 *
	 * <p>
	 *     ScheduledTask를 스케줄러에 등록합니다.
	 *     don't allow creating scheduled tasks that never runs
	 * </p>
	 */
	@Override
	public void scheduleTask(ScheduledTask scheduledTask) throws SchedulerException {
		List<Trigger> triggers = scheduledTask.getTriggers();
		if (triggers.isEmpty()) {
			throw new InvalidClientArgumentException(SCHEDULE_NEVER_RUN);
		}
		JobDetail job = JobBuilder.newJob(ScheduledTaskJob.class)
			.usingJobData(ScheduledTaskJob.SCHEDULED_TASK_KEY, scheduledTask.getId()).build();
		Scheduler scheduler = schedulerFactoryBean.getScheduler();
		for (Trigger trigger : triggers) {
			scheduler.scheduleJob(job, trigger);
		}
	}
}
