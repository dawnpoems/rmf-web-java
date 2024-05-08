package com.rmf.apiserverjava.integration;

import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rmf.apiserverjava.config.annotation.IntegrationTest;
import com.rmf.apiserverjava.controller.impl.TaskFavoriteControllerImpl;
import com.rmf.apiserverjava.dto.tasks.TaskFavoriteDto;
import com.rmf.apiserverjava.entity.tasks.TaskFavorite;

import jakarta.persistence.EntityManager;

@IntegrationTest
@AutoConfigureMockMvc
@Transactional
public class TaskFavoriteIntegrationTest {

	@Autowired
	EntityManager em;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private MockMvc mockMvc;

	@Nested
	@DisplayName("GET /favorite_task")
	class GetFavoriteTasks {
		@Test
		@DisplayName("DB에 TaskFavoriteDto가 존재하지 않을 경우 빈 리스트를 반환한다.")
		void notExist() throws Exception {
			//Arrange
			//Act
			String res = mockMvc.perform(get("/favorite_tasks"))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			List<TaskFavoriteDto> response = objectMapper.readValue(res,
				objectMapper.getTypeFactory().constructCollectionType(List.class, TaskFavoriteDto.class));

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(0);
		}

		@Test
		@DisplayName("DB에 username과 일치하는 TaskFavoriteDto 데이터들을 전체 반환한다")
		void exist() throws Exception {
			//TODO: 현재는 mock 유저네임을 사용중이기 때문에 유저 기능 연동에 따라 변경 필요

			//Arrange
			int size = 10;
			for (int i = 0; i < size; i++) {
				String id = String.valueOf(i);
				TaskFavorite taskFavorite = TaskFavorite
					.builder()
					.user(TaskFavoriteControllerImpl.USERNAME)
					.name("taskName")
					.category("category")
					.description(Map.of())
					.priority(Map.of())
					.build();
				em.persist(taskFavorite);
			}
			String differentUser = "differentUser";
			for (int i = 0; i < size; i++) {
				String id = String.valueOf(i);
				TaskFavorite taskFavorite = TaskFavorite.builder()
					.user(differentUser)
					.name("taskName")
					.category("category")
					.description(Map.of())
					.priority(Map.of())
					.build();
				em.persist(taskFavorite);
			}
			em.flush();
			em.clear();

			//Act
			String res = mockMvc.perform(get("/favorite_tasks"))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			List<TaskFavoriteDto> response = objectMapper.readValue(res,
				objectMapper.getTypeFactory().constructCollectionType(List.class, TaskFavoriteDto.class));

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(size);
		}
	}

	@Nested
	@DisplayName("POST /favorite_task")
	class CreateFavoriteTask {
		@Test
		@DisplayName("새로운 Favorite Task를 생성한다.")
		void createSuccess() throws Exception {
			//Arrange
			TaskFavoriteDto taskFavoriteDto = TaskFavoriteDto.builder()
				.name("taskName")
				.category("category")
				.user(TaskFavoriteControllerImpl.USERNAME)
				.build();
			String taskFavoriteDtoJson = objectMapper.writeValueAsString(taskFavoriteDto);

			//Act
			String res = mockMvc.perform(post("/favorite_tasks?")
					.contentType("application/json").content(taskFavoriteDtoJson))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			TaskFavoriteDto response = objectMapper.readValue(res, TaskFavoriteDto.class);

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.getName()).isEqualTo(taskFavoriteDto.getName());
			assertThat(response.getCategory()).isEqualTo(taskFavoriteDto.getCategory());
			assertThat(response.getUser()).isEqualTo(taskFavoriteDto.getUser());
		}
	}

	@Nested
	@DisplayName("DELETE /favorite_task/{favoriteTaskId}")
	class DeleteFavoriteTask {
		@Test
		@DisplayName("존재하지 않는 TaskFavorite를 삭제 시도할 경우 404 NOT_FOUND를 반환한다.")
		void isNotExistDeleteFailedSuccess() throws Exception {
			//Arrange
			String notExistTaskId = UUID.randomUUID().toString();

			//Act
			//Assert
			mockMvc.perform(delete("/favorite_task/" + notExistTaskId))
				.andExpect(status().isNotFound()).andReturn().getResponse().getContentAsString();
		}

		@Test
		@DisplayName("존재하는 TaskFavorite는 ID를 통해 삭제할 수 있다.")
		void deleteSuccess() throws Exception {
			//Arrange
			TaskFavorite taskFavorite = TaskFavorite
				.builder()
				.user(TaskFavoriteControllerImpl.USERNAME)
				.name("taskName")
				.category("category")
				.description(Map.of())
				.priority(Map.of())
				.build();
			em.persist(taskFavorite);
			em.flush();
			String existId = taskFavorite.getId();
			em.clear();

			//Act
			//Assert
			mockMvc.perform(delete("/favorite_tasks/" + existId))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
		}
	}
}
