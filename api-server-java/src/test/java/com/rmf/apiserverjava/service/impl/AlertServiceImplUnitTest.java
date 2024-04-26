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
import com.rmf.apiserverjava.dto.alerts.CreateAlertDto;
import com.rmf.apiserverjava.entity.alerts.Alert;
import com.rmf.apiserverjava.repository.AlertRepository;

@UnitTest
class AlertServiceImplUnitTest {

	@Mock
	AlertRepository alertRepository;

	@InjectMocks
	AlertServiceImpl alertServiceImpl;

	@Nested
	@DisplayName("getAlerts")
	class GetAlerts {
		@Test
		@DisplayName("조회에 성공할 경우 List<Alert>를 반환한다.")
		void getAlertsFound() {
			//Arrange
			List<Alert> alerts = new ArrayList<>();
			for (int i = 0; i < 10; i++) {
				alerts.add(mock(Alert.class));
			}
			when(alertRepository.findAll()).thenReturn(alerts);

			//Act
			List<Alert> results = alertServiceImpl.getAlerts();

			//Assert
			assertThat(results).isEqualTo(alerts);
			assertThat(results.size()).isEqualTo(alerts.size());
		}
	}

	@Nested
	@DisplayName("getAlert")
	class GetAlert {
		@Test
		@DisplayName("조회에 성공할 경우 Optional<Alert>를 반환한다.")
		void getAlertFound() {
			//Arrange
			String id = "a1";
			Alert alert = mock(Alert.class);
			when(alertRepository.findById(eq(id))).thenReturn(Optional.of(alert));

			//Act
			Optional<Alert> result = alertServiceImpl.getAlert(id);

			//Assert
			assertThat(result.get()).isEqualTo(alert);
		}

		@Test
		@DisplayName("조회에 실패할 경우 Optional.empty()를 반환한다.")
		void getAlertNotFound() {
			//Arrange
			String id = "a1";
			when(alertRepository.findById(eq(id))).thenReturn(Optional.empty());

			//Act
			Optional<Alert> result = alertServiceImpl.getAlert(id);

			//Assert
			assertThat(result.isEmpty());
		}
	}

	@Nested
	@DisplayName("createAlert")
	class CreateAlert {
		@Test
		@DisplayName("id에 해당하는 alert가 존재할 경우 Alert의 update를 수행하고 Optional<Alert>를 반환한다.")
		void alertByIdExist() {
			//Arrange
			String id = "a1";
			Alert.Category category = Alert.Category.DEFAULT;
			Alert alert = mock(Alert.class);
			CreateAlertDto createAlertDto = mock(CreateAlertDto.class);

			when(alertRepository.findById(eq(id))).thenReturn(Optional.of(alert));
			when(createAlertDto.getCategory()).thenReturn(category);
			when(createAlertDto.getAlertId()).thenReturn(id);

			//Act
			Optional<Alert> result = alertServiceImpl.createAlert(createAlertDto);

			//Assert
			assertThat(result.get()).isNotNull();
			assertThat(result.get()).isEqualTo(alert);
			verify(alert).update(eq(category));
		}

		@Test
		@DisplayName("id에 해당하는 alert가 존재하지 않을 경우 새로운 Alert를 생성하고 Optional<Alert>를 반환한다.")
		void alertByIdNotExist() {
			//Arrange
			String id = "a1";
			Alert alert = mock(Alert.class);
			CreateAlertDto createAlertDto = mock(CreateAlertDto.class);

			when(alertRepository.findById(eq(id))).thenReturn(Optional.empty());
			when(createAlertDto.getAlertId()).thenReturn(id);

			//Act
			Optional<Alert> result = alertServiceImpl.createAlert(createAlertDto);

			//Assert
			assertThat(result.get()).isNotNull();
		}

		@Test
		@DisplayName("등록에 실패할경우 Optional.empty()를 반환한다.")
		void createAlertFailed() {
			//Arrange
			String id = "a1";
			CreateAlertDto createAlertDto = mock(CreateAlertDto.class);
			when(alertRepository.findById(eq(id))).thenThrow(new RuntimeException());
			when(createAlertDto.getAlertId()).thenReturn(id);

			//Act
			Optional<Alert> result = alertServiceImpl.createAlert(createAlertDto);

			//Assert
			assertThat(result.isEmpty());
		}
	}
}
