package com.rmf.apiserverjava.service.impl;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.rmf.apiserverjava.config.annotation.UnitTest;
import com.rmf.apiserverjava.dto.tasks.TaskFavoriteDto;
import com.rmf.apiserverjava.entity.tasks.TaskFavorite;
import com.rmf.apiserverjava.global.exception.custom.ForbiddenException;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.repository.TaskFavoriteRepository;

@UnitTest
class TaskFavoriteServiceImplUnitTest {

	@Mock
	TaskFavoriteRepository taskFavoriteRepository;

	@InjectMocks
	TaskFavoriteServiceImpl taskFavoriteServiceImpl;

	@Nested
	@DisplayName("getFavoritesTasks")
	class GetFavoritesTasks {
		@Test
		@DisplayName("조회에 성공할 경우 List<TaskFavorite> 를 반환한다.")
		void getFavoriteTaskSuccess() {
			//Arrange
			String username = "user";
			int size = 10;
			List<TaskFavorite> result = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				result.add(mock(TaskFavorite.class));
			}
			when(taskFavoriteRepository.findByUser(eq(username))).thenReturn(result);

			//Act
			taskFavoriteServiceImpl.getFavoritesTasks(username);

			//Assert
			verify(taskFavoriteRepository).findByUser(username);
			assertThat(result).size().isEqualTo(size);

		}
	}

	@Nested
	@DisplayName("postFavoriteTask")
	class PostFavoriteTask {
		@Test
		@DisplayName("저장에 성공할 경우 TaskFavorite 를 반환한다.")
		void postSuccess() {
			//Arrange
			TaskFavoriteDto dto = mock(TaskFavoriteDto.class);
			TaskFavorite taskFavorite = mock(TaskFavorite.class);
			when(taskFavoriteRepository.save(any())).thenReturn(taskFavorite);

			//Act
			TaskFavorite result = taskFavoriteServiceImpl.postFavoriteTask(dto);

			//Assert
			verify(taskFavoriteRepository).save(any(TaskFavorite.class));
			assertThat(result).isEqualTo(taskFavorite);
		}
	}

	@Nested
	@DisplayName("deleteFavoriteTask")
	class DeleteFavoriteTask {
		@Test
		@DisplayName("DB에 해당하는 ID의 TaskFavorite가 존재하지 않을 경우 NotFoundException이 발생한다")
		void notExist() {
			//Arrange
			String notExistId = "notExistId";

			//Act
			//Assert
			assertThatThrownBy(() -> taskFavoriteServiceImpl
				.deleteFavoriteTask(notExistId, "user"))
				.isInstanceOf(NotFoundException.class);
		}

		@Test
		@DisplayName("DB에 해당하는 ID의 TaskFavorite가 존재할 경우 삭제에 성공한다")
		void ifExistDeleteSuccess() {
			//Arrange
			String existId = "existId";
			String user = "user";
			TaskFavorite taskFavorite = mock(TaskFavorite.class);
			when(taskFavoriteRepository.findById(eq(existId))).thenReturn(java.util.Optional.of(taskFavorite));
			when(taskFavorite.getUser()).thenReturn(user);

			//Act
			taskFavoriteServiceImpl.deleteFavoriteTask(existId, user);

			//Assert
			verify(taskFavoriteRepository).delete(eq(taskFavorite));
		}


		@Test
		@DisplayName("DB에 해당하는 ID의 TaskFavorite가 존재하지만 본인의 task가 아닌 경우 삭제를 거부한다")
		void ifExistDeleteFailByForbiddenAccess() {
			//Arrange
			String existId = "existId";
			String user = "user";
			String differentUser = "differentUser";
			TaskFavorite taskFavorite = mock(TaskFavorite.class);
			when(taskFavoriteRepository.findById(eq(existId))).thenReturn(java.util.Optional.of(taskFavorite));
			when(taskFavorite.getUser()).thenReturn(user);

			//Act
			assertThatThrownBy(() -> taskFavoriteServiceImpl
				.deleteFavoriteTask(existId, differentUser))
				.isInstanceOf(ForbiddenException.class);
		}
	}
}
