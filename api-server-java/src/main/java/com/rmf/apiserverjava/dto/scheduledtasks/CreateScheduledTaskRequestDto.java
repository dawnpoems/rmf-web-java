package com.rmf.apiserverjava.dto.scheduledtasks;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CreateScheduledTaskRequestDto {

	@NotNull
	private TaskRequestApi task_request;

	@NotNull
	private List<ScheduledTaskScheduleRequestDto> schedules;

	@Builder
	public CreateScheduledTaskRequestDto(List<ScheduledTaskScheduleRequestDto> schedules, TaskRequestApi task_request) {
		this.schedules = schedules;
		this.task_request = task_request;
	}
}
