package com.rmf.apiserverjava.service.impl;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.rmf.apiserverjava.config.annotation.UnitTest;
import com.rmf.apiserverjava.entity.tasks.TaskRequest;
import com.rmf.apiserverjava.entity.tasks.TaskState;
import com.rmf.apiserverjava.repository.TaskRequestRepository;
import com.rmf.apiserverjava.repository.TaskStateRepository;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;

@UnitTest
class TaskServiceImplUnitTest {

	@Mock
	TaskRequestRepository taskRequestRepository;

	@Mock
	TaskStateRepository taskStateRepository;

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
}
