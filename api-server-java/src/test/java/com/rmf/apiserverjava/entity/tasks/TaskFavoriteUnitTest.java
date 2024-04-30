package com.rmf.apiserverjava.entity.tasks;

import static java.util.Map.*;

import java.sql.Timestamp;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.rmf.apiserverjava.config.annotation.UnitTest;

@UnitTest
class TaskFavoriteUnitTest {
	@Nested
	@DisplayName("Constructor")
	class Constructor {
		@Test
		@DisplayName("TaskFavorite(name, priority, category, description, user) 생성시 id가 설정된다.")
		void successWithIdAndUnixMillisEarliestStartTime() {
			//Arrange
			//Act
			TaskFavorite taskFavorite = TaskFavorite.builder()
				.user("testUser")
				.category("testCateory")
				.unixMillisEarliestStartTime(new Timestamp(System.currentTimeMillis()))
				.description(of("testKey", "testValue"))
				.priority(of("testKey", "testValue"))
				.build();

			//Assert
			Assertions.assertThat(taskFavorite.getId()).isNotNull();
			Assertions.assertThat(taskFavorite.getUnixMillisEarliestStartTime()).isNotNull();
		}
	}
}
