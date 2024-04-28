package com.rmf.apiserverjava.entity.tasks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.rmf.apiserverjava.config.annotation.UnitTest;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;

@UnitTest
class TaskStateUnitTest {

	@Nested
	@DisplayName("TaskState")
	class TaskRequestTest {

		@Nested
		@DisplayName("TaskState constructor")
		class Constructor {
			@Test
			@DisplayName("Builder 통해 TaskState 객체를 생성에 성공한다")
			void createTaskRequest() {
				// Arrange
				String id = "t1";
				TaskStateApi stateApi = mock(TaskStateApi.class);

				// Act
				TaskState taskState = TaskState.builder().id(id).data(stateApi).build();
				// Assert
				assertNotNull(taskState);
			}
		}
	}
}
