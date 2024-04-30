package com.rmf.apiserverjava.entity.scheduledtasks;

import static org.assertj.core.api.Assertions.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.rmf.apiserverjava.config.annotation.UnitTest;

@UnitTest
public class ScheduledTaskUnitTest {

	@Nested
	@DisplayName("ScheduledTask")
	class ScheduledTaskTest {
		@Test
		@DisplayName("ScheduledTask의 마지막 실행 시간을 변경합니다.")
		void updateLastRan() {
			// Arrange
			ScheduledTask scheduledTask = ScheduledTask.builder().build();
			LocalDateTime now = LocalDateTime.now();

			// Act
			scheduledTask.updateLastRun(now);

			// Assert
			assertThat(scheduledTask.getLastRan()).isEqualTo(Timestamp.valueOf(now));
		}

		@Test
		@DisplayName("ScheduledTask의 exceptDates를 추가합니다.")
		void exceptDates() {
			// Arrange
			ScheduledTask scheduledTask = ScheduledTask.builder().build();

			// Act
			String exceptDate = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE);
			scheduledTask.addExceptDate(exceptDate);
			scheduledTask.addExceptDate(exceptDate);
			scheduledTask.addExceptDate(exceptDate);

			// Assert
			assertThat(scheduledTask.getExceptDates()).isNotNull();
			assertThat(scheduledTask.getExceptDates().size()).isEqualTo(3);
		}
	}
}
