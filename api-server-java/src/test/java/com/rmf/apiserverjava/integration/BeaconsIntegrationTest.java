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
			assertThat(beaconStateDto).isNotNull();
			assertThat(beaconStateDto.getBeacon_id()).isEqualTo(beaconState.getId());
			assertThat(beaconStateDto.getOnline()).isEqualTo(beaconState.getOnline() == 1);
			assertThat(beaconStateDto.getCategory()).isEqualTo(beaconState.getCategory());
			assertThat(beaconStateDto.getActivated()).isEqualTo(beaconState.getActivated() == 1);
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
			BeaconStateDto beaconStateDto1 = new BeaconStateDto("b1", false, "category1", false, "level1");
			BeaconStateDto beaconStateDto2 = new BeaconStateDto("b2", true, "category2", true, "level2");


			//Act
			mockMvc.perform(post("/beacons")
				.contentType("application/x-www-form-urlencoded")
				.param("beacon_id", beaconStateDto1.getBeacon_id())
				.param("online", String.valueOf(beaconStateDto1.getOnline()))
				.param("category", beaconStateDto1.getCategory())
				.param("activated", String.valueOf(beaconStateDto1.getActivated()))
				.param("level", beaconStateDto1.getLevel())
			).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

			mockMvc.perform(post("/beacons")
				.contentType("application/x-www-form-urlencoded")
				.param("beacon_id", beaconStateDto2.getBeacon_id())
				.param("online", String.valueOf(beaconStateDto2.getOnline()))
				.param("category", beaconStateDto2.getCategory())
				.param("activated", String.valueOf(beaconStateDto2.getActivated()))
				.param("level", beaconStateDto2.getLevel())
			).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

			//Assert
			BeaconState beaconState1 = em.find(BeaconState.class, beaconStateDto1.getBeacon_id());
			assertThat(beaconState1).isNotNull();
			assertThat(beaconState1.getId()).isEqualTo(beaconStateDto1.getBeacon_id());
			assertThat(beaconState1.getOnline()).isEqualTo(beaconStateDto1.getOnline() ? 1 : 0);
			assertThat(beaconState1.getCategory()).isEqualTo(beaconStateDto1.getCategory());
			assertThat(beaconState1.getActivated()).isEqualTo(beaconStateDto1.getActivated() ? 1 : 0);
			assertThat(beaconState1.getLevel()).isEqualTo(beaconStateDto1.getLevel());

			BeaconState beaconState2 = em.find(BeaconState.class, beaconStateDto2.getBeacon_id());
			assertThat(beaconState2).isNotNull();
			assertThat(beaconState2.getId()).isEqualTo(beaconStateDto2.getBeacon_id());
			assertThat(beaconState2.getOnline()).isEqualTo(beaconStateDto2.getOnline() ? 1 : 0);
			assertThat(beaconState2.getCategory()).isEqualTo(beaconStateDto2.getCategory());
			assertThat(beaconState2.getActivated()).isEqualTo(beaconStateDto2.getActivated() ? 1 : 0);
			assertThat(beaconState2.getLevel()).isEqualTo(beaconStateDto2.getLevel());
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
				.param("beacon_id", beaconStateDto.getBeacon_id())
				.param("online", String.valueOf(beaconStateDto.getOnline()))
				.param("category", beaconStateDto.getCategory())
				.param("activated", String.valueOf(beaconStateDto.getActivated()))
				.param("level", beaconStateDto.getLevel())
			).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
			//Assert
			BeaconState updatedBeaconState = em.find(BeaconState.class, beaconStateDto.getBeacon_id());
			assertThat(updatedBeaconState).isNotNull();
			assertThat(updatedBeaconState.getId()).isEqualTo(beaconStateDto.getBeacon_id());
			assertThat(updatedBeaconState.getOnline()).isEqualTo(beaconStateDto.getOnline() ? 1 : 0);
			assertThat(updatedBeaconState.getCategory()).isEqualTo(beaconStateDto.getCategory());
			assertThat(updatedBeaconState.getActivated()).isEqualTo(beaconStateDto.getActivated() ? 1 : 0);
			assertThat(updatedBeaconState.getLevel()).isEqualTo(beaconStateDto.getLevel());
		}
	}
}
