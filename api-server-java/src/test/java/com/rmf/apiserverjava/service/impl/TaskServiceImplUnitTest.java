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
import com.rmf.apiserverjava.repository.TaskRequestRepository;
import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;

@UnitTest
class TaskServiceImplUnitTest {

	@Mock
	TaskRequestRepository taskRequestRepository;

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
}
