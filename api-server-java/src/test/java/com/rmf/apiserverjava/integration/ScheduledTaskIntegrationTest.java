package com.rmf.apiserverjava.integration;

import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.config.annotation.IntegrationTest;
import com.rmf.apiserverjava.dto.scheduledtasks.CreateScheduledTaskDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskResponseDto;
import com.rmf.apiserverjava.dto.scheduledtasks.ScheduledTaskScheduleRequestDto;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule;
import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule.Period;
import com.rmf.apiserverjava.global.utils.ObjectMapperUtils;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;

import jakarta.persistence.EntityManager;

@IntegrationTest
@AutoConfigureMockMvc
@Transactional
public class ScheduledTaskIntegrationTest {
	@Autowired
	EntityManager em;

	@Autowired
	private MockMvc mockMvc;

	@Nested
	@DisplayName("GET /scheduled_tasks")
	class GetScheduledTasks {
		@Test
		@DisplayName("조회에 성공할 경우 List<ScheduledTaskResponseDto>를 반환한다.")
		void exist() throws Exception {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			TaskRequestApi taskRequestApi = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.taskRequest(taskRequestApi)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
				em.persist(scheduledTask);
			}
			em.flush();
			em.clear();

			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			String res = mockMvc.perform(
					get("/scheduled_tasks").queryParam("start_before", startBefore)
						.queryParam("until_after", untilAfter))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(scheduledTasks.size());
		}

		@Test
		@DisplayName("DB에 ScheduledTask가 없는 경우 빈 리스트를 반환한다.")
		void noExist() throws Exception {
			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			String res = mockMvc.perform(
					get("/scheduled_tasks").queryParam("start_before", startBefore)
						.queryParam("until_after", untilAfter))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isEmpty();
		}

		@Test
		@DisplayName("Pagination - limit이 있는 경우 해당 개수만큼의 List<ScheduledTaskResponseDto>를 반환한다.")
		void paginationWithLimit() throws Exception {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			TaskRequestApi taskRequestApi = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.taskRequest(taskRequestApi)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
				em.persist(scheduledTask);
			}
			em.flush();
			em.clear();

			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			int limit = 3;
			String res = mockMvc.perform(get("/scheduled_tasks")
					.queryParam("start_before", startBefore)
					.queryParam("until_after", untilAfter)
					.queryParam("limit", String.valueOf(limit)))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(limit);
		}

		@ParameterizedTest
		@ValueSource(strings = {"id, -id, order_by, -order_by"})
		@DisplayName("Pagination - OrderBy가 있는 경우 해당 필드로 정렬된 List<ScheduledTaskResponseDto>를 반환한다.")
		void paginationWithOrderByString(String orderBy) throws Exception {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			TaskRequestApi taskRequestApi = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.taskRequest(taskRequestApi)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
				em.persist(scheduledTask);
			}
			em.flush();
			em.clear();

			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			int limit = 3;
			String res = mockMvc.perform(get("/scheduled_tasks")
					.queryParam("start_before", startBefore)
					.queryParam("until_after", untilAfter)
					.queryParam("limit", String.valueOf(limit))
					.queryParam("order_by", orderBy))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(limit);
		}

		@Test
		@DisplayName("Pagination - OrderBy가 있는 경우 해당 필드로 정렬된 List<ScheduledTaskResponseDto>를 반환한다.")
		void paginationWithOrderBy() throws Exception {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			TaskRequestApi taskRequestApi = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.taskRequest(taskRequestApi)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
				em.persist(scheduledTask);
			}
			em.flush();
			em.clear();

			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			int limit = 3;
			String orderBy = "id";
			String res = mockMvc.perform(get("/scheduled_tasks")
					.queryParam("start_before", startBefore)
					.queryParam("until_after", untilAfter)
					.queryParam("limit", String.valueOf(limit))
					.queryParam("order_by", orderBy))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(limit);
			assertThat(response.get(0).getId()).isEqualTo(scheduledTasks.get(0).getId());
			assertThat(response.get(1).getId()).isEqualTo(scheduledTasks.get(1).getId());
			assertThat(response.get(2).getId()).isEqualTo(scheduledTasks.get(2).getId());
		}

		@Test
		@DisplayName("Pagination - OrderBy에 '-'가 있는 경우 역순으로 정렬된 List<ScheduledTaskResponseDto>를 반환한다.")
		void paginationWithOrderByReverse() throws Exception {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			TaskRequestApi taskRequestApi = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.taskRequest(taskRequestApi)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
				em.persist(scheduledTask);
			}
			em.flush();
			em.clear();

			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			int limit = 3;
			String orderBy = "-id";
			String res = mockMvc.perform(get("/scheduled_tasks")
					.queryParam("start_before", startBefore)
					.queryParam("until_after", untilAfter)
					.queryParam("limit", String.valueOf(limit))
					.queryParam("order_by", orderBy))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(limit);
			assertThat(response.get(0).getId()).isEqualTo(scheduledTasks.get(scheduledTasks.size() - 1).getId());
			assertThat(response.get(1).getId()).isEqualTo(scheduledTasks.get(scheduledTasks.size() - 2).getId());
			assertThat(response.get(2).getId()).isEqualTo(scheduledTasks.get(scheduledTasks.size() - 3).getId());
		}

		@Test
		@DisplayName("Pagination - Offset이 있는 경우 해당 개수 만큼을 건너뛴 List<ScheduledTaskResponseDto>를 반환한다.")
		void paginationWithOffset() throws Exception {
			// Arrange
			Timestamp timestamp = Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z"));
			ScheduledTaskSchedule scheduledTaskSchedule = ScheduledTaskSchedule.builder()
				.startFrom(timestamp)
				.until(timestamp)
				.build();
			TaskRequestApi taskRequestApi = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			List<ScheduledTask> scheduledTasks = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				ScheduledTask scheduledTask = ScheduledTask.builder()
					.taskRequest(taskRequestApi)
					.createdBy("user")
					.schedules(List.of(scheduledTaskSchedule))
					.build();
				scheduledTasks.add(scheduledTask);
				em.persist(scheduledTask);
			}
			em.flush();
			em.clear();

			// Act
			String startBefore = "2024-04-28T14:59:59.999Z";
			String untilAfter = "2024-04-21T14:59:59.999Z";
			int limit = 3;
			int offset = 3;
			String orderBy = "id";
			String res = mockMvc.perform(get("/scheduled_tasks")
					.queryParam("start_before", startBefore)
					.queryParam("until_after", untilAfter)
					.queryParam("limit", String.valueOf(limit))
					.queryParam("offset", String.valueOf(offset))
					.queryParam("order_by", orderBy))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			List<ScheduledTaskResponseDto> response = ObjectMapperUtils.MAPPER.readValue(res,
				ObjectMapperUtils.MAPPER.getTypeFactory()
					.constructCollectionType(List.class, ScheduledTaskResponseDto.class));

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(limit);
			assertThat(response.get(0).getId()).isEqualTo(scheduledTasks.get(offset).getId());
			assertThat(response.get(1).getId()).isEqualTo(scheduledTasks.get(offset + 1).getId());
			assertThat(response.get(2).getId()).isEqualTo(scheduledTasks.get(offset + 2).getId());
		}
	}

	@Nested
	@DisplayName("POST /scheduled_tasks")
	class PostScheduledTask {
		@ParameterizedTest
		@ValueSource(strings = {"monday", "tuesday", "wednesday", "thursday", "friday",
			"saturday", "sunday", "day", "hour", "minute"})
		@DisplayName("ScheduledTask를 등록한다.")
		void createScheduledTask(String period) throws Exception {
			// Arrange
			TaskRequestApi taskRequest = TaskRequestApi.builder()
				.unixMillisEarliestStartTime(System.currentTimeMillis())
				.unixMillisRequestTime(System.currentTimeMillis())
				.priority(Map.of("key", "value"))
				.labels(Arrays.asList("label1", "label2"))
				.requester("requester")
				.build();
			ScheduledTaskScheduleRequestDto schedule = ScheduledTaskScheduleRequestDto.builder()
				.startFrom(Timestamp.from(Instant.parse("2024-04-26T14:59:59.999Z")))
				.period(Period.valueOf(period))
				.at("18:44")
				.build();
			CreateScheduledTaskDto createScheduledTaskDto = CreateScheduledTaskDto.builder()
				.schedules(List.of(schedule))
				.taskRequest(taskRequest)
				.build();
			String content = ObjectMapperUtils.MAPPER.writeValueAsString(createScheduledTaskDto);

			// Act
			String res = mockMvc.perform(post("/scheduled_tasks")
					.content(content)
					.contentType("application/json"))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
			ScheduledTaskResponseDto response = ObjectMapperUtils.MAPPER.readValue(res, ScheduledTaskResponseDto.class);

			// Assert
			assertThat(response).isNotNull();
			assertThat(response.getTaskRequest()).isNotNull();
			assertThat(response.getTaskRequest().getUnixMillisEarliestStartTime())
				.isEqualTo(taskRequest.getUnixMillisEarliestStartTime());
			assertThat(response.getTaskRequest().getUnixMillisRequestTime())
				.isEqualTo(taskRequest.getUnixMillisRequestTime());
			assertThat(response.getTaskRequest().getRequester()).isEqualTo(taskRequest.getRequester());
			assertThat(response.getSchedules()).isNotNull();
			assertThat(response.getSchedules().size()).isEqualTo(1);
			assertThat(response.getSchedules().get(0).getPeriod()).isEqualTo(schedule.getPeriod());
			assertThat(response.getSchedules().get(0).getAt()).isEqualTo(schedule.getAt());
			assertThat(response.getSchedules().get(0).getStartFrom()).isEqualTo(schedule.getStartFrom());
		}
	}
}
