package com.rmf.apiserverjava.service.impl;

import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.rmf.apiserverjava.config.annotation.UnitTest;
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
			Assertions.assertThat(results).isEqualTo(alerts);
			Assertions.assertThat(results.size()).isEqualTo(alerts.size());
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
			Assertions.assertThat(result.get()).isEqualTo(alert);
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
			Assertions.assertThat(result.isEmpty());
		}
	}
}
