package com.rmf.apiserverjava.integration;

import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rmf.apiserverjava.config.annotation.IntegrationTest;
import com.rmf.apiserverjava.dto.alerts.AlertResponseDto;
import com.rmf.apiserverjava.entity.alerts.Alert;

import jakarta.persistence.EntityManager;

@IntegrationTest
@AutoConfigureMockMvc
@Transactional
public class AlertIntegrationTest {
	@Autowired
	EntityManager em;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private MockMvc mockMvc;

	@Nested
	@DisplayName("GET /alerts")
	class GetAlerts {
		@Test
		@DisplayName("DB에 alert가 존재하지 않을 경우 빈 리스트를 반환한다.")
		void notExist() throws Exception {
			//Arrange
			//Act
			String res = mockMvc.perform(get("/alerts"))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			List<AlertResponseDto> response = objectMapper.readValue(res,
				objectMapper.getTypeFactory().constructCollectionType(List.class, AlertResponseDto.class));

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(0);
		}

		@Test
		@DisplayName("DB에 alert가 존재할 경우 전체 alert를 반환한다")
		void exist() throws Exception {
			//Arrange
			int size = 10;
			for (int i = 0; i < size; i++) {
				String id = String.valueOf(i);
				Alert alert = new Alert(id, id, Alert.Category.FLEET, System.currentTimeMillis());
				em.persist(alert);
			}
			em.flush();
			em.clear();

			//Act
			String res = mockMvc.perform(get("/alerts"))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			List<AlertResponseDto> response = objectMapper.readValue(res,
				objectMapper.getTypeFactory().constructCollectionType(List.class, AlertResponseDto.class));

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.size()).isEqualTo(size);
		}
	}

	@Nested
	@DisplayName("GET /alerts/{alertId}")
	class GetAlert {
		@Test
		@DisplayName("존재하지 않는 alertId로 요청하면 404 NOT_FOUND를 반환한다.")
		void notExist() throws Exception {
			//Arrange
			//Act
			//Assert
			mockMvc.perform(get("/alerts/" + "notExistId")).andExpect(status().isNotFound());
		}

		@Test
		@DisplayName("존재하는 alertId로 요청하면 해당 Alert를 반환한다.")
		void exist() throws Exception {
			//Arrange
			Alert alert = new Alert("11", "11", Alert.Category.FLEET, System.currentTimeMillis());
			em.persist(alert);
			em.flush();
			em.clear();

			//Act
			String res = mockMvc.perform(get("/alerts/" + alert.getId()))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			AlertResponseDto response = objectMapper.readValue(res, AlertResponseDto.class);

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.getId()).isEqualTo(alert.getId());
			assertThat(response.getOriginalId()).isEqualTo(alert.getOriginalId());
			assertThat(response.getAcknowledgedBy()).isEqualTo(alert.getAcknowledgedBy());
			assertThat(response.getUnixMillisCreatedTime()).isEqualTo(alert.getUnixMillisCreatedTime());
			assertThat(response.getCategory()).isEqualTo(alert.getCategory());
		}
	}

	@Nested
	@DisplayName("POST /alerts")
	class CreateAlert {
		@Test
		@DisplayName("기존에 존재하지 않는 alertId로 요청하면 새로운 Alert를 생성한다.")
		void notExist() throws Exception {
			//Arrange
			String queryFormat = "alert_id=%s&category=%s";
			String notExistId = "notExistId";
			String validCategory = "fleet";
			String query = String.format(queryFormat, notExistId, validCategory);

			//Act
			String res = mockMvc.perform(post("/alerts?" + query))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			AlertResponseDto response = objectMapper.readValue(res, AlertResponseDto.class);

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.getId()).isEqualTo(notExistId);
			assertThat(response.getOriginalId()).isEqualTo(notExistId);
			assertThat(response.getCategory()).isEqualTo(Alert.Category.fromValue(validCategory).get());
			assertThat(response.getUnixMillisCreatedTime()).isNotNull();
			assertThat(response.getAcknowledgedBy()).isNull();
			assertThat(response.getUnixMillisAcknowledgedTime()).isNull();
		}

		@Test
		@DisplayName("존재하는 alertId로 요청하면 해당 Alert 업데이트한다.")
		void exist() throws Exception {
			//Arrange
			String queryFormat = "alert_id=%s&category=%s";
			String existId = "existId";
			String previousCategoryValue = "fleet";
			String updateCategoryValue = "default";
			String query = String.format(queryFormat, existId, updateCategoryValue);
			Alert.Category previousCategory = Alert.Category.fromValue(previousCategoryValue).get();
			Alert.Category updateCategory = Alert.Category.fromValue(updateCategoryValue).get();

			Alert alert = new Alert(existId, existId, previousCategory, System.currentTimeMillis());
			em.persist(alert);
			em.flush();
			em.clear();

			//Act
			String res = mockMvc.perform(post("/alerts?" + query))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			AlertResponseDto response = objectMapper.readValue(res, AlertResponseDto.class);

			//Assert
			assertThat(response).isNotNull();
			assertThat(response.getId()).isEqualTo(alert.getId());
			assertThat(response.getOriginalId()).isEqualTo(alert.getOriginalId());
			assertThat(response.getCategory()).isEqualTo(updateCategory);
			assertThat(response.getUnixMillisCreatedTime()).isNotNull();
			assertThat(response.getAcknowledgedBy()).isNull();
			assertThat(response.getUnixMillisAcknowledgedTime()).isNull();
		}

		@Test
		@DisplayName("유효하지 않은 category value로 요청하면 500에러를 반환한다")
		void invalidCategory() throws Exception {
			//Arrange
			String queryFormat = "alert_id=%s&category=%s";
			String notExistId = "notExistId";
			String invalidCategory = "notExistCategory";
			String query = String.format(queryFormat, notExistId, invalidCategory);

			//Act
			//Assert
			mockMvc.perform(post("/alerts?" + query)).andExpect(status().is5xxServerError());
		}
	}
}
