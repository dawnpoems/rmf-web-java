package com.rmf.apiserverjava.service;

import java.util.List;
import java.util.Optional;

import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskSearchCondition;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.users.User;

/**
 * ScheduledTaskService
 */
public interface ScheduledTaskService {

	List<ScheduledTask> getScheduledTasks(ScheduledTaskSearchCondition condition);

	Optional<ScheduledTask> postScheduledTask(CreateScheduledTaskDto condition, User user);

	void scheduleTask(ScheduledTask scheduledTask);
}
