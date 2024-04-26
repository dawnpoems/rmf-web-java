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
import com.rmf.apiserverjava.dto.beacons.BeaconStateDto;
import com.rmf.apiserverjava.entity.beacons.BeaconState;

import jakarta.persistence.EntityManager;

@Transactional
@IntegrationTest
@AutoConfigureMockMvc
public class BeaconsIntegrationTest {

	@Autowired
	private EntityManager em;

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Nested
	@DisplayName("GET : /beacons")
	class GetAllBeacons {

		@Test
		@DisplayName("DB에 BeaconState가 존재하지 않을 경우 빈 목록을 반환한다.")
		void getAllBeaconsNotFound() throws Exception {
			//Arrange
			//Act
			String response = mockMvc.perform(get("/beacons"))
				.andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString();

			//Assert
			assertThat(response).isEqualTo("[]");
		}

		@Test
		@DisplayName("DB에 BeaconState가 존재할 경우 BeaconState 목록을 반환한다.")
		void getAllBeaconsFound() throws Exception {
			//Arrange
			int size = 10;

			for (int i = 0; i < size; i++) {
				BeaconState beaconState = new BeaconState("b" + i, 1, "category", 1, "level");
				em.persist(beaconState);
			}
			em.flush();
			em.clear();
			//Act
			String response = mockMvc.perform(get("/beacons"))
				.andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString();

			List<BeaconStateDto> beaconStateDtoList = objectMapper.readValue(response, List.class);

			//Assert
			assertThat(beaconStateDtoList).isNotNull();
			assertThat(beaconStateDtoList.size()).isEqualTo(size);
		}
	}

	@Nested
	@DisplayName("GET : /beacons/{beaconId}")
	class GetBeacon {

		@Test
		@DisplayName("존재하지 않는 beaconId로 요청하면 404 NOT_FOUND 에러코드와 에러 메시지를 반환한다.")
		void notExist() throws Exception {
			//Act
			String content = mockMvc.perform(get("/beacons/notExistId"))
				.andExpect(status().isNotFound()).andReturn().getResponse().getContentAsString();

			//Assert
			assertThat(content).contains("Beacon with ID notExistId not found");
		}

		@Test
		@DisplayName("존재하는 beaconId로 요청하면 해당 BeaconStateDto를 반환한다.")
		void exist() throws Exception {
			//Arrange
			BeaconState beaconState = new BeaconState("b1", 1, "category", 1, "level");
			em.persist(beaconState);
			em.flush();
			em.clear();
			//Act
			// objectMapper.setPropertyNamingStrategy(PropertyNamingStrategy.SNAKE_CASE);
			String response = mockMvc.perform(get("/beacons/" + beaconState.getId()))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
			BeaconStateDto beaconStateDto = objectMapper.readValue(response, BeaconStateDto.class);
			//Assert
			System.out.println("beaconStateDto = " + beaconStateDto);
			assertThat(beaconStateDto).isNotNull();
			assertThat(beaconStateDto.getId()).isEqualTo(beaconState.getId());
			assertThat(beaconStateDto.isOnline()).isEqualTo(beaconState.getOnline() == 1);
			assertThat(beaconStateDto.getCategory()).isEqualTo(beaconState.getCategory());
			assertThat(beaconStateDto.isActivated()).isEqualTo(beaconState.getActivated() == 1);
			assertThat(beaconStateDto.getLevel()).isEqualTo(beaconState.getLevel());
		}

	}

	@Nested
	@DisplayName("POST : /beacons")
	class SaveBeaconState {

		@Test
		@DisplayName("존재하지 않는 beaconId로 요청하면 새로운 BeaconState를 생성하고, 해당하는 BeaconStateDto를 반환한다.")
		void create() throws Exception {
			//Arrange
			BeaconStateDto beaconStateDto = new BeaconStateDto("b1", true, "category", true, "level");

			//Act
			mockMvc.perform(post("/beacons")
				.contentType("application/x-www-form-urlencoded")
				.param("beacon_id", beaconStateDto.getId())
				.param("online", String.valueOf(beaconStateDto.isOnline()))
				.param("category", beaconStateDto.getCategory())
				.param("activated", String.valueOf(beaconStateDto.isActivated()))
				.param("level", beaconStateDto.getLevel())
			).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
			//Assert
			BeaconState beaconState = em.find(BeaconState.class, beaconStateDto.getId());
			assertThat(beaconState).isNotNull();
			assertThat(beaconState.getId()).isEqualTo(beaconStateDto.getId());
			assertThat(beaconState.getOnline()).isEqualTo(beaconStateDto.isOnline() ? 1 : 0);
			assertThat(beaconState.getCategory()).isEqualTo(beaconStateDto.getCategory());
			assertThat(beaconState.getActivated()).isEqualTo(beaconStateDto.isActivated() ? 1 : 0);
			assertThat(beaconState.getLevel()).isEqualTo(beaconStateDto.getLevel());
		}

		@Test
		@DisplayName("존재하는 beaconId로 요청하면 해당 BeaconState를 업데이트하고, 해당하는 BeaconStateDto를 반환한다.")
		void update() throws Exception {
			//Arrange
			BeaconState beaconState = new BeaconState("exist", 0, "c", 0, "l");
			em.persist(beaconState);
			em.flush();
			em.clear();
			BeaconStateDto beaconStateDto = new BeaconStateDto("exist", true, "category", true, "level");
			//Act
			mockMvc.perform(post("/beacons")
				.contentType("application/x-www-form-urlencoded")
				.param("beacon_id", beaconStateDto.getId())
				.param("online", String.valueOf(beaconStateDto.isOnline()))
				.param("category", beaconStateDto.getCategory())
				.param("activated", String.valueOf(beaconStateDto.isActivated()))
				.param("level", beaconStateDto.getLevel())
			).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
			//Assert
			BeaconState updatedBeaconState = em.find(BeaconState.class, beaconStateDto.getId());
			assertThat(updatedBeaconState).isNotNull();
			assertThat(updatedBeaconState.getId()).isEqualTo(beaconStateDto.getId());
			assertThat(updatedBeaconState.getOnline()).isEqualTo(beaconStateDto.isOnline() ? 1 : 0);
			assertThat(updatedBeaconState.getCategory()).isEqualTo(beaconStateDto.getCategory());
			assertThat(updatedBeaconState.getActivated()).isEqualTo(beaconStateDto.isActivated() ? 1 : 0);
			assertThat(updatedBeaconState.getLevel()).isEqualTo(beaconStateDto.getLevel());
		}
	}
}
