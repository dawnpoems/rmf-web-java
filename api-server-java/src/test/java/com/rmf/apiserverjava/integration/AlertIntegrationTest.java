package com.rmf.apiserverjava.integration;

import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.assertj.core.api.Assertions;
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
	@DisplayName("GET /alerts/{alertId}")
	class GetAlert {
		@Test
		@DisplayName("존재하지 않는 alertId로 요청하면 404 NOT_FOUND를 반환한다.")
		void notExist() throws Exception {
			//Arrange
			//Act
			//Assert
			String res = mockMvc.perform(get("/alerts/" + "notExistId"))
				.andExpect(status().isNotFound()).andReturn().getResponse().getContentAsString();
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
			assertThat(response.getCategory()).isEqualTo(alert.getCategory().getValue());
		}
	}
}
