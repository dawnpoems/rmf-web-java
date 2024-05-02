package com.rmf.apiserverjava.service.impl;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.rmf.apiserverjava.config.annotation.UnitTest;
import com.rmf.apiserverjava.dto.tasks.TaskLogRequestDto;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryRequestDto;
import com.rmf.apiserverjava.dto.time.TimeRangeDto;
import com.rmf.apiserverjava.entity.tasks.TaskEventLog;
import com.rmf.apiserverjava.entity.tasks.TaskEventLogPhases;
import com.rmf.apiserverjava.entity.tasks.TaskEventLogPhasesEvents;
import com.rmf.apiserverjava.entity.tasks.TaskEventLogPhasesEventsLog;
import com.rmf.apiserverjava.entity.tasks.TaskRequest;
import com.rmf.apiserverjava.entity.tasks.TaskState;
import com.rmf.apiserverjava.global.parser.LogBetweenParser;
import com.rmf.apiserverjava.repository.TaskEventLogLogRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesEventsLogRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesEventsRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesLogRepository;
import com.rmf.apiserverjava.repository.TaskEventLogPhasesRepository;
import com.rmf.apiserverjava.repository.TaskEventLogRepository;
import com.rmf.apiserverjava.repository.TaskRequestRepository;
import com.rmf.apiserverjava.repository.TaskStateQueryRepository;
import com.rmf.apiserverjava.repository.TaskStateRepository;
import com.rmf.apiserverjava.rmfapi.tasks.TaskEventLogApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;
import com.rmf.apiserverjava.rxjava.eventbus.TaskEvents;

import io.reactivex.rxjava3.subjects.PublishSubject;

@UnitTest
class TaskServiceImplUnitTest {

	@Mock
	TaskRequestRepository taskRequestRepository;

	@Mock
	TaskStateRepository taskStateRepository;

	@Mock
	TaskEventLogRepository logRepository;

	@Mock
	TaskEventLogLogRepository logLogRepository;

	@Mock
	TaskEventLogPhasesRepository logPhasesRepository;

	@Mock
	TaskEventLogPhasesLogRepository logPhasesLogRepository;

	@Mock
	TaskEventLogPhasesEventsRepository logPhasesEventsRepository;

	@Mock
	TaskEventLogPhasesEventsLogRepository logPhasesEventsLogRepository;

	@Mock
	TaskStateQueryRepository taskStateQueryRepository;

	@Mock
	LogBetweenParser logBetweenParser;

	@Mock
	TaskEvents taskEvents;

	@InjectMocks
	TaskServiceImpl taskServiceImpl;

	@Nested
	@DisplayName("getTaskRequest")
	class GetTaskRequest {
		@Test
		@DisplayName("조회에 성공할 경우 Optional<TaskRequestApi>를 반환한다.")
		void getTaskRequestFound() {
			//Arrange
			String id = "t1";
			TaskRequest taskRequest = mock(TaskRequest.class);
			TaskRequestApi requestApi = mock(TaskRequestApi.class);
			when(taskRequest.getRequest()).thenReturn(requestApi);
			when(taskRequestRepository.findById(eq(id))).thenReturn(Optional.ofNullable(taskRequest));

			//Act
			Optional<TaskRequestApi> result = taskServiceImpl.getTaskRequest(id);

			//Assert
			assertThat(result.get()).isEqualTo(requestApi);
		}

		@Test
		@DisplayName("조회에 실패할 경우 Optional.empty()를 반환한다.")
		void getTaskRequestNotFound() {
			//Arrange
			String id = "t1";
			when(taskRequestRepository.findById(eq(id))).thenReturn(Optional.empty());

			//Act
			Optional<TaskRequestApi> result = taskServiceImpl.getTaskRequest(id);

			//Assert
			assertThat(result).isEqualTo(Optional.empty());
		}
	}

	@Nested
	@DisplayName("queryTaskState")
	class QueryTaskState {

		@Test
		@DisplayName("조회에 성공할 경우 List<TaskStateApi>를 반환한다.")
		void queryTaskStateFound() {
			//Arrange
			TaskState state = mock(TaskState.class);
			TaskStateApi stateApi = mock(TaskStateApi.class);
			when(state.getData()).thenReturn(stateApi);
			when(taskStateQueryRepository.findAllTaskStateByQuery(any())).thenReturn(List.of(state));

			//Act
			List<TaskStateApi> result = taskServiceImpl.getTaskStateList(mock(TaskStatesQueryRequestDto.class));

			//Assert
			assertThat(result).contains(stateApi);
		}

		@Test
		@DisplayName("쿼리가 존재할 경우, 쿼리에 맞는 TaskStateApi를 반환한다.")
		void queryTaskStateFoundWithQuery() {

			//Arrange
			TaskState state = mock(TaskState.class);
			TaskStateApi stateApi = mock(TaskStateApi.class);
			TaskStatesQueryRequestDto queryRequestDto = mock(TaskStatesQueryRequestDto.class);
			when(queryRequestDto.getTaskId()).thenReturn("t1");
			when(queryRequestDto.getCategory()).thenReturn("category");
			when(queryRequestDto.getStartTimeBetween()).thenReturn("0,10000");
			when(queryRequestDto.getFinishTimeBetween()).thenReturn("0,10000");
			when(queryRequestDto.getAssignedTo()).thenReturn("assignedTo");
			when(queryRequestDto.getStatus()).thenReturn("status");
			when(state.getData()).thenReturn(stateApi);
			when(taskStateQueryRepository.findAllTaskStateByQuery(any())).thenReturn(List.of(state));

			//Act
			List<TaskStateApi> result = taskServiceImpl.getTaskStateList(queryRequestDto);

			//Assert
			assertThat(result).contains(stateApi);
		}

		@Test
		@DisplayName("조회에 실패할 경우 빈 List를 반환한다.")
		void queryTaskStateNotFound() {
			//Arrange
			when(taskStateQueryRepository.findAllTaskStateByQuery(any())).thenReturn(List.of());

			//Act
			List<TaskStateApi> result = taskServiceImpl.getTaskStateList(mock(TaskStatesQueryRequestDto.class));

			//Assert
			assertThat(result).isEmpty();

		}
	}

	@Nested
	@DisplayName("getTaskState")
	class GetTaskState {
		@Test
		@DisplayName("조회에 성공할 경우 Optional<TaskStateApi>를 반환한다.")
		void getTaskStateFound() {
			//Arrange
			String id = "t1";
			TaskState state = mock(TaskState.class);
			TaskStateApi stateApi = mock(TaskStateApi.class);
			when(state.getData()).thenReturn(stateApi);
			when(taskStateRepository.findById(eq(id))).thenReturn(Optional.ofNullable(state));

			//Act
			Optional<TaskStateApi> result = taskServiceImpl.getTaskState(id);

			//Assert
			assertThat(result.get()).isEqualTo(stateApi);
		}

		@Test
		@DisplayName("조회에 실패할 경우 Optional.empty()를 반환한다.")
		void getTaskStateNotFound() {
			//Arrange
			String id = "t1";
			when(taskStateRepository.findById(eq(id))).thenReturn(Optional.empty());

			//Act
			Optional<TaskStateApi> result = taskServiceImpl.getTaskState(id);

			//Assert
			assertThat(result).isEqualTo(Optional.empty());
		}
	}

	@Nested
	@DisplayName("getTaskLog")
	class GetTaskLog {
		@Test
		@DisplayName("조회에 성공할 경우 Optional<TaskEventLogApi>를 반환한다.")
		void getTaskLogFound() {
			//Arrange
			String id = "t1";
			TaskLogRequestDto logRequestDto = mock(TaskLogRequestDto.class);
			when(logRequestDto.getTaskId()).thenReturn(id);
			when(logRequestDto.getTimeRange()).thenReturn(mock(TimeRangeDto.class));
			when(logRepository.findByIdFetchPhases(eq(id))).thenReturn(Optional.of(mock(TaskEventLog.class)));
			List<TaskEventLogPhases> logPhases = new ArrayList<>();
			TaskEventLogPhases phases = mock(TaskEventLogPhases.class);
			logPhases.add(phases);
			when(logPhasesRepository.findByIdFetchEvents(any())).thenReturn(logPhases);
			when(logPhasesLogRepository.findLogPhasesLogByLogPhasesIdAndTimeRangeFetch(anyInt(), anyLong(), anyLong()))
				.thenReturn(new ArrayList<>());
			when(logPhasesEventsRepository
				.findLogPhasesEventsLogByLogPhasesIdAndTimeRangeFetch(anyInt(), anyLong(), anyLong()))
				.thenReturn(new ArrayList<>());
			//Act
			Optional<TaskEventLogApi> result = taskServiceImpl.getTaskLog(logRequestDto);

			//Assert
			assertThat(result).isNotEmpty();
		}

		@Test
		@DisplayName("조회에 실패할 경우 Optional.empty()를 반환한다.")
		void getTaskLogNotFound() {
			//Arrange
			String id = "t1";
			TaskLogRequestDto logRequestDto = mock(TaskLogRequestDto.class);
			when(logRequestDto.getTaskId()).thenReturn(id);
			when(logRequestDto.getTimeRange()).thenReturn(mock(TimeRangeDto.class));

			//Act
			Optional<TaskEventLogApi> result = taskServiceImpl.getTaskLog(logRequestDto);

			//Assert
			assertThat(result).isEmpty();
		}
	}

	@Nested
	@DisplayName("saveLogAcknowledgedTaskCompletion")
	class SaveLogAcknowledgedTaskCompletion {
		@Test
		@DisplayName("기존 TaskLog 및 TaskState가 존재할 경우, phase 데이터를 추가하여야 한다")
		void phaseInsert() {
			//Arrange
			String taskId = "t1";
			String acknowledgedBy = "user";
			long ackTimeMills = System.currentTimeMillis();

			TaskEventLog taskLog = mock(TaskEventLog.class);
			List<TaskEventLogPhases> phases = new ArrayList<>();
			when(taskLog.getPhases()).thenReturn(phases);
			when(logRepository.findByIdFetchPhases(eq(taskId))).thenReturn(Optional.of(taskLog));
			when(logPhasesRepository.save(any())).thenReturn(mock(TaskEventLogPhases.class));
			when(logPhasesEventsRepository.save(any())).thenReturn(mock(TaskEventLogPhasesEvents.class));
			when(logPhasesEventsLogRepository.save(any())).thenReturn(mock(TaskEventLogPhasesEventsLog.class));

			TaskState taskState = mock(TaskState.class);
			TaskStateApi taskStateApi = TaskStateApi.builder().build();
			when(taskStateRepository.findById(eq(taskId))).thenReturn(Optional.of(taskState));
			when(taskState.getData()).thenReturn(taskStateApi);

			PublishSubject taskStateSubject = mock(PublishSubject.class);
			when(taskEvents.getTaskStatesEvent()).thenReturn(taskStateSubject);

			//Act
			taskServiceImpl.saveLogAcknowledgedTaskCompletion(taskId, acknowledgedBy, ackTimeMills);

			//Assert
			verify(logPhasesRepository).save(any());
			verify(logPhasesEventsRepository).save(any());
			verify(logPhasesEventsLogRepository).save(any());
			verify(taskStateSubject).onNext(taskStateApi);
			assertThat(taskStateApi.getPhases()).size().isEqualTo(1);
		}

		@Test
		@DisplayName("Alert id와 일치하는 TaskEventLog가 존재하지 않을 경우, BusinessException을 발생시킨다.")
		void taskEventLogNotFound() {
			//Arrange
			String taskId = "t1";
			String ackBy = "user";
			long ackTimeMills = System.currentTimeMillis();
			when(logRepository.findByIdFetchPhases(eq(taskId))).thenReturn(Optional.empty());

			//Act
			//Assert
			assertThatThrownBy(() -> taskServiceImpl.saveLogAcknowledgedTaskCompletion(taskId, ackBy, ackTimeMills))
				.isInstanceOf(RuntimeException.class);
		}

		@Test
		@DisplayName("Alert id와 일치하는 TaskState가 존재하지 않을 경우, BusinessException을 발생시킨다.")
		void taskStateNotFound() {
			//Arrange
			String taskId = "t1";
			String ackBy = "user";
			long ackTimeMills = System.currentTimeMillis();
			when(taskStateRepository.findById(eq(taskId))).thenReturn(Optional.empty());
			when(logRepository.findByIdFetchPhases(eq(taskId))).thenReturn(Optional.of(mock(TaskEventLog.class)));

			//Act
			//Assert
			assertThatThrownBy(() -> taskServiceImpl.saveLogAcknowledgedTaskCompletion(taskId, ackBy, ackTimeMills))
				.isInstanceOf(RuntimeException.class);
		}
	}
}

