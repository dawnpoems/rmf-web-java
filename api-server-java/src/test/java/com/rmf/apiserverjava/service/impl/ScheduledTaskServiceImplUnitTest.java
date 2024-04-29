package com.rmf.apiserverjava.service.impl;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.quartz.SchedulerException;

import com.rmf.apiserverjava.config.annotation.UnitTest;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskPaginationDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskScheduleRequestDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskSearchCondition;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule.Period;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.repository.ScheduledTaskRepository;
import com.rmf.apiserverjava.repository.ScheduledTaskScheduleRepository;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.service.QuartzService;

@UnitTest
class ScheduledTaskServiceImplUnitTest {

	@Mock
	ScheduledTaskRepository scheduledTaskRepository;

	@Mock
	ScheduledTaskScheduleRepository scheduledTaskScheduleRepository;

	@Mock
	QuartzService quartzService;

	@InjectMocks
	ScheduledTaskServiceImpl scheduledTaskService;

	@Nested
	@DisplayName("GetScheduledTasks")
	class GetScheduledTasks {

		@Test
		@DisplayName("조회에 성공할 경우 List<ScheduledTask>를 반환한다.")
		void getScheduledTasks() {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.id(i)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
			}

			ScheduledTaskPaginationDto pagination = ScheduledTaskPaginationDto.builder()
				.start_before("2024-04-28T14:59:59.999Z")
				.until_after("2024-04-21T15:00:00.000Z")
				.order_by("id")
				.build();
			ScheduledTaskSearchCondition condition = ScheduledTaskSearchCondition.MapStruct.INSTANCE.toDto(pagination);

			when(scheduledTaskRepository.searchStartBeforeUntilAfter(condition)).thenReturn(scheduledTasks);

			// Act
			List<ScheduledTask> result = scheduledTaskService.getScheduledTasks(condition);

			// Assert
			assertThat(result).isNotEmpty();
			assertThat(result.size()).isEqualTo(scheduledTasks.size());
		}
	}

	@Nested
	@DisplayName("PostScheduledTask")
	class PostScheduledTask {
		@Test
		@DisplayName("등록에 성공할 경우 Optional<ScheduledTask>를 반환한다.")
		void saveScheduledTask() throws SchedulerException {
			// Arrange
			ScheduledTask scheduledTask = mock(ScheduledTask.class);
			ScheduledTaskSchedule scheduledTaskSchedule = mock(ScheduledTaskSchedule.class);

			when(scheduledTaskRepository.save(any(ScheduledTask.class))).thenReturn(scheduledTask);
			when(scheduledTaskScheduleRepository.saveAll(anyList())).thenReturn(List.of(scheduledTaskSchedule));
			doNothing().when(quartzService).scheduleTask(any(ScheduledTask.class));


			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			List<ScheduledTaskScheduleRequestDto> schedules = new ArrayList<>();
			ScheduledTaskScheduleRequestDto scheduledTaskScheduleRequestDto = ScheduledTaskScheduleRequestDto.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.every((short)1)
				.period(Period.monday)
				.at("18:44")
				.build();
			schedules.add(scheduledTaskScheduleRequestDto);
			CreateScheduledTaskDto createScheduledTaskDto = CreateScheduledTaskDto.builder()
				.taskRequest(mock(TaskRequestApi.class))
				.schedules(schedules)
				.build();
			User user = User.builder().username("stub").isAdmin(true).build();

			// Act
			Optional<ScheduledTask> result = scheduledTaskService.postScheduledTask(createScheduledTaskDto, user);

			// Assert
			assertThat(result.isPresent()).isTrue();
			assertThat(result.get()).isEqualTo(scheduledTask);
		}
	}
}
